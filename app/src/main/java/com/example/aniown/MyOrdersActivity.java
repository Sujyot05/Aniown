package com.example.aniown;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class MyOrdersActivity extends AppCompatActivity {
    private ListView lvOrders;
    private ArrayAdapter<String> ordersAdapter;
    private ArrayList<String> orderList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_orders);

        lvOrders = findViewById(R.id.lvOrders);
        orderList = new ArrayList<>();

        // Load orders from SharedPreferences
        loadOrders();

        // Set up the adapter
        ordersAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, orderList);
        lvOrders.setAdapter(ordersAdapter);
    }

    private void loadOrders() {
        SharedPreferences sharedPreferences = getSharedPreferences("AnimaxOrders", Context.MODE_PRIVATE);
        Set<String> ordersSet = sharedPreferences.getStringSet("orders", new HashSet<>());

        if (ordersSet != null && !ordersSet.isEmpty()) {
            orderList.clear();
            for (String order : ordersSet) {
                // Ensure "Delivery Soon" is added only once
                if (!order.contains("Delivery Soon")) {
                    order += " - Delivery Soon";
                }
                orderList.add(order);
            }
        } else {
            Toast.makeText(this, "No Orders Yet!", Toast.LENGTH_SHORT).show();
        }
    }
}
