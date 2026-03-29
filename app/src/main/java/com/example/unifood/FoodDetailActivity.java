package com.example.unifood;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class FoodDetailActivity extends AppCompatActivity {

    TextView tvFoodName, tvFoodPrice, tvFoodDescription;
    Button btnAddToCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_food_detail_activty);

        tvFoodName = findViewById(R.id.tvFoodName);
        tvFoodPrice = findViewById(R.id.tvFoodPrice);
        tvFoodDescription = findViewById(R.id.tvFoodDescription);
        btnAddToCart = findViewById(R.id.btnAddToCart);

        String foodName = getIntent().getStringExtra("foodName");
        String foodPrice = getIntent().getStringExtra("foodPrice");
        String foodDescription = getIntent().getStringExtra("foodDescription");

        tvFoodName.setText(foodName);
        tvFoodPrice.setText(foodPrice);
        tvFoodDescription.setText(foodDescription);

        btnAddToCart.setOnClickListener(v -> {

            CartItem item = new CartItem(foodName, foodPrice);
            CartManager.cartList.add(item);

            Intent intent = new Intent(FoodDetailActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }
}