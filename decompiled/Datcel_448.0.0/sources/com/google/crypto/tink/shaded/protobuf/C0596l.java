package com.google.crypto.tink.shaded.protobuf;

import java.util.logging.Logger;

/* renamed from: com.google.crypto.tink.shaded.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0596l extends E2.e {

    /* renamed from: g, reason: collision with root package name */
    public static final Logger f10889g = Logger.getLogger(C0596l.class.getName());

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f10890h = p0.f10904e;

    /* renamed from: c, reason: collision with root package name */
    public M f10891c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f10892d;

    /* renamed from: e, reason: collision with root package name */
    public final int f10893e;

    /* renamed from: f, reason: collision with root package name */
    public int f10894f;

    public C0596l(byte[] bArr, int i9) {
        if (((bArr.length - i9) | i9) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i9)));
        }
        this.f10892d = bArr;
        this.f10894f = 0;
        this.f10893e = i9;
    }

    public static int Q(int i9, AbstractC0593i abstractC0593i) {
        return R(abstractC0593i) + X(i9);
    }

    public static int R(AbstractC0593i abstractC0593i) {
        int size = abstractC0593i.size();
        return Y(size) + size;
    }

    public static int S(int i9) {
        return X(i9) + 4;
    }

    public static int T(int i9) {
        return X(i9) + 8;
    }

    public static int U(int i9, AbstractC0585a abstractC0585a, d0 d0Var) {
        return abstractC0585a.b(d0Var) + (X(i9) * 2);
    }

    public static int V(int i9) {
        if (i9 >= 0) {
            return Y(i9);
        }
        return 10;
    }

    public static int W(String str) {
        int length;
        try {
            length = s0.b(str);
        } catch (r0 unused) {
            length = str.getBytes(B.f10792a).length;
        }
        return Y(length) + length;
    }

    public static int X(int i9) {
        return Y(i9 << 3);
    }

    public static int Y(int i9) {
        if ((i9 & (-128)) == 0) {
            return 1;
        }
        if ((i9 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i9) == 0) {
            return 3;
        }
        return (i9 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int Z(long j9) {
        int i9;
        if (((-128) & j9) == 0) {
            return 1;
        }
        if (j9 < 0) {
            return 10;
        }
        if (((-34359738368L) & j9) != 0) {
            j9 >>>= 28;
            i9 = 6;
        } else {
            i9 = 2;
        }
        if (((-2097152) & j9) != 0) {
            i9 += 2;
            j9 >>>= 14;
        }
        return (j9 & (-16384)) != 0 ? i9 + 1 : i9;
    }

    public final void a0(byte b9) {
        try {
            byte[] bArr = this.f10892d;
            int i9 = this.f10894f;
            this.f10894f = i9 + 1;
            bArr[i9] = b9;
        } catch (IndexOutOfBoundsException e9) {
            throw new C0597m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10894f), Integer.valueOf(this.f10893e), 1), e9);
        }
    }

    public final void b0(byte[] bArr, int i9, int i10) {
        try {
            System.arraycopy(bArr, i9, this.f10892d, this.f10894f, i10);
            this.f10894f += i10;
        } catch (IndexOutOfBoundsException e9) {
            throw new C0597m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10894f), Integer.valueOf(this.f10893e), Integer.valueOf(i10)), e9);
        }
    }

    public final void c0(int i9, int i10) {
        h0(i9, 5);
        d0(i10);
    }

    public final void d0(int i9) {
        try {
            byte[] bArr = this.f10892d;
            int i10 = this.f10894f;
            int i11 = i10 + 1;
            this.f10894f = i11;
            bArr[i10] = (byte) (i9 & 255);
            int i12 = i10 + 2;
            this.f10894f = i12;
            bArr[i11] = (byte) ((i9 >> 8) & 255);
            int i13 = i10 + 3;
            this.f10894f = i13;
            bArr[i12] = (byte) ((i9 >> 16) & 255);
            this.f10894f = i10 + 4;
            bArr[i13] = (byte) ((i9 >> 24) & 255);
        } catch (IndexOutOfBoundsException e9) {
            throw new C0597m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10894f), Integer.valueOf(this.f10893e), 1), e9);
        }
    }

    public final void e0(int i9, long j9) {
        h0(i9, 1);
        f0(j9);
    }

    public final void f0(long j9) {
        try {
            byte[] bArr = this.f10892d;
            int i9 = this.f10894f;
            int i10 = i9 + 1;
            this.f10894f = i10;
            bArr[i9] = (byte) (((int) j9) & 255);
            int i11 = i9 + 2;
            this.f10894f = i11;
            bArr[i10] = (byte) (((int) (j9 >> 8)) & 255);
            int i12 = i9 + 3;
            this.f10894f = i12;
            bArr[i11] = (byte) (((int) (j9 >> 16)) & 255);
            int i13 = i9 + 4;
            this.f10894f = i13;
            bArr[i12] = (byte) (((int) (j9 >> 24)) & 255);
            int i14 = i9 + 5;
            this.f10894f = i14;
            bArr[i13] = (byte) (((int) (j9 >> 32)) & 255);
            int i15 = i9 + 6;
            this.f10894f = i15;
            bArr[i14] = (byte) (((int) (j9 >> 40)) & 255);
            int i16 = i9 + 7;
            this.f10894f = i16;
            bArr[i15] = (byte) (((int) (j9 >> 48)) & 255);
            this.f10894f = i9 + 8;
            bArr[i16] = (byte) (((int) (j9 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e9) {
            throw new C0597m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10894f), Integer.valueOf(this.f10893e), 1), e9);
        }
    }

    public final void g0(int i9) {
        if (i9 >= 0) {
            i0(i9);
        } else {
            k0(i9);
        }
    }

    public final void h0(int i9, int i10) {
        i0((i9 << 3) | i10);
    }

    public final void i0(int i9) {
        while (true) {
            int i10 = i9 & (-128);
            byte[] bArr = this.f10892d;
            if (i10 == 0) {
                int i11 = this.f10894f;
                this.f10894f = i11 + 1;
                bArr[i11] = (byte) i9;
                return;
            } else {
                try {
                    int i12 = this.f10894f;
                    this.f10894f = i12 + 1;
                    bArr[i12] = (byte) ((i9 & 127) | 128);
                    i9 >>>= 7;
                } catch (IndexOutOfBoundsException e9) {
                    throw new C0597m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10894f), Integer.valueOf(this.f10893e), 1), e9);
                }
            }
            throw new C0597m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10894f), Integer.valueOf(this.f10893e), 1), e9);
        }
    }

    public final void j0(int i9, long j9) {
        h0(i9, 0);
        k0(j9);
    }

    public final void k0(long j9) {
        byte[] bArr = this.f10892d;
        boolean z8 = f10890h;
        int i9 = this.f10893e;
        if (z8 && i9 - this.f10894f >= 10) {
            while ((j9 & (-128)) != 0) {
                int i10 = this.f10894f;
                this.f10894f = i10 + 1;
                p0.k(bArr, i10, (byte) ((((int) j9) & 127) | 128));
                j9 >>>= 7;
            }
            int i11 = this.f10894f;
            this.f10894f = i11 + 1;
            p0.k(bArr, i11, (byte) j9);
            return;
        }
        while ((j9 & (-128)) != 0) {
            try {
                int i12 = this.f10894f;
                this.f10894f = i12 + 1;
                bArr[i12] = (byte) ((((int) j9) & 127) | 128);
                j9 >>>= 7;
            } catch (IndexOutOfBoundsException e9) {
                throw new C0597m(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f10894f), Integer.valueOf(i9), 1), e9);
            }
        }
        int i13 = this.f10894f;
        this.f10894f = i13 + 1;
        bArr[i13] = (byte) j9;
    }
}
