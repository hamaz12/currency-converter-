package com.kohsar.essentialhub.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.kohsar.essentialhub.R;
import com.kohsar.essentialhub.models.UserRole;
import com.kohsar.essentialhub.ui.customer.CustomerHomeActivity;
import com.kohsar.essentialhub.ui.rider.RiderDashboardActivity;
import com.kohsar.essentialhub.ui.vendor.VendorDashboardActivity;

public class RoleSelectActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_select);

        Button btnCustomer = findViewById(R.id.btnCustomer);
        Button btnVendor = findViewById(R.id.btnVendor);
        Button btnRider = findViewById(R.id.btnRider);

        btnCustomer.setOnClickListener(v -> navigate(UserRole.CUSTOMER));
        btnVendor.setOnClickListener(v -> navigate(UserRole.VENDOR));
        btnRider.setOnClickListener(v -> navigate(UserRole.RIDER));
    }

    private void navigate(UserRole role) {
        Intent intent;
        switch (role) {
            case VENDOR:
                intent = new Intent(this, VendorDashboardActivity.class);
                break;
            case RIDER:
                intent = new Intent(this, RiderDashboardActivity.class);
                break;
            default:
                intent = new Intent(this, CustomerHomeActivity.class);
        }
        startActivity(intent);
    }
}
