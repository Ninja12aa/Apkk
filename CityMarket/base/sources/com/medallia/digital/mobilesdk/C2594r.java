package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2594r extends A0<Long> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final String f25256h = "com.medallia.digital.mobilesdk.AppRatingLastAcceptedTimestampCollectorFilter";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final String f25257i = "com.medallia.digital.mobilesdk.AppRatingLastAcceptedTimestampCollector";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f25258g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.r$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(C2594r.f25257i)) {
                        C2594r.this.a(Long.valueOf(intent.getLongExtra(C2594r.f25257i, 0L)));
                        J1.b(String.format(Locale.US, "Collectors > App Rating Last accepted timestamp : %d", C2594r.this.f()));
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public C2594r(M m10) {
        super(m10);
        this.f25258g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24345O;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        if (h()) {
            C2543i2.a(S1.c().b()).a(this.f25258g, new IntentFilter(f25256h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f25258g);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
