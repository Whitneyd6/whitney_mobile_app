package com.example.student_registration;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etAge, etClassLevel, etParentContact;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Handle window insets for edge-to-edge support
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Initialize UI components
        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        etClassLevel = findViewById(R.id.etClassLevel);
        etParentContact = findViewById(R.id.etParentContact);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Set click listener for the register button
        btnSubmit.setOnClickListener(v -> {
            registerStudent();
        });
    }

    private void registerStudent() {
        String name = etName.getText().toString().trim();
        String age = etAge.getText().toString().trim();
        String classLevel = etClassLevel.getText().toString().trim();
        String contact = etParentContact.getText().toString().trim();

        // Basic validation
        if (TextUtils.isEmpty(name)) {
            etName.setError("Name is required");
            return;
        }

        if (TextUtils.isEmpty(age)) {
            etAge.setError("Age is required");
            return;
        }

        if (TextUtils.isEmpty(classLevel)) {
            etClassLevel.setError("Class level is required");
            return;
        }

        if (TextUtils.isEmpty(contact)) {
            etParentContact.setError("Contact number is required");
            return;
        }

        // Open Confirmation Screen and pass data
        Intent intent = new Intent(MainActivity.this, ConfirmationActivity.class);
        intent.putExtra("STUDENT_NAME", name);
        intent.putExtra("STUDENT_ID", "Age: " + age + ", Class: " + classLevel); // Reusing ID field for display
        startActivity(intent);

        // Clear fields for next entry
        etName.setText("");
        etAge.setText("");
        etClassLevel.setText("");
        etParentContact.setText("");
        etName.clearFocus();
    }
}