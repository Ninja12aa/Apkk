package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1451m implements Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1450l f14785a;

    private C1451m(AbstractC1450l abstractC1450l) {
        C1463z.a(abstractC1450l, "output");
        this.f14785a = abstractC1450l;
        abstractC1450l.f14776a = this;
    }

    public static C1451m a(AbstractC1450l abstractC1450l) {
        C1451m c1451m = abstractC1450l.f14776a;
        return c1451m != null ? c1451m : new C1451m(abstractC1450l);
    }

    public final void b(int i10, boolean z10) {
        this.f14785a.C(i10, z10);
    }

    public final void c(int i10, AbstractC1447i abstractC1447i) {
        this.f14785a.E(i10, abstractC1447i);
    }

    public final void d(int i10, double d10) {
        AbstractC1450l abstractC1450l = this.f14785a;
        abstractC1450l.getClass();
        abstractC1450l.I(i10, Double.doubleToRawLongBits(d10));
    }

    public final void e(int i10, int i11) {
        this.f14785a.K(i10, i11);
    }

    public final void f(int i10, int i11) {
        this.f14785a.G(i10, i11);
    }

    public final void g(int i10, long j10) {
        this.f14785a.I(i10, j10);
    }

    public final void h(int i10, float f10) {
        AbstractC1450l abstractC1450l = this.f14785a;
        abstractC1450l.getClass();
        abstractC1450l.G(i10, Float.floatToRawIntBits(f10));
    }

    public final void i(int i10, Object obj, f0 f0Var) {
        AbstractC1450l abstractC1450l = this.f14785a;
        abstractC1450l.S(i10, 3);
        f0Var.g((Q) obj, abstractC1450l.f14776a);
        abstractC1450l.S(i10, 4);
    }

    public final void j(int i10, int i11) {
        this.f14785a.K(i10, i11);
    }

    public final void k(int i10, long j10) {
        this.f14785a.V(i10, j10);
    }

    public final void l(int i10, Object obj, f0 f0Var) {
        this.f14785a.M(i10, (Q) obj, f0Var);
    }

    public final void m(int i10, Object obj) {
        boolean z10 = obj instanceof AbstractC1447i;
        AbstractC1450l abstractC1450l = this.f14785a;
        if (z10) {
            abstractC1450l.P(i10, (AbstractC1447i) obj);
        } else {
            abstractC1450l.O(i10, (Q) obj);
        }
    }

    public final void n(int i10, int i11) {
        this.f14785a.G(i10, i11);
    }

    public final void o(int i10, long j10) {
        this.f14785a.I(i10, j10);
    }

    public final void p(int i10, int i11) {
        this.f14785a.T(i10, (i11 >> 31) ^ (i11 << 1));
    }

    public final void q(int i10, long j10) {
        this.f14785a.V(i10, (j10 >> 63) ^ (j10 << 1));
    }

    public final void r(int i10, int i11) {
        this.f14785a.T(i10, i11);
    }

    public final void s(int i10, long j10) {
        this.f14785a.V(i10, j10);
    }
}
