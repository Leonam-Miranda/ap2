package com.example.carpooling;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SearchActivity extends AppCompatActivity {

    private static final String PREFS_NAME = "CarPoolingPrefs";
    private static final int SELECTED_COLOR = Color.parseColor("#B0FF6F");
    private static final int UNSELECTED_COLOR = Color.parseColor("#1E1E1E");
    private static final int SELECTED_TEXT_COLOR = Color.parseColor("#0D0D0D");
    private static final int UNSELECTED_TEXT_COLOR = Color.WHITE;

    private EditText etOrigin, etDestination;
    private Button btnToday, btnTomorrow, btnOtherDate;
    private Button btn1, btn2, btn3, btn4;
    private String selectedDate = "Today";
    private String selectedPassengers = "1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        etOrigin = findViewById(R.id.etOrigin);
        etDestination = findViewById(R.id.etDestination);
        btnToday = findViewById(R.id.btnToday);
        btnTomorrow = findViewById(R.id.btnTomorrow);
        btnOtherDate = findViewById(R.id.btnOtherDate);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        Button btnSearch = findViewById(R.id.btnSearch);

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);
        if (prefs.contains("origin")) etOrigin.setText(prefs.getString("origin", ""));
        if (prefs.contains("destination")) etDestination.setText(prefs.getString("destination", ""));
        if (prefs.contains("date")) selectedDate = prefs.getString("date", "Today");
        if (prefs.contains("passengers")) selectedPassengers = prefs.getString("passengers", "1");

        refreshDateButtons();
        refreshPassengerButtons();

        btnToday.setOnClickListener(v -> { selectedDate = "Today"; refreshDateButtons(); });
        btnTomorrow.setOnClickListener(v -> { selectedDate = "Tomorrow"; refreshDateButtons(); });
        btnOtherDate.setOnClickListener(v -> { selectedDate = "Other date"; refreshDateButtons(); });
        btn1.setOnClickListener(v -> { selectedPassengers = "1"; refreshPassengerButtons(); });
        btn2.setOnClickListener(v -> { selectedPassengers = "2"; refreshPassengerButtons(); });
        btn3.setOnClickListener(v -> { selectedPassengers = "3"; refreshPassengerButtons(); });
        btn4.setOnClickListener(v -> { selectedPassengers = "4"; refreshPassengerButtons(); });

        btnSearch.setOnClickListener(v -> {
            String origin = etOrigin.getText().toString().trim();
            String destination = etDestination.getText().toString().trim();

            if (origin.isEmpty() || destination.isEmpty()) {
                Toast.makeText(this, "Please fill in origin and destination", Toast.LENGTH_SHORT).show();
                return;
            }

            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("origin", origin);
            editor.putString("destination", destination);
            editor.putString("date", selectedDate);
            editor.putString("passengers", selectedPassengers);
            editor.apply();

            Intent intent = new Intent(SearchActivity.this, TripDetailsActivity.class);
            intent.putExtra("origin", origin);
            intent.putExtra("destination", destination);
            intent.putExtra("date", selectedDate);
            intent.putExtra("passengers", selectedPassengers);
            startActivity(intent);
        });
    }

    private void refreshDateButtons() {
        setButtonState(btnToday, selectedDate.equals("Today"));
        setButtonState(btnTomorrow, selectedDate.equals("Tomorrow"));
        setButtonState(btnOtherDate, selectedDate.equals("Other date"));
    }

    private void refreshPassengerButtons() {
        setButtonState(btn1, selectedPassengers.equals("1"));
        setButtonState(btn2, selectedPassengers.equals("2"));
        setButtonState(btn3, selectedPassengers.equals("3"));
        setButtonState(btn4, selectedPassengers.equals("4"));
    }

    private void setButtonState(Button btn, boolean selected) {
        btn.setBackgroundTintList(android.content.res.ColorStateList.valueOf(
                selected ? SELECTED_COLOR : UNSELECTED_COLOR));
        btn.setTextColor(selected ? SELECTED_TEXT_COLOR : UNSELECTED_TEXT_COLOR);
    }
}
