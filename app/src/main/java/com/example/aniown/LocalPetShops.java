package com.example.aniown;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class LocalPetShops extends AppCompatActivity {

    private EditText etSearchShop;
    private Button btnSearchShop;
    private RecyclerView rvPetShops;
    private PetShopAdapter adapter;
    private List<PetShop> petShopList = new ArrayList<>();
    private DatabaseHelper dbHelper; // SQLite Database Helper

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pet_shops);

        etSearchShop = findViewById(R.id.etSearchShop);
        btnSearchShop = findViewById(R.id.btnSearchShop);
        rvPetShops = findViewById(R.id.rvPetShops);
        dbHelper = new DatabaseHelper(this);

        rvPetShops.setLayoutManager(new LinearLayoutManager(this));
        adapter = new PetShopAdapter(this, petShopList);
        rvPetShops.setAdapter(adapter);

        // Initial fetch (Display all shops)
        fetchPetShops("");

        // Search button click listener
        btnSearchShop.setOnClickListener(v -> {
            String searchQuery = etSearchShop.getText().toString().trim();
            fetchPetShops(searchQuery);
        });
    }

    // ✅ Fetch Pet Shops from SQLite
    private void fetchPetShops(String searchQuery) {
        petShopList.clear();

        Cursor cursor;
        if (searchQuery.isEmpty()) {
            cursor = dbHelper.getAllPetShops();
        } else {
            cursor = dbHelper.searchPetShops(searchQuery);
        }

        if (cursor != null && cursor.moveToFirst()) {
            do {
                PetShop shop = new PetShop(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("address")),
                        cursor.getString(cursor.getColumnIndexOrThrow("pin_code")),
                        cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                        cursor.getString(cursor.getColumnIndexOrThrow("maps_link")),
                        cursor.getBlob(cursor.getColumnIndexOrThrow("image")) // Image in BLOB
                );
                petShopList.add(shop);
            } while (cursor.moveToNext());
            cursor.close();
        } else {
            Toast.makeText(this, "No Pet Shops Found!", Toast.LENGTH_SHORT).show();
        }
        adapter.notifyDataSetChanged();
    }

    // ✅ Pet Shop Model
    public static class PetShop {
        private int id;
        private String name, address, pinCode, phone, mapsLink;
        private byte[] imageBlob;

        public PetShop(int id, String name, String address, String pinCode, String phone, String mapsLink, byte[] imageBlob) {
            this.id = id;
            this.name = name;
            this.address = address;
            this.pinCode = pinCode;
            this.phone = phone;
            this.mapsLink = mapsLink;
            this.imageBlob = imageBlob;
        }

        public int getId() { return id; }
        public String getName() { return name; }
        public String getAddress() { return address; }
        public String getPinCode() { return pinCode; }
        public String getPhone() { return phone; }
        public String getMapsLink() { return mapsLink; }
        public byte[] getImageBlob() { return imageBlob; }

        public Bitmap getImageBitmap() {
            if (imageBlob != null) {
                return BitmapFactory.decodeByteArray(imageBlob, 0, imageBlob.length);
            }
            return null;
        }
    }

    // ✅ RecyclerView Adapter
    public class PetShopAdapter extends RecyclerView.Adapter<PetShopAdapter.ViewHolder> {
        private Context context;
        private List<PetShop> petShops;

        public PetShopAdapter(Context context, List<PetShop> petShops) {
            this.context = context;
            this.petShops = petShops;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(context).inflate(R.layout.item_pet_shop, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            PetShop shop = petShops.get(position);
            holder.tvShopName.setText(shop.getName());
            holder.tvShopAddress.setText(shop.getAddress());
            holder.tvShopPhone.setText("Phone: " + shop.getPhone());

            Bitmap bitmap = shop.getImageBitmap();
            if (bitmap != null) {
                holder.ivShopImage.setImageBitmap(bitmap);
            } else {
                holder.ivShopImage.setImageResource(R.drawable.sample_shop); // Placeholder if image fails
            }

            holder.btnOpenMaps.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(shop.getMapsLink()));
                context.startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return petShops.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivShopImage;
            TextView tvShopName, tvShopAddress, tvShopPhone;
            Button btnOpenMaps;

            public ViewHolder(View itemView) {
                super(itemView);
                ivShopImage = itemView.findViewById(R.id.ivShopImage);
                tvShopName = itemView.findViewById(R.id.tvShopName);
                tvShopAddress = itemView.findViewById(R.id.tvShopAddress);
                tvShopPhone = itemView.findViewById(R.id.tvShopPhone);
                btnOpenMaps = itemView.findViewById(R.id.btnOpenMaps);
            }
        }
    }
}
