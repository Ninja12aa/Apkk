package com.google.android.gms.internal.measurement;

import java.io.OutputStream;

/* loaded from: classes.dex */
public final class Z extends AbstractC0773a0 {

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f7220e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7221f;

    /* renamed from: g, reason: collision with root package name */
    public int f7222g;

    /* renamed from: h, reason: collision with root package name */
    public final OutputStream f7223h;

    public Z(OutputStream outputStream, int i5) {
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f7223h = outputStream;
        if (i5 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i5, 20)];
        this.f7220e = bArr;
        this.f7221f = bArr.length;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void A(U u3) {
        F(u3.b());
        u3.i(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void B(byte[] bArr, int i5) {
        F(i5);
        N(bArr, 0, i5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void C(M m6) {
        AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) m6;
        F(abstractC0863j0.m());
        abstractC0863j0.f(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void D(byte b2) {
        if (this.f7222g == this.f7221f) {
            P();
        }
        int i5 = this.f7222g;
        this.f7220e[i5] = b2;
        this.f7222g = i5 + 1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void E(int i5) {
        if (i5 >= 0) {
            F(i5);
        } else {
            H(i5);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void F(int i5) {
        O(5);
        Q(i5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void G(int i5) {
        O(4);
        L(i5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void H(long j) {
        O(10);
        K(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void I(long j) {
        O(8);
        M(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void J(String str) {
        int length = str.length() * 3;
        int p6 = AbstractC0773a0.p(length);
        int i5 = p6 + length;
        int i6 = this.f7221f;
        if (i5 > i6) {
            byte[] bArr = new byte[length];
            int c6 = AbstractC0774a1.c(str, bArr, 0, length);
            F(c6);
            N(bArr, 0, c6);
            return;
        }
        if (i5 > i6 - this.f7222g) {
            P();
        }
        int p7 = AbstractC0773a0.p(str.length());
        int i7 = this.f7222g;
        byte[] bArr2 = this.f7220e;
        try {
            if (p7 == p6) {
                int i8 = i7 + p7;
                this.f7222g = i8;
                int c7 = AbstractC0774a1.c(str, bArr2, i8, i6 - i8);
                this.f7222g = i7;
                Q((c7 - i7) - p7);
                this.f7222g = c7;
            } else {
                int b2 = AbstractC0774a1.b(str);
                Q(b2);
                this.f7222g = AbstractC0774a1.c(str, bArr2, this.f7222g, b2);
            }
        } catch (ArrayIndexOutOfBoundsException e6) {
            throw new P4.c(e6);
        }
    }

    public final void K(long j) {
        boolean z2 = AbstractC0773a0.f7233d;
        byte[] bArr = this.f7220e;
        if (z2) {
            while (true) {
                int i5 = (int) j;
                if ((j & (-128)) == 0) {
                    int i6 = this.f7222g;
                    this.f7222g = i6 + 1;
                    Y0.j(bArr, i6, (byte) i5);
                    return;
                } else {
                    int i7 = this.f7222g;
                    this.f7222g = i7 + 1;
                    Y0.j(bArr, i7, (byte) (i5 | 128));
                    j >>>= 7;
                }
            }
        } else {
            while (true) {
                int i8 = (int) j;
                if ((j & (-128)) == 0) {
                    int i9 = this.f7222g;
                    this.f7222g = i9 + 1;
                    bArr[i9] = (byte) i8;
                    return;
                } else {
                    int i10 = this.f7222g;
                    this.f7222g = i10 + 1;
                    bArr[i10] = (byte) (i8 | 128);
                    j >>>= 7;
                }
            }
        }
    }

    public final void L(int i5) {
        int i6 = this.f7222g;
        byte[] bArr = this.f7220e;
        bArr[i6] = (byte) i5;
        bArr[i6 + 1] = (byte) (i5 >> 8);
        bArr[i6 + 2] = (byte) (i5 >> 16);
        bArr[i6 + 3] = (byte) (i5 >> 24);
        this.f7222g = i6 + 4;
    }

    public final void M(long j) {
        int i5 = this.f7222g;
        byte[] bArr = this.f7220e;
        bArr[i5] = (byte) j;
        bArr[i5 + 1] = (byte) (j >> 8);
        bArr[i5 + 2] = (byte) (j >> 16);
        bArr[i5 + 3] = (byte) (j >> 24);
        bArr[i5 + 4] = (byte) (j >> 32);
        bArr[i5 + 5] = (byte) (j >> 40);
        bArr[i5 + 6] = (byte) (j >> 48);
        bArr[i5 + 7] = (byte) (j >> 56);
        this.f7222g = i5 + 8;
    }

    public final void N(byte[] bArr, int i5, int i6) {
        int i7 = this.f7222g;
        int i8 = this.f7221f;
        int i9 = i8 - i7;
        byte[] bArr2 = this.f7220e;
        if (i9 >= i6) {
            System.arraycopy(bArr, i5, bArr2, i7, i6);
            this.f7222g += i6;
            return;
        }
        System.arraycopy(bArr, i5, bArr2, i7, i9);
        int i10 = i5 + i9;
        this.f7222g = i8;
        P();
        int i11 = i6 - i9;
        if (i11 > i8) {
            this.f7223h.write(bArr, i10, i11);
        } else {
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            this.f7222g = i11;
        }
    }

    public final void O(int i5) {
        if (this.f7221f - this.f7222g < i5) {
            P();
        }
    }

    public final void P() {
        this.f7223h.write(this.f7220e, 0, this.f7222g);
        this.f7222g = 0;
    }

    public final void Q(int i5) {
        boolean z2 = AbstractC0773a0.f7233d;
        byte[] bArr = this.f7220e;
        if (z2) {
            while ((i5 & (-128)) != 0) {
                int i6 = this.f7222g;
                this.f7222g = i6 + 1;
                Y0.j(bArr, i6, (byte) (i5 | 128));
                i5 >>>= 7;
            }
            int i7 = this.f7222g;
            this.f7222g = i7 + 1;
            Y0.j(bArr, i7, (byte) i5);
            return;
        }
        while ((i5 & (-128)) != 0) {
            int i8 = this.f7222g;
            this.f7222g = i8 + 1;
            bArr[i8] = (byte) (i5 | 128);
            i5 >>>= 7;
        }
        int i9 = this.f7222g;
        this.f7222g = i9 + 1;
        bArr[i9] = (byte) i5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0801c8
    public final void d(byte[] bArr, int i5, int i6) {
        N(bArr, i5, i6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void r(int i5, int i6) {
        F((i5 << 3) | i6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void s(int i5, int i6) {
        O(20);
        Q(i5 << 3);
        if (i6 >= 0) {
            Q(i6);
        } else {
            K(i6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void t(int i5, int i6) {
        O(20);
        Q(i5 << 3);
        Q(i6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void u(int i5, int i6) {
        O(14);
        Q((i5 << 3) | 5);
        L(i6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void v(int i5, long j) {
        O(20);
        Q(i5 << 3);
        K(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void w(int i5, long j) {
        O(18);
        Q((i5 << 3) | 1);
        M(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void x(int i5, boolean z2) {
        O(11);
        Q(i5 << 3);
        int i6 = this.f7222g;
        this.f7220e[i6] = z2 ? (byte) 1 : (byte) 0;
        this.f7222g = i6 + 1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void y(int i5, String str) {
        F((i5 << 3) | 2);
        J(str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void z(int i5, U u3) {
        F((i5 << 3) | 2);
        A(u3);
    }
}
