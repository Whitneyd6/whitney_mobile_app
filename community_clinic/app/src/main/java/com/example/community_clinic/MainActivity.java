package com.example.community_clinic;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etAge;
    private CheckBox cbFever, cbCough, cbHeadache, cbStomachPain;
    private RadioGroup rgSeverity;
    private TextView tvSummary;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize Views
        etName = findViewById(R.id.etPatientName);
        etAge = findViewById(R.id.etPatientAge);
        cbFever = findViewById(R.id.cbFever);
        cbCough = findViewById(R.id.cbCough);
        cbHeadache = findViewById(R.id.cbHeadache);
        cbStomachPain = findViewById(R.id.cbStomachPain);
        rgSeverity = findViewById(R.id.rgSeverity);
        tvSummary = findViewById(R.id.tvSummary);
        
        Button btnSubmit = findViewById(R.id.btnSubmit);
        btnSubmit.setOnClickListener(v -> displaySummary());
    }

    private void displaySummary() {
        String name = etName.getText().toString().trim();
        String age = etAge.getText().toString().trim();

        // Validate basic fields first
        if (name.isEmpty() || age.isEmpty()) {
            Toast.makeText(this, "Please enter name and age", Toast.LENGTH_SHORT).show();
            return;
        }

        // Collect Symptoms
        List<String> symptoms = new ArrayList<>();
        if (cbFever.isChecked()) symptoms.add("Fever");
        if (cbCough.isChecked()) symptoms.add("Cough");
        if (cbHeadache.isChecked()) symptoms.add("Headache");
        if (cbStomachPain.isChecked()) symptoms.add("Stomach Pain");

        String symptomList = symptoms.isEmpty() ? "None" : String.join(", ", symptoms);

        // Get Severity
        int selectedId = rgSeverity.getCheckedRadioButtonId();
        String severity = "Not selected";
        if (selectedId != -1) {
            RadioButton selectedRadio = findViewById(selectedId);
            severity = selectedRadio.getText().toString();
        }

        // Final Summary Text
        String summary = "PATIENT SUMMARY\n" +
                "Name: " + name + "\n" +
                "Age: " + age + "\n" +
                "Symptoms: " + symptomList + "\n" +
                "Severity: " + severity;

        // Display summary on the same screen
        tvSummary.setText(summary);
        tvSummary.setVisibility(View.VISIBLE);
        
        // Clear fields for the next patient
        clearFields();
        
        Toast.makeText(this, "Record Processed", Toast.LENGTH_SHORT).show();
    }

    private void clearFields() {
        etName.setText("");
        etAge.setText("");
        cbFever.setChecked(false);
        cbCough.setChecked(false);
        cbHeadache.setChecked(false);
        cbStomachPain.setChecked(false);
        rgSeverity.clearCheck();
    }
}