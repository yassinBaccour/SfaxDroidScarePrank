package com.liliagame.scarewhotouchme;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.window.OnBackInvokedDispatcher;

/**
 * Activity with a single back handler that works on every supported API level.
 *
 * <p>Apps targeting Android 16 no longer receive {@code onBackPressed()}, so on API 33+
 * the handler is registered through the predictive back dispatcher instead.
 */
abstract class BackAwareActivity extends Activity {

    /** Called when the user presses back. Call {@link #finish()} to leave the screen. */
    protected abstract void onBack();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= 33) {
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(
                    OnBackInvokedDispatcher.PRIORITY_DEFAULT, this::onBack);
        }
    }

    @Override
    @SuppressWarnings("deprecation")
    @SuppressLint("GestureBackNavigation")
    public void onBackPressed() {
        // Only reached below API 33; later versions use the callback registered above.
        onBack();
    }
}
