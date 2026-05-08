package com.example.carpooling;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TripDetailsActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "CarPoolingPrefs";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trip_details);

        String origin = getIntent().getStringExtra("origin");
        String destination = getIntent().getStringExtra("destination");
        String date = getIntent().getStringExtra("date");
        String passengers = getIntent().getStringExtra("passengers");

        if (origin == null || destination == null) {
            SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
            origin = prefs.getString("origin", "");
            destination = prefs.getString("destination", "");
            date = prefs.getString("date", "Today");
            passengers = prefs.getString("passengers", "1");
        }

        TextView tvOriginSummary = findViewById(R.id.tvOriginSummary);
        TextView tvDestinationSummary = findViewById(R.id.tvDestinationSummary);
        TextView tvDateSummary = findViewById(R.id.tvDateSummary);
        TextView tvPassengersSummary = findViewById(R.id.tvPassengersSummary);
        Button btnOrderNow = findViewById(R.id.btnOrderNow);

        tvOriginSummary.setText(origin);
        tvDestinationSummary.setText(destination);
        tvDateSummary.setText(date);
        tvPassengersSummary.setText(passengers);

        final String finalOrigin = origin;
        final String finalDestination = destination;
        final String finalDate = date;
        final String finalPassengers = passengers;

        btnOrderNow.setOnClickListener(v -> {
            ViagemDatabaseHelper dbHelper = new ViagemDatabaseHelper(this);
            long result = dbHelper.insertViagem(finalOrigin, finalDestination, finalDate, finalPassengers);

            SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.remove("origin");
            editor.remove("destination");
            editor.remove("date");
            editor.remove("passengers");
            editor.apply();

            if (result != -1) {
                Toast.makeText(this, "Trip booked successfully!", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "Error booking trip. Try again.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
