package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class u extends u1<Long> {

    /* renamed from: h, reason: collision with root package name */
    protected static final String f24445h = "com.medallia.digital.mobilesdk.AppRatingLastTriggerTimestampCollectorFilter";

    /* renamed from: i, reason: collision with root package name */
    protected static final String f24446i = "com.medallia.digital.mobilesdk.AppRatingLastTriggerTimestampCollector";

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f24447g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(u.f24446i)) {
                        u.this.a((u) Long.valueOf(intent.getLongExtra(u.f24446i, 0L)));
                        z3.b(String.format(Locale.US, "Collectors > App Rating Last trigger timestamp : %d", u.this.f()));
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected u(n0 n0Var) {
        super(n0Var);
        this.f24447g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.S;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        if (h()) {
            o4.a(g4.c().b()).a(this.f24447g, new IntentFilter(f24445h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            o4.a(g4.c().b()).a(this.f24447g);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
