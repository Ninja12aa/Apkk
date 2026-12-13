package androidx.datastore.preferences.protobuf;

import c0.C0499j0;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: androidx.datastore.preferences.protobuf.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0378n extends android.support.v4.media.session.b {

    /* renamed from: j, reason: collision with root package name */
    public static final Logger f8988j = Logger.getLogger(C0378n.class.getName());

    /* renamed from: k, reason: collision with root package name */
    public static final boolean f8989k = k0.f8979e;

    /* renamed from: e, reason: collision with root package name */
    public G f8990e;

    /* renamed from: f, reason: collision with root package name */
    public final byte[] f8991f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8992g;

    /* renamed from: h, reason: collision with root package name */
    public int f8993h;

    /* renamed from: i, reason: collision with root package name */
    public final C0499j0 f8994i;

    public C0378n(C0499j0 c0499j0, int i9) {
        if (i9 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i9, 20);
        this.f8991f = new byte[max];
        this.f8992g = max;
        this.f8994i = c0499j0;
    }

    public static int J(int i9, AbstractC0373i abstractC0373i) {
        int L8 = L(i9);
        int size = abstractC0373i.size();
        return M(size) + size + L8;
    }

    public static int K(String str) {
        int length;
        try {
            length = n0.a(str);
        } catch (m0 unused) {
            length = str.getBytes(AbstractC0389z.f9030a).length;
        }
        return M(length) + length;
    }

    public static int L(int i9) {
        return M(i9 << 3);
    }

    public static int M(int i9) {
        return (352 - (Integer.numberOfLeadingZeros(i9) * 9)) >>> 6;
    }

    public static int N(long j9) {
        return (640 - (Long.numberOfLeadingZeros(j9) * 9)) >>> 6;
    }

    @Override // android.support.v4.media.session.b
    public final void D(byte[] bArr, int i9, int i10) {
        R(bArr, i9, i10);
    }

    public final void E(int i9) {
        int i10 = this.f8993h;
        int i11 = i10 + 1;
        this.f8993h = i11;
        byte[] bArr = this.f8991f;
        bArr[i10] = (byte) (i9 & 255);
        int i12 = i10 + 2;
        this.f8993h = i12;
        bArr[i11] = (byte) ((i9 >> 8) & 255);
        int i13 = i10 + 3;
        this.f8993h = i13;
        bArr[i12] = (byte) ((i9 >> 16) & 255);
        this.f8993h = i10 + 4;
        bArr[i13] = (byte) ((i9 >> 24) & 255);
    }

    public final void F(long j9) {
        int i9 = this.f8993h;
        int i10 = i9 + 1;
        this.f8993h = i10;
        byte[] bArr = this.f8991f;
        bArr[i9] = (byte) (j9 & 255);
        int i11 = i9 + 2;
        this.f8993h = i11;
        bArr[i10] = (byte) ((j9 >> 8) & 255);
        int i12 = i9 + 3;
        this.f8993h = i12;
        bArr[i11] = (byte) ((j9 >> 16) & 255);
        int i13 = i9 + 4;
        this.f8993h = i13;
        bArr[i12] = (byte) (255 & (j9 >> 24));
        int i14 = i9 + 5;
        this.f8993h = i14;
        bArr[i13] = (byte) (((int) (j9 >> 32)) & 255);
        int i15 = i9 + 6;
        this.f8993h = i15;
        bArr[i14] = (byte) (((int) (j9 >> 40)) & 255);
        int i16 = i9 + 7;
        this.f8993h = i16;
        bArr[i15] = (byte) (((int) (j9 >> 48)) & 255);
        this.f8993h = i9 + 8;
        bArr[i16] = (byte) (((int) (j9 >> 56)) & 255);
    }

    public final void G(int i9, int i10) {
        H((i9 << 3) | i10);
    }

    public final void H(int i9) {
        boolean z8 = f8989k;
        byte[] bArr = this.f8991f;
        if (z8) {
            while ((i9 & (-128)) != 0) {
                int i10 = this.f8993h;
                this.f8993h = i10 + 1;
                k0.j(bArr, i10, (byte) ((i9 | 128) & 255));
                i9 >>>= 7;
            }
            int i11 = this.f8993h;
            this.f8993h = i11 + 1;
            k0.j(bArr, i11, (byte) i9);
            return;
        }
        while ((i9 & (-128)) != 0) {
            int i12 = this.f8993h;
            this.f8993h = i12 + 1;
            bArr[i12] = (byte) ((i9 | 128) & 255);
            i9 >>>= 7;
        }
        int i13 = this.f8993h;
        this.f8993h = i13 + 1;
        bArr[i13] = (byte) i9;
    }

    public final void I(long j9) {
        boolean z8 = f8989k;
        byte[] bArr = this.f8991f;
        if (z8) {
            while ((j9 & (-128)) != 0) {
                int i9 = this.f8993h;
                this.f8993h = i9 + 1;
                k0.j(bArr, i9, (byte) ((((int) j9) | 128) & 255));
                j9 >>>= 7;
            }
            int i10 = this.f8993h;
            this.f8993h = i10 + 1;
            k0.j(bArr, i10, (byte) j9);
            return;
        }
        while ((j9 & (-128)) != 0) {
            int i11 = this.f8993h;
            this.f8993h = i11 + 1;
            bArr[i11] = (byte) ((((int) j9) | 128) & 255);
            j9 >>>= 7;
        }
        int i12 = this.f8993h;
        this.f8993h = i12 + 1;
        bArr[i12] = (byte) j9;
    }

    public final void O() {
        this.f8994i.write(this.f8991f, 0, this.f8993h);
        this.f8993h = 0;
    }

    public final void P(int i9) {
        if (this.f8992g - this.f8993h < i9) {
            O();
        }
    }

    public final void Q(byte b9) {
        if (this.f8993h == this.f8992g) {
            O();
        }
        int i9 = this.f8993h;
        this.f8993h = i9 + 1;
        this.f8991f[i9] = b9;
    }

    public final void R(byte[] bArr, int i9, int i10) {
        int i11 = this.f8993h;
        int i12 = this.f8992g;
        int i13 = i12 - i11;
        byte[] bArr2 = this.f8991f;
        if (i13 >= i10) {
            System.arraycopy(bArr, i9, bArr2, i11, i10);
            this.f8993h += i10;
            return;
        }
        System.arraycopy(bArr, i9, bArr2, i11, i13);
        int i14 = i9 + i13;
        int i15 = i10 - i13;
        this.f8993h = i12;
        O();
        if (i15 > i12) {
            this.f8994i.write(bArr, i14, i15);
        } else {
            System.arraycopy(bArr, i14, bArr2, 0, i15);
            this.f8993h = i15;
        }
    }

    public final void S(int i9, boolean z8) {
        P(11);
        G(i9, 0);
        byte b9 = z8 ? (byte) 1 : (byte) 0;
        int i10 = this.f8993h;
        this.f8993h = i10 + 1;
        this.f8991f[i10] = b9;
    }

    public final void T(int i9, AbstractC0373i abstractC0373i) {
        e0(i9, 2);
        U(abstractC0373i);
    }

    public final void U(AbstractC0373i abstractC0373i) {
        g0(abstractC0373i.size());
        C0372h c0372h = (C0372h) abstractC0373i;
        D(c0372h.f8954d, c0372h.z(), c0372h.size());
    }

    public final void V(int i9, int i10) {
        P(14);
        G(i9, 5);
        E(i10);
    }

    public final void W(int i9) {
        P(4);
        E(i9);
    }

    public final void X(int i9, long j9) {
        P(18);
        G(i9, 1);
        F(j9);
    }

    public final void Y(long j9) {
        P(8);
        F(j9);
    }

    public final void Z(int i9, int i10) {
        P(20);
        G(i9, 0);
        if (i10 >= 0) {
            H(i10);
        } else {
            I(i10);
        }
    }

    public final void a0(int i9) {
        if (i9 >= 0) {
            g0(i9);
        } else {
            i0(i9);
        }
    }

    public final void b0(int i9, AbstractC0365a abstractC0365a, X x8) {
        e0(i9, 2);
        g0(abstractC0365a.a(x8));
        x8.d(abstractC0365a, this.f8990e);
    }

    public final void c0(int i9, String str) {
        e0(i9, 2);
        d0(str);
    }

    public final void d0(String str) {
        try {
            int length = str.length() * 3;
            int M8 = M(length);
            int i9 = M8 + length;
            int i10 = this.f8992g;
            if (i9 > i10) {
                byte[] bArr = new byte[length];
                int d4 = n0.f8995a.d(str, bArr, 0, length);
                g0(d4);
                R(bArr, 0, d4);
                return;
            }
            if (i9 > i10 - this.f8993h) {
                O();
            }
            int M9 = M(str.length());
            int i11 = this.f8993h;
            byte[] bArr2 = this.f8991f;
            try {
                if (M9 == M8) {
                    int i12 = i11 + M9;
                    this.f8993h = i12;
                    int d7 = n0.f8995a.d(str, bArr2, i12, i10 - i12);
                    this.f8993h = i11;
                    H((d7 - i11) - M9);
                    this.f8993h = d7;
                } else {
                    int a2 = n0.a(str);
                    H(a2);
                    this.f8993h = n0.f8995a.d(str, bArr2, this.f8993h, a2);
                }
            } catch (m0 e9) {
                this.f8993h = i11;
                throw e9;
            } catch (ArrayIndexOutOfBoundsException e10) {
                throw new C0377m(e10);
            }
        } catch (m0 e11) {
            f8988j.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e11);
            byte[] bytes = str.getBytes(AbstractC0389z.f9030a);
            try {
                g0(bytes.length);
                D(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e12) {
                throw new C0377m(e12);
            }
        }
    }

    public final void e0(int i9, int i10) {
        g0((i9 << 3) | i10);
    }

    public final void f0(int i9, int i10) {
        P(20);
        G(i9, 0);
        H(i10);
    }

    public final void g0(int i9) {
        P(5);
        H(i9);
    }

    public final void h0(int i9, long j9) {
        P(20);
        G(i9, 0);
        I(j9);
    }

    public final void i0(long j9) {
        P(10);
        I(j9);
    }
}
