package com.example.finalsafteyapp;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class FakePhoneCall extends AppCompatActivity {

    boolean globalPhoneIntentClicked = false;

    // theList is for raw user input list name
    private ArrayList<myList> theList;

    // fileList is for phone numbers
    private ArrayList<myList> fileList;

    myListAdapterAddCall adapter;

    // global variable used to find the item that is most recently clicked
    int curPosition;

    // stopwatchText global var
    TextView stopwatchText;

    MediaPlayer mediaPlayer2;


    // timer and timer task
    Timer timer;
    TimerTask taskTimer;


    // double time int
    Double time = 0.0;


    // for hold function
    boolean previouslyHeld = false;
    private final int  REQUEST_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fake_phonecall);

        mediaPlayer2 = MediaPlayer.create(this, R.raw.phonegood);
        mediaPlayer2.setLooping(true);

        readListNameFromFile();
//        myList fileGetFirst = fileList.get(0);
//        Log.v("moveElement", "curposition4File: ");
//        String toMoveFirstFile = fileGetFirst.getListText();
//        Log.v("moveElement", "toMoveFirstFIle: " + toMoveFirstFile);

        adapter = new myListAdapterAddCall(this, theList);
        ListView nameList = findViewById(R.id.contactsList);
        nameList.setAdapter(adapter);
        nameList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                // get the adapter, tell the adapter this position was clicked
                // get the currently clicked position- necessary for figuring out which item's
                // 'select' button was clicked
                curPosition = i;

                adapter.elementClicked(i);

                // tell the adapter to reupdate everything so we dont have to scroll
                // to see changes
                adapter.notifyDataSetChanged();

            }

        });


        // if mediaplayer completes, make it stop. good for freeing memory
        mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            @Override
            public void onCompletion(MediaPlayer mediaPlayer) {
                mediaPlayer.stop();
                stopMusicPlayer();
            }
        });

        // set the volume to be about as loud as an actual phone call at first
        // takes a float - needs a big F next to it -
        mediaPlayer2.setVolume(0.04F,0.04F);
        mediaPlayer2.start(); // no need to call prepare(); create() does that for you

        stopwatchText = (TextView) findViewById(R.id.stopwatchText);

        timer = new Timer();


        // start stopwatch as soon as its opened
        startStopwatch();

        if (ContextCompat.checkSelfPermission(this, "android.permission.SEND_SMS")
                != PackageManager.PERMISSION_GRANTED) {


            if (ActivityCompat.shouldShowRequestPermissionRationale(this,"Manifest.permission.SEND_SMS")) {

                // Show an explanation to the user *asynchronously* -- don't block
                // this thread waiting for the user's response! After the user
                // sees the explanation, try again to request the permission.

            } else {

                // No explanation needed; request the permission
                ActivityCompat.requestPermissions(this,
                        new String[]{"Manifest.permission.READ_SMS, Manifest.permission.SEND_SMS"},
                        REQUEST_CODE);

                // REQUEST_CODE is an
                // app-defined int constant. The callback method gets the
                // result of the request.
            }
        }


    }


    /**
     * This is the onClick function for the end call button - triggers other functions that help
     * stop the mediaPlayer
     * @param view
     */
    public void stopMusic(View view) {
        mediaPlayer2.stop();
        stopMusicPlayer();
        String phoneNum = "4014706891";
        String message = "I'm in trouble!!!!";


        // sendSMS doesn't work - doesn't have permissions error
        sendSMS(phoneNum, message);



    }

    public void phoneIntent(View view) {
        // phone intent below:
//        String number = "123-456-7890";
//        String stringNum = "tel:" + number.trim();
//        Intent moveToReceiver = new Intent(Intent.ACTION_DIAL);
//        moveToReceiver.setData(Uri.parse(stringNum));
//        startActivity(moveToReceiver);
        //globalPhoneIntentClicked = true;
        LinearLayout layout = findViewById(R.id.layoutList);
        if (globalPhoneIntentClicked == false) {
            layout.setVisibility(View.VISIBLE);
            globalPhoneIntentClicked = true;
        } else {
            //
            layout.setVisibility(View.INVISIBLE);
            globalPhoneIntentClicked = false;

        }



    }

    public void getClicked(View view) {
        myList listGetNumber = fileList.get(curPosition);
        Log.v("getNumberFake", "curposition: " + curPosition);
        String passToCall = listGetNumber.getListText();
        Log.v("getNumberFake", "passToCall: " + passToCall);

        LinearLayout layout = findViewById(R.id.layoutList);
        layout.setVisibility(View.INVISIBLE);
        globalPhoneIntentClicked = false;

        String stringNum = "tel:" + passToCall.trim();
        Intent moveToReceiver = new Intent(Intent.ACTION_DIAL);
        moveToReceiver.setData(Uri.parse(stringNum));
        startActivity(moveToReceiver);
    }

    public void phoneIntentEmergency(View view) {
        // phone intent below:
//        String number = "911";
//        String stringNum = "tel:" + number.trim();
//        Intent moveToReceiver = new Intent(Intent.ACTION_DIAL);
//        moveToReceiver.setData(Uri.parse(stringNum));
//        startActivity(moveToReceiver);
        Intent moveToReceiver = new Intent(this, MainActivity.class);

        startActivity(moveToReceiver);
    }

    public void sendSMS(String phoneNo, String msg) {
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


    public void stopMusicPlayer() {
        Log.v("stop", "i got here");
        mediaPlayer2.release();
        mediaPlayer2 = null;
        Log.v("stop2", "i got here end2");
    }

    @Override
    protected void onStop() {
        super.onStop();

        // release mediaplayer resources
        stopMusicPlayer();
    }

    public void increaseVolFunc(View view) {
        mediaPlayer2.setVolume(1.0F,1.0F);
    }

    public void holdButton(View view) {
        // essentially acts like a pause and unpause button - kind of simulates what a hold button would
        // do on a real call (sort of)
        if (previouslyHeld == true) {
            mediaPlayer2.start();
            previouslyHeld = false;
        } else {
            mediaPlayer2.pause();
            previouslyHeld = true;
        }
    }

    public void keypadClick(View view) {
        // make keypad become visible
        LinearLayout keypadMenu = findViewById(R.id.keypadMenu);
        keypadMenu.setVisibility(View.VISIBLE);

        // will also need to set layout containing icons to invisible here
        ConstraintLayout callFunctions = findViewById(R.id.callFunctions);
        callFunctions.setVisibility(View.INVISIBLE);
    }

    public void hideKeypad(View view) {
        // make keypad become invisible
        LinearLayout keypadMenu = findViewById(R.id.keypadMenu);
        keypadMenu.setVisibility(View.INVISIBLE);

        // will also need to set layout containing icons to visible here
        ConstraintLayout callFunctions = findViewById(R.id.callFunctions);
        callFunctions.setVisibility(View.VISIBLE);
    }

    private void startStopwatch() {
        taskTimer = new TimerTask()
        {
            @Override
            public void run() {

                // requires multithreading
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        time++;
                        stopwatchText.setText(getStopwatchText());
                    }
                });

            }
        };
        timer.scheduleAtFixedRate(taskTimer, 0 , 1000);
    }

    private String getStopwatchText() {

        // round the global time variable , feed this number into the seconds and minutes
        int roundNum = (int) Math.round(time);

        // math to get the remainders from the roundNum to get
        // the seconds and minutes
        int secNum = ((roundNum % 86400) % 3600) % 60;
        int minutesNum = ((roundNum % 86400) % 3600) / 60;

        // format the time for the stopwatchtext
        String returnThis = String.format("%02d",minutesNum) + ":" + String.format("%02d", secNum);

        // return the formatted string for the minutes and seconds
        return returnThis;
    }



    /**
     * Reads list names from the existing file (listoflists.txt)
     * and populates them into the listView.
     */
    private void readListNameFromFile() {
        // for updating greeting at the top of the screen
        //TextView greeting = findViewById(R.id.textGreeting);

        // must finish defining theList
        theList = new ArrayList<myList>();
        fileList = new ArrayList<myList>();

        File listFile = getBaseContext().getFileStreamPath("ListofContacts.txt");
        // make one for the file name file too
        File fileNameFile = getBaseContext().getFileStreamPath("ListofContactNumbers.txt");

        if (listFile.exists()) {
            try {
                FileInputStream fis = this.openFileInput("ListofContacts.txt");
                // all this is necessary to get read items as a string
                InputStreamReader isr = new InputStreamReader(fis);
                BufferedReader br = new BufferedReader(isr);
                // below is a string - should be set to put it into listView from here
                // can read things one at a time with readline
                // important for populating listView later on (will need to be 1 at a time
                // and correspond to the numbers on the left of the screen)
                Log.e("readListNameFromFile", "outside while");

                // get readline started up here so its not null, also check
                // for no lists to display a greeting with this readline
                String theOnlyLine = br.readLine();
                if (theOnlyLine == null) {
                    String noLists = "No lists made yet.";
                    //greeting.setText(noLists);
                } else {
                    String messageYesLists = "My lists: ";
                    //greeting.setText(messageYesLists);
                }
                int i = 0;
                // add items to theList from the file
                Log.v("newLog222", "readline for contact name FIRST: " + theOnlyLine);
                while (theOnlyLine != null) {
                    Log.e("readListNameFromFile", "before readline");
                    theList.add(new myList(theOnlyLine));
                    Log.e("readListNameFromFile", "after readline");
                    theOnlyLine = br.readLine();
                    Log.i("reading", "i: " + i);
                    Log.v("newLog222", "readline for contact name: " + theOnlyLine);
                    i++;
                }
                // do the above but also for the file of file names
                FileInputStream fisFile2 = this.openFileInput("ListOfContactNumbers.txt");
                // all this is necessary to get read items as a string
                InputStreamReader isrFile2 = new InputStreamReader(fisFile2);
                BufferedReader brFile2 = new BufferedReader(isrFile2);
                // below is a string - should be set to put it into listView from here
                // can read things one at a time with readline
                // important for populating listView later on (will need to be 1 at a time
                // and correspond to the numbers on the left of the screen)
                //Log.e("readListNameFromFile", "outside while");

                // get started with a non null readline
                String theOnlyLineFile = brFile2.readLine();
                int iFile = 0;
                Log.v("newLog333", "thefirstLine: " + theOnlyLineFile);
                while (theOnlyLineFile != null) {
                    fileList.add(new myList(theOnlyLineFile));
                    Log.e("readListNameFromFile", "after readline");
                    theOnlyLineFile = brFile2.readLine();
                    Log.i("reading within file", "i: " + iFile);

                    iFile++;
                }

                Log.e("readListNameFromFile", "after close");

            } catch (FileNotFoundException e) {
                Log.wtf("readListNameFromFile2", "File not found even after testing for it");
            } catch (IOException e) {
                Toast.makeText(this, "Problem with input file", Toast.LENGTH_SHORT).show();
            }
        } else {
            // displays no lists made message
            String messageNone = "No lists made ";
            //greeting.setText(messageNone);
        }

    }

}



// ids: stopId, startId

// need to do this since it's an object
//        if (Objects.equals(idText, "startId")) {
//            //if (mediaPlayer == null) {
//            Log.v("igothere", "i got here #slay:" + idText);
//            mediaPlayer = MediaPlayer.create(this, R.raw.phone2);
//            //}
//            mediaPlayer.start(); // no need to call prepare(); create() does that for you
//        }
//        if (Objects.equals(idText, "stopId")) {
//            Log.v("igothere", "i got here #slay2:" + idText);
//
//
//        } else {
//            Log.v("igothere", "invalid button press id" + idText);
//        }

//    public void startAudio(View view) {
//        MediaPlayer mediaPlayer = MediaPlayer.create(this, R.raw.phone2);
//        mediaPlayer.start(); // no need to call prepare(); create() does that for you
//    }
//
//
//    public void stopMusic(View view) {
//        mediaPlayer.stop();
//        stopMusicPlayer();
//    }

// gets string for the id name
//String idText = getResources().getResourceEntryName(view.getId());

//Log.v("audio", "id name:" + idText);