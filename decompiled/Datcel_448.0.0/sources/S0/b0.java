package S0;

import C0.C0030x;
import v0.C1381x;
import z5.C1563d;

/* loaded from: classes.dex */
public final class b0 implements I {

    /* renamed from: a, reason: collision with root package name */
    public final A0.l f6009a;

    /* renamed from: b, reason: collision with root package name */
    public final C0030x f6010b;

    /* renamed from: c, reason: collision with root package name */
    public final H0.c f6011c;

    /* renamed from: d, reason: collision with root package name */
    public final C1563d f6012d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6013e;

    public b0(A0.l lVar, a1.o oVar) {
        C0030x c0030x = new C0030x(oVar, 20);
        H0.c cVar = new H0.c();
        C1563d c1563d = new C1563d(25);
        this.f6009a = lVar;
        this.f6010b = c0030x;
        this.f6011c = cVar;
        this.f6012d = c1563d;
        this.f6013e = 1048576;
    }

    @Override // S0.I
    public final AbstractC0251a c(C1381x c1381x) {
        c1381x.f17010b.getClass();
        H0.j b9 = this.f6011c.b(c1381x);
        C1563d c1563d = this.f6012d;
        return new c0(c1381x, this.f6009a, this.f6010b, b9, c1563d, this.f6013e, null);
    }
}
