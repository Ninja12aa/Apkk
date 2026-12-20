package com.medallia.digital.mobilesdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
public class l5 extends u1<Integer> {

    /* renamed from: h, reason: collision with root package name */
    static final String f23829h = "com.medallia.digital.mobilesdk.NPSCollector";

    /* renamed from: i, reason: collision with root package name */
    static final String f23830i = "com.medallia.digital.mobilesdk.NPSCollectorFilter";

    /* renamed from: g, reason: collision with root package name */
    private final BroadcastReceiver f23831g;

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null) {
                try {
                    if (intent.hasExtra(l5.f23829h)) {
                        l5.this.a((l5) Integer.valueOf(intent.getIntExtra(l5.f23829h, -1)));
                        z3.b(String.format(Locale.US, "Collectors > NPS : %S", l5.this.f()));
                    }
                } catch (Exception e10) {
                    z3.c(e10.getMessage());
                }
            }
        }
    }

    protected l5(n0 n0Var) {
        super(n0Var);
        this.f23831g = new a();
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
        return s0.a.L;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        if (h()) {
            o4.a(g4.c().b()).a(this.f23831g, new IntentFilter(f23830i));
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            o4.a(g4.c().b()).a(this.f23831g);
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
