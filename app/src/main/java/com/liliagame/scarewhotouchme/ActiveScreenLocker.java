package com.liliagame.scarewhotouchme;

import android.app.Activity;
import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Vibrator;
import android.widget.ImageView;

public class ActiveScreenLocker extends Activity {
    public static boolean isRunning = false;
    private Vibrator mVibrator;
    private MediaPlayer mMediaPlayer;
    private Boolean playing = Boolean.FALSE;

    protected void onCreate(Bundle paramBundle) {
        super.onCreate(paramBundle);
        setContentView(R.layout.scary_screen);
        ((ImageView) findViewById(R.id.imm)).setImageResource(R.drawable.horror1);
        getWindow().setWindowAnimations(1);
        if (playing) {
            mMediaPlayer.stop();
            playing = Boolean.FALSE;
        }
        mMediaPlayer = MediaPlayer.create(getApplicationContext(), R.raw.deusiemeson);
        AudioManager localAudioManager = (AudioManager) getSystemService("audio");
        localAudioManager.setStreamVolume(3,
                localAudioManager.getStreamMaxVolume(3), 0);
        mMediaPlayer.setVolume(1.0F, 1.0F);
        mMediaPlayer.start();
        playing = Boolean.TRUE;
        mVibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        if (mVibrator != null) {
            mVibrator.vibrate(1000);
            long pattern[] = {0, 800, 800, 800, 800, 800, 800, 800, 800, 800, 800,
                    800, 800, 800, 800, 800, 800, 800, 800, 800, 800, 800};
            mVibrator.vibrate(pattern, -1);
        }
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        isRunning = false;
    }


    @Override
    public void onBackPressed() {
        isRunning = false;
        mMediaPlayer.stop();
        mVibrator.cancel();
        finish();
        super.onBackPressed();
    }
}
