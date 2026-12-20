package p107gc;

import java.util.Enumeration;

/* JADX INFO: renamed from: gc.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2814t0 extends B4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P4 f28422a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final U f28423b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC2796q f28424c;

    public C2814t0(U u10, InterfaceC2823u3 interfaceC2823u3) {
        this(u10, interfaceC2823u3, null);
    }

    public C2814t0(U u10, InterfaceC2823u3 interfaceC2823u3, AbstractC2796q abstractC2796q) {
        this.f28422a = new R4(interfaceC2823u3.c().b("DER"));
        this.f28423b = u10;
        this.f28424c = abstractC2796q;
    }

    public C2814t0(AbstractC2730f abstractC2730f) {
        AbstractC2796q c2783n4;
        Enumeration enumerationV = abstractC2730f.v();
        if (((C2777m4) enumerationV.nextElement()).v().intValue() != 0) {
            throw new IllegalArgumentException("wrong version for private key info");
        }
        this.f28423b = U.e(enumerationV.nextElement());
        this.f28422a = P4.s(enumerationV.nextElement());
        if (enumerationV.hasMoreElements()) {
            A a10 = (A) enumerationV.nextElement();
            if (a10.f27613b) {
                c2783n4 = a10 instanceof D4 ? new C2783n4(a10.t()) : new E0(a10.t());
            } else if (a10.t() instanceof AbstractC2796q) {
                c2783n4 = (AbstractC2796q) a10.t();
            } else {
                if (!(a10.t() instanceof AbstractC2730f)) {
                    throw new IllegalArgumentException("unknown object in getInstance: ".concat(a10.getClass().getName()));
                }
                AbstractC2730f abstractC2730f2 = (AbstractC2730f) a10.t();
                c2783n4 = a10 instanceof D4 ? new C2783n4(abstractC2730f2.w()) : new E0(abstractC2730f2.w());
            }
            this.f28424c = c2783n4;
        }
    }

    public static C2814t0 e(Object obj) {
        if (obj instanceof C2814t0) {
            return (C2814t0) obj;
        }
        if (obj != null) {
            return new C2814t0(AbstractC2730f.s(obj));
        }
        return null;
    }

    @Override // p107gc.InterfaceC2823u3
    public final o5 c() {
        B3 b10 = new B3();
        b10.b(new C2777m4(0L));
        b10.b(this.f28423b);
        b10.b(this.f28422a);
        AbstractC2796q abstractC2796q = this.f28424c;
        if (abstractC2796q != null) {
            b10.b(new C(false, 0, abstractC2796q));
        }
        return new C2706b(b10);
    }

    public final InterfaceC2823u3 f() {
        return o5.e(this.f28422a.t());
    }
}
