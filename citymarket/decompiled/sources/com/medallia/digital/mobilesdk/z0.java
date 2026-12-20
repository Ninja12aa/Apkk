package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
public class z0 extends u1<Integer> {

    /* renamed from: h, reason: collision with root package name */
    static final String f24810h = "com.medallia.digital.mobilesdk.CSATCollector";

    /* renamed from: i, reason: collision with root package name */
    static final String f24811i = "com.medallia.digital.mobilesdk.CSATCollectorFilter";

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f24812g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !intent.hasExtra(z0.f24810h)) {
                return;
            }
            z0.this.a((z0) Integer.valueOf(intent.getIntExtra(z0.f24810h, -1)));
            z3.b(String.format(Locale.US, "Collectors > CSAT : %S", z0.this.f()));
        }
    }

    protected z0(n0 n0Var) {
        super(n0Var);
        this.f24812g = new a();
    }

    @Override // com.medallia.digital.mobilesdk.u1
    public /* bridge */ /* synthetic */ void a(o0 o0Var) {
        super.a(o0Var);
    }

    @Override // com.medallia.digital.mobilesdk.m0
    public /* bridge */ /* synthetic */ String b() {
        return super.b();
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.M;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        if (h()) {
            o4.a(g4.c().b()).a(this.f24812g, new IntentFilter(f24811i));
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            o4.a(g4.c().b()).a(this.f24812g);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
