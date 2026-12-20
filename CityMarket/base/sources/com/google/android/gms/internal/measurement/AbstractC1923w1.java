package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1923w1 extends AbstractC1653g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1940x1 f18438a;

    private AbstractC1923w1() {
        throw null;
    }

    public /* synthetic */ AbstractC1923w1(byte[] bArr) {
    }

    public final void b() {
        if (x() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (x() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    public abstract void c(int i10, int i11);

    public abstract void d(int i10, int i11);

    public abstract void e(int i10, int i11);

    public abstract void f(int i10, int i11);

    public abstract void g(int i10, long j10);

    public abstract void h(int i10, long j10);

    public abstract void i(int i10, boolean z10);

    public abstract void j(int i10, String str);

    public abstract void k(int i10, AbstractC1754m1 abstractC1754m1);

    public abstract void l(AbstractC1754m1 abstractC1754m1);

    public abstract void m(int i10, byte[] bArr);

    public abstract void n(int i10, InterfaceC1806p2 interfaceC1806p2);

    public abstract void o(int i10, AbstractC1754m1 abstractC1754m1);

    public abstract void p(InterfaceC1806p2 interfaceC1806p2);

    public abstract void q(byte b10);

    public abstract void r(int i10);

    public abstract void s(int i10);

    public abstract void t(int i10);

    public abstract void u(long j10);

    public abstract void v(long j10);

    public abstract void w(String str);

    public abstract int x();
}
