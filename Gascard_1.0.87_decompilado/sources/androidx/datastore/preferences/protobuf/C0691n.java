package androidx.datastore.preferences.protobuf;

import O2.AbstractC0181c6;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0691n extends AbstractC0181c6 {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f5942f = Logger.getLogger(C0691n.class.getName());

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f5943g = p0.f5957e;

    /* renamed from: a, reason: collision with root package name */
    public K f5944a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f5945b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5946c;

    /* renamed from: d, reason: collision with root package name */
    public int f5947d;

    /* renamed from: e, reason: collision with root package name */
    public final s0.Z f5948e;

    public C0691n(s0.Z z3, int i6) {
        if (i6 >= 0) {
            int max = Math.max(i6, 20);
            this.f5945b = new byte[max];
            this.f5946c = max;
            this.f5948e = z3;
            return;
        }
        throw new IllegalArgumentException("bufferSize must be >= 0");
    }

    public static int g(int i6, C0684g c0684g) {
        int i7 = i(i6);
        int size = c0684g.size();
        return j(size) + size + i7;
    }

    public static int h(String str) {
        int length;
        try {
            length = s0.a(str);
        } catch (r0 unused) {
            length = str.getBytes(D.f5836a).length;
        }
        return j(length) + length;
    }

    public static int i(int i6) {
        return j(i6 << 3);
    }

    public static int j(int i6) {
        return (352 - (Integer.numberOfLeadingZeros(i6) * 9)) >>> 6;
    }

    public static int k(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void A(String str) {
        try {
            int length = str.length() * 3;
            int j = j(length);
            int i6 = j + length;
            int i7 = this.f5946c;
            if (i6 > i7) {
                byte[] bArr = new byte[length];
                int b6 = s0.f5965a.b(str, bArr, 0, length);
                D(b6);
                o(bArr, 0, b6);
                return;
            }
            if (i6 > i7 - this.f5947d) {
                l();
            }
            int j6 = j(str.length());
            int i8 = this.f5947d;
            byte[] bArr2 = this.f5945b;
            try {
                try {
                    if (j6 == j) {
                        int i9 = i8 + j6;
                        this.f5947d = i9;
                        int b7 = s0.f5965a.b(str, bArr2, i9, i7 - i9);
                        this.f5947d = i8;
                        e((b7 - i8) - j6);
                        this.f5947d = b7;
                    } else {
                        int a6 = s0.a(str);
                        e(a6);
                        this.f5947d = s0.f5965a.b(str, bArr2, this.f5947d, a6);
                    }
                } catch (r0 e5) {
                    this.f5947d = i8;
                    throw e5;
                }
            } catch (ArrayIndexOutOfBoundsException e6) {
                throw new C0690m(e6);
            }
        } catch (r0 e7) {
            f5942f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e7);
            byte[] bytes = str.getBytes(D.f5836a);
            try {
                D(bytes.length);
                a(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e8) {
                throw new C0690m(e8);
            }
        }
    }

    public final void B(int i6, int i7) {
        D((i6 << 3) | i7);
    }

    public final void C(int i6, int i7) {
        m(20);
        d(i6, 0);
        e(i7);
    }

    public final void D(int i6) {
        m(5);
        e(i6);
    }

    public final void E(long j, int i6) {
        m(20);
        d(i6, 0);
        f(j);
    }

    public final void F(long j) {
        m(10);
        f(j);
    }

    @Override // O2.AbstractC0181c6
    public final void a(byte[] bArr, int i6, int i7) {
        o(bArr, i6, i7);
    }

    public final void b(int i6) {
        int i7 = this.f5947d;
        int i8 = i7 + 1;
        this.f5947d = i8;
        byte[] bArr = this.f5945b;
        bArr[i7] = (byte) (i6 & 255);
        int i9 = i7 + 2;
        this.f5947d = i9;
        bArr[i8] = (byte) ((i6 >> 8) & 255);
        int i10 = i7 + 3;
        this.f5947d = i10;
        bArr[i9] = (byte) ((i6 >> 16) & 255);
        this.f5947d = i7 + 4;
        bArr[i10] = (byte) ((i6 >> 24) & 255);
    }

    public final void c(long j) {
        int i6 = this.f5947d;
        int i7 = i6 + 1;
        this.f5947d = i7;
        byte[] bArr = this.f5945b;
        bArr[i6] = (byte) (j & 255);
        int i8 = i6 + 2;
        this.f5947d = i8;
        bArr[i7] = (byte) ((j >> 8) & 255);
        int i9 = i6 + 3;
        this.f5947d = i9;
        bArr[i8] = (byte) ((j >> 16) & 255);
        int i10 = i6 + 4;
        this.f5947d = i10;
        bArr[i9] = (byte) (255 & (j >> 24));
        int i11 = i6 + 5;
        this.f5947d = i11;
        bArr[i10] = (byte) (((int) (j >> 32)) & 255);
        int i12 = i6 + 6;
        this.f5947d = i12;
        bArr[i11] = (byte) (((int) (j >> 40)) & 255);
        int i13 = i6 + 7;
        this.f5947d = i13;
        bArr[i12] = (byte) (((int) (j >> 48)) & 255);
        this.f5947d = i6 + 8;
        bArr[i13] = (byte) (((int) (j >> 56)) & 255);
    }

    public final void d(int i6, int i7) {
        e((i6 << 3) | i7);
    }

    public final void e(int i6) {
        boolean z3 = f5943g;
        byte[] bArr = this.f5945b;
        if (z3) {
            while ((i6 & (-128)) != 0) {
                int i7 = this.f5947d;
                this.f5947d = i7 + 1;
                p0.j(bArr, i7, (byte) ((i6 | RecognitionOptions.ITF) & 255));
                i6 >>>= 7;
            }
            int i8 = this.f5947d;
            this.f5947d = i8 + 1;
            p0.j(bArr, i8, (byte) i6);
            return;
        }
        while ((i6 & (-128)) != 0) {
            int i9 = this.f5947d;
            this.f5947d = i9 + 1;
            bArr[i9] = (byte) ((i6 | RecognitionOptions.ITF) & 255);
            i6 >>>= 7;
        }
        int i10 = this.f5947d;
        this.f5947d = i10 + 1;
        bArr[i10] = (byte) i6;
    }

    public final void f(long j) {
        boolean z3 = f5943g;
        byte[] bArr = this.f5945b;
        if (z3) {
            while ((j & (-128)) != 0) {
                int i6 = this.f5947d;
                this.f5947d = i6 + 1;
                p0.j(bArr, i6, (byte) ((((int) j) | RecognitionOptions.ITF) & 255));
                j >>>= 7;
            }
            int i7 = this.f5947d;
            this.f5947d = i7 + 1;
            p0.j(bArr, i7, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i8 = this.f5947d;
            this.f5947d = i8 + 1;
            bArr[i8] = (byte) ((((int) j) | RecognitionOptions.ITF) & 255);
            j >>>= 7;
        }
        int i9 = this.f5947d;
        this.f5947d = i9 + 1;
        bArr[i9] = (byte) j;
    }

    public final void l() {
        this.f5948e.write(this.f5945b, 0, this.f5947d);
        this.f5947d = 0;
    }

    public final void m(int i6) {
        if (this.f5946c - this.f5947d < i6) {
            l();
        }
    }

    public final void n(byte b6) {
        if (this.f5947d == this.f5946c) {
            l();
        }
        int i6 = this.f5947d;
        this.f5947d = i6 + 1;
        this.f5945b[i6] = b6;
    }

    public final void o(byte[] bArr, int i6, int i7) {
        int i8 = this.f5947d;
        int i9 = this.f5946c;
        int i10 = i9 - i8;
        byte[] bArr2 = this.f5945b;
        if (i10 >= i7) {
            System.arraycopy(bArr, i6, bArr2, i8, i7);
            this.f5947d += i7;
            return;
        }
        System.arraycopy(bArr, i6, bArr2, i8, i10);
        int i11 = i6 + i10;
        int i12 = i7 - i10;
        this.f5947d = i9;
        l();
        if (i12 <= i9) {
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            this.f5947d = i12;
        } else {
            this.f5948e.write(bArr, i11, i12);
        }
    }

    public final void p(int i6, boolean z3) {
        m(11);
        d(i6, 0);
        byte b6 = z3 ? (byte) 1 : (byte) 0;
        int i7 = this.f5947d;
        this.f5947d = i7 + 1;
        this.f5945b[i7] = b6;
    }

    public final void q(int i6, C0684g c0684g) {
        B(i6, 2);
        r(c0684g);
    }

    public final void r(C0684g c0684g) {
        D(c0684g.size());
        a(c0684g.f5908L, c0684g.h(), c0684g.size());
    }

    public final void s(int i6, int i7) {
        m(14);
        d(i6, 5);
        b(i7);
    }

    public final void t(int i6) {
        m(4);
        b(i6);
    }

    public final void u(long j, int i6) {
        m(18);
        d(i6, 1);
        c(j);
    }

    public final void v(long j) {
        m(8);
        c(j);
    }

    public final void w(int i6, int i7) {
        m(20);
        d(i6, 0);
        if (i7 >= 0) {
            e(i7);
        } else {
            f(i7);
        }
    }

    public final void x(int i6) {
        if (i6 >= 0) {
            D(i6);
        } else {
            F(i6);
        }
    }

    public final void y(int i6, AbstractC0678a abstractC0678a, c0 c0Var) {
        B(i6, 2);
        D(abstractC0678a.a(c0Var));
        c0Var.e(abstractC0678a, this.f5944a);
    }

    public final void z(int i6, String str) {
        B(i6, 2);
        A(str);
    }
}
