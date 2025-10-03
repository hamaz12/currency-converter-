package com.kohsar.essentialhub.data;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;
import com.kohsar.essentialhub.models.Order;
import com.kohsar.essentialhub.models.Product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Repository {
    private final FirebaseAuth auth = FirebaseAuth.getInstance();
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public interface Callback<T> { void onResult(T result, Exception error); }

    public void signIn(String email, String password, Callback<Boolean> cb) {
        auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> cb.onResult(task.isSuccessful(), task.getException()));
    }

    public void fetchProducts(String search, Callback<List<Product>> cb) {
        CollectionReference ref = db.collection("products");
        Query q = ref;
        if (search != null && !search.trim().isEmpty()) {
            q = ref.whereGreaterThanOrEqualTo("name", search)
                    .whereLessThan("name", search + '\uf8ff');
        }
        q.get().addOnCompleteListener(task -> {
            if (!task.isSuccessful()) { cb.onResult(null, task.getException()); return; }
            List<Product> products = new ArrayList<>();
            for (QueryDocumentSnapshot doc : task.getResult()) {
                Product p = doc.toObject(Product.class);
                p.setId(doc.getId());
                products.add(p);
            }
            cb.onResult(products, null);
        });
    }

    public void addToCart(String userId, String productId, int quantity, Callback<Boolean> cb) {
        Map<String, Object> item = new HashMap<>();
        item.put("productId", productId);
        item.put("quantity", quantity);
        db.collection("users").document(userId).collection("cart").add(item)
                .addOnCompleteListener(task -> cb.onResult(task.isSuccessful(), task.getException()));
    }

    public void placeOrder(Order order, Callback<String> cb) {
        db.collection("orders").add(order)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) cb.onResult(task.getResult().getId(), null);
                    else cb.onResult(null, task.getException());
                });
    }

    public void updateRiderLocation(String riderId, double lat, double lng) {
        Map<String, Object> data = new HashMap<>();
        data.put("lat", lat);
        data.put("lng", lng);
        db.collection("riders").document(riderId).set(data);
    }

    public void observeRiderLocation(String riderId, com.google.firebase.firestore.EventListener<com.google.firebase.firestore.DocumentSnapshot> listener) {
        db.collection("riders").document(riderId).addSnapshotListener(listener);
    }
}
