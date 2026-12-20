package com.google.android.gms.internal.measurement;

import java.io.InputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1805p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f18220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f18221b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C1822q1 f18222c;

    private AbstractC1805p1() {
    }

    public /* synthetic */ AbstractC1805p1(byte[] bArr) {
    }

    public static AbstractC1805p1 h(InputStream inputStream) {
        if (inputStream != null) {
            return new C1788o1(inputStream, 4096, null);
        }
        C1771n1 c1771n1 = new C1771n1(W1.f17788a, 0, 0, false, null);
        try {
            c1771n1.H(0);
            return c1771n1;
        } catch (C1603d2 e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract int A();

    public abstract int B();

    public abstract long C();

    public abstract int D();

    public abstract long E();

    public abstract int F();

    public abstract long G();

    public abstract int H(int i10);

    public abstract void a(int i10);

    public abstract int b();

    public abstract boolean c();

    public abstract int d();

    public abstract byte[] e(int i10);

    public abstract int f(int i10, int i11, byte[] bArr);

    public abstract void g(int i10);

    public final void i() {
        if (this.f18220a + this.f18221b >= 100) {
            throw new C1603d2("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
    }

    public final void j() {
        boolean zM;
        do {
            int iK = k();
            if (iK == 0) {
                return;
            }
            i();
            this.f18221b++;
            zM = m(iK);
            this.f18221b--;
        } while (zM);
    }

    public abstract int k();

    public abstract void l(int i10);

    public abstract boolean m(int i10);

    public abstract double n();

    public abstract float o();

    public abstract long p();

    public abstract long q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract boolean u();

    public abstract String v();

    public abstract String w();

    public abstract C1737l1 x();

    public abstract byte[] y();

    public abstract int z();
}
