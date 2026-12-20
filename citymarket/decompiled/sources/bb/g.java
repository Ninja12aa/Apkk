package bb;

import java.util.List;
import va.b0;
import va.d0;
import va.w;

/* loaded from: classes3.dex */
public final class g implements w.a {

    /* renamed from: a, reason: collision with root package name */
    private int f5281a;

    /* renamed from: b, reason: collision with root package name */
    private final ab.e f5282b;

    /* renamed from: c, reason: collision with root package name */
    private final List f5283c;

    /* renamed from: d, reason: collision with root package name */
    private final int f5284d;

    /* renamed from: e, reason: collision with root package name */
    private final ab.c f5285e;

    /* renamed from: f, reason: collision with root package name */
    private final b0 f5286f;

    /* renamed from: g, reason: collision with root package name */
    private final int f5287g;

    /* renamed from: h, reason: collision with root package name */
    private final int f5288h;

    /* renamed from: i, reason: collision with root package name */
    private final int f5289i;

    public g(ab.e eVar, List list, int i10, ab.c cVar, b0 b0Var, int i11, int i12, int i13) {
        aa.k.f(eVar, "call");
        aa.k.f(list, "interceptors");
        aa.k.f(b0Var, "request");
        this.f5282b = eVar;
        this.f5283c = list;
        this.f5284d = i10;
        this.f5285e = cVar;
        this.f5286f = b0Var;
        this.f5287g = i11;
        this.f5288h = i12;
        this.f5289i = i13;
    }

    public static /* synthetic */ g d(g gVar, int i10, ab.c cVar, b0 b0Var, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = gVar.f5284d;
        }
        if ((i14 & 2) != 0) {
            cVar = gVar.f5285e;
        }
        ab.c cVar2 = cVar;
        if ((i14 & 4) != 0) {
            b0Var = gVar.f5286f;
        }
        b0 b0Var2 = b0Var;
        if ((i14 & 8) != 0) {
            i11 = gVar.f5287g;
        }
        int i15 = i11;
        if ((i14 & 16) != 0) {
            i12 = gVar.f5288h;
        }
        int i16 = i12;
        if ((i14 & 32) != 0) {
            i13 = gVar.f5289i;
        }
        return gVar.c(i10, cVar2, b0Var2, i15, i16, i13);
    }

    @Override // va.w.a
    public b0 a() {
        return this.f5286f;
    }

    @Override // va.w.a
    public d0 b(b0 b0Var) {
        aa.k.f(b0Var, "request");
        if (!(this.f5284d < this.f5283c.size())) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f5281a++;
        ab.c cVar = this.f5285e;
        if (cVar != null) {
            if (!cVar.j().g(b0Var.j())) {
                throw new IllegalStateException(("network interceptor " + ((w) this.f5283c.get(this.f5284d - 1)) + " must retain the same host and port").toString());
            }
            if (!(this.f5281a == 1)) {
                throw new IllegalStateException(("network interceptor " + ((w) this.f5283c.get(this.f5284d - 1)) + " must call proceed() exactly once").toString());
            }
        }
        g d10 = d(this, this.f5284d + 1, null, b0Var, 0, 0, 0, 58, null);
        w wVar = (w) this.f5283c.get(this.f5284d);
        d0 a10 = wVar.a(d10);
        if (a10 == null) {
            throw new NullPointerException("interceptor " + wVar + " returned null");
        }
        if (this.f5285e != null) {
            if (!(this.f5284d + 1 >= this.f5283c.size() || d10.f5281a == 1)) {
                throw new IllegalStateException(("network interceptor " + wVar + " must call proceed() exactly once").toString());
            }
        }
        if (a10.a() != null) {
            return a10;
        }
        throw new IllegalStateException(("interceptor " + wVar + " returned a response with no body").toString());
    }

    public final g c(int i10, ab.c cVar, b0 b0Var, int i11, int i12, int i13) {
        aa.k.f(b0Var, "request");
        return new g(this.f5282b, this.f5283c, i10, cVar, b0Var, i11, i12, i13);
    }

    @Override // va.w.a
    public va.e call() {
        return this.f5282b;
    }

    public final ab.e e() {
        return this.f5282b;
    }

    public final int f() {
        return this.f5287g;
    }

    public final ab.c g() {
        return this.f5285e;
    }

    public final int h() {
        return this.f5288h;
    }

    public final b0 i() {
        return this.f5286f;
    }

    public final int j() {
        return this.f5289i;
    }

    public int k() {
        return this.f5288h;
    }
}
