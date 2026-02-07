package com.example.finalsafteyapp;

import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.telephony.SmsManager;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class IncomingCall extends AppCompatActivity {
    String thePIN = "0000";
    String msg = "Your friend may be in danger. Check in on them.";
    CountDownTimer countdown;
    TextView timer;
    MediaPlayer mediaPlayer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_incoming_call);
        mediaPlayer = MediaPlayer.create(this, R.raw.phoneringing);
        mediaPlayer.start(); // no need to call prepare(); create() does that for you


        // if mediaplayer completes, make it stop. good for freeing memory
        mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mediaPlayer) {
                mediaPlayer.stop();
                stopMusicPlayer();
            }
        });

    }

    /**
     * stops the phone ringing
     * moves to fake call activity
     * @param view
     */
    public void accept (View view){
        stopRinging();
        Intent moveToFakeCall = new Intent(this, FakePhoneCall.class);
        startActivity(moveToFakeCall);
    }

    /**
     * stops the phone ringing
     * makes countdown linear layout visible
     * if the correct code is not entered within the countdown,
     *      calls emergency number and texts emergency contact
     * @param view
     */
    public void decline (View view){
        //shows linear layout asking for PIN
        //starts countdown timer
        stopRinging();
        LinearLayout enterPINLayout = findViewById(R.id.pinLinLayout);
        enterPINLayout.setVisibility(View.VISIBLE);

        timer = findViewById(R.id.countdownTextView);
        countdown = new CountDownTimer(11000, 1000) {
            @Override
            public void onTick(long l) {
                String sDuration = String.valueOf((int) l/1000);
                timer.setText(sDuration);
            }

            @Override
            public void onFinish() {
                timer.setText("0");
                callEmergency();
                //TODO: correct this message
                // - update message with friends name
                msg = "Your friend declined their fake call.";
                textFriend(msg);
            }
        }.start();
    }

    /**
     * calls emergency number
     */
    public void callEmergency (){
        Intent moveToMain = new Intent(this, MainActivity.class);
        startActivity(moveToMain);
        //TODO: set number
        String num = "860-248-5852";
        String uri = "tel:" + num.trim();
        boolean called = true;
        boolean dialed = false;
        try {
            Intent call = new Intent(Intent.ACTION_CALL);
            call.setData(Uri.parse(uri));
            startActivity(call);
        }
        catch (Exception e){
            called = false;
            Toast.makeText(this, "ERROR: Could not call Emergency Services, dialing",
                    Toast.LENGTH_LONG).show();
            try {
                Intent dial = new Intent(Intent.ACTION_DIAL);
                dial.setData(Uri.parse(uri));
                startActivity(dial);
                dialed = true;
            }
            catch (Exception ex){
                dialed = false;
                Toast.makeText(this, "ERROR: Could not dial Emergency Services",
                        Toast.LENGTH_LONG).show();
            }
        }
        if(called){
            msg = msg + " Emergency number was called.";
        }
        if(dialed){
            msg = msg + " Emergency number was dialed, but may not have been called.";
        }
        if(!called && !dialed){
            msg = msg + " No emergency number was contacted.";
        }

    }

    /**
     * sends an SMS message to an emergency contact
     * @param msg <-- the message to be sent
     */
    public void textFriend (String msg){
        //requires permissions in android manifest
        //TODO: change number
        String phoneNo = "8602485852";
        try {
            SmsManager smsManager = SmsManager.getDefault();
            smsManager.sendTextMessage(phoneNo, null, msg, null, null);
            Toast.makeText(getApplicationContext(), "Message Sent",
                    Toast.LENGTH_LONG).show();
        } catch (Exception ex) {
            Toast.makeText(getApplicationContext(),ex.getMessage().toString(),
                    Toast.LENGTH_LONG).show();
            ex.printStackTrace();
        }
    }

    public void enterPIN (View view){
        //checks if PIN is correct
        //if correct, sets Layout to invisible and intent back to main screen
        //if incorrect, clears editText, toast
        EditText pin = findViewById(R.id.enterPINEditText);
        String pinEntered = pin.getText().toString();
        if (pinEntered.equals(thePIN)){
            LinearLayout theLayout = findViewById(R.id.pinLinLayout);
            theLayout.setVisibility(View.GONE);
            countdown.cancel();
            pin.setText("");
            Intent moveToMain = new Intent(this, MainActivity.class);
            startActivity(moveToMain);
        }
        else{
            pin.setText("");
            Toast wrongPIN = Toast.makeText(this, "Incorrect PIN", Toast.LENGTH_SHORT);
            wrongPIN.setGravity(Gravity.TOP|Gravity.CENTER_HORIZONTAL, 0, 0);
            wrongPIN.show();
        }
    }

    public void stopRinging(){
        mediaPlayer.stop();
        stopMusicPlayer();
    }
    public void stopMusicPlayer(){
        Log.v("stop", "i got here");
        mediaPlayer.release();
        //mediaPlayer = null;
        Log.v("stop2", "i got here end2");
    }
    @Override
    protected void onStop(){
        super.onStop();

        //release mediaPlayer resources
        stopMusicPlayer();
    }
}