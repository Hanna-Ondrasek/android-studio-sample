package com.example.finalsafteyapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Random;

public class contactsSettings extends AppCompatActivity {


    // theList is for raw user input list name
    private ArrayList<myList> theList;

    // fileList is for text file names for each of the associated list names
    private ArrayList<myList> fileList;

    myListAdapterMain adapter;

    // global variable used to find the item that is most recently clicked
    int curPosition;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contacts_settings);
        // populate listView with things from listOfLists.txt,
        // essentially 'saves' progress
        readListNameFromFile();
        adapter = new myListAdapterMain(this, theList);
        ListView nameList = findViewById(R.id.mainListView);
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
            FileOutputStream fosFile = this.openFileOutput("ListofContactNumbers.txt", Context.MODE_PRIVATE);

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
                FileInputStream fisFile = this.openFileInput("ListofContactNumbers.txt");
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
            String messageNone = "No lists made ";
            //greeting.setText(messageNone);
        }

    }


    /**
     * this makes whatever is in the edittext be written to the file
     * upon clicking the 'add' button
     * @param view in question
     */
    public void addContact2(View view) {
//        EditText inputList = findViewById(R.id.editList);
//        // will put inputListString into fos.write
//        String inputListString = inputList.getText().toString();

        EditText inputName = findViewById(R.id.addName2);
        // will put inputListString into fos.write
        String inputListString2 = inputName.getText().toString();

        EditText inputNumber = findViewById(R.id.addPhone2);
        String inputNumberString2 = inputNumber.getText().toString();

        if (inputListString2 == null) {
            Toast.makeText(this, "Input list string null", Toast.LENGTH_SHORT).show();

        } else {
            theList.add(new myList(inputListString2));
            fileList.add(new myList(inputNumberString2));
            adapter.notifyDataSetChanged();



            // if something is added, get rid of the no lists message
            //TextView greeting = findViewById(R.id.textGreeting);

            //String messageYesLists = "My lists: ";
            //greeting.setText(messageYesLists);
            writeToFileFromList();

        }
        // clear the user input after
        inputName.getText().clear();
        inputNumber.getText().clear();

    }

    /**
     * onClick for the 'select' button, moves the user into a new intent
     * that shows them the contents of the associated file of the list item they
     * just clicked.
     * @param view in question, in this case the most recently clicked item
     */
    public void backKey(View view) {
        Intent moveToReceiver = new Intent(this, settingsActivity.class);

        startActivity(moveToReceiver);

    }

    /**
     * onClick for the delete button, removes associated theList and fileList
     * items, deletes associated files, and tells adapter to update, allowing the
     * listView to update in real time. Re-writes to file the new changes to the adapter
     * each time the delete button is clicked.
     * @param view in question, in this case the most recently clicked item
     */
    public void deleteElement(View view) {

        // get name of list to delete associated file
        myList fileGet = fileList.get(curPosition);
        String fileName = fileGet.getListText();

        // remove by finding the position
        theList.remove(curPosition);

        fileList.remove(curPosition);

        adapter.notifyDataSetChanged();

        // delete the associated file
        deleteFile(fileName);

//        // if the final element was deleted, update the text at the top of the screen
//        int count = adapter.getCount();
//
//        TextView greeting = findViewById(R.id.textGreeting);
//        if (count == 0) {
//            String messageNone = "No lists made ";
//            greeting.setText(messageNone);
//        }

        //write to file so listoflists and listoffiles reflect the new changes (a deletion)
        writeToFileFromList();

    }

    /**
     * Hides buttons by making the element clicked be out of range, buttons will not be
     * anywhere onscreen.
     * @param view in question, in this case the most recently clicked item
     */
    public void hideButtons(View view) {
        // easy: just set element clicked to an out of bounds number to make buttons disappear
        adapter.elementClicked(-1);

        adapter.notifyDataSetChanged();
    }
}