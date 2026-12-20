package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2604t extends A0<Long> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected static final String f25302h = "com.medallia.digital.mobilesdk.AppRatingLastTriggerTimestampCollectorFilter";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected static final String f25303i = "com.medallia.digital.mobilesdk.AppRatingLastTriggerTimestampCollector";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f25304g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.t$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(C2604t.f25303i)) {
                        C2604t.this.a(Long.valueOf(intent.getLongExtra(C2604t.f25303i, 0L)));
                        J1.b(String.format(Locale.US, "Collectors > App Rating Last trigger timestamp : %d", C2604t.this.f()));
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public C2604t(M m10) {
        super(m10);
        this.f25304g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24347Q;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        if (h()) {
            C2543i2.a(S1.c().b()).a(this.f25304g, new IntentFilter(f25302h));
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f25304g);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
