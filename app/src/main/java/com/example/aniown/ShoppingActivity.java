package com.example.aniown;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ShoppingActivity extends AppCompatActivity {
    private RecyclerView rvProducts;
    private ProductAdapter productAdapter;
    private List<Product> productList;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shopping);

        rvProducts = findViewById(R.id.rvProducts);
        rvProducts.setLayoutManager(new LinearLayoutManager(this));

        sharedPreferences = getSharedPreferences("AnimaxOrders", Context.MODE_PRIVATE);

        // Load and display products
        loadProducts();
        productAdapter = new ProductAdapter(this, productList);
        rvProducts.setAdapter(productAdapter);

        // "My Orders" button to view purchased items
        Button btnMyOrders = findViewById(R.id.btnMyOrders);
        btnMyOrders.setOnClickListener(v -> startActivity(new Intent(this, MyOrdersActivity.class)));
    }

    private void loadProducts() {
        productList = new ArrayList<>();
        productList.add(new Product("Dog Food", 499, R.drawable.dog_food));
        productList.add(new Product("Cat Food", 399, R.drawable.cat_food));
        productList.add(new Product("Pet Shampoo", 299, R.drawable.pet_shampoo));
        productList.add(new Product("Chew Toy", 199, R.drawable.chew_toy));
        productList.add(new Product("Bird Cage", 999, R.drawable.bird_cage));
        productList.add(new Product("Fish Tank", 1499, R.drawable.fish_tank));
        productList.add(new Product("Rabbit Hutch", 1999, R.drawable.rabbit_hutch));
        productList.add(new Product("Pet Collar", 149, R.drawable.pet_collar));
        productList.add(new Product("Leash", 249, R.drawable.leash));
        productList.add(new Product("Scratching Post", 799, R.drawable.scrating_post));
    }

    // Product Model
    private static class Product {
        String name;
        double price;
        int imageResId;

        public Product(String name, double price, int imageResId) {
            this.name = name;
            this.price = price;
            this.imageResId = imageResId;
        }
    }

    // RecyclerView Adapter
    private class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductViewHolder> {
        private Context context;
        private List<Product> products;

        public ProductAdapter(Context context, List<Product> products) {
            this.context = context;
            this.products = products;
        }

        @NonNull
        @Override
        public ProductViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(context).inflate(R.layout.item_product, parent, false);
            return new ProductViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ProductViewHolder holder, int position) {
            Product product = products.get(position);
            holder.tvProductName.setText(product.name);
            holder.tvProductPrice.setText("₹" + product.price);
            holder.ivProductImage.setImageResource(product.imageResId);

            // Buy button click -> Open Payment Page
            holder.btnBuy.setOnClickListener(v -> {
                Intent intent = new Intent(context, PaymentActivity.class);
                intent.putExtra("productName", product.name);
                intent.putExtra("productPrice", product.price);
                context.startActivity(intent);
            });
        }

        @Override
        public int getItemCount() {
            return products.size();
        }

        // ViewHolder
        public class ProductViewHolder extends RecyclerView.ViewHolder {
            ImageView ivProductImage;
            TextView tvProductName, tvProductPrice;
            Button btnBuy;

            public ProductViewHolder(View itemView) {
                super(itemView);
                ivProductImage = itemView.findViewById(R.id.ivProductImage);
                tvProductName = itemView.findViewById(R.id.tvProductName);
                tvProductPrice = itemView.findViewById(R.id.tvProductPrice);
                btnBuy = itemView.findViewById(R.id.btnBuy);
            }
        }
    }
}
