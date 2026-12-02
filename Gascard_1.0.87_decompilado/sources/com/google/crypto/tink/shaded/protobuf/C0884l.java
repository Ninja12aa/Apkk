package com.google.crypto.tink.shaded.protobuf;

import O2.AbstractC0400y6;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.logging.Logger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0884l extends AbstractC0400y6 {

    /* renamed from: e, reason: collision with root package name */
    public static final Logger f7042e = Logger.getLogger(C0884l.class.getName());

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f7043f = u0.f7070e;

    /* renamed from: a, reason: collision with root package name */
    public P f7044a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f7045b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7046c;

    /* renamed from: d, reason: collision with root package name */
    public int f7047d;

    public C0884l(byte[] bArr, int i6) {
        if (((bArr.length - i6) | i6) >= 0) {
            this.f7045b = bArr;
            this.f7047d = 0;
            this.f7046c = i6;
            return;
        }
        throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i6)));
    }

    public static int a(int i6, AbstractC0880h abstractC0880h) {
        return b(abstractC0880h) + h(i6);
    }

    public static int b(AbstractC0880h abstractC0880h) {
        int size = abstractC0880h.size();
        return i(size) + size;
    }

    public static int c(int i6) {
        return h(i6) + 4;
    }

    public static int d(int i6) {
        return h(i6) + 8;
    }

    public static int e(int i6, AbstractC0873a abstractC0873a, h0 h0Var) {
        return abstractC0873a.b(h0Var) + (h(i6) * 2);
    }

    public static int f(int i6) {
        if (i6 >= 0) {
            return i(i6);
        }
        return 10;
    }

    public static int g(String str) {
        int length;
        try {
            length = x0.b(str);
        } catch (w0 unused) {
            length = str.getBytes(F.f6965a).length;
        }
        return i(length) + length;
    }

    public static int h(int i6) {
        return i(i6 << 3);
    }

    public static int i(int i6) {
        if ((i6 & (-128)) == 0) {
            return 1;
        }
        if ((i6 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i6) == 0) {
            return 3;
        }
        if ((i6 & (-268435456)) == 0) {
            return 4;
        }
        return 5;
    }

    public static int j(long j) {
        int i6;
        if (((-128) & j) == 0) {
            return 1;
        }
        if (j < 0) {
            return 10;
        }
        if (((-34359738368L) & j) != 0) {
            j >>>= 28;
            i6 = 6;
        } else {
            i6 = 2;
        }
        if (((-2097152) & j) != 0) {
            i6 += 2;
            j >>>= 14;
        }
        if ((j & (-16384)) != 0) {
            return i6 + 1;
        }
        return i6;
    }

    public final void k(byte b6) {
        try {
            byte[] bArr = this.f7045b;
            int i6 = this.f7047d;
            this.f7047d = i6 + 1;
            bArr[i6] = b6;
        } catch (IndexOutOfBoundsException e5) {
            throw new C0885m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7047d), Integer.valueOf(this.f7046c), 1), e5);
        }
    }

    public final void l(byte[] bArr, int i6, int i7) {
        try {
            System.arraycopy(bArr, i6, this.f7045b, this.f7047d, i7);
            this.f7047d += i7;
        } catch (IndexOutOfBoundsException e5) {
            throw new C0885m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7047d), Integer.valueOf(this.f7046c), Integer.valueOf(i7)), e5);
        }
    }

    public final void m(int i6, int i7) {
        r(i6, 5);
        n(i7);
    }

    public final void n(int i6) {
        try {
            byte[] bArr = this.f7045b;
            int i7 = this.f7047d;
            int i8 = i7 + 1;
            this.f7047d = i8;
            bArr[i7] = (byte) (i6 & 255);
            int i9 = i7 + 2;
            this.f7047d = i9;
            bArr[i8] = (byte) ((i6 >> 8) & 255);
            int i10 = i7 + 3;
            this.f7047d = i10;
            bArr[i9] = (byte) ((i6 >> 16) & 255);
            this.f7047d = i7 + 4;
            bArr[i10] = (byte) ((i6 >> 24) & 255);
        } catch (IndexOutOfBoundsException e5) {
            throw new C0885m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7047d), Integer.valueOf(this.f7046c), 1), e5);
        }
    }

    public final void o(long j, int i6) {
        r(i6, 1);
        p(j);
    }

    public final void p(long j) {
        try {
            byte[] bArr = this.f7045b;
            int i6 = this.f7047d;
            int i7 = i6 + 1;
            this.f7047d = i7;
            bArr[i6] = (byte) (((int) j) & 255);
            int i8 = i6 + 2;
            this.f7047d = i8;
            bArr[i7] = (byte) (((int) (j >> 8)) & 255);
            int i9 = i6 + 3;
            this.f7047d = i9;
            bArr[i8] = (byte) (((int) (j >> 16)) & 255);
            int i10 = i6 + 4;
            this.f7047d = i10;
            bArr[i9] = (byte) (((int) (j >> 24)) & 255);
            int i11 = i6 + 5;
            this.f7047d = i11;
            bArr[i10] = (byte) (((int) (j >> 32)) & 255);
            int i12 = i6 + 6;
            this.f7047d = i12;
            bArr[i11] = (byte) (((int) (j >> 40)) & 255);
            int i13 = i6 + 7;
            this.f7047d = i13;
            bArr[i12] = (byte) (((int) (j >> 48)) & 255);
            this.f7047d = i6 + 8;
            bArr[i13] = (byte) (((int) (j >> 56)) & 255);
        } catch (IndexOutOfBoundsException e5) {
            throw new C0885m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7047d), Integer.valueOf(this.f7046c), 1), e5);
        }
    }

    public final void q(int i6) {
        if (i6 >= 0) {
            s(i6);
        } else {
            u(i6);
        }
    }

    public final void r(int i6, int i7) {
        s((i6 << 3) | i7);
    }

    public final void s(int i6) {
        while (true) {
            int i7 = i6 & (-128);
            byte[] bArr = this.f7045b;
            if (i7 == 0) {
                int i8 = this.f7047d;
                this.f7047d = i8 + 1;
                bArr[i8] = (byte) i6;
                return;
            } else {
                try {
                    int i9 = this.f7047d;
                    this.f7047d = i9 + 1;
                    bArr[i9] = (byte) ((i6 & 127) | RecognitionOptions.ITF);
                    i6 >>>= 7;
                } catch (IndexOutOfBoundsException e5) {
                    throw new C0885m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7047d), Integer.valueOf(this.f7046c), 1), e5);
                }
            }
            throw new C0885m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7047d), Integer.valueOf(this.f7046c), 1), e5);
        }
    }

    public final void t(long j, int i6) {
        r(i6, 0);
        u(j);
    }

    public final void u(long j) {
        boolean z3 = f7043f;
        int i6 = this.f7046c;
        byte[] bArr = this.f7045b;
        if (z3 && i6 - this.f7047d >= 10) {
            while ((j & (-128)) != 0) {
                int i7 = this.f7047d;
                this.f7047d = i7 + 1;
                u0.k(bArr, i7, (byte) ((((int) j) & 127) | RecognitionOptions.ITF));
                j >>>= 7;
            }
            int i8 = this.f7047d;
            this.f7047d = i8 + 1;
            u0.k(bArr, i8, (byte) j);
            return;
        }
        while ((j & (-128)) != 0) {
            try {
                int i9 = this.f7047d;
                this.f7047d = i9 + 1;
                bArr[i9] = (byte) ((((int) j) & 127) | RecognitionOptions.ITF);
                j >>>= 7;
            } catch (IndexOutOfBoundsException e5) {
                throw new C0885m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f7047d), Integer.valueOf(i6), 1), e5);
            }
        }
        int i10 = this.f7047d;
        this.f7047d = i10 + 1;
        bArr[i10] = (byte) j;
    }
}
