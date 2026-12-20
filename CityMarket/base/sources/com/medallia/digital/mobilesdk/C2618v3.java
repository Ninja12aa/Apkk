package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.v3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2618v3 extends A0<String> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f25383g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.v3$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra("com.medallia.digital.mobilesdk.SESSION_ID_VALUE")) {
                        C2618v3.this.a(intent.getStringExtra("com.medallia.digital.mobilesdk.SESSION_ID_VALUE"));
                        J1.b(String.format(Locale.US, "New session created, id : %s", C2618v3.this.f()));
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public C2618v3(M m10) {
        super(m10);
        this.f25383g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24374u;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        C2543i2.a(S1.c().b()).a(this.f25383g, new IntentFilter("com.medallia.digital.mobilesdk.SESSION_STARTED"));
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f25383g);
        } catch (IllegalArgumentException e10) {
            J1.c(e10.getMessage());
        }
    }
}
