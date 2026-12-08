package com.example.assignmentone;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Main activity of the CampusLife companion app.
 * Displays the four service area buttons (Facilities, Events, Clubs, Support).
 */
public class MainActivity extends AppCompatActivity {

    /** View IDs of the four clickable buttons, in display order. */
    private final int[] buttonIds = {
            R.id.btnFacilities,
            R.id.btnEvents,
            R.id.btnClubs,
            R.id.btnSupport
    };

    /** Toast message shown when each corresponding button is clicked. */
    private final String[] toastMessages = {
            "Facilities clicked",
            "Events clicked",
            "Clubs clicked",
            "Support clicked"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Attach a click listener to every button to verify it responds.
        for (int i = 0; i < buttonIds.length; i++) {
            LinearLayout button = findViewById(buttonIds[i]);
            final int position = i;
            button.setOnClickListener(view ->
                    Toast.makeText(MainActivity.this, toastMessages[position], Toast.LENGTH_SHORT).show());
        }
    }
}
