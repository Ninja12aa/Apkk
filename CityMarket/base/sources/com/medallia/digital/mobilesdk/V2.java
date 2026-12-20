package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
class V2 extends A0<Long> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f24410g;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra("com.medallia.digital.mobilesdk.PROPERTY_ID_VALUE")) {
                        V2.this.a(Long.valueOf(intent.getLongExtra("com.medallia.digital.mobilesdk.PROPERTY_ID_VALUE", 0L)));
                        J1.b(String.format(Locale.US, "New propertyId created : %d", V2.this.f()));
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public V2(M m10) {
        super(m10);
        this.f24410g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24373t;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        C2543i2.a(S1.c().b()).a(this.f24410g, new IntentFilter("com.medallia.digital.mobilesdk.PROPERTY_ID_CHANGE"));
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f24410g);
        } catch (IllegalArgumentException e10) {
            J1.c(e10.getMessage());
        }
    }
}
