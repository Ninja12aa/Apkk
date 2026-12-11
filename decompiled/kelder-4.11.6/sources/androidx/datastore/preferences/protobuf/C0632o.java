package androidx.datastore.preferences.protobuf;

import C0.D0;
import X2.L3;
import com.google.firebase.perf.util.Constants;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: androidx.datastore.preferences.protobuf.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0632o extends L3 {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f5771f = Logger.getLogger(C0632o.class.getName());

    /* renamed from: g, reason: collision with root package name */
    public static final boolean f5772g = l0.f5762e;

    /* renamed from: a, reason: collision with root package name */
    public H f5773a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f5774b;

    /* renamed from: c, reason: collision with root package name */
    public final int f5775c;

    /* renamed from: d, reason: collision with root package name */
    public int f5776d;

    /* renamed from: e, reason: collision with root package name */
    public final D0 f5777e;

    public C0632o(D0 d02, int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        int max = Math.max(i5, 20);
        this.f5774b = new byte[max];
        this.f5775c = max;
        this.f5777e = d02;
    }

    public static int g(int i5, AbstractC0626i abstractC0626i) {
        int i6 = i(i5);
        int size = abstractC0626i.size();
        return j(size) + size + i6;
    }

    public static int h(String str) {
        int length;
        try {
            length = o0.a(str);
        } catch (n0 unused) {
            length = str.getBytes(A.f5644a).length;
        }
        return j(length) + length;
    }

    public static int i(int i5) {
        return j(i5 << 3);
    }

    public static int j(int i5) {
        return (352 - (Integer.numberOfLeadingZeros(i5) * 9)) >>> 6;
    }

    public static int k(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void A(String str) {
        try {
            int length = str.length() * 3;
            int j = j(length);
            int i5 = j + length;
            int i6 = this.f5775c;
            if (i5 > i6) {
                byte[] bArr = new byte[length];
                int b2 = o0.f5778a.b(str, bArr, 0, length);
                D(b2);
                o(bArr, 0, b2);
                return;
            }
            if (i5 > i6 - this.f5776d) {
                l();
            }
            int j6 = j(str.length());
            int i7 = this.f5776d;
            byte[] bArr2 = this.f5774b;
            try {
                if (j6 == j) {
                    int i8 = i7 + j6;
                    this.f5776d = i8;
                    int b4 = o0.f5778a.b(str, bArr2, i8, i6 - i8);
                    this.f5776d = i7;
                    e((b4 - i7) - j6);
                    this.f5776d = b4;
                } else {
                    int a3 = o0.a(str);
                    e(a3);
                    this.f5776d = o0.f5778a.b(str, bArr2, this.f5776d, a3);
                }
            } catch (n0 e6) {
                this.f5776d = i7;
                throw e6;
            } catch (ArrayIndexOutOfBoundsException e7) {
                throw new C0631n(e7);
            }
        } catch (n0 e8) {
            f5771f.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e8);
            byte[] bytes = str.getBytes(A.f5644a);
            try {
                D(bytes.length);
                a(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e9) {
                throw new C0631n(e9);
            }
        }
    }

    public final void B(int i5, int i6) {
        D((i5 << 3) | i6);
    }

    public final void C(int i5, int i6) {
        m(20);
        d(i5, 0);
        e(i6);
    }

    public final void D(int i5) {
        m(5);
        e(i5);
    }

    public final void E(int i5, long j) {
        m(20);
        d(i5, 0);
        f(j);
    }

    public final void F(long j) {
        m(10);
        f(j);
    }

    @Override // X2.L3
    public final void a(byte[] bArr, int i5, int i6) {
        o(bArr, i5, i6);
    }

    public final void b(int i5) {
        int i6 = this.f5776d;
        int i7 = i6 + 1;
        this.f5776d = i7;
        byte b2 = (byte) (i5 & Constants.MAX_HOST_LENGTH);
        byte[] bArr = this.f5774b;
        bArr[i6] = b2;
        int i8 = i6 + 2;
        this.f5776d = i8;
        bArr[i7] = (byte) ((i5 >> 8) & Constants.MAX_HOST_LENGTH);
        int i9 = i6 + 3;
        this.f5776d = i9;
        bArr[i8] = (byte) ((i5 >> 16) & Constants.MAX_HOST_LENGTH);
        this.f5776d = i6 + 4;
        bArr[i9] = (byte) ((i5 >> 24) & Constants.MAX_HOST_LENGTH);
    }

    public final void c(long j) {
        int i5 = this.f5776d;
        int i6 = i5 + 1;
        this.f5776d = i6;
        byte[] bArr = this.f5774b;
        bArr[i5] = (byte) (j & 255);
        int i7 = i5 + 2;
        this.f5776d = i7;
        bArr[i6] = (byte) ((j >> 8) & 255);
        int i8 = i5 + 3;
        this.f5776d = i8;
        bArr[i7] = (byte) ((j >> 16) & 255);
        int i9 = i5 + 4;
        this.f5776d = i9;
        bArr[i8] = (byte) (255 & (j >> 24));
        int i10 = i5 + 5;
        this.f5776d = i10;
        bArr[i9] = (byte) (((int) (j >> 32)) & Constants.MAX_HOST_LENGTH);
        int i11 = i5 + 6;
        this.f5776d = i11;
        bArr[i10] = (byte) (((int) (j >> 40)) & Constants.MAX_HOST_LENGTH);
        int i12 = i5 + 7;
        this.f5776d = i12;
        bArr[i11] = (byte) (((int) (j >> 48)) & Constants.MAX_HOST_LENGTH);
        this.f5776d = i5 + 8;
        bArr[i12] = (byte) (((int) (j >> 56)) & Constants.MAX_HOST_LENGTH);
    }

    public final void d(int i5, int i6) {
        e((i5 << 3) | i6);
    }

    public final void e(int i5) {
        boolean z2 = f5772g;
        byte[] bArr = this.f5774b;
        if (z2) {
            while ((i5 & (-128)) != 0) {
                int i6 = this.f5776d;
                this.f5776d = i6 + 1;
                l0.j(bArr, i6, (byte) ((i5 | 128) & Constants.MAX_HOST_LENGTH));
                i5 >>>= 7;
            }
            int i7 = this.f5776d;
            this.f5776d = i7 + 1;
            l0.j(bArr, i7, (byte) i5);
            return;
        }
        while ((i5 & (-128)) != 0) {
            int i8 = this.f5776d;
            this.f5776d = i8 + 1;
            bArr[i8] = (byte) ((i5 | 128) & Constants.MAX_HOST_LENGTH);
            i5 >>>= 7;
        }
        int i9 = this.f5776d;
        this.f5776d = i9 + 1;
        bArr[i9] = (byte) i5;
    }

    public final void f(long j) {
        boolean z2 = f5772g;
        byte[] bArr = this.f5774b;
        if (z2) {
            while ((j & (-128)) != 0) {
                int i5 = this.f5776d;
                this.f5776d = i5 + 1;
                l0.j(bArr, i5, (byte) ((((int) j) | 128) & Constants.MAX_HOST_LENGTH));
                j >>>= 7;
            }
            int i6 = this.f5776d;
            this.f5776d = i6 + 1;
            l0.j(bArr, i6, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            int i7 = this.f5776d;
            this.f5776d = i7 + 1;
            bArr[i7] = (byte) ((((int) j) | 128) & Constants.MAX_HOST_LENGTH);
            j >>>= 7;
        }
        int i8 = this.f5776d;
        this.f5776d = i8 + 1;
        bArr[i8] = (byte) j;
    }

    public final void l() {
        this.f5777e.write(this.f5774b, 0, this.f5776d);
        this.f5776d = 0;
    }

    public final void m(int i5) {
        if (this.f5775c - this.f5776d < i5) {
            l();
        }
    }

    public final void n(byte b2) {
        if (this.f5776d == this.f5775c) {
            l();
        }
        int i5 = this.f5776d;
        this.f5776d = i5 + 1;
        this.f5774b[i5] = b2;
    }

    public final void o(byte[] bArr, int i5, int i6) {
        int i7 = this.f5776d;
        int i8 = this.f5775c;
        int i9 = i8 - i7;
        byte[] bArr2 = this.f5774b;
        if (i9 >= i6) {
            System.arraycopy(bArr, i5, bArr2, i7, i6);
            this.f5776d += i6;
            return;
        }
        System.arraycopy(bArr, i5, bArr2, i7, i9);
        int i10 = i5 + i9;
        int i11 = i6 - i9;
        this.f5776d = i8;
        l();
        if (i11 > i8) {
            this.f5777e.write(bArr, i10, i11);
        } else {
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            this.f5776d = i11;
        }
    }

    public final void p(int i5, boolean z2) {
        m(11);
        d(i5, 0);
        byte b2 = z2 ? (byte) 1 : (byte) 0;
        int i6 = this.f5776d;
        this.f5776d = i6 + 1;
        this.f5774b[i6] = b2;
    }

    public final void q(int i5, AbstractC0626i abstractC0626i) {
        B(i5, 2);
        r(abstractC0626i);
    }

    public final void r(AbstractC0626i abstractC0626i) {
        D(abstractC0626i.size());
        C0625h c0625h = (C0625h) abstractC0626i;
        a(c0625h.f5736V, c0625h.j(), c0625h.size());
    }

    public final void s(int i5, int i6) {
        m(14);
        d(i5, 5);
        b(i6);
    }

    public final void t(int i5) {
        m(4);
        b(i5);
    }

    public final void u(int i5, long j) {
        m(18);
        d(i5, 1);
        c(j);
    }

    public final void v(long j) {
        m(8);
        c(j);
    }

    public final void w(int i5, int i6) {
        m(20);
        d(i5, 0);
        if (i6 >= 0) {
            e(i6);
        } else {
            f(i6);
        }
    }

    public final void x(int i5) {
        if (i5 >= 0) {
            D(i5);
        } else {
            F(i5);
        }
    }

    public final void y(int i5, AbstractC0618a abstractC0618a, Y y6) {
        B(i5, 2);
        D(abstractC0618a.a(y6));
        y6.e(abstractC0618a, this.f5773a);
    }

    public final void z(int i5, String str) {
        B(i5, 2);
        A(str);
    }
}
