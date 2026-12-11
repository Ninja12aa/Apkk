package com.google.protobuf;

import androidx.datastore.preferences.protobuf.C0630m;
import java.io.InputStream;

/* renamed from: com.google.protobuf.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1244o {

    /* renamed from: a, reason: collision with root package name */
    public int f8385a;

    /* renamed from: b, reason: collision with root package name */
    public C0630m f8386b;

    public static int b(int i5) {
        return (-(i5 & 1)) ^ (i5 >>> 1);
    }

    public static long c(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static C1238l f(byte[] bArr, int i5, int i6, boolean z2) {
        C1238l c1238l = new C1238l(bArr, i5, i6, z2);
        try {
            c1238l.i(i6);
            return c1238l;
        } catch (X e6) {
            throw new IllegalArgumentException(e6);
        }
    }

    public static AbstractC1244o g(InputStream inputStream) {
        if (inputStream != null) {
            return new C1240m(inputStream);
        }
        byte[] bArr = V.f8301b;
        return f(bArr, 0, bArr.length, false);
    }

    public static int s(InputStream inputStream, int i5) {
        if ((i5 & 128) == 0) {
            return i5;
        }
        int i6 = i5 & 127;
        int i7 = 7;
        while (i7 < 32) {
            int read = inputStream.read();
            if (read == -1) {
                throw X.g();
            }
            i6 |= (read & 127) << i7;
            if ((read & 128) == 0) {
                return i6;
            }
            i7 += 7;
        }
        while (i7 < 64) {
            int read2 = inputStream.read();
            if (read2 == -1) {
                throw X.g();
            }
            if ((read2 & 128) == 0) {
                return i6;
            }
            i7 += 7;
        }
        throw X.d();
    }

    public abstract int A();

    public abstract long B();

    public abstract boolean C(int i5);

    public final void D() {
        int z2;
        do {
            z2 = z();
            if (z2 == 0) {
                return;
            }
            int i5 = this.f8385a;
            if (i5 >= 100) {
                throw new X("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f8385a = i5 + 1;
            this.f8385a--;
        } while (C(z2));
    }

    public abstract void a(int i5);

    public abstract int d();

    public abstract boolean e();

    public abstract void h(int i5);

    public abstract int i(int i5);

    public abstract boolean j();

    public abstract C1234j k();

    public abstract double l();

    public abstract int m();

    public abstract int n();

    public abstract long o();

    public abstract float p();

    public abstract int q();

    public abstract long r();

    public abstract int t();

    public abstract long u();

    public abstract int v();

    public abstract long w();

    public abstract String x();

    public abstract String y();

    public abstract int z();
}
