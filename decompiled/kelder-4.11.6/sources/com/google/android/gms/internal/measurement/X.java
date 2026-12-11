package com.google.android.gms.internal.measurement;

import java.io.InputStream;

/* loaded from: classes.dex */
public abstract class X {

    /* renamed from: S, reason: collision with root package name */
    public int f7180S;

    /* renamed from: T, reason: collision with root package name */
    public int f7181T;

    /* renamed from: U, reason: collision with root package name */
    public Object f7182U;

    public static X i(InputStream inputStream, int i5) {
        if (i5 <= 0) {
            throw new IllegalArgumentException("bufferSize must be > 0");
        }
        if (inputStream != null) {
            return new W(inputStream, i5);
        }
        V v3 = new V(AbstractC0938r0.f7526a);
        try {
            v3.b(0);
            return v3;
        } catch (C0974v0 e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public static int k(int i5) {
        return (i5 >>> 1) ^ (-(i5 & 1));
    }

    public static long l(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    public abstract byte[] A();

    public abstract int B();

    public abstract int C();

    public abstract int D();

    public abstract long E();

    public abstract int F();

    public abstract long G();

    public abstract int H();

    public abstract long I();

    public abstract int b(int i5);

    public abstract void c(int i5);

    public abstract int d();

    public abstract boolean e();

    public abstract int f();

    public abstract int g(byte[] bArr, int i5, int i6);

    public abstract void h(int i5);

    public void j() {
        int m6;
        do {
            m6 = m();
            if (m6 == 0) {
                return;
            }
            int i5 = this.f7180S;
            int i6 = this.f7181T;
            if (i5 + i6 >= 100) {
                throw new C0974v0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f7181T = i6 + 1;
            this.f7181T--;
        } while (o(m6));
    }

    public abstract int m();

    public abstract void n(int i5);

    public abstract boolean o(int i5);

    public abstract double p();

    public abstract float q();

    public abstract long r();

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract boolean w();

    public abstract String x();

    public abstract String y();

    public abstract T z();
}
