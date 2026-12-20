package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class b6 extends u1<Long> {

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f23085g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra("com.medallia.digital.mobilesdk.PROPERTY_ID_VALUE")) {
                        b6.this.a((b6) Long.valueOf(intent.getLongExtra("com.medallia.digital.mobilesdk.PROPERTY_ID_VALUE", 0L)));
                        z3.b(String.format(Locale.US, "New propertyId created : %d", b6.this.f()));
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected b6(n0 n0Var) {
        super(n0Var);
        this.f23085g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24309t;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        o4.a(g4.c().b()).a(this.f23085g, new IntentFilter("com.medallia.digital.mobilesdk.PROPERTY_ID_CHANGE"));
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            o4.a(g4.c().b()).a(this.f23085g);
        } catch (IllegalArgumentException e10) {
            z3.c(e10.getMessage());
        }
    }
}
