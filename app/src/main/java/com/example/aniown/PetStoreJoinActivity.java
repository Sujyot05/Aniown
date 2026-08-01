package com.example.aniown;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class PetStoreJoinActivity extends AppCompatActivity {

    private EditText etShopName, etAddress, etPinCode, etPhone, etMapsLink;
    private Button btnSelectImage, btnInsertShop;
    private ImageView ivPreview;
    private Bitmap selectedBitmap;
    private DatabaseHelper dbHelper;

    private static final int PICK_IMAGE_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet_store_join);

        dbHelper = new DatabaseHelper(this);

        // Initialize views
        etShopName = findViewById(R.id.etShopName);
        etAddress = findViewById(R.id.etAddress);
        etPinCode = findViewById(R.id.etPinCode);
        etPhone = findViewById(R.id.etPhone);
        etMapsLink = findViewById(R.id.etMapsLink);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        btnInsertShop = findViewById(R.id.btnInsertShop);
        ivPreview = findViewById(R.id.ivPreview);

        // Select Image
        btnSelectImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        });

        // Insert Pet Shop
        btnInsertShop.setOnClickListener(v -> {
            String name = etShopName.getText().toString().trim();
            String address = etAddress.getText().toString().trim();
            String pinCode = etPinCode.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String mapsLink = etMapsLink.getText().toString().trim();

            if (name.isEmpty() || address.isEmpty() || pinCode.isEmpty() || phone.isEmpty() || mapsLink.isEmpty() ) {
                Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
                return;
            }

            // Convert Image to Byte Array
            byte[] imageBytes = convertBitmapToByteArray(selectedBitmap);

            // Insert into Database
            boolean success = dbHelper.insertPetShop(name, address, pinCode, phone, mapsLink, imageBytes);

            if (success) {
                Toast.makeText(this, "Pet Shop Added Successfully!", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Failed to Add Pet Shop!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Handle Image Selection
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri imageUri = data.getData();
            try {
                selectedBitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                ivPreview.setImageBitmap(selectedBitmap);
                ivPreview.setVisibility(ImageView.VISIBLE);
            } catch (IOException e) {
                Log.e("IMAGE_ERROR", "Image Selection Error: " + e.getMessage());
            }
        }
    }

    // Convert Bitmap to Byte Array
    private byte[] convertBitmapToByteArray(Bitmap bitmap) {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
        return outputStream.toByteArray();
    }
}
