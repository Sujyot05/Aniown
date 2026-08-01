package com.example.aniown;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    private Button btnLogout;
    private LinearLayout addPetProfile, shoppingForPets, vetNearby, localPetShops, diagnoseMedicalProblem;
    private TextView welcomeText, tvRegisterAnimax;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);
        dbHelper = new DatabaseHelper(this);

        // Initialize views
        btnLogout = findViewById(R.id.btn_logout);
        addPetProfile = findViewById(R.id.option_add_pet_profile);
        shoppingForPets = findViewById(R.id.option_shopping_pets);
        vetNearby = findViewById(R.id.option_vet_nearby);
        localPetShops = findViewById(R.id.option_local_pet_shops);
        diagnoseMedicalProblem = findViewById(R.id.option_diagnose_medical);
        welcomeText = findViewById(R.id.welcome_text);
        tvRegisterAnimax = findViewById(R.id.tv_register_animax);

        // Retrieve user email using SQLite
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT email FROM uusers LIMIT 1", null);
        if (cursor.moveToFirst()) {
            String userEmail = cursor.getString(0);
            welcomeText.setText("Welcome, " + userEmail);
        } else {
            Toast.makeText(this, "No user data found. Please register.", Toast.LENGTH_LONG).show();
            startActivity(new Intent(DashboardActivity.this, MainActivity.class));
            finish();
        }
        cursor.close();

        // Logout Button
        btnLogout.setOnClickListener(v -> {
            SQLiteDatabase writableDb = dbHelper.getWritableDatabase();
            writableDb.execSQL("DELETE FROM uusers"); // Clear user data on logout
            Toast.makeText(this, "Logged out successfully", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(DashboardActivity.this, MainActivity.class));
            finish();
        });

        // Navigation Handlers
        addPetProfile.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, AddPetActivity.class)));
        shoppingForPets.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this,ShoppingActivity.class)));
        vetNearby.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, VetNearbyActivity.class)));
        localPetShops.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, LocalPetShops.class)));
        diagnoseMedicalProblem.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this,CareTipsActivity.class)));
        tvRegisterAnimax.setOnClickListener(v -> startActivity(new Intent(DashboardActivity.this, Join.class)));
    }
}