package com.liliagame.scarewhotouchme;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final int REQUEST_NOTIFICATIONS = 1;

    private ImageView toggleView;
    private TextView statusTitleView;
    private TextView statusHintView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.main_activity);

        toggleView = findViewById(R.id.imageViewScary);
        statusTitleView = findViewById(R.id.statusTitle);
        statusHintView = findViewById(R.id.statusHint);

        render(ServiceScaryPhone.isRunning());
        toggleView.setOnClickListener(v -> toggleScare());
        findViewById(R.id.imageView2).setOnClickListener(v -> openStore());
    }

    private void toggleScare() {
        if (ServiceScaryPhone.isRunning()) {
            stopScare();
        } else {
            startScare();
        }
    }

    private void startScare() {
        if (!Settings.canDrawOverlays(this)) {
            requestOverlayPermission();
            return;
        }
        requestNotificationPermissionIfNeeded();
        Intent service = new Intent(this, ServiceScaryPhone.class);
        if (Build.VERSION.SDK_INT >= 26) {
            startForegroundService(service);
        } else {
            startService(service);
        }
        render(true);
        showActivatedDialog();
    }

    private void stopScare() {
        stopService(new Intent(this, ServiceScaryPhone.class));
        render(false);
    }

    /** Android 10+ only lets the app open the scary screen from the background with this permission. */
    private void requestOverlayPermission() {
        Toast.makeText(this, R.string.overlayPermission, Toast.LENGTH_LONG).show();
        startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                Uri.parse("package:" + getPackageName())));
    }

    private void requestNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= 33
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},
                    REQUEST_NOTIFICATIONS);
        }
    }

    private void openStore() {
        startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(Constant.STORE_LINK)));
    }

    private void render(boolean armed) {
        toggleView.setImageResource(armed ? R.drawable.on : R.drawable.off);
        statusTitleView.setText(armed ? R.string.status_on_title : R.string.status_off_title);
        statusHintView.setText(armed ? R.string.status_on_hint : R.string.status_off_hint);
    }

    private void showActivatedDialog() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.afterTitle)
                .setMessage(R.string.afterTxt)
                .setPositiveButton(android.R.string.ok, null)
                .show();
    }
}
