package com.example.assignmentone;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Detail screen shown after the user selects a service area on the main screen.
 * The selected area identifier is received through the Intent extra and used
 * directly as the index into the arrays stored in arrays.xml.
 */
public class DetailActivity extends AppCompatActivity {

    /** Key used to pass the selected area position between activities. */
    public static final String EXTRA_POSITION = "extra_position";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // Unique identifier sent from MainActivity; defaults to 0 if missing.
        int position = getIntent().getIntExtra(EXTRA_POSITION, 0);

        // Read the content arrays plus the short button labels.
        String[] labels = getResources().getStringArray(R.array.string_array_labels);
        String[] titles = getResources().getStringArray(R.array.string_array_titles);
        String[] contents = getResources().getStringArray(R.array.string_array_content);
        String[] images = getResources().getStringArray(R.array.string_array_images);

        TextView bannerTitle = findViewById(R.id.detailBannerTitle);
        TextView titleView = findViewById(R.id.detailTitle);
        TextView contentView = findViewById(R.id.detailContent);
        ImageView iconView = findViewById(R.id.detailIcon);

        // Populate the views using the position as the shared array index.
        bannerTitle.setText(labels[position]);
        titleView.setText(titles[position]);
        contentView.setText(contents[position]);

        // Resolve the drawable name stored in the array to its resource ID.
        int iconResId = getResources().getIdentifier(images[position].trim(), "drawable", getPackageName());
        iconView.setImageResource(iconResId);
    }
}
