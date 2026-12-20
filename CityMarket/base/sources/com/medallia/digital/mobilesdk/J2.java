package com.medallia.digital.mobilesdk;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.view.Display;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
class J2 extends A0<b> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ComponentCallbacks2 f23891g;

    public class a implements ComponentCallbacks2 {
        public a() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            try {
                int i10 = S1.c().b().getResources().getConfiguration().orientation;
                if (i10 == 1 || i10 == 2) {
                    J2 j10 = J2.this;
                    j10.a(j10.o());
                } else {
                    J2.this.a(b.Unknown);
                }
                Locale locale = Locale.US;
                J1.b("Collectors > Orientation : " + J2.this.f().toString());
            } catch (Exception e10) {
                J1.c(e10.getMessage());
            }
        }

        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks2
        public void onTrimMemory(int i10) {
        }
    }

    public enum b {
        Portrait(0),
        PortraitUpsidedown(2),
        LandscapeLeft(1),
        LandscapeRight(3),
        Unknown(-1);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f23899a;

        b(int i10) {
            this.f23899a = i10;
        }

        public static b a(int i10) {
            for (b bVar : values()) {
                if (bVar.b() == i10) {
                    return bVar;
                }
            }
            return Unknown;
        }

        public int b() {
            return this.f23899a;
        }
    }

    public J2(M m10) {
        super(m10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b o() {
        try {
            Display displayF = this.f23121f.f();
            return displayF != null ? b.a(displayF.getRotation()) : b.Unknown;
        } catch (Exception unused) {
            return b.Unknown;
        }
    }

    @Override // com.medallia.digital.mobilesdk.L
    public CollectorContract c() {
        return U.a.f24378y;
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void k() {
        super.k();
        if (f() != null) {
            Locale locale = Locale.US;
            J1.b(B.l.k("Collectors > Orientation : ", f().toString()));
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void l() {
        super.l();
        if (h()) {
            this.f23891g = new a();
            S1.c().b().registerComponentCallbacks(this.f23891g);
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    public void m() {
        super.m();
        try {
            if (this.f23891g != null) {
                S1.c().b().unregisterComponentCallbacks(this.f23891g);
            }
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.A0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public b j() {
        return o();
    }
}
