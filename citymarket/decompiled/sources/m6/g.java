package m6;

import h2.n0;
import h2.u0;

/* loaded from: classes.dex */
public abstract class g extends k6.b {

    /* renamed from: a, reason: collision with root package name */
    private l f31122a;

    /* renamed from: b, reason: collision with root package name */
    protected u0 f31123b;

    /* renamed from: c, reason: collision with root package name */
    protected int f31124c;

    /* renamed from: d, reason: collision with root package name */
    protected b[] f31125d;

    /* renamed from: e, reason: collision with root package name */
    protected n6.a f31126e;

    /* renamed from: h, reason: collision with root package name */
    protected n0 f31129h;

    /* renamed from: i, reason: collision with root package name */
    protected n6.d f31130i;

    /* renamed from: f, reason: collision with root package name */
    protected h2.w f31127f = new h2.w();

    /* renamed from: g, reason: collision with root package name */
    protected h2.v f31128g = new h2.v();

    /* renamed from: j, reason: collision with root package name */
    protected Object[] f31131j = null;

    protected g(u0 u0Var, int i10) {
        this.f31123b = u0Var;
        this.f31124c = i10;
    }

    public void g(int i10, Object[] objArr) {
        this.f31131j = objArr;
    }

    @Override // k6.b
    public k6.c h() {
        if (this.f31122a == null) {
            this.f31122a = i().e();
        }
        n6.d dVar = (n6.d) this.f31122a.b(this.f31123b, this.f31124c, i().c(), i().g(), true);
        this.f31130i = dVar;
        return dVar;
    }

    protected n6.a j() {
        if (this.f31126e == null) {
            this.f31126e = h2.b.s(this.f31123b).j(this.f31124c, i().c());
        }
        return this.f31126e;
    }

    protected n6.a k() {
        if (this.f31126e == null) {
            this.f31126e = h2.b.s(this.f31123b).k(this.f31124c, i().c());
        }
        return this.f31126e;
    }

    public Object[] l() {
        return (Object[]) this.f31131j[0];
    }
}
