package com.liliagame.scarewhotouchme;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Vibrator;
import android.widget.ImageView;

public class ActiveScreenLocker extends Activity {
	Vibrator vibrator;
	Intent intentVibrate;
	MediaPlayer mp;
	Boolean playing = Boolean.valueOf(false);
	ImageView imgView;
	public static boolean isRunning = false;
	protected void onCreate(Bundle paramBundle) {
		super.onCreate(paramBundle);
		setContentView(R.layout.scary_screen);
		imgView = new ImageView(this);
		imgView = ((ImageView) findViewById(R.id.imm));
		imgView.setBackgroundResource(R.drawable.horror1);
		getWindow().setWindowAnimations(1);
		if (playing.booleanValue()) {
			mp.stop();
			playing = Boolean.valueOf(false);
		}
		mp = MediaPlayer.create(getApplicationContext(), R.raw.deusiemeson);
		AudioManager localAudioManager = (AudioManager) getSystemService("audio");
		localAudioManager.setStreamVolume(3,
				localAudioManager.getStreamMaxVolume(3), 0);
		mp.setVolume(1.0F, 1.0F);
		mp.start();
		playing = Boolean.valueOf(true);
		vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
		vibrator.vibrate(1000);
		long pattern[] = { 0, 800, 800, 800, 800, 800, 800, 800, 800, 800, 800,
				800, 800, 800, 800, 800, 800, 800, 800, 800, 800, 800 };
		vibrator.vibrate(pattern, -1);
	}
	
	@Override
	public void onDestroy() { isRunning = false; };

	@Override
	public void onBackPressed() {
		isRunning = false;
		mp.stop();
		vibrator.cancel();
		finish();
		super.onBackPressed();
	}
}
