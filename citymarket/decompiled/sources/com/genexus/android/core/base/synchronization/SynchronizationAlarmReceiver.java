package com.genexus.android.core.base.synchronization;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import e3.z;
import f3.b;
import java.io.File;
import r3.k;
import u3.g0;
import w3.c;

/* loaded from: classes.dex */
public class SynchronizationAlarmReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f6667a = new a();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            z zVar = g0.f34456a.get();
            if (!g0.f34473r.i(zVar.O())) {
                g0.f34465j.b("callSynchronizer (Sync.Receive) from SynchronizationAlarmReceiver onReceive ");
                g0.f34474s.g(true, false);
            } else if (g0.f34456a.s(b.Offline).a(zVar.O()).b(new k()).f()) {
                g0.f34465j.b("SynchronizationAlarmReceiver call custom proc successfully ");
            } else {
                g0.f34465j.d("SynchronizationAlarmReceiver call custom proc failed ");
            }
        }
    }

    private void a() {
        new Thread(null, this.f6667a, "BackgroundSync").start();
    }

    public void b(Context context) {
        long M = g0.f34456a.get().M();
        g0.f34465j.b("Synchronizer (Sync.Receive) setAlarm in seconds " + M);
        long j10 = 1000 * M;
        ((AlarmManager) context.getSystemService("alarm")).setRepeating(3, SystemClock.elapsedRealtime() + j10, j10, PendingIntent.getBroadcast(context, 0, new Intent(context, (Class<?>) SynchronizationAlarmReceiver.class), 67108864));
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        g0.f34465j.b("SynchronizationAlarmReceiver alarm onReceive");
        if (g0.f34456a.get() == null) {
            g0.f34465j.c("SynchronizationAlarmReceiver onReceive, current app null");
            return;
        }
        g0.f34465j.b("SynchronizationAlarmReceiver onReceive " + g0.f34456a.get().e());
        if (g0.f34456a.get().a0() && g0.f34456a.get().N()) {
            if (c.f35430a) {
                g0.f34465j.d("SynchronizationAlarmReceiver onReceive, other sending working, cannot do a receive.");
                return;
            }
            if (w3.a.f35414d) {
                g0.f34465j.d("SynchronizationAlarmReceiver onReceive, Send Or Receive running, cannot do a receive.");
                return;
            }
            if (!new File(b2.a.f5233a.n()).exists()) {
                g0.f34465j.d("SynchronizationAlarmReceiver onReceive, Database File not exits.");
            } else if (g0.f34456a.o()) {
                a();
            } else {
                g0.f34465j.d("SynchronizationAlarmReceiver onReceive, Application is not loaded yet");
            }
        }
    }
}
