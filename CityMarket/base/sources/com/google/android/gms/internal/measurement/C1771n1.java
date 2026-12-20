package com.google.android.gms.internal.measurement;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1771n1 extends AbstractC1805p1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f18169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18170e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f18171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18173h;

    public /* synthetic */ C1771n1(byte[] bArr, int i10, int i11, boolean z10, byte[] bArr2) {
        super(null);
        this.f18173h = Integer.MAX_VALUE;
        this.f18169d = bArr;
        this.f18170e = 0;
        this.f18171f = 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int A() {
        return F();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int B() {
        return I();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final long C() {
        return J();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int D() throws C1603d2 {
        int iF = F();
        return (-(iF & 1)) ^ (iF >>> 1);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final long E() throws C1603d2 {
        long jG = G();
        return (-(jG & 1)) ^ (jG >>> 1);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[PHI: r4
      0x0071: PHI (r4v5 int) = (r4v4 int), (r4v9 int), (r4v11 int) binds: [B:17:0x0044, B:21:0x0050, B:25:0x005c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int F() throws C1603d2 {
        try {
            int i10 = this.f18171f;
            byte[] bArr = this.f18169d;
            int i11 = i10 + 1;
            int i12 = bArr[i10];
            if (i12 < 0) {
                int i13 = i10 + 2;
                int i14 = (bArr[i11] << 7) ^ i12;
                if (i14 < 0) {
                    i12 = (i14 == true ? 1 : 0) ^ (-128);
                } else {
                    int i15 = i10 + 3;
                    int i16 = (i14 == true ? 1 : 0) ^ (bArr[i13] << 14);
                    if (i16 >= 0) {
                        int i17 = i16 ^ 16256;
                        i11 = i15;
                        i12 = i17;
                    } else {
                        i13 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            i12 = i18 ^ (-2080896);
                        } else {
                            int i19 = i10 + 5;
                            int i20 = bArr[i13];
                            int i21 = (i18 ^ (i20 << 28)) ^ 266354560;
                            if (i20 < 0) {
                                i13 = i10 + 6;
                                if (bArr[i19] < 0) {
                                    i19 = i10 + 7;
                                    if (bArr[i13] < 0) {
                                        i13 = i10 + 8;
                                        if (bArr[i19] < 0) {
                                            i19 = i10 + 9;
                                            if (bArr[i13] < 0) {
                                                int i22 = i10 + 10;
                                                if (bArr[i19] < 0) {
                                                    throw new C1603d2("CodedInputStream encountered a malformed varint.");
                                                }
                                                i12 = i21;
                                                i11 = i22;
                                            } else {
                                                int i23 = i19;
                                                i12 = i21;
                                                i11 = i23;
                                            }
                                        }
                                    } else {
                                        int i24 = i19;
                                        i12 = i21;
                                        i11 = i24;
                                    }
                                }
                                i12 = i21;
                            } else {
                                int i25 = i19;
                                i12 = i21;
                                i11 = i25;
                            }
                        }
                    }
                }
                i11 = i13;
            }
            this.f18171f = i11;
            if (i11 <= this.f18170e) {
                return i12;
            }
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        } catch (C1603d2 e10) {
            if (this.f18171f > this.f18170e) {
                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            throw e10;
        } catch (IndexOutOfBoundsException unused) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final long G() throws C1603d2 {
        long j10;
        long j11;
        long j12;
        int i10 = this.f18171f;
        int i11 = this.f18170e;
        byte[] bArr = this.f18169d;
        long j13 = 0;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f18171f = i12;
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
                            j10 = (-2080896) ^ i18;
                            i13 = i17;
                        } else {
                            i15 = i10 + 5;
                            long j14 = (((long) bArr[i17]) << 28) ^ ((long) i18);
                            if (j14 >= 0) {
                                j10 = j14 ^ 266354560;
                            } else {
                                i13 = i10 + 6;
                                long j15 = (((long) bArr[i15]) << 35) ^ j14;
                                if (j15 < 0) {
                                    j12 = -34093383808L;
                                } else {
                                    int i19 = i10 + 7;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 42);
                                    if (j16 >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        i13 = i10 + 8;
                                        j15 = j16 ^ (((long) bArr[i19]) << 49);
                                        if (j15 < 0) {
                                            j12 = -558586000294016L;
                                        } else {
                                            i19 = i10 + 9;
                                            j16 = j15 ^ (((long) bArr[i13]) << 56);
                                            if (j16 >= 0) {
                                                j11 = 71499008037633920L;
                                            } else {
                                                byte b11 = bArr[i19];
                                                long j17 = j16 ^ (((long) b11) << 63);
                                                if (j17 >= 0) {
                                                    int i20 = i10 + 10;
                                                    if (b11 >= 0) {
                                                        j10 = j17 ^ (-9151873028817141888L);
                                                        i13 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    j10 = j16 ^ j11;
                                    i13 = i19;
                                }
                                j10 = j12 ^ j15;
                            }
                        }
                    }
                    i13 = i15;
                }
                this.f18171f = i13;
                return j10;
            }
        }
        for (int i21 = 0; i21 < 64; i21 += 7) {
            int i22 = this.f18171f;
            if (i22 == this.f18170e) {
                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f18171f = i22 + 1;
            byte b12 = bArr[i22];
            j13 |= ((long) (b12 & 127)) << i21;
            if ((b12 & 128) == 0) {
                return j13;
            }
        }
        throw new C1603d2("CodedInputStream encountered a malformed varint.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int H(int i10) throws C1603d2 {
        if (i10 < 0) {
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i11 = this.f18171f;
        int i12 = i11 + i10;
        if (i12 < 0) {
            i12 = Integer.MAX_VALUE;
            if (i10 > Integer.MAX_VALUE - i11) {
                throw new C1603d2("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
        }
        int i13 = this.f18173h;
        if (i12 > i13) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f18173h = i12;
        if (i12 > 0) {
            i12 = 0;
        }
        this.f18170e = i12;
        return i13;
    }

    public final int I() throws C1603d2 {
        int i10 = this.f18171f;
        if (this.f18170e - i10 < 4) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f18171f = i10 + 4;
        byte[] bArr = this.f18169d;
        int i11 = bArr[i10] & 255;
        int i12 = bArr[i10 + 1] & 255;
        int i13 = bArr[i10 + 2] & 255;
        return ((bArr[i10 + 3] & 255) << 24) | (i12 << 8) | i11 | (i13 << 16);
    }

    public final long J() throws C1603d2 {
        int i10 = this.f18171f;
        if (this.f18170e - i10 < 8) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f18171f = i10 + 8;
        byte[] bArr = this.f18169d;
        long j10 = bArr[i10];
        long j11 = (((long) bArr[i10 + 1]) & 255) << 8;
        long j12 = bArr[i10 + 2];
        long j13 = bArr[i10 + 3];
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (j10 & 255) | j11 | ((j12 & 255) << 16) | ((j13 & 255) << 24) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 6] & 255) << 48);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final void a(int i10) {
        this.f18173h = i10;
        if (i10 > 0) {
            i10 = 0;
        }
        this.f18170e = i10;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int b() {
        int i10 = this.f18173h;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - this.f18171f;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final boolean c() {
        return this.f18171f == this.f18170e;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int d() {
        return this.f18171f;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final byte[] e(int i10) throws C1603d2 {
        if (i10 > 0) {
            int i11 = this.f18170e;
            int i12 = this.f18171f;
            if (i10 <= i11 - i12) {
                int i13 = i10 + i12;
                this.f18171f = i13;
                return Arrays.copyOfRange(this.f18169d, i12, i13);
            }
        }
        if (i10 > 0) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i10 == 0) {
            return W1.f17788a;
        }
        throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int f(int i10, int i11, byte[] bArr) {
        if ((bArr.length - i10) - i11 < 0 || (i10 | i11) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i11 == 0) {
            return 0;
        }
        int iMin = Math.min(i11, this.f18170e - this.f18171f);
        if (iMin == 0) {
            return -1;
        }
        System.arraycopy(this.f18169d, this.f18171f, bArr, i10, iMin);
        this.f18171f += iMin;
        return iMin;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final void g(int i10) throws C1603d2 {
        if (i10 >= 0) {
            int i11 = this.f18170e;
            int i12 = this.f18171f;
            if (i10 <= i11 - i12) {
                this.f18171f = i12 + i10;
                return;
            }
        }
        if (i10 >= 0) {
            throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int k() throws C1603d2 {
        if (c()) {
            this.f18172g = 0;
            return 0;
        }
        int iF = F();
        this.f18172g = iF;
        if ((iF >>> 3) != 0) {
            return iF;
        }
        throw new C1603d2("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final void l(int i10) throws C1603d2 {
        if (this.f18172g != i10) {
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
        int i13 = this.f18170e - this.f18171f;
        byte[] bArr = this.f18169d;
        if (i13 >= 10) {
            while (i12 < 10) {
                int i14 = this.f18171f;
                this.f18171f = i14 + 1;
                if (bArr[i14] < 0) {
                    i12++;
                }
            }
            throw new C1603d2("CodedInputStream encountered a malformed varint.");
        }
        while (i12 < 10) {
            int i15 = this.f18171f;
            if (i15 == this.f18170e) {
                throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f18171f = i15 + 1;
            if (bArr[i15] < 0) {
                i12++;
            }
        }
        throw new C1603d2("CodedInputStream encountered a malformed varint.");
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final double n() {
        return Double.longBitsToDouble(J());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final float o() {
        return Float.intBitsToFloat(I());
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
        return J();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int t() {
        return I();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final boolean u() {
        return G() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final String v() throws C1603d2 {
        int iF = F();
        if (iF > 0) {
            int i10 = this.f18170e;
            int i11 = this.f18171f;
            if (iF <= i10 - i11) {
                String str = new String(this.f18169d, i11, iF, StandardCharsets.UTF_8);
                this.f18171f += iF;
                return str;
            }
        }
        if (iF == 0) {
            return "";
        }
        if (iF < 0) {
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final String w() throws C1603d2 {
        int iF = F();
        if (iF > 0) {
            int i10 = this.f18170e;
            int i11 = this.f18171f;
            if (iF <= i10 - i11) {
                String strD = V2.d(i11, iF, this.f18169d);
                this.f18171f += iF;
                return strD;
            }
        }
        if (iF == 0) {
            return "";
        }
        if (iF <= 0) {
            throw new C1603d2("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new C1603d2("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final C1737l1 x() throws C1603d2 {
        int iF = F();
        if (iF > 0) {
            int i10 = this.f18170e;
            int i11 = this.f18171f;
            if (iF <= i10 - i11) {
                C1737l1 c1737l1P = AbstractC1754m1.p(i11, iF, this.f18169d);
                this.f18171f += iF;
                return c1737l1P;
            }
        }
        if (iF == 0) {
            return AbstractC1754m1.f18152b;
        }
        byte[] bArrE = e(iF);
        C1737l1 c1737l1 = AbstractC1754m1.f18152b;
        return bArrE.length == 0 ? AbstractC1754m1.f18152b : new C1737l1(bArrE);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final byte[] y() {
        return e(F());
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1805p1
    public final int z() {
        return F();
    }
}
