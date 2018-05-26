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
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.Toast;

public class MainActivity extends Activity {
	private static long back_pressed;
	private ImageView mScaryIm;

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
				boolean isLockRunning = isMyServiceRunning(ServiceScaryPhone.class);
				if (isLockRunning) {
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
		    }
		});
		AlertDialog alertDialog = builder.create();
		alertDialog.show();
	}

	@Override
	public void onBackPressed() {
		if (back_pressed + 2000 > System.currentTimeMillis())
			super.onBackPressed();
		else {
			Toast.makeText(getBaseContext(), R.string.txtrate6,
					Toast.LENGTH_SHORT).show();
		}
		back_pressed = System.currentTimeMillis();
	}

}