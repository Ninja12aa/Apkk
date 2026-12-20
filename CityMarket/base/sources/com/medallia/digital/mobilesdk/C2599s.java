package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2599s extends A0<Long> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final String f25272h = "com.medallia.digital.mobilesdk.AppRatingLastDeclineTimestampCollectorFilter";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final String f25273i = "com.medallia.digital.mobilesdk.AppRatingLastDeclineTimestampCollector";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f25274g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.s$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(C2599s.f25273i)) {
                        C2599s.this.a(Long.valueOf(intent.getLongExtra(C2599s.f25273i, 0L)));
                        J1.b(String.format(Locale.US, "Collectors > App Rating Last decline timestamp : %d", C2599s.this.f()));
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public C2599s(M m10) {
        super(m10);
        this.f25274g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24343M;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        if (h()) {
            C2543i2.a(S1.c().b()).a(this.f25274g, new IntentFilter(f25272h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f25274g);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
