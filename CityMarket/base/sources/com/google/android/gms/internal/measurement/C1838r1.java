package com.google.android.gms.internal.measurement;

import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1838r1 extends AbstractC1923w1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18295c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18296d;

    public C1838r1(byte[] bArr, int i10, int i11, C1855s1 c1855s1) {
        super(null);
        int length = bArr.length;
        if (((length - i11) | i11) < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(android.support.v4.media.session.c.e(length, i11, "Array range is invalid. Buffer.length=", ", offset=0, length="));
        }
        this.f18294b = bArr;
        this.f18296d = 0;
        this.f18295c = i11;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1653g1
    public final void a(int i10, int i11, byte[] bArr) throws C1872t1 {
        y(i10, i11, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void c(int i10, int i11) throws C1872t1 {
        s((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void d(int i10, int i11) throws C1872t1 {
        s(i10 << 3);
        r(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void e(int i10, int i11) throws C1872t1 {
        s(i10 << 3);
        s(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void f(int i10, int i11) throws C1872t1 {
        s((i10 << 3) | 5);
        t(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void g(int i10, long j10) throws C1872t1 {
        s(i10 << 3);
        u(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void h(int i10, long j10) throws C1872t1 {
        s((i10 << 3) | 1);
        v(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void i(int i10, boolean z10) throws C1872t1 {
        s(i10 << 3);
        q(z10 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void j(int i10, String str) throws C1872t1 {
        s((i10 << 3) | 2);
        w(str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void k(int i10, AbstractC1754m1 abstractC1754m1) throws C1872t1 {
        s((i10 << 3) | 2);
        l(abstractC1754m1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void l(AbstractC1754m1 abstractC1754m1) throws C1872t1 {
        s(abstractC1754m1.c());
        abstractC1754m1.f(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void m(int i10, byte[] bArr) throws C1872t1 {
        s(i10);
        y(0, i10, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void n(int i10, InterfaceC1806p2 interfaceC1806p2) throws C1872t1 {
        s(11);
        e(2, i10);
        s(26);
        p(interfaceC1806p2);
        s(12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void o(int i10, AbstractC1754m1 abstractC1754m1) throws C1872t1 {
        s(11);
        e(2, i10);
        k(3, abstractC1754m1);
        s(12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void p(InterfaceC1806p2 interfaceC1806p2) throws C1872t1 {
        s(interfaceC1806p2.g());
        interfaceC1806p2.d(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void q(byte b10) throws C1872t1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i10 = this.f18296d;
        try {
            int i11 = i10 + 1;
            try {
                this.f18294b[i10] = b10;
                this.f18296d = i11;
            } catch (IndexOutOfBoundsException e10) {
                indexOutOfBoundsException = e10;
                i10 = i11;
                throw new C1872t1(i10, this.f18295c, 1, indexOutOfBoundsException);
            }
        } catch (IndexOutOfBoundsException e11) {
            indexOutOfBoundsException = e11;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void r(int i10) throws C1872t1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        if (i10 >= 0) {
            s(i10);
            return;
        }
        int i11 = this.f18296d;
        try {
            byte[] bArr = this.f18294b;
            long j10 = i10;
            int i12 = i11 + 1;
            try {
                bArr[i11] = (byte) (((int) j10) | 128);
                int i13 = i11 + 2;
                try {
                    bArr[i12] = (byte) (((int) (j10 >>> 7)) | 128);
                    int i14 = i11 + 3;
                    bArr[i13] = (byte) (((int) (j10 >>> 14)) | 128);
                    i13 = i11 + 4;
                    bArr[i14] = (byte) (((int) (j10 >>> 21)) | 128);
                    int i15 = i11 + 5;
                    bArr[i13] = (byte) (((int) (j10 >>> 28)) | 128);
                    int i16 = i11 + 6;
                    try {
                        bArr[i15] = -1;
                        int i17 = i11 + 7;
                        bArr[i16] = -1;
                        i16 = i11 + 8;
                        bArr[i17] = -1;
                        i12 = i11 + 9;
                        bArr[i16] = -1;
                        i11 += 10;
                        bArr[i12] = 1;
                        this.f18296d = i11;
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i11 = i16;
                        throw new C1872t1(i11, this.f18295c, 10, indexOutOfBoundsException);
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i11 = i13;
                }
            } catch (IndexOutOfBoundsException e12) {
                indexOutOfBoundsException = e12;
                i11 = i12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void s(int i10) throws C1872t1 {
        IndexOutOfBoundsException indexOutOfBoundsException;
        int i11 = this.f18296d;
        int i12 = i10 & (-128);
        byte[] bArr = this.f18294b;
        try {
            if (i12 == 0) {
                int i13 = i11 + 1;
                bArr[i11] = (byte) i10;
                this.f18296d = i13;
                return;
            }
            int i14 = i11 + 1;
            bArr[i11] = (byte) (i10 | 128);
            int i15 = i10 >>> 7;
            try {
                if ((i15 & (-128)) == 0) {
                    int i16 = i11 + 2;
                    bArr[i14] = (byte) i15;
                    this.f18296d = i16;
                    return;
                }
                int i17 = i11 + 2;
                try {
                    bArr[i14] = (byte) (i15 | 128);
                    int i18 = i10 >>> 14;
                    if ((i18 & (-128)) == 0) {
                        int i19 = i11 + 3;
                        bArr[i17] = (byte) i18;
                        this.f18296d = i19;
                        return;
                    }
                    int i20 = i11 + 3;
                    try {
                        bArr[i17] = (byte) (i18 | 128);
                        int i21 = i10 >>> 21;
                        if ((i21 & (-128)) == 0) {
                            int i22 = i11 + 4;
                            bArr[i20] = (byte) i21;
                            this.f18296d = i22;
                            return;
                        } else {
                            i17 = i11 + 4;
                            bArr[i20] = (byte) (i21 | 128);
                            int i23 = i11 + 5;
                            bArr[i17] = (byte) (i10 >>> 28);
                            this.f18296d = i23;
                            return;
                        }
                    } catch (IndexOutOfBoundsException e10) {
                        indexOutOfBoundsException = e10;
                        i12 = i20;
                    }
                } catch (IndexOutOfBoundsException e11) {
                    indexOutOfBoundsException = e11;
                    i12 = i17;
                }
                throw new C1872t1(i12, this.f18295c, 1, indexOutOfBoundsException);
            } catch (IndexOutOfBoundsException e12) {
                i12 = i10;
                indexOutOfBoundsException = e12;
            }
        } catch (IndexOutOfBoundsException e13) {
            indexOutOfBoundsException = e13;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void t(int i10) throws C1872t1 {
        int i11 = this.f18296d;
        try {
            byte[] bArr = this.f18294b;
            bArr[i11] = (byte) i10;
            bArr[i11 + 1] = (byte) (i10 >> 8);
            bArr[i11 + 2] = (byte) (i10 >> 16);
            bArr[i11 + 3] = (byte) (i10 >> 24);
            this.f18296d = i11 + 4;
        } catch (IndexOutOfBoundsException e10) {
            throw new C1872t1(i11, this.f18295c, 4, e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void u(long j10) throws C1872t1 {
        long j11 = j10 & (-128);
        int i10 = this.f18296d;
        byte[] bArr = this.f18294b;
        try {
            if (j11 == 0) {
                bArr[i10] = (byte) j10;
                this.f18296d = i10 + 1;
                return;
            }
            bArr[i10] = (byte) (((int) j10) | 128);
            int i11 = i10 + 1;
            long j12 = j10 >>> 7;
            long j13 = j12 & (-128);
            int i12 = (int) j12;
            if (j13 == 0) {
                bArr[i11] = (byte) i12;
                this.f18296d = i10 + 2;
                return;
            }
            bArr[i11] = (byte) (i12 | 128);
            int i13 = i10 + 2;
            long j14 = j10 >>> 14;
            long j15 = j14 & (-128);
            int i14 = (int) j14;
            if (j15 == 0) {
                bArr[i13] = (byte) i14;
                this.f18296d = i10 + 3;
                return;
            }
            bArr[i13] = (byte) (i14 | 128);
            int i15 = i10 + 3;
            long j16 = j10 >>> 21;
            long j17 = j16 & (-128);
            int i16 = (int) j16;
            if (j17 == 0) {
                bArr[i15] = (byte) i16;
                this.f18296d = i10 + 4;
                return;
            }
            bArr[i15] = (byte) (i16 | 128);
            int i17 = i10 + 4;
            long j18 = j10 >>> 28;
            long j19 = j18 & (-128);
            int i18 = (int) j18;
            if (j19 == 0) {
                bArr[i17] = (byte) i18;
                this.f18296d = i10 + 5;
                return;
            }
            bArr[i17] = (byte) (i18 | 128);
            int i19 = i10 + 5;
            long j20 = j10 >>> 35;
            long j21 = j20 & (-128);
            int i20 = (int) j20;
            if (j21 == 0) {
                bArr[i19] = (byte) i20;
                this.f18296d = i10 + 6;
                return;
            }
            bArr[i19] = (byte) (i20 | 128);
            int i21 = i10 + 6;
            long j22 = j10 >>> 42;
            long j23 = j22 & (-128);
            int i22 = (int) j22;
            if (j23 == 0) {
                bArr[i21] = (byte) i22;
                this.f18296d = i10 + 7;
                return;
            }
            bArr[i21] = (byte) (i22 | 128);
            int i23 = i10 + 7;
            long j24 = j10 >>> 49;
            long j25 = j24 & (-128);
            int i24 = (int) j24;
            if (j25 == 0) {
                bArr[i23] = (byte) i24;
                this.f18296d = i10 + 8;
                return;
            }
            bArr[i23] = (byte) (i24 | 128);
            int i25 = i10 + 8;
            long j26 = j10 >>> 56;
            int i26 = (int) j26;
            if (((-128) & j26) == 0) {
                bArr[i25] = (byte) i26;
                this.f18296d = i10 + 9;
            } else {
                bArr[i25] = (byte) (i26 | 128);
                bArr[i10 + 9] = (byte) (j10 >>> 63);
                this.f18296d = i10 + 10;
            }
        } catch (IndexOutOfBoundsException e10) {
            throw new C1872t1(i10, this.f18295c, 1, e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void v(long j10) throws C1872t1 {
        int i10 = this.f18296d;
        try {
            byte[] bArr = this.f18294b;
            bArr[i10] = (byte) j10;
            bArr[i10 + 1] = (byte) (j10 >> 8);
            bArr[i10 + 2] = (byte) (j10 >> 16);
            bArr[i10 + 3] = (byte) (j10 >> 24);
            bArr[i10 + 4] = (byte) (j10 >> 32);
            bArr[i10 + 5] = (byte) (j10 >> 40);
            bArr[i10 + 6] = (byte) (j10 >> 48);
            bArr[i10 + 7] = (byte) (j10 >> 56);
            this.f18296d = i10 + 8;
        } catch (IndexOutOfBoundsException e10) {
            throw new C1872t1(i10, this.f18295c, 8, e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void w(String str) throws C1872t1 {
        int i10 = V2.f17754a;
        int i11 = this.f18296d;
        try {
            int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(str.length()) * 9)) >>> 6;
            int i12 = i11 + iNumberOfLeadingZeros;
            this.f18296d = i12;
            byte[] bArr = this.f18294b;
            int iC = (V2.c(str, bArr, i12, bArr.length - i12) - i11) - iNumberOfLeadingZeros;
            int iNumberOfLeadingZeros2 = (352 - (Integer.numberOfLeadingZeros(iC) * 9)) >>> 6;
            if (iNumberOfLeadingZeros2 != iNumberOfLeadingZeros) {
                System.arraycopy(bArr, i12, bArr, i11 + iNumberOfLeadingZeros2, iC);
            }
            this.f18296d = i11;
            s(iC);
            this.f18296d = i11 + iNumberOfLeadingZeros2 + iC;
        } catch (IndexOutOfBoundsException e10) {
            throw new C1872t1(e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final int x() {
        return this.f18295c - this.f18296d;
    }

    public final void y(int i10, int i11, byte[] bArr) throws C1872t1 {
        try {
            System.arraycopy(bArr, i10, this.f18294b, this.f18296d, i11);
            this.f18296d += i11;
        } catch (IndexOutOfBoundsException e10) {
            throw new C1872t1(this.f18296d, this.f18295c, i11, e10);
        }
    }
}
