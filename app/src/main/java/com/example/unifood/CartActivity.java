package com.example.unifood;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CartActivity extends AppCompatActivity {

    TextView tvCartItems, tvTotal;
    Button btnCheckout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        tvCartItems = findViewById(R.id.tvCartItems);
        tvTotal = findViewById(R.id.tvTotal);
        btnCheckout = findViewById(R.id.btnCheckout);

        if (CartManager.cartList.isEmpty()) {
            tvCartItems.setText("Your cart is empty");
            tvTotal.setText("Total: RM 0.00");
        } else {
            StringBuilder itemsText = new StringBuilder();
            double total = 0;

            for (CartItem item : CartManager.cartList) {
                itemsText.append(item.getName())
                        .append(" - ")
                        .append(item.getPrice())
                        .append("\n");

                double price = Double.parseDouble(item.getPrice().replace("RM ", ""));
                total += price;
            }

            tvCartItems.setText(itemsText.toString());
            tvTotal.setText(String.format("Total: RM %.2f", total));
        }

        btnCheckout.setOnClickListener(v -> {

            if (CartManager.cartList.isEmpty()) {
                Toast.makeText(this, "Cart is empty!", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder orderText = new StringBuilder();
            double total = 0;

            for (CartItem item : CartManager.cartList) {
                orderText.append(item.getName())
                        .append(" - ")
                        .append(item.getPrice())
                        .append("\n");

                double price = Double.parseDouble(item.getPrice().replace("RM ", ""));
                total += price;
            }

            orderText.append("Total: RM ").append(String.format("%.2f", total));

            String oldHistory = getSharedPreferences("UniFood", MODE_PRIVATE)
                    .getString("orderHistory", "");

            String newHistory;
            if (oldHistory.isEmpty()) {
                newHistory = orderText.toString();
            } else {
                newHistory = oldHistory + "\n\n" + orderText.toString();
            }

            getSharedPreferences("UniFood", MODE_PRIVATE)
                    .edit()
                    .putString("orderHistory", newHistory)
                    .apply();

            CartManager.cartList.clear();

            Intent intent = new Intent(CartActivity.this, CheckoutActivity.class);
            startActivity(intent);
        });
    }
}