package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class s extends u1<Long> {

    /* renamed from: h, reason: collision with root package name */
    protected static final String f24284h = "com.medallia.digital.mobilesdk.AppRatingLastAcceptedTimestampCollectorFilter";

    /* renamed from: i, reason: collision with root package name */
    protected static final String f24285i = "com.medallia.digital.mobilesdk.AppRatingLastAcceptedTimestampCollector";

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f24286g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(s.f24285i)) {
                        s.this.a((s) Long.valueOf(intent.getLongExtra(s.f24285i, 0L)));
                        z3.b(String.format(Locale.US, "Collectors > App Rating Last accepted timestamp : %d", s.this.f()));
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected s(n0 n0Var) {
        super(n0Var);
        this.f24286g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.P;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        if (h()) {
            o4.a(g4.c().b()).a(this.f24286g, new IntentFilter(f24284h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            o4.a(g4.c().b()).a(this.f24286g);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
