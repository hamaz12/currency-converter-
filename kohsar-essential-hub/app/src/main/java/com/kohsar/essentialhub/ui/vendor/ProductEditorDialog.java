package com.kohsar.essentialhub.ui.vendor;

import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.DialogFragment;

import com.google.firebase.firestore.FirebaseFirestore;
import com.kohsar.essentialhub.R;
import com.kohsar.essentialhub.models.Product;

import java.util.HashMap;
import java.util.Map;

public class ProductEditorDialog extends DialogFragment {

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = LayoutInflater.from(getContext()).inflate(R.layout.dialog_product_editor, null, false);
        EditText name = view.findViewById(R.id.inputName);
        EditText price = view.findViewById(R.id.inputPrice);
        EditText image = view.findViewById(R.id.inputImage);

        return new AlertDialog.Builder(requireContext())
                .setTitle("Add Product")
                .setView(view)
                .setPositiveButton("Save", (d, w) -> {
                    String n = name.getText().toString().trim();
                    String pr = price.getText().toString().trim();
                    String img = image.getText().toString().trim();
                    if (TextUtils.isEmpty(n) || TextUtils.isEmpty(pr)) {
                        Toast.makeText(getContext(), "Name and price required", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    double p = Double.parseDouble(pr);
                    Map<String, Object> data = new HashMap<>();
                    data.put("name", n);
                    data.put("price", p);
                    data.put("imageUrl", img);
                    data.put("vendorId", "demoVendor");
                    FirebaseFirestore.getInstance().collection("products").add(data);
                })
                .setNegativeButton("Cancel", null)
                .create();
    }
}
