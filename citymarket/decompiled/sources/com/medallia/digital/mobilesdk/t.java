package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class t extends u1<Long> {

    /* renamed from: h, reason: collision with root package name */
    protected static final String f24415h = "com.medallia.digital.mobilesdk.AppRatingLastDeclineTimestampCollectorFilter";

    /* renamed from: i, reason: collision with root package name */
    protected static final String f24416i = "com.medallia.digital.mobilesdk.AppRatingLastDeclineTimestampCollector";

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f24417g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(t.f24416i)) {
                        t.this.a((t) Long.valueOf(intent.getLongExtra(t.f24416i, 0L)));
                        z3.b(String.format(Locale.US, "Collectors > App Rating Last decline timestamp : %d", t.this.f()));
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected t(n0 n0Var) {
        super(n0Var);
        this.f24417g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.N;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        if (h()) {
            o4.a(g4.c().b()).a(this.f24417g, new IntentFilter(f24415h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            o4.a(g4.c().b()).a(this.f24417g);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
