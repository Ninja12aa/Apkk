package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class G2 extends A0<Integer> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final String f23784h = "com.medallia.digital.mobilesdk.NPSCollector";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final String f23785i = "com.medallia.digital.mobilesdk.NPSCollectorFilter";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f23786g;

    public class a extends BroadcastReceiver {
        public a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(G2.f23784h)) {
                        G2.this.a(Integer.valueOf(intent.getIntExtra(G2.f23784h, -1)));
                        J1.b(String.format(Locale.US, "Collectors > NPS : %S", G2.this.f()));
                    }
                } catch (Exception e10) {
                    J1.c(e10.getMessage());
                }
            }
        }
    }

    public G2(M m10) {
        super(m10);
        this.f23786g = new a();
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
        return U.a.f24341K;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        if (h()) {
            C2543i2.a(S1.c().b()).a(this.f23786g, new IntentFilter(f23785i));
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            C2543i2.a(S1.c().b()).a(this.f23786g);
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }
}
