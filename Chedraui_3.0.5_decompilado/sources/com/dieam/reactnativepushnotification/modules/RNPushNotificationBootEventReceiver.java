package com.dieam.reactnativepushnotification.modules;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.Set;

/* loaded from: classes.dex */
public class RNPushNotificationBootEventReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Log.i(RNPushNotification.LOG_TAG, "RNPushNotificationBootEventReceiver loading scheduled notifications");
        SharedPreferences sharedPreferences = context.getSharedPreferences(RNPushNotificationHelper.PREFERENCES_KEY, 0);
        Set<String> keySet = sharedPreferences.getAll().keySet();
        RNPushNotificationHelper rNPushNotificationHelper = new RNPushNotificationHelper((Application) context.getApplicationContext());
        for (String str : keySet) {
            try {
                String string = sharedPreferences.getString(str, null);
                if (string != null) {
                    RNPushNotificationAttributes fromJson = RNPushNotificationAttributes.fromJson(string);
                    if (fromJson.getFireDate() < System.currentTimeMillis()) {
                        Log.i(RNPushNotification.LOG_TAG, "RNPushNotificationBootEventReceiver: Showing notification for " + fromJson.getId());
                        rNPushNotificationHelper.sendToNotificationCentre(fromJson.toBundle());
                    } else {
                        Log.i(RNPushNotification.LOG_TAG, "RNPushNotificationBootEventReceiver: Scheduling notification for " + fromJson.getId());
                        rNPushNotificationHelper.sendNotificationScheduledCore(fromJson.toBundle());
                    }
                }
            } catch (Exception e) {
                Log.e(RNPushNotification.LOG_TAG, "Problem with boot receiver loading notification " + str, e);
            }
        }
    }
}
