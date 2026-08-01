package com.example.aniown;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashSet;
import java.util.Set;

public class PaymentActivity extends AppCompatActivity {
    private RadioGroup rgPaymentMethods;
    private Button btnConfirmPayment;
    private String selectedPaymentMethod = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        rgPaymentMethods = findViewById(R.id.rgPaymentMethods);
        btnConfirmPayment = findViewById(R.id.btnConfirmPayment);

        rgPaymentMethods.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton selectedRadioButton = findViewById(checkedId);
            if (selectedRadioButton != null) {
                selectedPaymentMethod = selectedRadioButton.getText().toString();
            }
        });

        btnConfirmPayment.setOnClickListener(v -> {
            if (selectedPaymentMethod.isEmpty()) {
                Toast.makeText(PaymentActivity.this, "Please select a payment method!", Toast.LENGTH_SHORT).show();
            } else {
                saveOrder();
                Toast.makeText(PaymentActivity.this, "Payment Successful via " + selectedPaymentMethod, Toast.LENGTH_LONG).show();

                // Redirect to MyOrdersActivity
                Intent intent = new Intent(PaymentActivity.this, MyOrdersActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void saveOrder() {
        SharedPreferences sharedPreferences = getSharedPreferences("AnimaxOrders", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();

        // Get existing orders and add new one
        Set<String> orders = sharedPreferences.getStringSet("orders", new HashSet<>());
        orders.add("Product Purchased - Delivery Soon");

        editor.putStringSet("orders", orders);
        editor.apply();
    }
}
