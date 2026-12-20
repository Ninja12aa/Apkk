package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class o3 extends u1<Long> {

    /* renamed from: h, reason: collision with root package name */
    protected static final String f23979h = "com.medallia.digital.mobilesdk.LastDeclineTimestampCollectorFilter";

    /* renamed from: i, reason: collision with root package name */
    protected static final String f23980i = "com.medallia.digital.mobilesdk.LastDeclineTimestampCollector";

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f23981g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(o3.f23980i)) {
                        o3.this.a((o3) Long.valueOf(intent.getLongExtra(o3.f23980i, 0L)));
                        z3.b(String.format(Locale.US, "Collectors > Last decline timestamp : %d", o3.this.f()));
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected o3(n0 n0Var) {
        super(n0Var);
        this.f23981g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.A;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        if (h()) {
            o4.a(g4.c().b()).a(this.f23981g, new IntentFilter(f23979h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            o4.a(g4.c().b()).a(this.f23981g);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
