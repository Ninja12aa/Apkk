package r6;

import h2.q0;
import h2.s0;
import h2.u;
import h2.u0;
import m6.x;
import s6.e;

/* loaded from: classes.dex */
public abstract class a implements q0 {

    /* renamed from: a, reason: collision with root package name */
    protected u0 f33440a;

    /* renamed from: b, reason: collision with root package name */
    protected e f33441b;

    /* renamed from: c, reason: collision with root package name */
    protected s0 f33442c;

    /* renamed from: d, reason: collision with root package name */
    protected int f33443d;

    /* renamed from: e, reason: collision with root package name */
    protected x f33444e;

    public a(int i10, u0 u0Var) {
        this.f33443d = -1;
        this.f33440a = u0Var;
        x xVar = (x) u.a(u0Var, i10);
        this.f33444e = xVar;
        this.f33443d = xVar.d();
        l(u0Var, this.f33444e);
        this.f33444e.g(true);
    }

    @Override // h2.q0
    public void b(int i10, Object[] objArr) {
    }

    public Object k(Object[] objArr, int i10) {
        return objArr[i10];
    }

    protected void l(u0 u0Var, x xVar) {
        this.f33442c = xVar.e();
        e eVar = (e) u0Var.j();
        this.f33441b = eVar;
        eVar.r(u0Var);
    }
}
