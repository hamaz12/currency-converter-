package com.kohsar.essentialhub.ui.customer;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kohsar.essentialhub.R;
import com.kohsar.essentialhub.data.Repository;
import com.kohsar.essentialhub.models.Product;

import java.util.ArrayList;
import java.util.List;

public class CustomerHomeActivity extends AppCompatActivity {

    private final Repository repository = new Repository();
    private ProductsAdapter adapter;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_home);

        RecyclerView recyclerView = findViewById(R.id.recyclerProducts);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        adapter = new ProductsAdapter(new ArrayList<>(), (product) -> {
            // For demo: add quantity 1
            repository.addToCart("demoUser", product.getId(), 1, (ok, err) -> {});
        });
        recyclerView.setAdapter(adapter);

        EditText searchBar = findViewById(R.id.searchBar);
        Button btnCart = findViewById(R.id.btnCart);

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { }
            @Override public void afterTextChanged(Editable s) { load(s.toString()); }
        });

        btnCart.setOnClickListener(v -> startActivity(new android.content.Intent(this, CartActivity.class)));

        load("");
    }

    private void load(String query) {
        repository.fetchProducts(query, (products, err) -> runOnUiThread(() -> {
            if (products != null) {
                adapter.update(products);
            }
        }));
    }
}
