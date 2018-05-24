package com.liliagame.scarewhotouchme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class Receiver extends BroadcastReceiver
{
  public static boolean wasScreenOn = true;

  public void onReceive(Context paramContext, Intent paramIntent)
  {
        if (paramIntent.getAction().equals("android.intent.action.USER_PRESENT"))
        {
          if(ActiveScreenLocker.isRunning == false)
          {
          ActiveScreenLocker.isRunning = true;
          Intent localIntent = new Intent(paramContext.getApplicationContext(), ActiveScreenLocker.class);
          localIntent.setFlags(268435456);
          paramContext.getApplicationContext().startActivity(localIntent);
          }
        }
  }
}