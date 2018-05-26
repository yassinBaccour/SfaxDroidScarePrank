package com.liliagame.scarewhotouchme;

import android.app.Service;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Binder;
import android.os.IBinder;

public class ServiceScaryPhone extends Service
{
  public IBinder onBind(Intent paramIntent)
  {
    return null;
  }

  public void onCreate()
  {
    super.onCreate();
  }

  public int onStartCommand(Intent paramIntent, int paramInt1, int paramInt2)
  {
    IntentFilter localIntentFilter = new IntentFilter("android.intent.action.SCREEN_ON");
    localIntentFilter.addAction("android.intent.action.SCREEN_OFF");
    localIntentFilter.addAction("android.intent.action.USER_PRESENT");
    registerReceiver(new ReceiverScaryPhone(), localIntentFilter);
    return super.onStartCommand(paramIntent, paramInt1, paramInt2);
  }

  public class LocalBinder extends Binder
  {
    public LocalBinder()
    {
    }

    ServiceScaryPhone getService()
    {
      return ServiceScaryPhone.this;
    }
  }
}