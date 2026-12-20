package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2631y1 extends A0<Long> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final String f25501h = "com.medallia.digital.mobilesdk.LastDeclineTimestampCollectorFilter";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final String f25502i = "com.medallia.digital.mobilesdk.LastDeclineTimestampCollector";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f25503g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y1$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(C2631y1.f25502i)) {
                        C2631y1.this.a(Long.valueOf(intent.getLongExtra(C2631y1.f25502i, 0L)));
                        J1.b(String.format(Locale.US, "Collectors > Last decline timestamp : %d", C2631y1.this.f()));
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public C2631y1(M m10) {
        super(m10);
        this.f25503g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24379z;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        if (h()) {
            C2543i2.a(S1.c().b()).a(this.f25503g, new IntentFilter(f25501h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f25503g);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
