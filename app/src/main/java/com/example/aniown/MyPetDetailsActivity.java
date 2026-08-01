package com.example.aniown;

import android.app.AlertDialog;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MyPetDetailsActivity extends AppCompatActivity {

  /*  private ImageView ivPetImage;
    private TextView tvPetName, tvPetAge, tvPetBreed, tvUserEmail;
    private Button btnDeletePet;
    private DatabaseHelper dbHelper;
    private String loggedInEmail;*/

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_pet_details);
/*
        dbHelper = new DatabaseHelper(this);
/*
        // Initialize UI components
        ivPetImage = findViewById(R.id.ivPetImage);
        tvPetName = findViewById(R.id.tvPetName);
        tvPetAge = findViewById(R.id.tvPetAge);
        tvPetBreed = findViewById(R.id.tvPetBreed);
        tvUserEmail = findViewById(R.id.tvUserEmail);
        btnDeletePet = findViewById(R.id.btnDeletePet);

        // Get the logged-in user email
        loggedInEmail = getIntent().getStringExtra("USER_EMAIL");
        if (loggedInEmail != null) {
            tvUserEmail.setText(loggedInEmail);
            fetchPetDetails();
        } else {
            Toast.makeText(this, "Error: No email found!", Toast.LENGTH_SHORT).show();
            finish();
        }

        btnDeletePet.setOnClickListener(v -> confirmDeletePet());
    }

    // Fetch Pet Details from SQLite
    private void fetchPetDetails() {
        Cursor cursor = dbHelper.getPet(loggedInEmail);
        if (cursor != null && cursor.moveToFirst()) {
            String petName = cursor.getString(cursor.getColumnIndexOrThrow("pet_name"));
            String petAge = cursor.getString(cursor.getColumnIndexOrThrow("pet_age"));
            String petBreed = cursor.getString(cursor.getColumnIndexOrThrow("pet_breed"));
            String petImageBase64 = cursor.getString(cursor.getColumnIndexOrThrow("pet_image"));

            // Set data to views
            tvPetName.setText(petName);
            tvPetAge.setText("Age: " + petAge + " years");
            tvPetBreed.setText("Breed: " + petBreed);

            if (petImageBase64 != null && !petImageBase64.isEmpty()) {
                byte[] decodedString = Base64.decode(petImageBase64, Base64.DEFAULT);
                Bitmap petBitmap = BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length);
                ivPetImage.setImageBitmap(petBitmap);
            }
        } else {
            Toast.makeText(this, "No pet data found. Please add a pet.", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, AddPetActivity.class).putExtra("USER_EMAIL", loggedInEmail));
            finish();
        }
        cursor.close();
    }

    // Confirm Delete
    private void confirmDeletePet() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Pet")
                .setMessage("Are you sure you want to delete this pet?")
                .setPositiveButton("Yes", (dialog, which) -> deletePetProfile())
                .setNegativeButton("No", null)
                .show();
    }

    // Delete Pet from SQLite
    private void deletePetProfile() {
        boolean isDeleted = dbHelper.deletePet(loggedInEmail);

        if (isDeleted) {
            Toast.makeText(this, "Pet deleted successfully!", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, AddPetActivity.class).putExtra("USER_EMAIL", loggedInEmail));
            finish();
        } else {
            Toast.makeText(this, "Failed to delete pet!", Toast.LENGTH_SHORT).show();
        }*/
    }
}