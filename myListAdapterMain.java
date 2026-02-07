package com.example.finalsafteyapp;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;


public class myListAdapterMain extends ArrayAdapter<myList> {

    // give it an out of bounds element so that the buttons don't appear until
    // an element is clicked
    private int elementClicked = -1;

    // second param is an array list that's a list of all the data you want
    // to be in your list - this should be from the file eventually
    public myListAdapterMain(Activity context, ArrayList<myList> theList) {
        // super doesn't do much (does all the work)
        super(context, 0, theList);
    }


    // override getView
    // position- position of the element in the list from which we want to get the data
    // convertView - from scrap pile
    // viewGroup parent - in our case will be the ListView
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // gagne magical incantation i guess
        View listViewItem = convertView;

        // 1. in the case the convertView from scrap pile is null, create a new view from layout
        if (listViewItem == null) {
            listViewItem = LayoutInflater.from(getContext()).inflate(R.layout.item, parent, false);

        }

        // 2. modify the content of the view to match the data at position in the ArrayList
        TextView indexTextView = listViewItem.findViewById(R.id.indexTextView);

        // this updates the number next to the list ex. 1., 2., etc
        indexTextView.setText(String.valueOf(position + 1));

        // update the textview according to data in the ArrayList
        // also, need to update LinearLayout below that will contain the buttons when the
        // list item is clicked
        // position feeds data from the arraylist
        myList currentItem = getItem(position);
        TextView valueTextView = listViewItem.findViewById(R.id.listTextView);
        valueTextView.setText(currentItem.getListText());

        // every time something comes on screen- called all the time
        // how to update just 1 view- then does the rest
        // anything that has to do with displaying things should be handled by the arrayadapter

        // if this position was most recently clicked, make corresponding buttons appear
        LinearLayout clickTV = listViewItem.findViewById(R.id.clickTV);
        if (elementClicked == position) {
            clickTV.setVisibility(View.VISIBLE);
        } else {
            clickTV.setVisibility(View.GONE);
        }


        return listViewItem;
    }

    // for making the buttons appear when a list item is clicked
    public void elementClicked(int positionClicked) {
        // if clicked again, make buttons invisible again
        if (this.elementClicked == positionClicked) {
            this.elementClicked = -1;
        } else {
            this.elementClicked = positionClicked;
        }

        //this.elementClicked = positionClicked;

    }
}
