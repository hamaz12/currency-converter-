package com.kohsar.essentialhub.ui.vendor;

import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kohsar.essentialhub.R;

public class VendorDashboardActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vendor_dashboard);

        Button btnAdd = findViewById(R.id.btnAddProduct);
        RecyclerView recycler = findViewById(R.id.recyclerVendorProducts);
        recycler.setLayoutManager(new LinearLayoutManager(this));

        btnAdd.setOnClickListener(v -> {
            new ProductEditorDialog().show(getSupportFragmentManager(), "editor");
        });
    }
}
