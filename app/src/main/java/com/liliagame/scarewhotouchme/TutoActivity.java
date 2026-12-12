package com.liliagame.scarewhotouchme;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.widget.Toast;

public class TutoActivity extends BackAwareActivity {

    private static final long EXIT_CONFIRM_DELAY_MS = 2000;

    private long lastBackPressTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.tuto_activity);

        findViewById(R.id.button_next).setOnClickListener(
                v -> startActivity(new Intent(this, MainActivity.class)));
        findViewById(R.id.buttonPrivacyPolicy).setOnClickListener(
                v -> openWebPage(Constant.POLICY));
    }

    @Override
    protected void onBack() {
        long now = SystemClock.elapsedRealtime();
        if (now - lastBackPressTime < EXIT_CONFIRM_DELAY_MS) {
            finish();
        } else {
            Toast.makeText(this, R.string.txtrate6, Toast.LENGTH_SHORT).show();
        }
        lastBackPressTime = now;
    }

    private void openWebPage(String url) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (ActivityNotFoundException ignored) {
            // No browser installed: nothing to open.
        }
    }
}
