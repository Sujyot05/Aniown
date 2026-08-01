package com.example.aniown;

import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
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

public class VetNearbyActivity extends AppCompatActivity {

    private EditText etPinCode;
    private Button btnSearch;
    private RecyclerView rvVetList;
    private VetAdapter vetAdapter;
    private List<VetModel> vetList;
    private DatabaseHelper dbHelper; // SQLite Helper

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vet_nearby);

        etPinCode = findViewById(R.id.etPinCode);
        btnSearch = findViewById(R.id.btnSearch);
        rvVetList = findViewById(R.id.rvVetList);

        rvVetList.setLayoutManager(new LinearLayoutManager(this));
        vetList = new ArrayList<>();
        vetAdapter = new VetAdapter(vetList, this);
        rvVetList.setAdapter(vetAdapter);

        dbHelper = new DatabaseHelper(this);

        btnSearch.setOnClickListener(v -> {
            String pinCode = etPinCode.getText().toString().trim();
            if (!pinCode.isEmpty()) {
                fetchVetsByPin(pinCode);
            } else {
                Toast.makeText(VetNearbyActivity.this, "Enter a valid PIN Code", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ✅ Fetch Vets from SQLite by Pin Code
    private void fetchVetsByPin(String pinCode) {
        Cursor cursor = dbHelper.getVetsByPin(pinCode);

        vetList.clear();
        if (cursor != null) {
            while (cursor.moveToNext()) {
                vetList.add(new VetModel(
                        cursor.getInt(cursor.getColumnIndexOrThrow("id")),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("address")),
                        cursor.getString(cursor.getColumnIndexOrThrow("phone")),
                        cursor.getString(cursor.getColumnIndexOrThrow("maps_link"))
                ));
            }
            cursor.close();
        }

        vetAdapter.notifyDataSetChanged();
        if (vetList.isEmpty()) {
            Toast.makeText(VetNearbyActivity.this, "No vets found for this PIN Code", Toast.LENGTH_SHORT).show();
        }
    }

    // ✅ Vet Model
    private static class VetModel {
        int id;
        String name, address, phone, mapsLink;

        public VetModel(int id, String name, String address, String phone, String mapsLink) {
            this.id = id;
            this.name = name;
            this.address = address;
            this.phone = phone;
            this.mapsLink = mapsLink;
        }
    }

    // ✅ RecyclerView Adapter
    private static class VetAdapter extends RecyclerView.Adapter<VetAdapter.ViewHolder> {

        private List<VetModel> vetList;
        private Context context;

        public VetAdapter(List<VetModel> vetList, Context context) {
            this.vetList = vetList;
            this.context = context;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_vet, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            VetModel vet = vetList.get(position);
            holder.tvVetName.setText(vet.name);
            holder.tvVetPhone.setText("📞 " + vet.phone);
            holder.tvVetAddress.setText(vet.address);
            holder.ivVetImage.setImageResource(R.drawable.vet_image_placeholder);

            holder.btnLocate.setOnClickListener(v -> {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(vet.mapsLink));
                context.startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return vetList.size();
        }

        public static class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvVetName, tvVetPhone, tvVetAddress;
            ImageView ivVetImage;
            Button btnLocate;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                tvVetName = itemView.findViewById(R.id.tvVetName);
                tvVetPhone = itemView.findViewById(R.id.tvVetPhone);
                tvVetAddress = itemView.findViewById(R.id.tvVetAddress);
                ivVetImage = itemView.findViewById(R.id.ivVetImage);
                btnLocate = itemView.findViewById(R.id.btnLocate);
            }
        }
    }
}
