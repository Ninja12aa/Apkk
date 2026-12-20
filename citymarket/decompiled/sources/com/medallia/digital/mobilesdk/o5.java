package com.medallia.digital.mobilesdk;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.WindowManager;
import com.medallia.digital.mobilesdk.s0;
import java.util.Locale;

/* loaded from: classes3.dex */
class o5 extends u1<b> {

    /* renamed from: g, reason: collision with root package name */
    private ComponentCallbacks2 f23999g;

    class a implements ComponentCallbacks2 {
        a() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            o5 o5Var;
            b o10;
            try {
                int i10 = g4.c().b().getResources().getConfiguration().orientation;
                if (i10 == 1 || i10 == 2) {
                    o5Var = o5.this;
                    o10 = o5Var.o();
                } else {
                    o5Var = o5.this;
                    o10 = b.Unknown;
                }
                o5Var.a((o5) o10);
                z3.b(String.format(Locale.US, "Collectors > Orientation : %s", o5.this.f().toString()));
            } catch (Exception e10) {
                z3.c(e10.getMessage());
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
        }
    }

    enum b {
        Portrait(0),
        PortraitUpsidedown(2),
        LandscapeLeft(1),
        LandscapeRight(3),
        Unknown(-1);


        /* renamed from: a, reason: collision with root package name */
        private final int f24007a;

        b(int i10) {
            this.f24007a = i10;
        }

        int a() {
            return this.f24007a;
        }

        static b a(int i10) {
            for (b bVar : values()) {
                if (bVar.a() == i10) {
                    return bVar;
                }
            }
            return Unknown;
        }
    }

    protected o5(n0 n0Var) {
        super(n0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b o() {
        return g4.c().b().getSystemService("window") != null ? b.a(((WindowManager) g4.c().b().getSystemService("window")).getDefaultDisplay().getRotation()) : b.Unknown;
    }

    @Override // com.medallia.digital.mobilesdk.m0
    protected CollectorContract c() {
        return s0.a.f24315z;
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void k() {
        super.k();
        if (f() != null) {
            z3.b(String.format(Locale.US, "Collectors > Orientation : %s", f().toString()));
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void l() {
        super.l();
        if (h()) {
            this.f23999g = new a();
            g4.c().b().registerComponentCallbacks(this.f23999g);
        }
    }

    @Override // com.medallia.digital.mobilesdk.u1
    protected void m() {
        super.m();
        try {
            if (this.f23999g != null) {
                g4.c().b().unregisterComponentCallbacks(this.f23999g);
            }
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.medallia.digital.mobilesdk.u1
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public b j() {
        return o();
    }
}
