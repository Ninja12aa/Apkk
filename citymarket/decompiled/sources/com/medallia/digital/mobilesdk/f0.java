package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class f0 extends u1<Integer> {

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f23375g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(FirebaseAnalytics.Param.LEVEL)) {
                        f0.this.a((f0) Integer.valueOf(intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, 0)));
                        z3.b(String.format(Locale.US, "Collectors > Battery percentage : %d", f0.this.f()));
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected f0(n0 n0Var) {
        super(n0Var);
        this.f23375g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24314y;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        g4.c().b().registerReceiver(this.f23375g, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            g4.c().b().unregisterReceiver(this.f23375g);
        } catch (IllegalArgumentException e10) {
            z3.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.u1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public Integer j() {
        return f();
    }
}
