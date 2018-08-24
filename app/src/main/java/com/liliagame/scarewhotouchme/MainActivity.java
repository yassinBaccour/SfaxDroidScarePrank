package com.liliagame.scarewhotouchme;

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
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.InterstitialAd;

public class MainActivity extends Activity {

	private ImageView mScaryIm;
	private InterstitialAd mInterstitialAd;

	protected void onCreate(Bundle paramBundle) {
		super.onCreate(paramBundle);
		setContentView(R.layout.main_activity);

		ImageView mRatingIm = findViewById(R.id.imageView2);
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
					cancelNotification(getApplicationContext());
				} else {
					buildNotification();
					startService(new Intent(getApplicationContext(),
							ServiceScaryPhone.class));
					startService(new Intent(getApplicationContext(),
							ServiceScaryPhone.class));
					mScaryIm.setImageResource(R.drawable.on);
					showDialog();
				}
			}
		});

		mRatingIm.setOnClickListener(new OnClickListener() {

			@Override
			public void onClick(View arg0) {
				Intent intent = new Intent(Intent.ACTION_VIEW);
				intent.setData(Uri
						.parse("market://details?id=com.liliagame.scarewhotouchme"));
				startActivity(intent);
			}
		});
		loadAdNetwork();
	}

	private void loadAdNetwork() {
		mInterstitialAd = new InterstitialAd(this);
		mInterstitialAd.setAdUnitId("ca-app-pub-6263632629106733/2310370088");
		mInterstitialAd.loadAd(new AdRequest.Builder().build());
	}

	private void showAdNetwork() {
		if (mInterstitialAd.isLoaded()) {
			mInterstitialAd.show();
		} else {
			Log.d("TAG", "The interstitial wasn't loaded yet.");
		}
	}

	private void buildNotification() {
		Notification localNotification = new Notification(
				R.drawable.ic_launcher, "Scary", System.currentTimeMillis());
		PendingIntent localPendingIntent = PendingIntent.getActivity(this, 0,
				new Intent(this, MainActivity.class), 0);
	}

	public static void cancelNotification(Context ctx) {
		NotificationManager systemService = (NotificationManager) ctx
				.getSystemService(Context.NOTIFICATION_SERVICE);
		if (systemService != null) {
			systemService.cancel(101);
		}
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

	public void showDialog()
	{
		AlertDialog.Builder builder = new AlertDialog.Builder(this);
		builder.setTitle(getString(R.string.afterTitle));
		builder.setMessage(getString(R.string.afterTxt));
		builder.setCancelable(true);
		builder.setNeutralButton(android.R.string.ok,
				new DialogInterface.OnClickListener() {
		    public void onClick(DialogInterface dialog, int id) {
		        dialog.cancel();
				showAdNetwork();
		    }
		});
		AlertDialog alertDialog = builder.create();
		alertDialog.show();
	}



}