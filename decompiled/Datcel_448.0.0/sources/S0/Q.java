package S0;

import java.util.List;
import v0.C1353P;
import v0.C1372o;

/* loaded from: classes.dex */
public final class Q implements V0.r {

    /* renamed from: a, reason: collision with root package name */
    public final V0.r f5918a;

    /* renamed from: b, reason: collision with root package name */
    public final C1353P f5919b;

    public Q(V0.r rVar, C1353P c1353p) {
        this.f5918a = rVar;
        this.f5919b = c1353p;
    }

    @Override // V0.r
    public final void a(boolean z8) {
        this.f5918a.a(z8);
    }

    @Override // V0.r
    public final boolean b(int i9, long j9) {
        return this.f5918a.b(i9, j9);
    }

    @Override // V0.r
    public final C1372o c(int i9) {
        return this.f5919b.f16807d[this.f5918a.f(i9)];
    }

    @Override // V0.r
    public final void d() {
        this.f5918a.d();
    }

    @Override // V0.r
    public final void e() {
        this.f5918a.e();
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof Q)) {
            return this.f5919b.equals(((Q) obj).f5919b);
        }
        return false;
    }

    @Override // V0.r
    public final int f(int i9) {
        return this.f5918a.f(i9);
    }

    @Override // V0.r
    public final int g() {
        return this.f5918a.g();
    }

    @Override // V0.r
    public final C1353P h() {
        return this.f5919b;
    }

    public final int hashCode() {
        return this.f5919b.hashCode() + (this.f5918a.hashCode() * 31);
    }

    @Override // V0.r
    public final int i(C1372o c1372o) {
        return this.f5918a.u(this.f5919b.a(c1372o));
    }

    @Override // V0.r
    public final C1372o j() {
        return this.f5919b.f16807d[this.f5918a.g()];
    }

    @Override // V0.r
    public final int k() {
        return this.f5918a.k();
    }

    @Override // V0.r
    public final int l() {
        return this.f5918a.l();
    }

    @Override // V0.r
    public final int length() {
        return this.f5918a.length();
    }

    @Override // V0.r
    public final boolean m(int i9, long j9) {
        return this.f5918a.m(i9, j9);
    }

    @Override // V0.r
    public final void n(float f9) {
        this.f5918a.n(f9);
    }

    @Override // V0.r
    public final Object o() {
        return this.f5918a.o();
    }

    @Override // V0.r
    public final void p() {
        this.f5918a.p();
    }

    @Override // V0.r
    public final boolean q(long j9, T0.e eVar, List list) {
        return this.f5918a.q(j9, eVar, list);
    }

    @Override // V0.r
    public final void r(long j9, long j10, long j11, List list, T0.l[] lVarArr) {
        this.f5918a.r(j9, j10, j11, list, lVarArr);
    }

    @Override // V0.r
    public final void s() {
        this.f5918a.s();
    }

    @Override // V0.r
    public final int t(List list, long j9) {
        return this.f5918a.t(list, j9);
    }

    @Override // V0.r
    public final int u(int i9) {
        return this.f5918a.u(i9);
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Q) {
            return this.f5918a.equals(((Q) obj).f5918a);
        }
        return false;
    }
}
