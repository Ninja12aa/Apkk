package com.google.android.gms.internal.measurement;

import java.util.Locale;

/* loaded from: classes.dex */
public final class Y extends AbstractC0773a0 {

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f7197e;

    /* renamed from: f, reason: collision with root package name */
    public final int f7198f;

    /* renamed from: g, reason: collision with root package name */
    public int f7199g;

    public Y(byte[] bArr, int i5) {
        int length = bArr.length;
        if (((length - i5) | i5) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(android.support.v4.media.session.a.k(length, i5, "Array range is invalid. Buffer.length=", ", offset=0, length="));
        }
        this.f7197e = bArr;
        this.f7199g = 0;
        this.f7198f = i5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void A(U u3) {
        F(u3.b());
        u3.i(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void B(byte[] bArr, int i5) {
        F(i5);
        K(bArr, 0, i5);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void C(M m6) {
        AbstractC0863j0 abstractC0863j0 = (AbstractC0863j0) m6;
        F(abstractC0863j0.m());
        abstractC0863j0.f(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void D(byte b2) {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i5 = this.f7199g;
        try {
            int i6 = i5 + 1;
            try {
                this.f7197e[i5] = b2;
                this.f7199g = i6;
            } catch (IndexOutOfBoundsException e6) {
                indexOutOfBoundsException = e6;
                i5 = i6;
                throw new P4.c(i5, this.f7198f, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e7) {
            indexOutOfBoundsException = e7;
        }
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
        int i6;
        int i7 = this.f7199g;
        while (true) {
            int i8 = i5 & (-128);
            byte[] bArr = this.f7197e;
            if (i8 == 0) {
                i6 = i7 + 1;
                bArr[i7] = (byte) i5;
                this.f7199g = i6;
                return;
            } else {
                i6 = i7 + 1;
                try {
                    bArr[i7] = (byte) (i5 | 128);
                    i5 >>>= 7;
                    i7 = i6;
                } catch (IndexOutOfBoundsException e6) {
                    throw new P4.c(i6, this.f7198f, 1, e6);
                }
            }
            throw new P4.c(i6, this.f7198f, 1, e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void G(int i5) {
        int i6 = this.f7199g;
        try {
            byte[] bArr = this.f7197e;
            bArr[i6] = (byte) i5;
            bArr[i6 + 1] = (byte) (i5 >> 8);
            bArr[i6 + 2] = (byte) (i5 >> 16);
            bArr[i6 + 3] = (byte) (i5 >> 24);
            this.f7199g = i6 + 4;
        } catch (IndexOutOfBoundsException e6) {
            throw new P4.c(i6, this.f7198f, 4, e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void H(long j) {
        int i5;
        int i6 = this.f7199g;
        byte[] bArr = this.f7197e;
        boolean z2 = AbstractC0773a0.f7233d;
        int i7 = this.f7198f;
        if (!z2 || i7 - i6 < 10) {
            long j6 = j;
            while ((j6 & (-128)) != 0) {
                i5 = i6 + 1;
                try {
                    bArr[i6] = (byte) (((int) j6) | 128);
                    j6 >>>= 7;
                    i6 = i5;
                } catch (IndexOutOfBoundsException e6) {
                    throw new P4.c(i5, i7, 1, e6);
                }
            }
            i5 = i6 + 1;
            bArr[i6] = (byte) j6;
        } else {
            long j7 = j;
            while ((j7 & (-128)) != 0) {
                Y0.j(bArr, i6, (byte) (((int) j7) | 128));
                j7 >>>= 7;
                i6++;
            }
            i5 = i6 + 1;
            Y0.j(bArr, i6, (byte) j7);
        }
        this.f7199g = i5;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void I(long j) {
        int i5 = this.f7199g;
        try {
            byte[] bArr = this.f7197e;
            bArr[i5] = (byte) j;
            bArr[i5 + 1] = (byte) (j >> 8);
            bArr[i5 + 2] = (byte) (j >> 16);
            bArr[i5 + 3] = (byte) (j >> 24);
            bArr[i5 + 4] = (byte) (j >> 32);
            bArr[i5 + 5] = (byte) (j >> 40);
            bArr[i5 + 6] = (byte) (j >> 48);
            bArr[i5 + 7] = (byte) (j >> 56);
            this.f7199g = i5 + 8;
        } catch (IndexOutOfBoundsException e6) {
            throw new P4.c(i5, this.f7198f, 8, e6);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void J(String str) {
        int i5 = this.f7199g;
        try {
            int p6 = AbstractC0773a0.p(str.length() * 3);
            int p7 = AbstractC0773a0.p(str.length());
            byte[] bArr = this.f7197e;
            if (p7 != p6) {
                F(AbstractC0774a1.b(str));
                int i6 = this.f7199g;
                this.f7199g = AbstractC0774a1.c(str, bArr, i6, bArr.length - i6);
            } else {
                int i7 = i5 + p7;
                this.f7199g = i7;
                int c6 = AbstractC0774a1.c(str, bArr, i7, bArr.length - i7);
                this.f7199g = i5;
                F((c6 - i5) - p7);
                this.f7199g = c6;
            }
        } catch (IndexOutOfBoundsException e6) {
            throw new P4.c(e6);
        }
    }

    public final void K(byte[] bArr, int i5, int i6) {
        try {
            System.arraycopy(bArr, i5, this.f7197e, this.f7199g, i6);
            this.f7199g += i6;
        } catch (IndexOutOfBoundsException e6) {
            throw new P4.c(this.f7199g, this.f7198f, i6, e6);
        }
    }

    public final int L() {
        return this.f7198f - this.f7199g;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0801c8
    public final void d(byte[] bArr, int i5, int i6) {
        K(bArr, i5, i6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void r(int i5, int i6) {
        F((i5 << 3) | i6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void s(int i5, int i6) {
        F(i5 << 3);
        E(i6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void t(int i5, int i6) {
        F(i5 << 3);
        F(i6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void u(int i5, int i6) {
        F((i5 << 3) | 5);
        G(i6);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void v(int i5, long j) {
        F(i5 << 3);
        H(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void w(int i5, long j) {
        F((i5 << 3) | 1);
        I(j);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0773a0
    public final void x(int i5, boolean z2) {
        F(i5 << 3);
        D(z2 ? (byte) 1 : (byte) 0);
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
