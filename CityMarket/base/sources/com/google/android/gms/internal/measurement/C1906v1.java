package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1906v1 extends AbstractC1923w1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f18424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f18425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f18426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OutputStream f18427e;

    public C1906v1(OutputStream outputStream, int i10) {
        super(null);
        if (outputStream == null) {
            throw new NullPointerException("out");
        }
        this.f18427e = outputStream;
        if (i10 < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i10, 20)];
        this.f18424b = bArr;
        this.f18425c = bArr.length;
    }

    public final void A(long j10) {
        int i10 = this.f18426d;
        byte[] bArr = this.f18424b;
        bArr[i10] = (byte) j10;
        bArr[i10 + 1] = (byte) (j10 >> 8);
        bArr[i10 + 2] = (byte) (j10 >> 16);
        bArr[i10 + 3] = (byte) (j10 >> 24);
        bArr[i10 + 4] = (byte) (j10 >> 32);
        bArr[i10 + 5] = (byte) (j10 >> 40);
        bArr[i10 + 6] = (byte) (j10 >> 48);
        bArr[i10 + 7] = (byte) (j10 >> 56);
        this.f18426d = i10 + 8;
    }

    public final void B(int i10, int i11, byte[] bArr) throws IOException {
        int i12 = this.f18426d;
        int i13 = this.f18425c;
        int i14 = i13 - i12;
        byte[] bArr2 = this.f18424b;
        if (i14 >= i11) {
            System.arraycopy(bArr, i10, bArr2, i12, i11);
            this.f18426d += i11;
            return;
        }
        System.arraycopy(bArr, i10, bArr2, i12, i14);
        int i15 = i10 + i14;
        this.f18426d = i13;
        D();
        int i16 = i11 - i14;
        if (i16 > i13) {
            this.f18427e.write(bArr, i15, i16);
        } else {
            System.arraycopy(bArr, i15, bArr2, 0, i16);
            this.f18426d = i16;
        }
    }

    public final void C(int i10) {
        if (this.f18425c - this.f18426d < i10) {
            D();
        }
    }

    public final void D() {
        this.f18427e.write(this.f18424b, 0, this.f18426d);
        this.f18426d = 0;
    }

    public final void E(int i10) {
        int i11 = this.f18426d;
        int i12 = i11 + 1;
        int i13 = i10 & (-128);
        byte[] bArr = this.f18424b;
        if (i13 == 0) {
            bArr[i11] = (byte) i10;
            this.f18426d = i12;
            return;
        }
        int i14 = i11 + 2;
        bArr[i11] = (byte) (i10 | 128);
        int i15 = i10 >>> 7;
        if ((i15 & (-128)) == 0) {
            bArr[i12] = (byte) i15;
            this.f18426d = i14;
            return;
        }
        int i16 = i11 + 3;
        bArr[i12] = (byte) (i15 | 128);
        int i17 = i10 >>> 14;
        if ((i17 & (-128)) == 0) {
            bArr[i14] = (byte) i17;
            this.f18426d = i16;
            return;
        }
        int i18 = i11 + 4;
        bArr[i14] = (byte) (i17 | 128);
        int i19 = i10 >>> 21;
        if ((i19 & (-128)) == 0) {
            bArr[i16] = (byte) i19;
            this.f18426d = i18;
        } else {
            bArr[i16] = (byte) (i19 | 128);
            bArr[i18] = (byte) (i10 >>> 28);
            this.f18426d = i11 + 5;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1653g1
    public final void a(int i10, int i11, byte[] bArr) throws IOException {
        B(i10, i11, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void c(int i10, int i11) {
        s((i10 << 3) | i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void d(int i10, int i11) {
        C(20);
        E(i10 << 3);
        if (i11 >= 0) {
            E(i11);
        } else {
            y(i11);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void e(int i10, int i11) {
        C(20);
        E(i10 << 3);
        E(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void f(int i10, int i11) {
        C(14);
        E((i10 << 3) | 5);
        z(i11);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void g(int i10, long j10) {
        C(20);
        E(i10 << 3);
        y(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void h(int i10, long j10) {
        C(18);
        E((i10 << 3) | 1);
        A(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void i(int i10, boolean z10) {
        C(11);
        E(i10 << 3);
        int i11 = this.f18426d;
        this.f18424b[i11] = z10 ? (byte) 1 : (byte) 0;
        this.f18426d = i11 + 1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void j(int i10, String str) throws IOException {
        s((i10 << 3) | 2);
        w(str);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void k(int i10, AbstractC1754m1 abstractC1754m1) {
        s((i10 << 3) | 2);
        l(abstractC1754m1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void l(AbstractC1754m1 abstractC1754m1) {
        s(abstractC1754m1.c());
        abstractC1754m1.f(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void m(int i10, byte[] bArr) throws IOException {
        s(i10);
        B(0, i10, bArr);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void n(int i10, InterfaceC1806p2 interfaceC1806p2) {
        s(11);
        e(2, i10);
        s(26);
        p(interfaceC1806p2);
        s(12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void o(int i10, AbstractC1754m1 abstractC1754m1) {
        s(11);
        e(2, i10);
        k(3, abstractC1754m1);
        s(12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void p(InterfaceC1806p2 interfaceC1806p2) {
        s(interfaceC1806p2.g());
        interfaceC1806p2.d(this);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void q(byte b10) {
        if (this.f18426d == this.f18425c) {
            D();
        }
        int i10 = this.f18426d;
        this.f18424b[i10] = b10;
        this.f18426d = i10 + 1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void r(int i10) {
        if (i10 >= 0) {
            s(i10);
        } else {
            u(i10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void s(int i10) {
        C(5);
        E(i10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void t(int i10) {
        C(4);
        z(i10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void u(long j10) {
        C(10);
        y(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void v(long j10) {
        C(8);
        A(j10);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final void w(String str) throws IOException {
        int length = str.length() * 3;
        int iC = androidx.camera.camera2.pipe.internal.j.c(length, 9, 352) >>> 6;
        int i10 = iC + length;
        int i11 = this.f18425c;
        if (i10 > i11) {
            byte[] bArr = new byte[length];
            int iC2 = V2.c(str, bArr, 0, length);
            s(iC2);
            B(0, iC2, bArr);
            return;
        }
        if (i10 > i11 - this.f18426d) {
            D();
        }
        int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(str.length()) * 9;
        int i12 = this.f18426d;
        int i13 = (352 - iNumberOfLeadingZeros) >>> 6;
        byte[] bArr2 = this.f18424b;
        try {
            if (i13 == iC) {
                int i14 = i12 + i13;
                this.f18426d = i14;
                int iC3 = V2.c(str, bArr2, i14, i11 - i14);
                this.f18426d = i12;
                E((iC3 - i12) - i13);
                this.f18426d = iC3;
            } else {
                int iB = V2.b(str);
                E(iB);
                this.f18426d = V2.c(str, bArr2, this.f18426d, iB);
            }
        } catch (ArrayIndexOutOfBoundsException e10) {
            throw new C1872t1(e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1923w1
    public final int x() {
        throw new UnsupportedOperationException("spaceLeft() can only be called on CodedOutputStreams that are writing to a flat array or ByteBuffer.");
    }

    public final void y(long j10) {
        int i10 = this.f18426d;
        int i11 = i10 + 1;
        long j11 = j10 & (-128);
        int i12 = (int) j10;
        byte[] bArr = this.f18424b;
        if (j11 == 0) {
            bArr[i10] = (byte) i12;
            this.f18426d = i11;
            return;
        }
        int i13 = i10 + 2;
        bArr[i10] = (byte) (i12 | 128);
        long j12 = j10 >>> 7;
        long j13 = j12 & (-128);
        int i14 = (int) j12;
        if (j13 == 0) {
            bArr[i11] = (byte) i14;
            this.f18426d = i13;
            return;
        }
        int i15 = i10 + 3;
        bArr[i11] = (byte) (i14 | 128);
        long j14 = j10 >>> 14;
        long j15 = j14 & (-128);
        int i16 = (int) j14;
        if (j15 == 0) {
            bArr[i13] = (byte) i16;
            this.f18426d = i15;
            return;
        }
        int i17 = i10 + 4;
        bArr[i13] = (byte) (i16 | 128);
        long j16 = j10 >>> 21;
        long j17 = j16 & (-128);
        int i18 = (int) j16;
        if (j17 == 0) {
            bArr[i15] = (byte) i18;
            this.f18426d = i17;
            return;
        }
        int i19 = i10 + 5;
        bArr[i15] = (byte) (i18 | 128);
        long j18 = j10 >>> 28;
        long j19 = j18 & (-128);
        int i20 = (int) j18;
        if (j19 == 0) {
            bArr[i17] = (byte) i20;
            this.f18426d = i19;
            return;
        }
        int i21 = i10 + 6;
        bArr[i17] = (byte) (i20 | 128);
        long j20 = j10 >>> 35;
        long j21 = j20 & (-128);
        int i22 = (int) j20;
        if (j21 == 0) {
            bArr[i19] = (byte) i22;
            this.f18426d = i21;
            return;
        }
        int i23 = i10 + 7;
        bArr[i19] = (byte) (i22 | 128);
        long j22 = j10 >>> 42;
        long j23 = j22 & (-128);
        int i24 = (int) j22;
        if (j23 == 0) {
            bArr[i21] = (byte) i24;
            this.f18426d = i23;
            return;
        }
        int i25 = i10 + 8;
        bArr[i21] = (byte) (i24 | 128);
        long j24 = j10 >>> 49;
        long j25 = j24 & (-128);
        int i26 = (int) j24;
        if (j25 == 0) {
            bArr[i23] = (byte) i26;
            this.f18426d = i25;
            return;
        }
        int i27 = i10 + 9;
        bArr[i23] = (byte) (i26 | 128);
        long j26 = j10 >>> 56;
        int i28 = (int) j26;
        if ((j26 & (-128)) == 0) {
            bArr[i25] = (byte) i28;
            this.f18426d = i27;
        } else {
            bArr[i25] = (byte) (i28 | 128);
            bArr[i27] = (byte) (j10 >>> 63);
            this.f18426d = i10 + 10;
        }
    }

    public final void z(int i10) {
        int i11 = this.f18426d;
        byte[] bArr = this.f18424b;
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >> 8);
        bArr[i11 + 2] = (byte) (i10 >> 16);
        bArr[i11 + 3] = (byte) (i10 >> 24);
        this.f18426d = i11 + 4;
    }
}
