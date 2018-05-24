package com.liliagame.scarewhotouchme;

import com.startapp.android.publish.adsCommon.StartAppSDK;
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
import android.content.SharedPreferences.Editor;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
	public static boolean status = true;
	Button b, rate, other;
	TextView t;
	boolean xx = true;
	ImageView imagephone;
	private static long back_pressed;
	MainActivity activity = null;
	ImageView scary;
	ImageView rating;
	Editor editor;

	private void buildNotification() {
		Notification localNotification = new Notification(
				R.drawable.ic_launcher, "Scary", System.currentTimeMillis());
		PendingIntent localPendingIntent = PendingIntent.getActivity(this, 0,
				new Intent(this, MainActivity.class), 0);
		localNotification.setLatestEventInfo(getApplicationContext(), "Scary",
				"active", localPendingIntent);
		localNotification.flags = (0x10 | localNotification.flags);
		((NotificationManager) getSystemService("notification")).notify(101,
				localNotification);
	}

	public static void cancelNotification(Context ctx, int notifyId) {
		String ns = Context.NOTIFICATION_SERVICE;
		NotificationManager nMgr = (NotificationManager) ctx
				.getSystemService(ns);
		nMgr.cancel(notifyId);
	}

	private boolean isMyServiceRunning(Class<?> serviceClass) {
		ActivityManager manager = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
		for (RunningServiceInfo service : manager
				.getRunningServices(Integer.MAX_VALUE)) {
			if (serviceClass.getName().equals(service.service.getClassName())) {
				return true;
			}
		}
		return false;
	}

	protected void onCreate(Bundle paramBundle) {
		super.onCreate(paramBundle);
		StartAppSDK.init(this, "203660837", true);
		setContentView(R.layout.main_activity);
		activity = this;
		scary = (ImageView) findViewById(R.id.imageViewScary);
		if (isMyServiceRunning(ServiceL.class) == true) {
			scary.setImageResource(R.drawable.on);
		} else {
			scary.setImageResource(R.drawable.off);

		}
		scary.setOnClickListener(new OnClickListener() {
			@Override
			public void onClick(View v) {
				boolean isLockRunning = isMyServiceRunning(ServiceL.class);
				if (isLockRunning == false) {
					buildNotification();
					startService(new Intent(getApplicationContext(),
							ServiceL.class));
					startService(new Intent(getApplicationContext(),
							ServiceL.class));
					status = false;

					scary.setImageResource(R.drawable.on);
					showDialog();

				} else if (isLockRunning == true) {
					status = true;
					stopService(new Intent(getApplicationContext(),
							ServiceL.class));
					scary.setImageResource(R.drawable.off);

					cancelNotification(getApplicationContext(), 101);
				}
			}
		});
		rating = (ImageView) findViewById(R.id.imageView2);
		rating.setOnClickListener(new OnClickListener() {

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
		AlertDialog.Builder builder1 = new AlertDialog.Builder(this);
		builder1.setTitle(getString(R.string.afterTitle));
		builder1.setMessage(getString(R.string.afterTxt));
		builder1.setCancelable(true);
		builder1.setNeutralButton(android.R.string.ok,
		        new DialogInterface.OnClickListener() {
		    public void onClick(DialogInterface dialog, int id) {
		        dialog.cancel();
		    }
		});

		AlertDialog alert11 = builder1.create();
		alert11.show();
	}

	@Override
	public void onPause() {
		super.onPause();
	}

	@Override
	protected void onStart() {
		super.onStart();
	}
 

	@Override
	public void onBackPressed() {
		if (back_pressed + 2000 > System.currentTimeMillis())
			super.onBackPressed();

		else {

			Toast.makeText(getBaseContext(), R.string.txtrate6,
					Toast.LENGTH_SHORT).show();
			if (xx == true) {

				xx = false;
			}
		}
		back_pressed = System.currentTimeMillis();
	}

}