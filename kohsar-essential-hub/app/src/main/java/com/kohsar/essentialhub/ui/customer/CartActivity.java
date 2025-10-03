package com.kohsar.essentialhub.ui.customer;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.kohsar.essentialhub.R;
import com.kohsar.essentialhub.payments.PaymentActivity;

public class CartActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        TextView total = findViewById(R.id.txtTotal);
        total.setText("Rs 0"); // stub total

        Button checkout = findViewById(R.id.btnCheckout);
        checkout.setOnClickListener(v -> {
            Intent i = new Intent(this, PaymentActivity.class);
            startActivityForResult(i, 2001);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 2001 && resultCode == RESULT_OK) {
            finish();
        }
    }
}
