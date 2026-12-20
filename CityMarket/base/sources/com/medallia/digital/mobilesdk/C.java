package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* JADX INFO: loaded from: classes3.dex */
abstract class C {
    private void a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        e();
        C2543i2 c2543i2A = C2543i2.a(S1.c().b());
        if (c2543i2A != null) {
            c2543i2A.a(broadcastReceiver, intentFilter);
        }
    }

    public abstract String a();

    public abstract void a(Object obj);

    public abstract Object b();

    public abstract BroadcastReceiver c();

    public void d() {
        if (S1.c().b() != null) {
            a(c(), new IntentFilter(a()));
        }
    }

    public void e() {
        try {
            C2543i2 c2543i2A = C2543i2.a(S1.c().b());
            if (c2543i2A != null) {
                c2543i2A.a(c());
            }
        } catch (Exception e10) {
            J1.f(e10.getMessage());
        }
    }
}
