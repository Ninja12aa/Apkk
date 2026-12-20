package com.genexus.android.core.base.synchronization;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.os.Build;
import android.os.SystemClock;
import u3.g0;
import w3.d;

/* loaded from: classes.dex */
public class SynchronizationSendAlarm extends BroadcastReceiver {
    public void a(Context context) {
        ((AlarmManager) context.getSystemService("alarm")).cancel(PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SynchronizationSendAlarm.class), 67108864));
    }

    public void b(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SynchronizationSendAlarm.class), 67108864);
        long L = g0.f34456a.get().L();
        long b10 = g0.f34474s.b();
        alarmManager.set(3, SystemClock.elapsedRealtime() + (((L * 1000) + b10) - b10), broadcast);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Network activeNetwork;
        g0.f34465j.b("SynchronizationSendAlarm alarm onReceive");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 23) {
            activeNetwork = connectivityManager.getActiveNetwork();
            d.b(context, connectivityManager.getNetworkCapabilities(activeNetwork));
        } else {
            d.c(context, connectivityManager.getActiveNetworkInfo());
        }
        a(context);
    }
}
