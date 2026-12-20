package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2636z1 extends A0<Long> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final String f25527h = "com.medallia.digital.mobilesdk.LastSubmitTimestampCollectorFilter";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final String f25528i = "com.medallia.digital.mobilesdk.LastSubmitTimestampCollector";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f25529g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z1$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(C2636z1.f25528i)) {
                        C2636z1.this.a(Long.valueOf(intent.getLongExtra(C2636z1.f25528i, 0L)));
                        J1.b(String.format(Locale.US, "Collectors > Last submit timestamp : %d", C2636z1.this.f()));
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public C2636z1(M m10) {
        super(m10);
        this.f25529g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24331A;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        if (h()) {
            C2543i2.a(S1.c().b()).a(this.f25529g, new IntentFilter(f25527h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f25529g);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
