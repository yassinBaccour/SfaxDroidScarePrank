package com.liliagame.scarewhotouchme;

import android.Manifest;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningServiceInfo;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.Toast;


public class MainActivity extends Activity {

    private ImageView mScaryIm;

    protected void onCreate(Bundle paramBundle) {
        super.onCreate(paramBundle);
        setContentView(R.layout.main_activity);
        mScaryIm = findViewById(R.id.imageViewScary);
        if (isMyServiceRunning(ServiceScaryPhone.class)) {
            mScaryIm.setImageResource(R.drawable.on);
        } else {
            mScaryIm.setImageResource(R.drawable.off);
        }
        mScaryIm.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isMyServiceRunning(ServiceScaryPhone.class)) {
                    stopService(new Intent(getApplicationContext(),
                            ServiceScaryPhone.class));
                    mScaryIm.setImageResource(R.drawable.off);
                } else {
                    if (!Settings.canDrawOverlays(MainActivity.this)) {
                        // Android 10+ only lets the app open the scary screen from the background with this permission.
                        Toast.makeText(MainActivity.this, R.string.overlayPermission,
                                Toast.LENGTH_LONG).show();
                        startActivity(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                                Uri.parse("package:" + getPackageName())));
                        return;
                    }
                    if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(
                            Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                        requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
                    }
                    startForegroundService(new Intent(getApplicationContext(),
                            ServiceScaryPhone.class));
                    mScaryIm.setImageResource(R.drawable.on);
                    showDialog();
                }
            }
        });

        findViewById(R.id.imageView2).setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View arg0) {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri
                        .parse(Constant.STORE_LINK));
                startActivity(intent);
            }
        });
    }

    private boolean isMyServiceRunning(Class<?> serviceClass) {
        ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
        if (manager != null) {
            for (RunningServiceInfo service : manager
                    .getRunningServices(Integer.MAX_VALUE)) {
                if (serviceClass.getName().equals(service.service.getClassName())) {
                    return true;
                }
            }
        }
        return false;
    }

    public void showDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.afterTitle));
        builder.setMessage(getString(R.string.afterTxt));
        builder.setCancelable(true);
        builder.setNeutralButton(android.R.string.ok,
                new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int id) {
                        dialog.cancel();
                    }
                });
        AlertDialog alertDialog = builder.create();
        alertDialog.show();
    }
}