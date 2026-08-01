package com.example.aniown;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class Join extends AppCompatActivity {

    private Button btnJoinVet, btnJoinPetStore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_join);

        btnJoinVet = findViewById(R.id.btnJoinVet);
        btnJoinPetStore = findViewById(R.id.btnJoinPetStore);

        btnJoinVet.setOnClickListener(v -> {
            startActivity(new Intent(Join.this, VetJoinActivity.class));
        });

        btnJoinPetStore.setOnClickListener(v -> {
            startActivity(new Intent(Join.this, PetStoreJoinActivity.class));
        });
    }
}
