package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.IntentFilter;

/* loaded from: classes3.dex */
abstract class c0 {
    c0() {
    }

    private void a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        e();
        o4.a(g4.c().b()).a(broadcastReceiver, intentFilter);
    }

    protected abstract String a();

    protected abstract void a(Object obj);

    protected abstract Object b();

    protected abstract BroadcastReceiver c();

    protected void d() {
        if (g4.c().b() != null) {
            a(c(), new IntentFilter(a()));
        }
    }

    protected void e() {
        try {
            o4.a(g4.c().b()).a(c());
        } catch (Exception e10) {
            z3.f(e10.getMessage());
        }
    }
}
