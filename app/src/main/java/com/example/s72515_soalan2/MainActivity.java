package com.example.s72515_soalan2;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "MainActivity";
    private static final String COUNTER_KEY = "counter_value";
    private int rotateCounter = 0;
    private TextView counterTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate() called");

        // Initialize the TextView
        counterTextView = findViewById(R.id.counter_textview);

        if (savedInstanceState != null) {
            Log.d(TAG, "Activity is being recreated.");
            rotateCounter = savedInstanceState.getInt(COUNTER_KEY, 0);
            rotateCounter++;
        } else {
            Log.d(TAG, "Activity is launched for the first time.");
        }

        counterTextView.setText(String.valueOf(rotateCounter));
    }

    // --- Lifecycle Loging Methods ---

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart() called");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume() called");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause() called");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop() called");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy() called");
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        Log.d(TAG, "onSaveInstanceState() called");
        // Save the current value of the counter into the Bundle
        outState.putInt(COUNTER_KEY, rotateCounter);
    }
}

