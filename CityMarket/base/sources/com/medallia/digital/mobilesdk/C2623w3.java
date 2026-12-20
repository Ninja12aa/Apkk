package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2623w3 extends A0<Integer> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f25401g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.w3$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra("com.medallia.digital.mobilesdk.SESSION_NUMBER_VALUE")) {
                        C2623w3.this.a(Integer.valueOf(intent.getIntExtra("com.medallia.digital.mobilesdk.SESSION_NUMBER_VALUE", 0)));
                        J1.b(String.format(Locale.US, "New session created, number : %d", C2623w3.this.f()));
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public C2623w3(M m10) {
        super(m10);
        this.f25401g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24373t;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        C2543i2.a(S1.c().b()).a(this.f25401g, new IntentFilter("com.medallia.digital.mobilesdk.SESSION_STARTED"));
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f25401g);
        } catch (IllegalArgumentException e10) {
            J1.c(e10.getMessage());
        }
    }
}
