package com.example.unifood;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    Button btnViewCart, btnOrderHistory, btnFood1, btnFood2, btnFood3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnViewCart = findViewById(R.id.btnViewCart);
        btnOrderHistory = findViewById(R.id.btnOrderHistory);
        btnFood1 = findViewById(R.id.btnFood1);
        btnFood2 = findViewById(R.id.btnFood2);
        btnFood3 = findViewById(R.id.btnFood3);

        btnViewCart.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, CartActivity.class);
            startActivity(intent);
        });

        btnOrderHistory.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, OrderHistoryActivity.class);
            startActivity(intent);
        });

        btnFood1.setOnClickListener(v -> openFoodDetail(
                "Nasi Goreng",
                "RM 7.00",
                "Fried rice with egg and vegetables"
        ));

        btnFood2.setOnClickListener(v -> openFoodDetail(
                "Burger Ayam",
                "RM 6.50",
                "Chicken burger with lettuce and sauce"
        ));

        btnFood3.setOnClickListener(v -> openFoodDetail(
                "Teh Ais",
                "RM 2.50",
                "Cold milk tea"
        ));
    }

    private void openFoodDetail(String name, String price, String description) {
        Intent intent = new Intent(HomeActivity.this, FoodDetailActivity.class);
        intent.putExtra("foodName", name);
        intent.putExtra("foodPrice", price);
        intent.putExtra("foodDescription", description);
        startActivity(intent);
    }
}