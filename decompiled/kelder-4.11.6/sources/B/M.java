package B;

import D.C0073c;
import D.C0078e0;
import D.C0080f0;
import D.C0100p0;
import D.C0111v0;
import D.C0117y0;
import D.InterfaceC0082g0;
import D.InterfaceC0084h0;
import D.InterfaceC0098o0;
import D.Z0;
import D.a1;
import D.c1;
import X2.AbstractC0329u;
import android.util.Rational;
import android.util.Size;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class M implements Z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f121a;

    /* renamed from: b, reason: collision with root package name */
    public final C0100p0 f122b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public M(int i5) {
        this(C0100p0.s(), 0);
        this.f121a = i5;
        switch (i5) {
            case 1:
                this(C0100p0.s(), 1);
                break;
            case 2:
                this(C0100p0.s(), 2);
                break;
            default:
                break;
        }
    }

    @Override // B.F
    public final InterfaceC0098o0 a() {
        switch (this.f121a) {
        }
        return this.f122b;
    }

    @Override // D.Z0
    public final a1 b() {
        switch (this.f121a) {
            case 0:
                return new C0078e0(C0111v0.q(this.f122b));
            case 1:
                return new C0080f0(C0111v0.q(this.f122b));
            case 2:
                return new C0117y0(C0111v0.q(this.f122b));
            default:
                return new W.a(C0111v0.q(this.f122b));
        }
    }

    public C0013e0 c() {
        Object obj;
        Object obj2;
        Object obj3;
        C0073c c0073c = C0080f0.f1102W;
        C0100p0 c0100p0 = this.f122b;
        c0100p0.getClass();
        Object obj4 = null;
        try {
            obj = c0100p0.f(c0073c);
        } catch (IllegalArgumentException unused) {
            obj = null;
        }
        Integer num = (Integer) obj;
        if (num != null) {
            c0100p0.x(InterfaceC0082g0.f1112g, num);
        } else {
            C0005a0 c0005a0 = C0013e0.f198z;
            try {
                obj2 = c0100p0.f(C0080f0.f1103X);
            } catch (IllegalArgumentException unused2) {
                obj2 = null;
            }
            if (Objects.equals(obj2, 1)) {
                c0100p0.x(InterfaceC0082g0.f1112g, 4101);
                c0100p0.x(InterfaceC0082g0.f1113h, E.f70c);
            } else {
                c0100p0.x(InterfaceC0082g0.f1112g, 256);
            }
        }
        C0080f0 c0080f0 = new C0080f0(C0111v0.q(c0100p0));
        InterfaceC0084h0.u(c0080f0);
        C0013e0 c0013e0 = new C0013e0(c0080f0);
        try {
            obj3 = c0100p0.f(InterfaceC0084h0.f1117m);
        } catch (IllegalArgumentException unused3) {
            obj3 = null;
        }
        Size size = (Size) obj3;
        if (size != null) {
            c0013e0.f203s = new Rational(size.getWidth(), size.getHeight());
        }
        C0073c c0073c2 = I.h.f2090D;
        Object c6 = AbstractC0329u.c();
        try {
            c6 = c0100p0.f(c0073c2);
        } catch (IllegalArgumentException unused4) {
        }
        v0.e.f((Executor) c6, "The IO executor can't be null");
        C0073c c0073c3 = C0080f0.f1100U;
        if (c0100p0.f1185S.containsKey(c0073c3)) {
            Integer num2 = (Integer) c0100p0.f(c0073c3);
            if (num2 == null || !(num2.intValue() == 0 || num2.intValue() == 1 || num2.intValue() == 3 || num2.intValue() == 2)) {
                throw new IllegalArgumentException("The flash mode is not allowed to set: " + num2);
            }
            if (num2.intValue() == 3) {
                try {
                    obj4 = c0100p0.f(C0080f0.f1108c0);
                } catch (IllegalArgumentException unused5) {
                }
                if (obj4 == null) {
                    throw new IllegalArgumentException("The flash mode is not allowed to set to FLASH_MODE_SCREEN without setting ScreenFlash");
                }
            }
        }
        return c0013e0;
    }

    public r0 d() {
        C0117y0 c0117y0 = new C0117y0(C0111v0.q(this.f122b));
        InterfaceC0084h0.u(c0117y0);
        r0 r0Var = new r0(c0117y0);
        r0Var.f262p = r0.f260w;
        return r0Var;
    }

    public M(C0100p0 c0100p0, int i5) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        this.f121a = i5;
        switch (i5) {
            case 1:
                this.f122b = c0100p0;
                Object obj5 = null;
                try {
                    obj = c0100p0.f(I.l.f2102F);
                } catch (IllegalArgumentException unused) {
                    obj = null;
                }
                Class cls = (Class) obj;
                if (cls != null && !cls.equals(C0013e0.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls);
                }
                this.f122b.x(a1.f1046A, c1.f1064S);
                C0073c c0073c = I.l.f2102F;
                C0100p0 c0100p02 = this.f122b;
                c0100p02.x(c0073c, C0013e0.class);
                try {
                    obj5 = c0100p02.f(I.l.f2101E);
                } catch (IllegalArgumentException unused2) {
                }
                if (obj5 == null) {
                    this.f122b.x(I.l.f2101E, C0013e0.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
            case 2:
                this.f122b = c0100p0;
                Object obj6 = null;
                try {
                    obj2 = c0100p0.f(I.l.f2102F);
                } catch (IllegalArgumentException unused3) {
                    obj2 = null;
                }
                Class cls2 = (Class) obj2;
                if (cls2 != null && !cls2.equals(r0.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls2);
                }
                this.f122b.x(a1.f1046A, c1.f1065T);
                C0073c c0073c2 = I.l.f2102F;
                C0100p0 c0100p03 = this.f122b;
                c0100p03.x(c0073c2, r0.class);
                try {
                    obj6 = c0100p03.f(I.l.f2101E);
                } catch (IllegalArgumentException unused4) {
                }
                if (obj6 == null) {
                    this.f122b.x(I.l.f2101E, r0.class.getCanonicalName() + "-" + UUID.randomUUID());
                }
                Object obj7 = -1;
                try {
                    obj7 = c0100p0.f(InterfaceC0084h0.f1116l);
                } catch (IllegalArgumentException unused5) {
                }
                if (((Integer) obj7).intValue() == -1) {
                    c0100p0.x(InterfaceC0084h0.f1116l, 2);
                    return;
                }
                return;
            case 3:
                this.f122b = c0100p0;
                if (c0100p0.f1185S.containsKey(W.a.f3555T)) {
                    Object obj8 = null;
                    try {
                        obj3 = c0100p0.f(I.l.f2102F);
                    } catch (IllegalArgumentException unused6) {
                        obj3 = null;
                    }
                    Class cls3 = (Class) obj3;
                    if (cls3 != null && !cls3.equals(V.O.class)) {
                        throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls3);
                    }
                    this.f122b.x(a1.f1046A, c1.f1067V);
                    C0073c c0073c3 = I.l.f2102F;
                    C0100p0 c0100p04 = this.f122b;
                    c0100p04.x(c0073c3, V.O.class);
                    try {
                        obj8 = c0100p04.f(I.l.f2101E);
                    } catch (IllegalArgumentException unused7) {
                    }
                    if (obj8 == null) {
                        c0100p04.x(I.l.f2101E, V.O.class.getCanonicalName() + "-" + UUID.randomUUID());
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("VideoOutput is required");
            default:
                this.f122b = c0100p0;
                Object obj9 = null;
                try {
                    obj4 = c0100p0.f(I.l.f2102F);
                } catch (IllegalArgumentException unused8) {
                    obj4 = null;
                }
                Class cls4 = (Class) obj4;
                if (cls4 != null && !cls4.equals(P.class)) {
                    throw new IllegalArgumentException("Invalid target class configuration for " + this + ": " + cls4);
                }
                this.f122b.x(a1.f1046A, c1.f1066U);
                C0073c c0073c4 = I.l.f2102F;
                C0100p0 c0100p05 = this.f122b;
                c0100p05.x(c0073c4, P.class);
                try {
                    obj9 = c0100p05.f(I.l.f2101E);
                } catch (IllegalArgumentException unused9) {
                }
                if (obj9 == null) {
                    c0100p05.x(I.l.f2101E, P.class.getCanonicalName() + "-" + UUID.randomUUID());
                    return;
                }
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public M(V.S r3) {
        /*
            r2 = this;
            r0 = 3
            r2.f121a = r0
            D.p0 r0 = D.C0100p0.s()
            D.c r1 = W.a.f3555T
            r0.x(r1, r3)
            r3 = 3
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: B.M.<init>(V.S):void");
    }
}
