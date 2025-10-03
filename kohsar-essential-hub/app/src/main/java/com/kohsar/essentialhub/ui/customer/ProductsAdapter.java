package com.kohsar.essentialhub.ui.customer;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.kohsar.essentialhub.R;
import com.kohsar.essentialhub.models.Product;
import com.squareup.picasso.Picasso;

import java.util.List;

public class ProductsAdapter extends RecyclerView.Adapter<ProductsAdapter.VH> {

    public interface OnAddClick { void onAdd(Product product); }

    private List<Product> products;
    private final OnAddClick onAddClick;

    public ProductsAdapter(List<Product> products, OnAddClick onAddClick) {
        this.products = products;
        this.onAddClick = onAddClick;
    }

    public void update(List<Product> newProducts) {
        this.products = newProducts;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_product, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Product p = products.get(position);
        holder.name.setText(p.getName());
        holder.price.setText("Rs " + p.getPrice());
        if (p.getImageUrl() != null && !p.getImageUrl().isEmpty()) {
            Picasso.get().load(p.getImageUrl()).into(holder.image);
        } else {
            holder.image.setImageResource(android.R.drawable.ic_menu_gallery);
        }
        holder.btnAdd.setOnClickListener(v -> onAddClick.onAdd(p));
    }

    @Override
    public int getItemCount() { return products != null ? products.size() : 0; }

    static class VH extends RecyclerView.ViewHolder {
        ImageView image; TextView name; TextView price; Button btnAdd;
        VH(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.imgProduct);
            name = itemView.findViewById(R.id.txtName);
            price = itemView.findViewById(R.id.txtPrice);
            btnAdd = itemView.findViewById(R.id.btnAdd);
        }
    }
}
