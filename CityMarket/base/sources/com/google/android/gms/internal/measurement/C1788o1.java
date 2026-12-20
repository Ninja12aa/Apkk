package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1788o1 extends AbstractC1805p1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InputStream f18195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f18196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18197f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18198g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18199h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f18200i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f18201j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f18202k;

    public /* synthetic */ C1788o1(InputStream inputStream, int i10, byte[] bArr) {
        super(null);
        this.f18202k = Integer.MAX_VALUE;
        this.f18195d = inputStream;
        this.f18196e = new byte[4096];
        this.f18197f = 0;
        this.f18199h = 0;
        this.f18201j = 0;
    }

    public static boolean P(int i10, int i11, int i12) {
        return i12 < i10 || i11 > i12 - i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int A() {
        return F();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int B() {
        return R();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final long C() {
        return I();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int D() {
        int iF = F();
        return (-(iF & 1)) ^ (iF >>> 1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final long E() {
        long jG = G();
        return (-(jG & 1)) ^ (jG >>> 1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int F() {
        int i10;
        int i11 = this.f18199h;
        int i12 = this.f18197f;
        if (i12 != i11) {
            int i13 = i11 + 1;
            byte[] bArr = this.f18196e;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f18199h = i13;
                return b10;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b10;
                if (i15 < 0) {
                    i10 = i15 ^ (-128);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    if (i17 >= 0) {
                        i10 = i17 ^ 16256;
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        if (i19 < 0) {
                            i10 = (-2080896) ^ i19;
                        } else {
                            i16 = i11 + 5;
                            byte b11 = bArr[i18];
                            int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                            if (b11 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f18199h = i14;
                return i10;
            }
        }
        return (int) Q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final long G() {
        long j10;
        long j11;
        long j12;
        int i10 = this.f18199h;
        int i11 = this.f18197f;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f18196e;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f18199h = i12;
                return b10;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                int i14 = (bArr[i12] << 7) ^ b10;
                if (i14 < 0) {
                    j10 = i14 ^ (-128);
                } else {
                    int i15 = i10 + 3;
                    int i16 = (bArr[i13] << 14) ^ i14;
                    if (i16 >= 0) {
                        j10 = i16 ^ 16256;
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            long j13 = (-2080896) ^ i18;
                            i13 = i17;
                            j10 = j13;
                        } else {
                            i15 = i10 + 5;
                            long j14 = ((long) i18) ^ (((long) bArr[i17]) << 28);
                            if (j14 >= 0) {
                                j11 = 266354560;
                            } else {
                                int i19 = i10 + 6;
                                long j15 = j14 ^ (((long) bArr[i15]) << 35);
                                if (j15 < 0) {
                                    j12 = -34093383808L;
                                } else {
                                    i15 = i10 + 7;
                                    j14 = j15 ^ (((long) bArr[i19]) << 42);
                                    if (j14 >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        i19 = i10 + 8;
                                        j15 = j14 ^ (((long) bArr[i15]) << 49);
                                        if (j15 < 0) {
                                            j12 = -558586000294016L;
                                        } else {
                                            i15 = i10 + 9;
                                            j14 = j15 ^ (((long) bArr[i19]) << 56);
                                            if (j14 >= 0) {
                                                j11 = 71499008037633920L;
                                            } else {
                                                byte b11 = bArr[i15];
                                                long j16 = j14 ^ (((long) b11) << 63);
                                                if (j16 >= 0) {
                                                    int i20 = i10 + 10;
                                                    if (b11 >= 0) {
                                                        j10 = j16 ^ (-9151873028817141888L);
                                                        i13 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                j10 = j15 ^ j12;
                                i13 = i19;
                            }
                            j10 = j14 ^ j11;
                        }
                    }
                    i13 = i15;
                }
                this.f18199h = i13;
                return j10;
            }
        }
        return Q();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int H(int i10) throws C1603d2 {
        if (i10 < 0) {
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f18201j + this.f18199h;
        if (i10 > Integer.MAX_VALUE - i11) {
            throw new C1603d2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i12 = this.f18202k;
        if (P(i11, i10, i12)) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f18202k = i11 + i10;
        J();
        return i12;
    }

    public final long I() throws C1603d2 {
        int i10 = this.f18199h;
        if (this.f18197f - i10 < 8) {
            K(8);
            i10 = this.f18199h;
        }
        this.f18199h = i10 + 8;
        byte[] bArr = this.f18196e;
        long j10 = bArr[i10];
        long j11 = (((long) bArr[i10 + 1]) & 255) << 8;
        long j12 = bArr[i10 + 2];
        long j13 = bArr[i10 + 3];
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (j10 & 255) | j11 | ((j12 & 255) << 16) | ((j13 & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    public final void J() {
        int i10 = this.f18197f + this.f18198g;
        this.f18197f = i10;
        int i11 = this.f18201j + i10;
        int i12 = this.f18202k;
        if (i11 <= i12) {
            this.f18198g = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f18198g = i13;
        this.f18197f = i10 - i13;
    }

    public final void K(int i10) throws C1603d2 {
        if (L(i10)) {
            return;
        }
        if (!P(this.f18201j + this.f18199h, i10, Integer.MAX_VALUE)) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new C1603d2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    public final boolean L(int i10) throws IOException {
        InputStream inputStream = this.f18195d;
        int i11 = this.f18199h;
        int i12 = i11 + i10;
        int i13 = this.f18197f;
        if (i12 <= i13) {
            StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 66);
            sb2.append("refillBuffer() called when ");
            sb2.append(i10);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        int i14 = this.f18201j + i11;
        if (P(i14, i10, Integer.MAX_VALUE) || P(i14, i10, this.f18202k)) {
            return false;
        }
        byte[] bArr = this.f18196e;
        if (i11 > 0) {
            if (i13 > i11) {
                System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
            }
            this.f18201j += i11;
            this.f18197f -= i11;
            this.f18199h = 0;
        }
        while (true) {
            int i15 = this.f18197f;
            if (i15 >= i10) {
                return true;
            }
            int i16 = (Integer.MAX_VALUE - this.f18201j) - i15;
            if (i16 <= 0) {
                return false;
            }
            try {
                int i17 = inputStream.read(bArr, this.f18197f, Math.min(4096 - i15, i16));
                if (i17 == 0 || i17 < -1 || i17 > 4096) {
                    String strValueOf = String.valueOf(inputStream.getClass());
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i17).length() + strValueOf.length() + 39 + 41);
                    sb3.append(strValueOf);
                    sb3.append("#read(byte[]) returned invalid result: ");
                    sb3.append(i17);
                    sb3.append("\nThe InputStream implementation is buggy.");
                    throw new IllegalStateException(sb3.toString());
                }
                if (i17 <= 0) {
                    return false;
                }
                this.f18197f += i17;
                J();
            } catch (C1603d2 e10) {
                e10.f17955a = true;
                throw e10;
            }
        }
    }

    public final byte[] M(int i10) throws IOException {
        byte[] bArrN = N(i10);
        if (bArrN != null) {
            return bArrN;
        }
        int i11 = this.f18199h;
        int i12 = this.f18197f;
        int i13 = i12 - i11;
        this.f18201j += i12;
        this.f18199h = 0;
        this.f18197f = 0;
        ArrayList<byte[]> arrayListO = O(i10 - i13);
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f18196e, i11, bArr, 0, i13);
        for (byte[] bArr2 : arrayListO) {
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i13, length);
            i13 += length;
        }
        return bArr;
    }

    public final byte[] N(int i10) throws IOException {
        if (i10 == 0) {
            return W1.f17788a;
        }
        if (i10 < 0) {
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f18201j;
        int i12 = this.f18199h;
        int i13 = i11 + i12;
        if (P(i13, i10, Integer.MAX_VALUE)) {
            throw new C1603d2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i14 = this.f18202k;
        if (P(i13, i10, i14)) {
            if (i14 >= i13) {
                g(i14 - i13);
            }
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i15 = this.f18197f - i12;
        int i16 = i10 - i15;
        InputStream inputStream = this.f18195d;
        if (i16 >= 4096) {
            try {
                if (i16 > inputStream.available()) {
                    return null;
                }
            } catch (C1603d2 e10) {
                e10.f17955a = true;
                throw e10;
            }
        }
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f18196e, this.f18199h, bArr, 0, i15);
        this.f18201j += this.f18197f;
        this.f18199h = 0;
        this.f18197f = 0;
        while (i15 < i10) {
            try {
                int i17 = inputStream.read(bArr, i15, i10 - i15);
                if (i17 == -1) {
                    throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.f18201j += i17;
                i15 += i17;
            } catch (C1603d2 e11) {
                e11.f17955a = true;
                throw e11;
            }
        }
        return bArr;
    }

    public final ArrayList O(int i10) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (i10 > 0) {
            int iMin = Math.min(i10, 4096);
            byte[] bArr = new byte[iMin];
            int i11 = 0;
            while (i11 < iMin) {
                try {
                    int i12 = this.f18195d.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.f18201j += i12;
                    i11 += i12;
                } catch (C1603d2 e10) {
                    e10.f17955a = true;
                    throw e10;
                }
            }
            i10 -= iMin;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final long Q() throws C1603d2 {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            if (this.f18199h == this.f18197f) {
                K(1);
            }
            int i11 = this.f18199h;
            this.f18199h = i11 + 1;
            byte b10 = this.f18196e[i11];
            j10 |= ((long) (b10 & 127)) << i10;
            if ((b10 & 128) == 0) {
                return j10;
            }
        }
        throw new C1603d2("CodedInputStream encountered a malformed varint.");
    }

    public final int R() throws C1603d2 {
        int i10 = this.f18199h;
        if (this.f18197f - i10 < 4) {
            K(4);
            i10 = this.f18199h;
        }
        this.f18199h = i10 + 4;
        byte[] bArr = this.f18196e;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final void a(int i10) {
        this.f18202k = i10;
        J();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int b() {
        int i10 = this.f18202k;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f18201j + this.f18199h);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final boolean c() {
        return this.f18199h == this.f18197f && !L(1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int d() {
        return this.f18201j + this.f18199h;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final byte[] e(int i10) {
        int i11 = this.f18199h;
        if (i10 > this.f18197f - i11 || i10 <= 0) {
            return M(i10);
        }
        int i12 = i10 + i11;
        this.f18199h = i12;
        return Arrays.copyOfRange(this.f18196e, i11, i12);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int f(int i10, int i11, byte[] bArr) throws IOException {
        if ((bArr.length - i10) - i11 < 0 || (i10 | i11) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return 0;
        }
        int i12 = this.f18197f;
        int i13 = this.f18199h;
        int i14 = i12 - i13;
        if (i14 > 0) {
            int iMin = Math.min(i11, i14);
            System.arraycopy(this.f18196e, this.f18199h, bArr, i10, iMin);
            this.f18199h += iMin;
            return iMin;
        }
        int iMin2 = Math.min(this.f18202k, Integer.MAX_VALUE) - (this.f18201j + i13);
        if (iMin2 <= 0) {
            return -1;
        }
        try {
            int i15 = this.f18195d.read(bArr, i10, Math.min(i11, iMin2));
            if (i15 != -1) {
                this.f18201j += i15;
            }
            return i15;
        } catch (C1603d2 e10) {
            e10.f17955a = true;
            throw e10;
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final void g(int i10) throws C1603d2 {
        InputStream inputStream = this.f18195d;
        int i11 = this.f18197f;
        int i12 = this.f18199h;
        int i13 = i11 - i12;
        if (i10 <= i13 && i10 >= 0) {
            this.f18199h = i12 + i10;
            return;
        }
        if (i10 < 0) {
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i14 = this.f18201j + i12;
        if (P(i14, i10, Integer.MAX_VALUE)) {
            throw new C1603d2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i15 = this.f18202k;
        if (P(i14, i10, i15)) {
            if (i15 >= i14) {
                g(i15 - i14);
            }
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f18201j = i14;
        this.f18197f = 0;
        this.f18199h = 0;
        while (i13 < i10) {
            long j10 = i10 - i13;
            try {
                try {
                    long jSkip = inputStream.skip(j10);
                    if (jSkip < 0 || jSkip > j10) {
                        String strValueOf = String.valueOf(inputStream.getClass());
                        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 31 + String.valueOf(jSkip).length() + 41);
                        sb2.append(strValueOf);
                        sb2.append("#skip returned invalid result: ");
                        sb2.append(jSkip);
                        sb2.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb2.toString());
                    }
                    if (jSkip == 0) {
                        break;
                    } else {
                        i13 += (int) jSkip;
                    }
                } catch (C1603d2 e10) {
                    e10.f17955a = true;
                    throw e10;
                }
            } catch (Throwable th) {
                this.f18201j += i13;
                J();
                throw th;
            }
        }
        this.f18201j += i13;
        J();
        if (i13 >= i10) {
            return;
        }
        int i16 = this.f18197f;
        int i17 = i16 - this.f18199h;
        this.f18199h = i16;
        K(1);
        while (true) {
            int i18 = i10 - i17;
            int i19 = this.f18197f;
            if (i18 <= i19) {
                this.f18199h = i18;
                return;
            } else {
                i17 += i19;
                this.f18199h = i19;
                K(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int k() throws C1603d2 {
        if (c()) {
            this.f18200i = 0;
            return 0;
        }
        int iF = F();
        this.f18200i = iF;
        if ((iF >>> 3) != 0) {
            return iF;
        }
        throw new C1603d2("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final void l(int i10) throws C1603d2 {
        if (this.f18200i != i10) {
            throw new C1603d2("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final boolean m(int i10) throws C1603d2 {
        int i11 = i10 & 7;
        int i12 = 0;
        if (i11 != 0) {
            if (i11 == 1) {
                g(8);
                return true;
            }
            if (i11 == 2) {
                g(F());
                return true;
            }
            if (i11 == 3) {
                j();
                l(((i10 >>> 3) << 3) | 4);
                return true;
            }
            if (i11 == 4) {
                if (this.f18221b == 0) {
                    l(0);
                }
                return false;
            }
            if (i11 != 5) {
                throw new C1586c2("Protocol message tag had invalid wire type.");
            }
            g(4);
            return true;
        }
        int i13 = this.f18197f - this.f18199h;
        byte[] bArr = this.f18196e;
        if (i13 >= 10) {
            while (i12 < 10) {
                int i14 = this.f18199h;
                this.f18199h = i14 + 1;
                if (bArr[i14] < 0) {
                    i12++;
                }
            }
            throw new C1603d2("CodedInputStream encountered a malformed varint.");
        }
        while (i12 < 10) {
            if (this.f18199h == this.f18197f) {
                K(1);
            }
            int i15 = this.f18199h;
            this.f18199h = i15 + 1;
            if (bArr[i15] < 0) {
                i12++;
            }
        }
        throw new C1603d2("CodedInputStream encountered a malformed varint.");
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final double n() {
        return Double.longBitsToDouble(I());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final float o() {
        return Float.intBitsToFloat(R());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final long p() {
        return G();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final long q() {
        return G();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int r() {
        return F();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final long s() {
        return I();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int t() {
        return R();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final boolean u() {
        return G() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final String v() throws C1603d2 {
        int iF = F();
        byte[] bArr = this.f18196e;
        if (iF > 0) {
            int i10 = this.f18197f;
            int i11 = this.f18199h;
            if (iF <= i10 - i11) {
                String str = new String(bArr, i11, iF, StandardCharsets.UTF_8);
                this.f18199h += iF;
                return str;
            }
        }
        if (iF == 0) {
            return "";
        }
        if (iF < 0) {
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (iF > this.f18197f) {
            return new String(M(iF), StandardCharsets.UTF_8);
        }
        K(iF);
        String str2 = new String(bArr, this.f18199h, iF, StandardCharsets.UTF_8);
        this.f18199h += iF;
        return str2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final String w() throws IOException {
        int iF = F();
        int i10 = this.f18199h;
        int i11 = this.f18197f;
        int i12 = i11 - i10;
        byte[] bArrM = this.f18196e;
        if (iF <= i12 && iF > 0) {
            this.f18199h = i10 + iF;
        } else {
            if (iF == 0) {
                return "";
            }
            if (iF < 0) {
                throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i10 = 0;
            if (iF <= i11) {
                K(iF);
                this.f18199h = iF;
            } else {
                bArrM = M(iF);
            }
        }
        return V2.d(i10, iF, bArrM);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final C1737l1 x() throws IOException {
        int iF = F();
        int i10 = this.f18197f;
        int i11 = this.f18199h;
        int i12 = i10 - i11;
        byte[] bArr = this.f18196e;
        if (iF <= i12 && iF > 0) {
            C1737l1 c1737l1P = AbstractC1754m1.p(i11, iF, bArr);
            this.f18199h += iF;
            return c1737l1P;
        }
        if (iF == 0) {
            return AbstractC1754m1.f18152b;
        }
        if (iF < 0) {
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrN = N(iF);
        if (bArrN != null) {
            return AbstractC1754m1.p(0, bArrN.length, bArrN);
        }
        int i13 = this.f18199h;
        int i14 = this.f18197f;
        int i15 = i14 - i13;
        this.f18201j += i14;
        this.f18199h = 0;
        this.f18197f = 0;
        ArrayList<byte[]> arrayListO = O(iF - i15);
        byte[] bArr2 = new byte[iF];
        System.arraycopy(bArr, i13, bArr2, 0, i15);
        for (byte[] bArr3 : arrayListO) {
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i15, length);
            i15 += length;
        }
        try {
            C1737l1 c1737l1 = AbstractC1754m1.f18152b;
            return iF == 0 ? AbstractC1754m1.f18152b : new C1737l1(bArr2);
        } catch (C1603d2 e10) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final byte[] y() throws C1603d2 {
        int iF = F();
        int i10 = this.f18197f;
        int i11 = this.f18199h;
        if (iF > i10 - i11 || iF <= 0) {
            if (iF >= 0) {
                return M(iF);
            }
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(this.f18196e, i11, i11 + iF);
        this.f18199h += iF;
        return bArrCopyOfRange;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int z() {
        return F();
    }
}
