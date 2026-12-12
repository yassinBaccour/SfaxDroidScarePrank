package com.liliagame.scarewhotouchme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/** Shows the scary screen when the user unlocks the phone. */
public class ReceiverScaryPhone extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_USER_PRESENT.equals(intent.getAction())) {
            ActiveScreenLocker.show(context);
        }
    }
}
