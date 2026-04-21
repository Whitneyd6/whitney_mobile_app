package com.example.student_registration;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        TextView tvDetails = findViewById(R.id.tvConfirmationDetails);
        Button btnExit = findViewById(R.id.btnExit);

        // Get the data passed from MainActivity
        String name = getIntent().getStringExtra("STUDENT_NAME");
        String studentID = getIntent().getStringExtra("STUDENT_ID");

        // Display the details
        String details = "Name: " + name + "\nID: " + studentID;
        tvDetails.setText(details);

        // Exit back to registration screen when button is clicked
        btnExit.setOnClickListener(v -> {
            finish();
        });
    }
}