package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class x5 extends u1<String> {

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f24760g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            try {
                int intExtra = intent.getIntExtra("status", -1);
                x5 x5Var = x5.this;
                x5Var.a((x5) x5Var.a(intExtra).toString());
                z3.b(String.format(Locale.US, "Collectors > Power type : %s", x5.this.f()));
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }
    }

    enum b {
        Unplugged,
        Charging,
        Full,
        Unknown
    }

    protected x5(n0 n0Var) {
        super(n0Var);
        this.f24760g = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b a(int i10) {
        return i10 == 2 ? b.Charging : i10 == 5 ? b.Full : (i10 == 3 || i10 == 4) ? b.Unplugged : b.Unknown;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24312w;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        if (h()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            g4.c().b().registerReceiver(this.f24760g, intentFilter);
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            g4.c().b().unregisterReceiver(this.f24760g);
        } catch (IllegalArgumentException e10) {
            z3.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.u1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public String j() {
        return f();
    }
}
