package com.kohsar.essentialhub.services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.location.Location;
import android.os.Build;
import android.os.IBinder;

import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.location.LocationServices;
import com.kohsar.essentialhub.R;
import com.kohsar.essentialhub.data.Repository;

public class RiderLocationService extends Service {
    private static final String CHANNEL_ID = "rider_location";
    private FusedLocationProviderClient fusedLocationProviderClient;
    private final Repository repository = new Repository();
    private final String riderId = "demoRider"; // replace with auth user id

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(this);
        startForeground(101, buildNotification());
        requestLocationUpdates();
    }

    private Notification buildNotification() {
        PendingIntent pi = PendingIntent.getActivity(this, 0, new Intent(), PendingIntent.FLAG_IMMUTABLE);
        return new NotificationCompat.Builder(this, CHANNEL_ID)
                .setContentTitle("Rider Online")
                .setContentText("Sharing live location")
                .setSmallIcon(android.R.drawable.ic_menu_mylocation)
                .setContentIntent(pi)
                .build();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Rider Location", NotificationManager.IMPORTANCE_LOW);
            NotificationManager nm = getSystemService(NotificationManager.class);
            nm.createNotificationChannel(channel);
        }
    }

    private void requestLocationUpdates() {
        LocationRequest request = LocationRequest.create();
        request.setInterval(5000);
        request.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);

        fusedLocationProviderClient.requestLocationUpdates(request, new LocationCallback() {
            @Override
            public void onLocationResult(LocationResult locationResult) {
                Location loc = locationResult.getLastLocation();
                if (loc != null) {
                    repository.updateRiderLocation(riderId, loc.getLatitude(), loc.getLongitude());
                }
            }
        }, getMainLooper());
    }

    @Nullable
    @Override
    public IBinder onBind(Intent intent) { return null; }
}
