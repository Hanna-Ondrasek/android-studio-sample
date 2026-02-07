package com.example.finalsafteyapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    // theList is for raw user input list name
    private ArrayList<myList> theList;

    // fileList is for text file names for each of the associated list names
    private ArrayList<myList> fileList;

    //MyListAdapterMain adapter;

    // global variable used to find the item that is most recently clicked
    int curPosition;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // populate listView with things from listOfLists.txt,
        // essentially 'saves' progress
        readListNameFromFile();
        //adapter = new MyListAdapterMain(this, theList);
        //ListView nameList = findViewById(R.id.mainList);
        //nameList.setAdapter(adapter);
//        nameList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
//                // get the adapter, tell the adapter this position was clicked
//                // get the currently clicked position- necessary for figuring out which item's
//                // 'select' button was clicked
//                curPosition = i;
//
//                adapter.elementClicked(i);
//
//                // tell the adapter to reupdate everything so we dont have to scroll
//                // to see changes
//                adapter.notifyDataSetChanged();
//
//            }
//
//        });
    }

    /**
     * writes the user input list name to a file within the private
     * storage of the app
     */
    private void writeToFileFromList() {
        // surround with generic try catch block
        try {
            FileOutputStream fos = this.openFileOutput("ListofContacts.txt", Context.MODE_PRIVATE);
            // takes byte array- will need to transfer string into byte array
            // put in user input here
            // also open fileOfFileNames.txt
            FileOutputStream fosFile = this.openFileOutput("ListOfContactNumbers.txt", Context.MODE_PRIVATE);

            // write everything currently in theList to both files
            int i;
            for (i = 0; i < theList.size(); i++) {
                myList elementTheList = theList.get(i);
                String elementHere = elementTheList.getListText();

                // use \n to not have everything be on the same line, useful for
                // readline() later
                elementHere = elementHere + "\n";
                fos.write(elementHere.getBytes());

                // do the above but also for fileOfFileNames.txt
                myList elementTheListFile = fileList.get(i);
                String elementHereFile = elementTheListFile.getListText();
                elementHereFile = elementHereFile + "\n";
                fosFile.write(elementHereFile.getBytes());
            }

            // close both files
            fos.close();
            fosFile.close();
        } catch (IOException e) {
            Toast.makeText(this, "Problem with output file", Toast.LENGTH_SHORT).show();
            Log.e("writeToFile", "in catch");
        }
    }

    /**
     * Reads list names from the existing file (listoflists.txt)
     * and populates them into the listView.
     */
    private void readListNameFromFile() {
        // for updating greeting at the top of the screen
        //TextView greeting = findViewById(R.id.textGreeting);

        LinearLayout keypadMenu = findViewById(R.id.createContactPop);

        Button localEmergencyCall = findViewById(R.id.localEmergencyCall);
        //keypadMenu.setVisibility(View.VISIBLE);

        // must finish defining theList
        theList = new ArrayList<myList>();
        fileList = new ArrayList<myList>();

        File listFile = getBaseContext().getFileStreamPath("ListofContacts.txt");
        // make one for the file name file too
        File fileNameFile = getBaseContext().getFileStreamPath("ListOfContactNumbers.txt");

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
                    //String noLists = "No lists made yet.";
                    //greeting.setText(noLists);
                    keypadMenu.setVisibility(View.VISIBLE);
                    localEmergencyCall.setVisibility(View.INVISIBLE);
                } else {
                    //String messageYesLists = "My lists: ";
                    //greeting.setText(messageYesLists);
                    keypadMenu.setVisibility(View.INVISIBLE);
                    localEmergencyCall.setVisibility(View.VISIBLE);
                }
                int i = 0;
                // add items to theList from the file
                Log.v("newLog", "readline for contact name FIRST: " + theOnlyLine);
                while (theOnlyLine != null) {
                    Log.e("readListNameFromFile", "before readline");
                    theList.add(new myList(theOnlyLine));
                    Log.e("readListNameFromFile", "after readline");
                    theOnlyLine = br.readLine();
                    Log.i("reading", "i: " + i);
                    Log.v("newLog", "readline for contact name: " + theOnlyLine);
                    i++;
                }
                // do the above but also for the file of file names
                FileInputStream fisFile = this.openFileInput("ListOfContactNumbers.txt");
                // all this is necessary to get read items as a string
                InputStreamReader isrFile = new InputStreamReader(fisFile);
                BufferedReader brFile = new BufferedReader(isrFile);
                // below is a string - should be set to put it into listView from here
                // can read things one at a time with readline
                // important for populating listView later on (will need to be 1 at a time
                // and correspond to the numbers on the left of the screen)
                //Log.e("readListNameFromFile", "outside while");

                // get started with a non null readline
                String theOnlyLineFile = brFile.readLine();
                int iFile = 0;
                Log.v("newLogPhone", "readline for contact num FIRST: " + theOnlyLineFile);
                while (theOnlyLineFile != null) {
                    fileList.add(new myList(theOnlyLineFile));
                    Log.e("readListNameFromFile", "after readline");
                    theOnlyLineFile = brFile.readLine();
                    Log.i("reading within file", "i: " + iFile);

                    iFile++;
                }

                Log.e("readListNameFromFile", "after close");

            } catch (FileNotFoundException e) {
                Log.wtf("readListNameFromFile", "File not found even after testing for it");
            } catch (IOException e) {
                Toast.makeText(this, "Problem with input file", Toast.LENGTH_SHORT).show();
            }
        } else {
            // displays no lists made message
            keypadMenu.setVisibility(View.VISIBLE);
            localEmergencyCall.setVisibility(View.INVISIBLE);
            //String messageNone = "No lists made ";
            //greeting.setText(messageNone);
        }

    }


    /**
     * this makes whatever is in the edittext be written to the file
     * upon clicking the 'add' button
     * @param view in question
     */
    public void saveContact(View view) {
        EditText inputName = findViewById(R.id.addName);
        // will put inputListString into fos.write
        String inputListString = inputName.getText().toString();

        EditText inputNumber = findViewById(R.id.addPhone);
        String inputNumberString = inputNumber.getText().toString();

        if (inputListString == null) {
            Toast.makeText(this, "Input list string null", Toast.LENGTH_SHORT).show();

        } else {
            theList.add(new myList(inputListString));
//            adapter.notifyDataSetChanged();
//
//            // create the file naming schema
//            // random string generator would be better - replaced with string generator
//            // use ascii tables with chars
//            char start = 65;
//            char end = 90;
//
//            // 12 should be long enough
//            StringBuffer randomString = new StringBuffer(12);
//            Random rand = new Random();
//
//            for (int i = 0; i < 12; i++) {
//                int indexGenerate = start + rand.nextInt(end - start + 1);
//                randomString.append((char) indexGenerate);
//            }
//
//            String randomStringToAdd = randomString.toString();
//
//            // here we create the actual name of the file plus the file type .txt
////            String fileName = randomStringToAdd + inputListString + ".txt";
//            Log.v("addListButtonWriteToFile", "Filename: " + fileName);
            fileList.add(new myList(inputNumberString));

            // if something is added, get rid of the no lists message
            LinearLayout keypadMenu = findViewById(R.id.createContactPop);

            Button localEmergencyCall = findViewById(R.id.localEmergencyCall);

            keypadMenu.setVisibility(View.INVISIBLE);
            localEmergencyCall.setVisibility(View.VISIBLE);
//
//            TextView greeting = findViewById(R.id.textGreeting);
//
//            String messageYesLists = "My lists: ";
//            greeting.setText(messageYesLists);
            writeToFileFromList();

        }
        // clear the user input after
        inputName.getText().clear();
        inputNumber.getText().clear();

    }

    public void call911(View view) {
        String phoneNumber = "+911";
        String string = "tel:" + phoneNumber.trim();
        Intent goToPhone = new Intent(Intent.ACTION_DIAL);
        goToPhone.setData(Uri.parse(string));
        startActivity(goToPhone);
    }

    public void callLocalEmergency(View view) {
        String phoneNumber = "+";
        String string = "tel:" + phoneNumber.trim();
        Intent goToPhone = new Intent(Intent.ACTION_DIAL);
        goToPhone.setData(Uri.parse(string));
        startActivity(goToPhone);
    }

    public void callMe(View view) {
//        String phoneNumber = "+";
//        String string = "tel:" + phoneNumber.trim();
//        Intent goToPhone = new Intent(Intent.ACTION_DIAL);
//        goToPhone.setData(Uri.parse(string));
//        startActivity(goToPhone);
        Intent moveToIncomingCall = new Intent(this, IncomingCall.class);
        startActivity(moveToIncomingCall);
    }
//    public void submitContact(@NonNull View createContactPop) {
//        String phoneNumber = "+";
//        String string = "tel:" + phoneNumber.trim();
//        Intent goToContacts = new Intent(Intent.CATEGORY_APP_CONTACTS);
//        goToContacts.setData(Uri.parse(string));
//        createContactPop.setVisibility(View.INVISIBLE);
//    }


    public void goToSettings(View view){
        Intent moveToReceiver = new Intent(this, settingsActivity.class);
        startActivity(moveToReceiver);
        // get filename
            //myList fileNameGet = fileList.get(curPosition);
            //String fileName = fileNameGet.getListText();

            // get name of list
            //myList listGet = theList.get(curPosition);
            //String listName = listGet.getListText();

            // move to the new intent the filename and listname, will be handled
            // by second activity
            //moveToReceiver.putExtra("fileName", fileName);
            //moveToReceiver.putExtra("listName", listName);




        //Intent goToSettings = new Intent(Intent.ACTION_SENDTO);
    }
}