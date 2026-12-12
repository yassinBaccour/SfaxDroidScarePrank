package com.liliagame.scarewhotouchme;

import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.widget.ImageView;

/** Full-screen scare: picture, sound at maximum volume and vibrations until back is pressed. */
public class ActiveScreenLocker extends BackAwareActivity {

    private static final int VIBRATION_PULSES = 10;
    private static final long VIBRATION_PULSE_MS = 800;

    private static volatile boolean showing;

    private MediaPlayer mediaPlayer;
    private Vibrator vibrator;

    /** Starts the scary screen unless it is already displayed. */
    static void show(Context context) {
        if (showing) {
            return;
        }
        Context appContext = context.getApplicationContext();
        appContext.startActivity(new Intent(appContext, ActiveScreenLocker.class)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showing = true;
        setContentView(R.layout.scary_screen);
        ((ImageView) findViewById(R.id.imm)).setImageResource(R.drawable.horror1);
        playSound();
        startVibration();
    }

    @Override
    protected void onDestroy() {
        stopEffects();
        showing = false;
        super.onDestroy();
    }

    @Override
    protected void onBack() {
        finish();
    }

    private void playSound() {
        AudioManager audioManager = getSystemService(AudioManager.class);
        if (audioManager != null) {
            audioManager.setStreamVolume(AudioManager.STREAM_MUSIC,
                    audioManager.getStreamMaxVolume(AudioManager.STREAM_MUSIC), 0);
        }
        mediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.deusiemeson);
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(1.0F, 1.0F);
            mediaPlayer.start();
        }
    }

    private void startVibration() {
        vibrator = getSystemService(Vibrator.class);
        if (vibrator == null) {
            return;
        }
        // Pattern: no initial delay, then alternating vibrate / pause pulses.
        long[] pattern = new long[1 + VIBRATION_PULSES * 2];
        for (int i = 1; i < pattern.length; i++) {
            pattern[i] = VIBRATION_PULSE_MS;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            vibrator.vibrate(VibrationEffect.createWaveform(pattern, -1));
        } else {
            vibrator.vibrate(pattern, -1);
        }
    }

    private void stopEffects() {
        if (mediaPlayer != null) {
            mediaPlayer.release();
            mediaPlayer = null;
        }
        if (vibrator != null) {
            vibrator.cancel();
            vibrator = null;
        }
    }
}
