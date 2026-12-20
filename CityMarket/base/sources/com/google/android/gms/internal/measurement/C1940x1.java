package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1940x1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1923w1 f18465a;

    private C1940x1(AbstractC1923w1 abstractC1923w1) {
        this.f18465a = abstractC1923w1;
        abstractC1923w1.f18438a = this;
    }

    public static C1940x1 d(AbstractC1923w1 abstractC1923w1) {
        C1940x1 c1940x1 = abstractC1923w1.f18438a;
        return c1940x1 != null ? c1940x1 : new C1940x1(abstractC1923w1);
    }

    public final void a(int i10, List list) {
        boolean z10 = list instanceof InterfaceC1620e2;
        int i11 = 0;
        AbstractC1923w1 abstractC1923w1 = this.f18465a;
        if (!z10) {
            while (i11 < list.size()) {
                abstractC1923w1.j(i10, (String) list.get(i11));
                i11++;
            }
            return;
        }
        InterfaceC1620e2 interfaceC1620e2 = (InterfaceC1620e2) list;
        while (i11 < list.size()) {
            Object objZzc = interfaceC1620e2.zzc();
            if (objZzc instanceof String) {
                abstractC1923w1.j(i10, (String) objZzc);
            } else {
                abstractC1923w1.k(i10, (AbstractC1754m1) objZzc);
            }
            i11++;
        }
    }

    public final void b(int i10, List list) {
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f18465a.k(i10, (AbstractC1754m1) list.get(i11));
        }
    }

    public final void c(int i10, C1688i2 c1688i2, C1721k2 c1721k2) {
        for (Map.Entry entry : c1721k2.entrySet()) {
            AbstractC1923w1 abstractC1923w1 = this.f18465a;
            abstractC1923w1.c(i10, 2);
            abstractC1923w1.s(C1704j2.c(c1688i2, entry.getKey(), entry.getValue()));
            C1704j2.b(abstractC1923w1, c1688i2, entry.getKey(), entry.getValue());
        }
    }

    public final void e(int i10, int i11) {
        this.f18465a.f(i10, i11);
    }

    public final void f(int i10, long j10) {
        this.f18465a.g(i10, j10);
    }

    public final void g(int i10, long j10) {
        this.f18465a.h(i10, j10);
    }

    public final void h(int i10, float f10) {
        this.f18465a.f(i10, Float.floatToRawIntBits(f10));
    }

    public final void i(int i10, double d10) {
        this.f18465a.h(i10, Double.doubleToRawLongBits(d10));
    }

    public final void j(int i10, int i11) {
        this.f18465a.d(i10, i11);
    }

    public final void k(int i10, long j10) {
        this.f18465a.g(i10, j10);
    }

    public final void l(int i10, int i11) {
        this.f18465a.d(i10, i11);
    }

    public final void m(int i10, long j10) {
        this.f18465a.h(i10, j10);
    }

    public final void n(int i10, int i11) {
        this.f18465a.f(i10, i11);
    }

    public final void o(int i10, boolean z10) {
        this.f18465a.i(i10, z10);
    }

    public final void p(int i10, AbstractC1754m1 abstractC1754m1) {
        this.f18465a.k(i10, abstractC1754m1);
    }

    public final void q(int i10, int i11) {
        this.f18465a.e(i10, i11);
    }

    public final void r(int i10, int i11) {
        this.f18465a.e(i10, (i11 >> 31) ^ (i11 + i11));
    }

    public final void s(int i10, long j10) {
        this.f18465a.g(i10, (j10 >> 63) ^ (j10 + j10));
    }

    public final void t(int i10, Object obj, C2 c10) {
        Z0 z10 = (Z0) obj;
        AbstractC1923w1 abstractC1923w1 = this.f18465a;
        abstractC1923w1.c(i10, 2);
        abstractC1923w1.s(z10.e(c10));
        c10.g(z10, this);
    }

    public final void u(int i10, Object obj, C2 c10) {
        AbstractC1923w1 abstractC1923w1 = this.f18465a;
        abstractC1923w1.c(i10, 3);
        c10.g((Z0) obj, this);
        abstractC1923w1.c(i10, 4);
    }
}
