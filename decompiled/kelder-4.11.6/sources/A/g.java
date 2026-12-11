package A;

import B.C0036y;
import B.F;
import D.C0073c;
import D.C0100p0;
import D.C0111v0;
import D.InterfaceC0098o0;
import D.Q;
import D.S;
import D.Z0;
import D.a1;
import D.c1;
import I.l;
import android.hardware.camera2.CaptureRequest;
import java.util.UUID;
import t.C1737a;

/* loaded from: classes.dex */
public final class g implements F, Z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20a;

    /* renamed from: b, reason: collision with root package name */
    public final C0100p0 f21b;

    public g(int i5) {
        this.f20a = i5;
        switch (i5) {
            case 3:
                this.f21b = C0100p0.s();
                break;
            default:
                this.f21b = C0100p0.s();
                break;
        }
    }

    public static g d(S s6) {
        g gVar = new g(0);
        s6.d(new f(0, gVar, s6));
        return gVar;
    }

    @Override // B.F
    public InterfaceC0098o0 a() {
        switch (this.f20a) {
            case 0:
                throw null;
            case 1:
            default:
                throw null;
            case 2:
                return this.f21b;
        }
    }

    @Override // D.Z0
    public a1 b() {
        return new Q.e(C0111v0.q(this.f21b));
    }

    public J3.c c() {
        return new J3.c(2, C0111v0.q(this.f21b));
    }

    public void e(CaptureRequest.Key key, Object obj) {
        Q q2 = Q.f966U;
        this.f21b.w(C1737a.J(key), q2, obj);
    }

    public g(C0100p0 c0100p0, int i5) {
        Object obj;
        Object obj2;
        this.f20a = i5;
        switch (i5) {
            case 2:
                this.f21b = c0100p0;
                Object obj3 = null;
                try {
                    obj = c0100p0.f(l.f2102F);
                } catch (IllegalArgumentException unused) {
                    obj = null;
                }
                Class cls = (Class) obj;
                if (cls != null && !cls.equals(Q.d.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                this.f21b.x(a1.f1046A, c1.f1068W);
                C0073c c0073c = l.f2102F;
                C0100p0 c0100p02 = this.f21b;
                c0100p02.x(c0073c, Q.d.class);
                try {
                    obj3 = c0100p02.f(l.f2101E);
                } catch (IllegalArgumentException unused2) {
                }
                if (obj3 == null) {
                    c0100p02.x(l.f2101E, Q.d.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            default:
                this.f21b = c0100p0;
                Object obj4 = null;
                try {
                    obj2 = c0100p0.f(l.f2102F);
                } catch (IllegalArgumentException unused3) {
                    obj2 = null;
                }
                Class cls2 = (Class) obj2;
                if (cls2 != null && !cls2.equals(C0036y.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
                }
                C0073c c0073c2 = l.f2102F;
                C0100p0 c0100p03 = this.f21b;
                c0100p03.x(c0073c2, C0036y.class);
                try {
                    obj4 = c0100p03.f(l.f2101E);
                } catch (IllegalArgumentException unused4) {
                }
                if (obj4 == null) {
                    c0100p03.x(l.f2101E, C0036y.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }
}
