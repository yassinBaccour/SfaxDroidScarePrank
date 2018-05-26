package com.liliagame.scarewhotouchme;

import android.app.Activity;
import android.os.Bundle;

import com.startapp.android.publish.adsCommon.StartAppSDK;

/**
 * Created by souna on 26/05/2018.
 */

public class TutoActivity extends Activity {

    protected void onCreate(Bundle paramBundle) {
        super.onCreate(paramBundle);
        StartAppSDK.init(this, "203660837", true);

    }
}
