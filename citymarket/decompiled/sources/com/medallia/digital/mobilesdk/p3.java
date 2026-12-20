package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class p3 extends u1<Long> {

    /* renamed from: h, reason: collision with root package name */
    protected static final String f24044h = "com.medallia.digital.mobilesdk.LastSubmitTimestampCollectorFilter";

    /* renamed from: i, reason: collision with root package name */
    protected static final String f24045i = "com.medallia.digital.mobilesdk.LastSubmitTimestampCollector";

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f24046g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(p3.f24045i)) {
                        p3.this.a((p3) Long.valueOf(intent.getLongExtra(p3.f24045i, 0L)));
                        z3.b(String.format(Locale.US, "Collectors > Last submit timestamp : %d", p3.this.f()));
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected p3(n0 n0Var) {
        super(n0Var);
        this.f24046g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.B;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        if (h()) {
            o4.a(g4.c().b()).a(this.f24046g, new IntentFilter(f24044h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            o4.a(g4.c().b()).a(this.f24046g);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
