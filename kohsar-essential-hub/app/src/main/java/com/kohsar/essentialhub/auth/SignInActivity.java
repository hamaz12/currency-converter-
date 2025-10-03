package com.kohsar.essentialhub.auth;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.kohsar.essentialhub.R;
import com.kohsar.essentialhub.data.Repository;
import com.kohsar.essentialhub.ui.customer.CustomerHomeActivity;

public class SignInActivity extends AppCompatActivity {
    private final Repository repository = new Repository();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        EditText email = findViewById(R.id.emailInput);
        EditText password = findViewById(R.id.passwordInput);
        Button btnSignIn = findViewById(R.id.btnSignIn);
        Button btnRole = findViewById(R.id.btnRoleSelect);

        btnRole.setOnClickListener(v -> startActivity(new Intent(this, RoleSelectActivity.class)));

        btnSignIn.setOnClickListener(v -> {
            String e = email.getText().toString().trim();
            String p = password.getText().toString().trim();
            if (TextUtils.isEmpty(e) || TextUtils.isEmpty(p)) {
                Toast.makeText(this, "Enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }
            repository.signIn(e, p, (ok, err) -> {
                runOnUiThread(() -> {
                    if (ok != null && ok) {
                        startActivity(new Intent(this, CustomerHomeActivity.class));
                        finish();
                    } else {
                        Toast.makeText(this, err != null ? err.getMessage() : "Login failed", Toast.LENGTH_SHORT).show();
                    }
                });
            });
        });
    }
}
