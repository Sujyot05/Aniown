package com.example.aniown;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class VetJoinActivity extends AppCompatActivity {

    private EditText etVetName, etVetAddress, etPinCode, etPhone, etMapLink, etAppointmentType;
    private Button btnSubmitVet;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vet_join);

        dbHelper = new DatabaseHelper(this);

        etVetName = findViewById(R.id.etVetName);
        etVetAddress = findViewById(R.id.etVetAddress);
        etPinCode = findViewById(R.id.etPinCode);
        etPhone = findViewById(R.id.etPhone);
        etMapLink = findViewById(R.id.etMapLink);
        etAppointmentType = findViewById(R.id.etAppointmentType);
        btnSubmitVet = findViewById(R.id.btnSubmitVet);

        btnSubmitVet.setOnClickListener(v -> {
            String name = etVetName.getText().toString().trim();
            String address = etVetAddress.getText().toString().trim();
            String pinCode = etPinCode.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String mapLink = etMapLink.getText().toString().trim();
            String appointmentType = etAppointmentType.getText().toString().trim();

            if (name.isEmpty() || address.isEmpty() || pinCode.isEmpty() || phone.isEmpty() || mapLink.isEmpty() || appointmentType.isEmpty()) {
                Toast.makeText(VetJoinActivity.this, "All fields are required", Toast.LENGTH_SHORT).show();
            } else {
                boolean isInserted = dbHelper.insertVet(name, address, pinCode, phone, mapLink, appointmentType);
                if (isInserted) {
                    Toast.makeText(VetJoinActivity.this, "Vet Registered Successfully", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(VetJoinActivity.this, "Failed to Register Vet", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
