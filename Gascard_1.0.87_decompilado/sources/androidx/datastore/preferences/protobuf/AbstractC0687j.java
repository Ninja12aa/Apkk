package androidx.datastore.preferences.protobuf;

import O2.AbstractC0401y7;
import com.google.crypto.tink.shaded.protobuf.C0879g;
import com.google.crypto.tink.shaded.protobuf.C0881i;
import g3.AbstractC1006a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0687j {

    /* renamed from: a, reason: collision with root package name */
    public int f5928a;

    /* renamed from: b, reason: collision with root package name */
    public Object f5929b;

    public static int d(int i6) {
        return (-(i6 & 1)) ^ (i6 >>> 1);
    }

    public static long e(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    public static C0881i h(byte[] bArr, int i6, int i7, boolean z3) {
        C0881i c0881i = new C0881i(bArr, i6, i7, z3);
        try {
            c0881i.l(i7);
            return c0881i;
        } catch (com.google.crypto.tink.shaded.protobuf.G e5) {
            throw new IllegalArgumentException(e5);
        }
    }

    public abstract String A();

    public abstract String B();

    public abstract int C();

    public abstract int D();

    public abstract long E();

    public abstract boolean F(int i6);

    public void G() {
        int C6;
        do {
            C6 = C();
            if (C6 != 0) {
                int i6 = this.f5928a;
                if (i6 < 100) {
                    this.f5928a = i6 + 1;
                    this.f5928a--;
                } else {
                    throw new IOException("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
                }
            } else {
                return;
            }
        } while (F(C6));
    }

    public ByteBuffer a(byte[] bArr, int i6) {
        int[] c6 = c(AbstractC1006a.c(bArr), i6);
        int[] iArr = (int[]) c6.clone();
        AbstractC1006a.b(iArr);
        for (int i7 = 0; i7 < c6.length; i7++) {
            c6[i7] = c6[i7] + iArr[i7];
        }
        ByteBuffer order = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(c6, 0, 16);
        return order;
    }

    public abstract void b(int i6);

    public abstract int[] c(int[] iArr, int i6);

    public abstract int f();

    public abstract boolean g();

    public abstract int i();

    public abstract void j(int i6);

    public void k(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (bArr.length == i()) {
            int remaining = byteBuffer2.remaining();
            int i6 = remaining / 64;
            int i7 = i6 + 1;
            for (int i8 = 0; i8 < i7; i8++) {
                ByteBuffer a6 = a(bArr, this.f5928a + i8);
                if (i8 == i6) {
                    AbstractC0401y7.b(byteBuffer, byteBuffer2, a6, remaining % 64);
                } else {
                    AbstractC0401y7.b(byteBuffer, byteBuffer2, a6, 64);
                }
            }
            return;
        }
        throw new GeneralSecurityException("The nonce length (in bytes) must be " + i());
    }

    public abstract int l(int i6);

    public abstract boolean m();

    public abstract C0684g n();

    public abstract C0879g o();

    public abstract double p();

    public abstract int q();

    public abstract int r();

    public abstract long s();

    public abstract float t();

    public abstract int u();

    public abstract long v();

    public abstract int w();

    public abstract long x();

    public abstract int y();

    public abstract long z();
}
