package com.example.unifood;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class OrderHistoryActivity extends AppCompatActivity {

    TextView tvOrderHistory;
    Button btnBackHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_history);

        tvOrderHistory = findViewById(R.id.tvOrderHistory);
        btnBackHome = findViewById(R.id.btnBackHome);

        String order = getSharedPreferences("UniFood", MODE_PRIVATE)
                .getString("orderHistory", "No orders yet");

        tvOrderHistory.setText(order);

        // 🔥 Back to Home
        btnBackHome.setOnClickListener(v -> {
            Intent intent = new Intent(OrderHistoryActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
        });
    }
}