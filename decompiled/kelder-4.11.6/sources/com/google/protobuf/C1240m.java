package com.google.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import u.AbstractC1781v;

/* renamed from: com.google.protobuf.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1240m extends AbstractC1244o {

    /* renamed from: c, reason: collision with root package name */
    public final InputStream f8371c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f8372d;

    /* renamed from: e, reason: collision with root package name */
    public int f8373e;

    /* renamed from: f, reason: collision with root package name */
    public int f8374f;

    /* renamed from: g, reason: collision with root package name */
    public int f8375g;

    /* renamed from: h, reason: collision with root package name */
    public int f8376h;

    /* renamed from: i, reason: collision with root package name */
    public int f8377i;
    public int j = Integer.MAX_VALUE;

    public C1240m(InputStream inputStream) {
        V.a(inputStream, "input");
        this.f8371c = inputStream;
        this.f8372d = new byte[4096];
        this.f8373e = 0;
        this.f8375g = 0;
        this.f8377i = 0;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int A() {
        return J();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long B() {
        return K();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final boolean C(int i5) {
        int i6 = i5 & 7;
        int i7 = 0;
        if (i6 != 0) {
            if (i6 == 1) {
                O(8);
                return true;
            }
            if (i6 == 2) {
                O(J());
                return true;
            }
            if (i6 == 3) {
                D();
                a(((i5 >>> 3) << 3) | 4);
                return true;
            }
            if (i6 == 4) {
                return false;
            }
            if (i6 != 5) {
                throw X.c();
            }
            O(4);
            return true;
        }
        int i8 = this.f8373e - this.f8375g;
        byte[] bArr = this.f8372d;
        if (i8 >= 10) {
            while (i7 < 10) {
                int i9 = this.f8375g;
                this.f8375g = i9 + 1;
                if (bArr[i9] < 0) {
                    i7++;
                }
            }
            throw X.d();
        }
        while (i7 < 10) {
            if (this.f8375g == this.f8373e) {
                N(1);
            }
            int i10 = this.f8375g;
            this.f8375g = i10 + 1;
            if (bArr[i10] < 0) {
                i7++;
            }
        }
        throw X.d();
        return true;
    }

    public final byte[] E(int i5) {
        byte[] F5 = F(i5);
        if (F5 != null) {
            return F5;
        }
        int i6 = this.f8375g;
        int i7 = this.f8373e;
        int i8 = i7 - i6;
        this.f8377i += i7;
        this.f8375g = 0;
        this.f8373e = 0;
        ArrayList G5 = G(i5 - i8);
        byte[] bArr = new byte[i5];
        System.arraycopy(this.f8372d, i6, bArr, 0, i8);
        Iterator it = G5.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i8, bArr2.length);
            i8 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] F(int i5) {
        if (i5 == 0) {
            return V.f8301b;
        }
        if (i5 < 0) {
            throw X.e();
        }
        int i6 = this.f8377i;
        int i7 = this.f8375g;
        int i8 = i6 + i7 + i5;
        if (i8 - Integer.MAX_VALUE > 0) {
            throw new X("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i9 = this.j;
        if (i8 > i9) {
            O((i9 - i6) - i7);
            throw X.g();
        }
        int i10 = this.f8373e - i7;
        int i11 = i5 - i10;
        InputStream inputStream = this.f8371c;
        if (i11 >= 4096) {
            try {
                if (i11 > inputStream.available()) {
                    return null;
                }
            } catch (X e6) {
                e6.f8302S = true;
                throw e6;
            }
        }
        byte[] bArr = new byte[i5];
        System.arraycopy(this.f8372d, this.f8375g, bArr, 0, i10);
        this.f8377i += this.f8373e;
        this.f8375g = 0;
        this.f8373e = 0;
        while (i10 < i5) {
            try {
                int read = inputStream.read(bArr, i10, i5 - i10);
                if (read == -1) {
                    throw X.g();
                }
                this.f8377i += read;
                i10 += read;
            } catch (X e7) {
                e7.f8302S = true;
                throw e7;
            }
        }
        return bArr;
    }

    public final ArrayList G(int i5) {
        ArrayList arrayList = new ArrayList();
        while (i5 > 0) {
            int min = Math.min(i5, 4096);
            byte[] bArr = new byte[min];
            int i6 = 0;
            while (i6 < min) {
                int read = this.f8371c.read(bArr, i6, min - i6);
                if (read == -1) {
                    throw X.g();
                }
                this.f8377i += read;
                i6 += read;
            }
            i5 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int H() {
        int i5 = this.f8375g;
        if (this.f8373e - i5 < 4) {
            N(4);
            i5 = this.f8375g;
        }
        this.f8375g = i5 + 4;
        byte[] bArr = this.f8372d;
        return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
    }

    public final long I() {
        int i5 = this.f8375g;
        if (this.f8373e - i5 < 8) {
            N(8);
            i5 = this.f8375g;
        }
        this.f8375g = i5 + 8;
        byte[] bArr = this.f8372d;
        return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
    }

    public final int J() {
        int i5;
        int i6 = this.f8375g;
        int i7 = this.f8373e;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f8372d;
            byte b2 = bArr[i6];
            if (b2 >= 0) {
                this.f8375g = i8;
                return b2;
            }
            if (i7 - i8 >= 9) {
                int i9 = i6 + 2;
                int i10 = (bArr[i8] << 7) ^ b2;
                if (i10 < 0) {
                    i5 = i10 ^ (-128);
                } else {
                    int i11 = i6 + 3;
                    int i12 = (bArr[i9] << 14) ^ i10;
                    if (i12 >= 0) {
                        i5 = i12 ^ 16256;
                    } else {
                        int i13 = i6 + 4;
                        int i14 = i12 ^ (bArr[i11] << 21);
                        if (i14 < 0) {
                            i5 = (-2080896) ^ i14;
                        } else {
                            i11 = i6 + 5;
                            byte b4 = bArr[i13];
                            int i15 = (i14 ^ (b4 << 28)) ^ 266354560;
                            if (b4 < 0) {
                                i13 = i6 + 6;
                                if (bArr[i11] < 0) {
                                    i11 = i6 + 7;
                                    if (bArr[i13] < 0) {
                                        i13 = i6 + 8;
                                        if (bArr[i11] < 0) {
                                            i11 = i6 + 9;
                                            if (bArr[i13] < 0) {
                                                int i16 = i6 + 10;
                                                if (bArr[i11] >= 0) {
                                                    i9 = i16;
                                                    i5 = i15;
                                                }
                                            }
                                        }
                                    }
                                }
                                i5 = i15;
                            }
                            i5 = i15;
                        }
                        i9 = i13;
                    }
                    i9 = i11;
                }
                this.f8375g = i9;
                return i5;
            }
        }
        return (int) L();
    }

    public final long K() {
        long j;
        long j6;
        long j7;
        long j8;
        int i5 = this.f8375g;
        int i6 = this.f8373e;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f8372d;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                this.f8375g = i7;
                return b2;
            }
            if (i6 - i7 >= 9) {
                int i8 = i5 + 2;
                int i9 = (bArr[i7] << 7) ^ b2;
                if (i9 < 0) {
                    j = i9 ^ (-128);
                } else {
                    int i10 = i5 + 3;
                    int i11 = (bArr[i8] << 14) ^ i9;
                    if (i11 >= 0) {
                        j = i11 ^ 16256;
                        i8 = i10;
                    } else {
                        int i12 = i5 + 4;
                        int i13 = i11 ^ (bArr[i10] << 21);
                        if (i13 < 0) {
                            j8 = (-2080896) ^ i13;
                        } else {
                            long j9 = i13;
                            i8 = i5 + 5;
                            long j10 = j9 ^ (bArr[i12] << 28);
                            if (j10 >= 0) {
                                j7 = 266354560;
                            } else {
                                i12 = i5 + 6;
                                long j11 = j10 ^ (bArr[i8] << 35);
                                if (j11 < 0) {
                                    j6 = -34093383808L;
                                } else {
                                    i8 = i5 + 7;
                                    j10 = j11 ^ (bArr[i12] << 42);
                                    if (j10 >= 0) {
                                        j7 = 4363953127296L;
                                    } else {
                                        i12 = i5 + 8;
                                        j11 = j10 ^ (bArr[i8] << 49);
                                        if (j11 < 0) {
                                            j6 = -558586000294016L;
                                        } else {
                                            i8 = i5 + 9;
                                            long j12 = (j11 ^ (bArr[i12] << 56)) ^ 71499008037633920L;
                                            if (j12 < 0) {
                                                int i14 = i5 + 10;
                                                if (bArr[i8] >= 0) {
                                                    i8 = i14;
                                                }
                                            }
                                            j = j12;
                                        }
                                    }
                                }
                                j8 = j6 ^ j11;
                            }
                            j = j7 ^ j10;
                        }
                        i8 = i12;
                        j = j8;
                    }
                }
                this.f8375g = i8;
                return j;
            }
        }
        return L();
    }

    public final long L() {
        long j = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            if (this.f8375g == this.f8373e) {
                N(1);
            }
            int i6 = this.f8375g;
            this.f8375g = i6 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i5;
            if ((this.f8372d[i6] & 128) == 0) {
                return j;
            }
        }
        throw X.d();
    }

    public final void M() {
        int i5 = this.f8373e + this.f8374f;
        this.f8373e = i5;
        int i6 = this.f8377i + i5;
        int i7 = this.j;
        if (i6 <= i7) {
            this.f8374f = 0;
            return;
        }
        int i8 = i6 - i7;
        this.f8374f = i8;
        this.f8373e = i5 - i8;
    }

    public final void N(int i5) {
        if (P(i5)) {
            return;
        }
        if (i5 <= (Integer.MAX_VALUE - this.f8377i) - this.f8375g) {
            throw X.g();
        }
        throw new X("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void O(int i5) {
        int i6 = this.f8373e;
        int i7 = this.f8375g;
        if (i5 <= i6 - i7 && i5 >= 0) {
            this.f8375g = i7 + i5;
            return;
        }
        InputStream inputStream = this.f8371c;
        if (i5 < 0) {
            throw X.e();
        }
        int i8 = this.f8377i;
        int i9 = i8 + i7;
        int i10 = i9 + i5;
        int i11 = this.j;
        if (i10 > i11) {
            O((i11 - i8) - i7);
            throw X.g();
        }
        this.f8377i = i9;
        int i12 = i6 - i7;
        this.f8373e = 0;
        this.f8375g = 0;
        while (i12 < i5) {
            long j = i5 - i12;
            try {
                try {
                    long skip = inputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i12 += (int) skip;
                    }
                } catch (X e6) {
                    e6.f8302S = true;
                    throw e6;
                }
            } catch (Throwable th) {
                this.f8377i += i12;
                M();
                throw th;
            }
        }
        this.f8377i += i12;
        M();
        if (i12 >= i5) {
            return;
        }
        int i13 = this.f8373e;
        int i14 = i13 - this.f8375g;
        this.f8375g = i13;
        N(1);
        while (true) {
            int i15 = i5 - i14;
            int i16 = this.f8373e;
            if (i15 <= i16) {
                this.f8375g = i15;
                return;
            } else {
                i14 += i16;
                this.f8375g = i16;
                N(1);
            }
        }
    }

    public final boolean P(int i5) {
        int i6 = this.f8375g;
        int i7 = i6 + i5;
        int i8 = this.f8373e;
        if (i7 <= i8) {
            throw new IllegalStateException(AbstractC1781v.c(i5, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i9 = this.f8377i;
        if (i5 <= (Integer.MAX_VALUE - i9) - i6 && i9 + i6 + i5 <= this.j) {
            byte[] bArr = this.f8372d;
            if (i6 > 0) {
                if (i8 > i6) {
                    System.arraycopy(bArr, i6, bArr, 0, i8 - i6);
                }
                this.f8377i += i6;
                this.f8373e -= i6;
                this.f8375g = 0;
            }
            int i10 = this.f8373e;
            int min = Math.min(bArr.length - i10, (Integer.MAX_VALUE - this.f8377i) - i10);
            InputStream inputStream = this.f8371c;
            try {
                int read = inputStream.read(bArr, i10, min);
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f8373e += read;
                    M();
                    if (this.f8373e >= i5) {
                        return true;
                    }
                    return P(i5);
                }
            } catch (X e6) {
                e6.f8302S = true;
                throw e6;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final void a(int i5) {
        if (this.f8376h != i5) {
            throw new X("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int d() {
        return this.f8377i + this.f8375g;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final boolean e() {
        return this.f8375g == this.f8373e && !P(1);
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final void h(int i5) {
        this.j = i5;
        M();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int i(int i5) {
        if (i5 < 0) {
            throw X.e();
        }
        int i6 = this.f8377i + this.f8375g + i5;
        int i7 = this.j;
        if (i6 > i7) {
            throw X.g();
        }
        this.j = i6;
        M();
        return i7;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final boolean j() {
        return K() != 0;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final C1234j k() {
        int J5 = J();
        int i5 = this.f8373e;
        int i6 = this.f8375g;
        int i7 = i5 - i6;
        byte[] bArr = this.f8372d;
        if (J5 <= i7 && J5 > 0) {
            C1234j c6 = AbstractC1236k.c(bArr, i6, J5);
            this.f8375g += J5;
            return c6;
        }
        if (J5 == 0) {
            return AbstractC1236k.f8359T;
        }
        if (J5 < 0) {
            throw X.e();
        }
        byte[] F5 = F(J5);
        if (F5 != null) {
            return AbstractC1236k.c(F5, 0, F5.length);
        }
        int i8 = this.f8375g;
        int i9 = this.f8373e;
        int i10 = i9 - i8;
        this.f8377i += i9;
        this.f8375g = 0;
        this.f8373e = 0;
        ArrayList G5 = G(J5 - i10);
        byte[] bArr2 = new byte[J5];
        System.arraycopy(bArr, i8, bArr2, 0, i10);
        Iterator it = G5.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i10, bArr3.length);
            i10 += bArr3.length;
        }
        C1234j c1234j = AbstractC1236k.f8359T;
        return new C1234j(bArr2);
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final double l() {
        return Double.longBitsToDouble(I());
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int m() {
        return J();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int n() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long o() {
        return I();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final float p() {
        return Float.intBitsToFloat(H());
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int q() {
        return J();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long r() {
        return K();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int t() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long u() {
        return I();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int v() {
        return AbstractC1244o.b(J());
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long w() {
        return AbstractC1244o.c(K());
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final String x() {
        int J5 = J();
        byte[] bArr = this.f8372d;
        if (J5 > 0) {
            int i5 = this.f8373e;
            int i6 = this.f8375g;
            if (J5 <= i5 - i6) {
                String str = new String(bArr, i6, J5, V.f8300a);
                this.f8375g += J5;
                return str;
            }
        }
        if (J5 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (J5 < 0) {
            throw X.e();
        }
        if (J5 > this.f8373e) {
            return new String(E(J5), V.f8300a);
        }
        N(J5);
        String str2 = new String(bArr, this.f8375g, J5, V.f8300a);
        this.f8375g += J5;
        return str2;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final String y() {
        int J5 = J();
        int i5 = this.f8375g;
        int i6 = this.f8373e;
        int i7 = i6 - i5;
        byte[] bArr = this.f8372d;
        if (J5 <= i7 && J5 > 0) {
            this.f8375g = i5 + J5;
        } else {
            if (J5 == 0) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            if (J5 < 0) {
                throw X.e();
            }
            i5 = 0;
            if (J5 <= i6) {
                N(J5);
                this.f8375g = J5;
            } else {
                bArr = E(J5);
            }
        }
        return U0.f8299a.j(bArr, i5, J5);
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int z() {
        if (e()) {
            this.f8376h = 0;
            return 0;
        }
        int J5 = J();
        this.f8376h = J5;
        if ((J5 >>> 3) != 0) {
            return J5;
        }
        throw X.a();
    }
}
