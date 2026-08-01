package com.example.aniown;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "animax.db";
    private static final int DATABASE_VERSION = 1;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create uusers table
        db.execSQL("CREATE TABLE uusers (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "email TEXT UNIQUE NOT NULL," +
                "password TEXT NOT NULL," +
                "name TEXT NOT NULL," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP" +
                ");");

        // Create pets table
        db.execSQL("CREATE TABLE pets (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "user_email TEXT NOT NULL," +
                "pet_name TEXT NOT NULL," +
                "pet_type TEXT CHECK(pet_type IN ('Dog', 'Cat', 'Other')) NOT NULL," +
                "pet_age INTEGER NOT NULL," +
                "pet_breed TEXT," +
                "pet_image BLOB," +
                "created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "FOREIGN KEY(user_email) REFERENCES uusers(email) ON DELETE CASCADE" +
                ");");

        // Create pet_shops table
        db.execSQL("CREATE TABLE pet_shops (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "address TEXT NOT NULL," +
                "pin_code TEXT NOT NULL," +
                "phone TEXT NOT NULL," +
                "maps_link TEXT NOT NULL," +
                "image BLOB" +
                ");");

        // Create vets table
        db.execSQL("CREATE TABLE vets (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT NOT NULL," +
                "address TEXT NOT NULL," +
                "pin_code TEXT NOT NULL," +
                "phone TEXT NOT NULL," +
                "maps_link TEXT NOT NULL," +
                "appointment_type TEXT CHECK(appointment_type IN ('Walk-in', 'Appointment')) NOT NULL" +
                ");");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS uusers");
        db.execSQL("DROP TABLE IF EXISTS pets");
        db.execSQL("DROP TABLE IF EXISTS pet_shops");
        db.execSQL("DROP TABLE IF EXISTS vets");
        onCreate(db);
    }

    // ---------------------------------------------
    // ✅ USER FUNCTIONS
    // ---------------------------------------------

    // Register User
    public boolean registerUser(String email, String password, String name) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("email", email);
        values.put("password", password);
        values.put("name", name);

        long result = db.insert("uusers", null, values);
        return result != -1;
    }

    // Check if Email Exists
    public boolean checkEmailExists(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM uusers WHERE email=?", new String[]{email});
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

    // User Login
    public boolean loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM uusers WHERE email=? AND password=?", new String[]{email, password});
        boolean isValid = cursor.getCount() > 0;
        cursor.close();
        return isValid;
    }

    // ---------------------------------------------
    // ✅ PET FUNCTIONS
    // ---------------------------------------------

    // Insert Pet
    public boolean insertPet(String userEmail, String petName, String petType, int petAge, String petBreed, byte[] petImage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_email", userEmail);
        values.put("pet_name", petName);
        values.put("pet_type", petType);
        values.put("pet_age", petAge);
        values.put("pet_breed", petBreed);
        values.put("pet_image", petImage);

        long result = db.insert("pets", null, values);
        return result != -1;
    }

    // Get Pets by User Email
    public Cursor getPetByEmail(String userEmail) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM pets WHERE user_email = ?", new String[]{userEmail});
    }

    // ---------------------------------------------
    // ✅ VET FUNCTIONS
    // ---------------------------------------------

    // Insert Vet
    public boolean insertVet(String name, String address, String pinCode, String phone, String mapsLink, String appointmentType) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("address", address);
        values.put("pin_code", pinCode);
        values.put("phone", phone);
        values.put("maps_link", mapsLink);
        values.put("appointment_type", appointmentType);

        long result = db.insert("vets", null, values);
        return result != -1;
    }

    // Get Vets by Pin Code
    public Cursor getVetsByPin(String pinCode) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM vets WHERE pin_code = ?", new String[]{pinCode});
    }

    // ---------------------------------------------
    // ✅ PET SHOP FUNCTIONS
    // ---------------------------------------------

    // Insert Pet Shop
    public boolean insertPetShop(String name, String address, String pinCode, String phone, String mapsLink, byte[] image) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("name", name);
        values.put("address", address);
        values.put("pin_code", pinCode);
        values.put("phone", phone);
        values.put("maps_link", mapsLink);
        values.put("image", image);

        long result = db.insert("pet_shops", null, values);
        return result != -1;
    }

    // Get All Pet Shops
    public Cursor getAllPetShops() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM pet_shops", null);
    }

    // Search Pet Shops by Name or Pin Code
    public Cursor searchPetShops(String query) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM pet_shops WHERE name LIKE ? OR pin_code LIKE ?", new String[]{"%" + query + "%", "%" + query + "%"});
    }
}
