package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedOutputStreamWriter.java */
/* JADX INFO: loaded from: classes.dex */
public final class C2420m implements Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2419l f21351a;

    private C2420m(AbstractC2419l abstractC2419l) {
        C2432z.a(abstractC2419l, "output");
        this.f21351a = abstractC2419l;
        abstractC2419l.f21347a = this;
    }

    public static C2420m a(AbstractC2419l abstractC2419l) {
        C2420m c2420m = abstractC2419l.f21347a;
        return c2420m != null ? c2420m : new C2420m(abstractC2419l);
    }

    public final void b(int i10, boolean z10) {
        this.f21351a.A(i10, z10);
    }

    public final void c(int i10, AbstractC2416i abstractC2416i) {
        this.f21351a.C(i10, abstractC2416i);
    }

    public final void d(int i10, double d10) {
        AbstractC2419l abstractC2419l = this.f21351a;
        abstractC2419l.getClass();
        abstractC2419l.G(i10, Double.doubleToRawLongBits(d10));
    }

    public final void e(int i10, int i11) {
        this.f21351a.I(i10, i11);
    }

    public final void f(int i10, int i11) {
        this.f21351a.E(i10, i11);
    }

    public final void g(int i10, long j10) {
        this.f21351a.G(i10, j10);
    }

    public final void h(int i10, float f10) {
        AbstractC2419l abstractC2419l = this.f21351a;
        abstractC2419l.getClass();
        abstractC2419l.E(i10, Float.floatToRawIntBits(f10));
    }

    public final void i(int i10, Object obj, e0 e0Var) {
        AbstractC2419l abstractC2419l = this.f21351a;
        abstractC2419l.P(i10, 3);
        e0Var.g((Q) obj, abstractC2419l.f21347a);
        abstractC2419l.P(i10, 4);
    }

    public final void j(int i10, int i11) {
        this.f21351a.I(i10, i11);
    }

    public final void k(int i10, long j10) {
        this.f21351a.S(i10, j10);
    }

    public final void l(int i10, Object obj, e0 e0Var) {
        AbstractC2408a abstractC2408a = (AbstractC2408a) obj;
        AbstractC2419l abstractC2419l = this.f21351a;
        abstractC2419l.P(i10, 2);
        abstractC2419l.R(abstractC2408a.k(e0Var));
        e0Var.g(abstractC2408a, this);
    }

    public final void m(int i10, Object obj) {
        boolean z10 = obj instanceof AbstractC2416i;
        AbstractC2419l abstractC2419l = this.f21351a;
        if (z10) {
            abstractC2419l.M(i10, (AbstractC2416i) obj);
        } else {
            abstractC2419l.L(i10, (Q) obj);
        }
    }

    public final void n(int i10, int i11) {
        this.f21351a.E(i10, i11);
    }

    public final void o(int i10, long j10) {
        this.f21351a.G(i10, j10);
    }

    public final void p(int i10, int i11) {
        this.f21351a.Q(i10, (i11 >> 31) ^ (i11 << 1));
    }

    public final void q(int i10, long j10) {
        this.f21351a.S(i10, (j10 >> 63) ^ (j10 << 1));
    }

    public final void r(int i10, int i11) {
        this.f21351a.Q(i10, i11);
    }

    public final void s(int i10, long j10) {
        this.f21351a.S(i10, j10);
    }
}
