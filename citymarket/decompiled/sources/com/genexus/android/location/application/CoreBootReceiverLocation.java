package com.genexus.android.location.application;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import u3.g0;

/* loaded from: classes.dex */
public class CoreBootReceiverLocation extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        g0.f34465j.h("LocationLib", "ResetProximityAlertsInGeofences");
        g0.f34464i.q();
    }
}
