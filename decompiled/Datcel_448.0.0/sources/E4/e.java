package E4;

import androidx.datastore.preferences.protobuf.B;
import androidx.datastore.preferences.protobuf.C0372h;
import com.google.crypto.tink.shaded.protobuf.C0592h;
import com.google.crypto.tink.shaded.protobuf.C0594j;
import com.google.crypto.tink.shaded.protobuf.D;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.GeneralSecurityException;
import u2.i;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public int f2059a;

    /* renamed from: b, reason: collision with root package name */
    public Object f2060b;

    public static int d(int i9) {
        return (-(i9 & 1)) ^ (i9 >>> 1);
    }

    public static long e(long j9) {
        return (-(j9 & 1)) ^ (j9 >>> 1);
    }

    public static C0594j h(byte[] bArr, int i9, int i10, boolean z8) {
        C0594j c0594j = new C0594j(bArr, i9, i10, z8);
        try {
            c0594j.l(i10);
            return c0594j;
        } catch (D e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public abstract String A();

    public abstract String B();

    public abstract int C();

    public abstract int D();

    public abstract long E();

    public abstract boolean F(int i9);

    public void G() {
        int C8;
        do {
            C8 = C();
            if (C8 == 0) {
                return;
            }
            int i9 = this.f2059a;
            if (i9 >= 100) {
                throw new B("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f2059a = i9 + 1;
            this.f2059a--;
        } while (F(C8));
    }

    public ByteBuffer a(byte[] bArr, int i9) {
        int[] c3 = c(a.c(bArr), i9);
        int[] iArr = (int[]) c3.clone();
        a.b(iArr);
        for (int i10 = 0; i10 < c3.length; i10++) {
            c3[i10] = c3[i10] + iArr[i10];
        }
        ByteBuffer order = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(c3, 0, 16);
        return order;
    }

    public abstract void b(int i9);

    public abstract int[] c(int[] iArr, int i9);

    public abstract int f();

    public abstract boolean g();

    public abstract int i();

    public abstract void j(int i9);

    public void k(byte[] bArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        if (bArr.length != i()) {
            throw new GeneralSecurityException("The nonce length (in bytes) must be " + i());
        }
        int remaining = byteBuffer2.remaining();
        int i9 = remaining / 64;
        int i10 = i9 + 1;
        for (int i11 = 0; i11 < i10; i11++) {
            ByteBuffer a2 = a(bArr, this.f2059a + i11);
            if (i11 == i9) {
                i.E(byteBuffer, byteBuffer2, a2, remaining % 64);
            } else {
                i.E(byteBuffer, byteBuffer2, a2, 64);
            }
        }
    }

    public abstract int l(int i9);

    public abstract boolean m();

    public abstract C0372h n();

    public abstract C0592h o();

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
