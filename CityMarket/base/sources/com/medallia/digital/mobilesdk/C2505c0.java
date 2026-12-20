package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2505c0 extends A0<Integer> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f24590h = "com.medallia.digital.mobilesdk.CSATCollector";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f24591i = "com.medallia.digital.mobilesdk.CSATCollectorFilter";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f24592g;

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c0$a */
    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !intent.hasExtra(C2505c0.f24590h)) {
                return;
            }
            C2505c0.this.a(Integer.valueOf(intent.getIntExtra(C2505c0.f24590h, -1)));
            J1.b(String.format(Locale.US, "Collectors > CSAT : %S", C2505c0.this.f()));
        }
    }

    public C2505c0(M m10) {
        super(m10);
        this.f24592g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public /* bridge */ /* synthetic */ void a(N n10) {
        super.a(n10);
    }

    @Override // com.medallia.digital.mobilesdk.L
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24342L;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        if (h()) {
            C2543i2.a(S1.c().b()).a(this.f24592g, new IntentFilter(f24591i));
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f24592g);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
