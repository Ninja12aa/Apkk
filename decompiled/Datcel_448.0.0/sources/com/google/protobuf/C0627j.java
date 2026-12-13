package com.google.protobuf;

import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.google.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0627j extends j0 {

    /* renamed from: g, reason: collision with root package name */
    public static final Logger f11362g = Logger.getLogger(C0627j.class.getName());

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f11363h = v0.f11405e;

    /* renamed from: c, reason: collision with root package name */
    public O f11364c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f11365d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11366e;

    /* renamed from: f, reason: collision with root package name */
    public int f11367f;

    public C0627j(byte[] bArr, int i9) {
        if (((bArr.length - i9) | i9) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(bArr.length), 0, Integer.valueOf(i9)));
        }
        this.f11365d = bArr;
        this.f11367f = 0;
        this.f11366e = i9;
    }

    public static int A(int i9) {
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

    public static int B(long j9) {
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

    public static int v(int i9, AbstractC0626i abstractC0626i) {
        return w(abstractC0626i) + z(i9);
    }

    public static int w(AbstractC0626i abstractC0626i) {
        int size = abstractC0626i.size();
        return A(size) + size;
    }

    public static int x(int i9) {
        if (i9 >= 0) {
            return A(i9);
        }
        return 10;
    }

    public static int y(String str) {
        int length;
        try {
            length = y0.b(str);
        } catch (x0 unused) {
            length = str.getBytes(D.f11274a).length;
        }
        return A(length) + length;
    }

    public static int z(int i9) {
        return A(i9 << 3);
    }

    public final void C(byte b9) {
        try {
            byte[] bArr = this.f11365d;
            int i9 = this.f11367f;
            this.f11367f = i9 + 1;
            bArr[i9] = b9;
        } catch (IndexOutOfBoundsException e9) {
            throw new C0628k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11367f), Integer.valueOf(this.f11366e), 1), e9);
        }
    }

    public final void D(byte[] bArr, int i9, int i10) {
        try {
            System.arraycopy(bArr, i9, this.f11365d, this.f11367f, i10);
            this.f11367f += i10;
        } catch (IndexOutOfBoundsException e9) {
            throw new C0628k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11367f), Integer.valueOf(this.f11366e), Integer.valueOf(i10)), e9);
        }
    }

    public final void E(AbstractC0626i abstractC0626i) {
        M(abstractC0626i.size());
        C0625h c0625h = (C0625h) abstractC0626i;
        D(c0625h.f11358d, c0625h.y(), c0625h.size());
    }

    public final void F(int i9, int i10) {
        L(i9, 5);
        G(i10);
    }

    public final void G(int i9) {
        try {
            byte[] bArr = this.f11365d;
            int i10 = this.f11367f;
            int i11 = i10 + 1;
            this.f11367f = i11;
            bArr[i10] = (byte) (i9 & 255);
            int i12 = i10 + 2;
            this.f11367f = i12;
            bArr[i11] = (byte) ((i9 >> 8) & 255);
            int i13 = i10 + 3;
            this.f11367f = i13;
            bArr[i12] = (byte) ((i9 >> 16) & 255);
            this.f11367f = i10 + 4;
            bArr[i13] = (byte) ((i9 >> 24) & 255);
        } catch (IndexOutOfBoundsException e9) {
            throw new C0628k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11367f), Integer.valueOf(this.f11366e), 1), e9);
        }
    }

    public final void H(int i9, long j9) {
        L(i9, 1);
        I(j9);
    }

    public final void I(long j9) {
        try {
            byte[] bArr = this.f11365d;
            int i9 = this.f11367f;
            int i10 = i9 + 1;
            this.f11367f = i10;
            bArr[i9] = (byte) (((int) j9) & 255);
            int i11 = i9 + 2;
            this.f11367f = i11;
            bArr[i10] = (byte) (((int) (j9 >> 8)) & 255);
            int i12 = i9 + 3;
            this.f11367f = i12;
            bArr[i11] = (byte) (((int) (j9 >> 16)) & 255);
            int i13 = i9 + 4;
            this.f11367f = i13;
            bArr[i12] = (byte) (((int) (j9 >> 24)) & 255);
            int i14 = i9 + 5;
            this.f11367f = i14;
            bArr[i13] = (byte) (((int) (j9 >> 32)) & 255);
            int i15 = i9 + 6;
            this.f11367f = i15;
            bArr[i14] = (byte) (((int) (j9 >> 40)) & 255);
            int i16 = i9 + 7;
            this.f11367f = i16;
            bArr[i15] = (byte) (((int) (j9 >> 48)) & 255);
            this.f11367f = i9 + 8;
            bArr[i16] = (byte) (((int) (j9 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e9) {
            throw new C0628k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11367f), Integer.valueOf(this.f11366e), 1), e9);
        }
    }

    public final void J(int i9) {
        if (i9 >= 0) {
            M(i9);
        } else {
            O(i9);
        }
    }

    public final void K(String str) {
        int i9 = this.f11367f;
        try {
            int A8 = A(str.length() * 3);
            int A9 = A(str.length());
            byte[] bArr = this.f11365d;
            int i10 = this.f11366e;
            if (A9 != A8) {
                M(y0.b(str));
                int i11 = this.f11367f;
                this.f11367f = y0.f11412a.n(str, bArr, i11, i10 - i11);
                return;
            }
            int i12 = i9 + A9;
            this.f11367f = i12;
            int n2 = y0.f11412a.n(str, bArr, i12, i10 - i12);
            this.f11367f = i9;
            M((n2 - i9) - A9);
            this.f11367f = n2;
        } catch (x0 e9) {
            this.f11367f = i9;
            f11362g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e9);
            byte[] bytes = str.getBytes(D.f11274a);
            try {
                M(bytes.length);
                D(bytes, 0, bytes.length);
            } catch (IndexOutOfBoundsException e10) {
                throw new C0628k(e10);
            }
        } catch (IndexOutOfBoundsException e11) {
            throw new C0628k(e11);
        }
    }

    public final void L(int i9, int i10) {
        M((i9 << 3) | i10);
    }

    public final void M(int i9) {
        while (true) {
            int i10 = i9 & (-128);
            byte[] bArr = this.f11365d;
            if (i10 == 0) {
                int i11 = this.f11367f;
                this.f11367f = i11 + 1;
                bArr[i11] = (byte) i9;
                return;
            } else {
                try {
                    int i12 = this.f11367f;
                    this.f11367f = i12 + 1;
                    bArr[i12] = (byte) ((i9 & 127) | 128);
                    i9 >>>= 7;
                } catch (IndexOutOfBoundsException e9) {
                    throw new C0628k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11367f), Integer.valueOf(this.f11366e), 1), e9);
                }
            }
            throw new C0628k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11367f), Integer.valueOf(this.f11366e), 1), e9);
        }
    }

    public final void N(int i9, long j9) {
        L(i9, 0);
        O(j9);
    }

    public final void O(long j9) {
        byte[] bArr = this.f11365d;
        boolean z8 = f11363h;
        int i9 = this.f11366e;
        if (z8 && i9 - this.f11367f >= 10) {
            while ((j9 & (-128)) != 0) {
                int i10 = this.f11367f;
                this.f11367f = i10 + 1;
                v0.k(bArr, i10, (byte) ((((int) j9) & 127) | 128));
                j9 >>>= 7;
            }
            int i11 = this.f11367f;
            this.f11367f = i11 + 1;
            v0.k(bArr, i11, (byte) j9);
            return;
        }
        while ((j9 & (-128)) != 0) {
            try {
                int i12 = this.f11367f;
                this.f11367f = i12 + 1;
                bArr[i12] = (byte) ((((int) j9) & 127) | 128);
                j9 >>>= 7;
            } catch (IndexOutOfBoundsException e9) {
                throw new C0628k(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f11367f), Integer.valueOf(i9), 1), e9);
            }
        }
        int i13 = this.f11367f;
        this.f11367f = i13 + 1;
        bArr[i13] = (byte) j9;
    }
}
