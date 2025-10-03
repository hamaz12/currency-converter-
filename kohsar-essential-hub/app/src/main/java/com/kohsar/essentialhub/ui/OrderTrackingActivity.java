package com.kohsar.essentialhub.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.kohsar.essentialhub.R;
import com.kohsar.essentialhub.data.Repository;

public class OrderTrackingActivity extends AppCompatActivity implements OnMapReadyCallback {
    private MapView mapView;
    private GoogleMap googleMap;
    private Marker riderMarker;
    private final Repository repository = new Repository();
    private String riderId = "demoRider"; // pass via intent

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_tracking);
        mapView = findViewById(R.id.mapContainer);
        mapView.onCreate(savedInstanceState);
        mapView.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap map) {
        this.googleMap = map;
        subscribeToRider();
    }

    private void subscribeToRider() {
        repository.observeRiderLocation(riderId, (snapshot, error) -> {
            if (error != null || snapshot == null || !snapshot.exists()) return;
            Double lat = snapshot.getDouble("lat");
            Double lng = snapshot.getDouble("lng");
            if (lat == null || lng == null || googleMap == null) return;
            LatLng pos = new LatLng(lat, lng);
            runOnUiThread(() -> {
                if (riderMarker == null) {
                    riderMarker = googleMap.addMarker(new MarkerOptions().position(pos).title("Rider"));
                    googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(pos, 15f));
                } else {
                    riderMarker.setPosition(pos);
                }
                TextView status = findViewById(R.id.txtStatus);
                status.setText("Rider at: " + lat + ", " + lng);
            });
        });
    }

    @Override protected void onResume() { super.onResume(); mapView.onResume(); }
    @Override protected void onPause() { super.onPause(); mapView.onPause(); }
    @Override protected void onDestroy() { super.onDestroy(); mapView.onDestroy(); }
    @Override public void onLowMemory() { super.onLowMemory(); mapView.onLowMemory(); }
}
