package com.kohsar.essentialhub.payments;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.kohsar.essentialhub.R;

public class PaymentActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment);

        Button btnEasypaisa = findViewById(R.id.btnEasypaisa);
        Button btnJazzcash = findViewById(R.id.btnJazzcash);
        Button btnBank = findViewById(R.id.btnBank);

        btnEasypaisa.setOnClickListener(v -> pay("Easypaisa"));
        btnJazzcash.setOnClickListener(v -> pay("JazzCash"));
        btnBank.setOnClickListener(v -> pay("Bank"));
    }

    private void pay(String method) {
        Toast.makeText(this, method + " payment initiated (stub)", Toast.LENGTH_SHORT).show();
        // Integrate SDKs or redirect flows here
        setResult(RESULT_OK);
        finish();
    }
}
