package androidx.datastore.preferences.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import u.AbstractC1781v;

/* renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0628k extends AbstractC0629l {

    /* renamed from: c, reason: collision with root package name */
    public final FileInputStream f5748c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f5749d;

    /* renamed from: e, reason: collision with root package name */
    public int f5750e;

    /* renamed from: f, reason: collision with root package name */
    public int f5751f;

    /* renamed from: g, reason: collision with root package name */
    public int f5752g;

    /* renamed from: h, reason: collision with root package name */
    public int f5753h;

    /* renamed from: i, reason: collision with root package name */
    public int f5754i;
    public int j = Integer.MAX_VALUE;

    public C0628k(FileInputStream fileInputStream) {
        Charset charset = A.f5644a;
        this.f5748c = fileInputStream;
        this.f5749d = new byte[4096];
        this.f5750e = 0;
        this.f5752g = 0;
        this.f5754i = 0;
    }

    public final byte[] A(int i5) {
        byte[] B6 = B(i5);
        if (B6 != null) {
            return B6;
        }
        int i6 = this.f5752g;
        int i7 = this.f5750e;
        int i8 = i7 - i6;
        this.f5754i += i7;
        this.f5752g = 0;
        this.f5750e = 0;
        ArrayList C4 = C(i5 - i8);
        byte[] bArr = new byte[i5];
        System.arraycopy(this.f5749d, i6, bArr, 0, i8);
        Iterator it = C4.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i8, bArr2.length);
            i8 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] B(int i5) {
        if (i5 == 0) {
            return A.f5645b;
        }
        if (i5 < 0) {
            throw C.d();
        }
        int i6 = this.f5754i;
        int i7 = this.f5752g;
        int i8 = i6 + i7 + i5;
        if (i8 - Integer.MAX_VALUE > 0) {
            throw new C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i9 = this.j;
        if (i8 > i9) {
            K((i9 - i6) - i7);
            throw C.e();
        }
        int i10 = this.f5750e - i7;
        int i11 = i5 - i10;
        FileInputStream fileInputStream = this.f5748c;
        if (i11 >= 4096) {
            try {
                if (i11 > fileInputStream.available()) {
                    return null;
                }
            } catch (C e6) {
                e6.f5646S = true;
                throw e6;
            }
        }
        byte[] bArr = new byte[i5];
        System.arraycopy(this.f5749d, this.f5752g, bArr, 0, i10);
        this.f5754i += this.f5750e;
        this.f5752g = 0;
        this.f5750e = 0;
        while (i10 < i5) {
            try {
                int read = fileInputStream.read(bArr, i10, i5 - i10);
                if (read == -1) {
                    throw C.e();
                }
                this.f5754i += read;
                i10 += read;
            } catch (C e7) {
                e7.f5646S = true;
                throw e7;
            }
        }
        return bArr;
    }

    public final ArrayList C(int i5) {
        ArrayList arrayList = new ArrayList();
        while (i5 > 0) {
            int min = Math.min(i5, 4096);
            byte[] bArr = new byte[min];
            int i6 = 0;
            while (i6 < min) {
                int read = this.f5748c.read(bArr, i6, min - i6);
                if (read == -1) {
                    throw C.e();
                }
                this.f5754i += read;
                i6 += read;
            }
            i5 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int D() {
        int i5 = this.f5752g;
        if (this.f5750e - i5 < 4) {
            J(4);
            i5 = this.f5752g;
        }
        this.f5752g = i5 + 4;
        byte[] bArr = this.f5749d;
        return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
    }

    public final long E() {
        int i5 = this.f5752g;
        if (this.f5750e - i5 < 8) {
            J(8);
            i5 = this.f5752g;
        }
        this.f5752g = i5 + 8;
        byte[] bArr = this.f5749d;
        return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
    }

    public final int F() {
        int i5;
        int i6 = this.f5752g;
        int i7 = this.f5750e;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f5749d;
            byte b2 = bArr[i6];
            if (b2 >= 0) {
                this.f5752g = i8;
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
                this.f5752g = i9;
                return i5;
            }
        }
        return (int) H();
    }

    public final long G() {
        long j;
        long j6;
        long j7;
        long j8;
        int i5 = this.f5752g;
        int i6 = this.f5750e;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f5749d;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                this.f5752g = i7;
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
                this.f5752g = i8;
                return j;
            }
        }
        return H();
    }

    public final long H() {
        long j = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            if (this.f5752g == this.f5750e) {
                J(1);
            }
            int i6 = this.f5752g;
            this.f5752g = i6 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i5;
            if ((this.f5749d[i6] & 128) == 0) {
                return j;
            }
        }
        throw C.c();
    }

    public final void I() {
        int i5 = this.f5750e + this.f5751f;
        this.f5750e = i5;
        int i6 = this.f5754i + i5;
        int i7 = this.j;
        if (i6 <= i7) {
            this.f5751f = 0;
            return;
        }
        int i8 = i6 - i7;
        this.f5751f = i8;
        this.f5750e = i5 - i8;
    }

    public final void J(int i5) {
        if (L(i5)) {
            return;
        }
        if (i5 <= (Integer.MAX_VALUE - this.f5754i) - this.f5752g) {
            throw C.e();
        }
        throw new C("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void K(int i5) {
        int i6 = this.f5750e;
        int i7 = this.f5752g;
        int i8 = i6 - i7;
        if (i5 <= i8 && i5 >= 0) {
            this.f5752g = i7 + i5;
            return;
        }
        FileInputStream fileInputStream = this.f5748c;
        if (i5 < 0) {
            throw C.d();
        }
        int i9 = this.f5754i;
        int i10 = i9 + i7;
        int i11 = i10 + i5;
        int i12 = this.j;
        if (i11 > i12) {
            K((i12 - i9) - i7);
            throw C.e();
        }
        this.f5754i = i10;
        this.f5750e = 0;
        this.f5752g = 0;
        while (i8 < i5) {
            long j = i5 - i8;
            try {
                try {
                    long skip = fileInputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i8 += (int) skip;
                    }
                } catch (C e6) {
                    e6.f5646S = true;
                    throw e6;
                }
            } catch (Throwable th) {
                this.f5754i += i8;
                I();
                throw th;
            }
        }
        this.f5754i += i8;
        I();
        if (i8 >= i5) {
            return;
        }
        int i13 = this.f5750e;
        int i14 = i13 - this.f5752g;
        this.f5752g = i13;
        J(1);
        while (true) {
            int i15 = i5 - i14;
            int i16 = this.f5750e;
            if (i15 <= i16) {
                this.f5752g = i15;
                return;
            } else {
                i14 += i16;
                this.f5752g = i16;
                J(1);
            }
        }
    }

    public final boolean L(int i5) {
        int i6 = this.f5752g;
        int i7 = i6 + i5;
        int i8 = this.f5750e;
        if (i7 <= i8) {
            throw new IllegalStateException(AbstractC1781v.c(i5, "refillBuffer() called when ", " bytes were already available in buffer"));
        }
        int i9 = this.f5754i;
        if (i5 <= (Integer.MAX_VALUE - i9) - i6 && i9 + i6 + i5 <= this.j) {
            byte[] bArr = this.f5749d;
            if (i6 > 0) {
                if (i8 > i6) {
                    System.arraycopy(bArr, i6, bArr, 0, i8 - i6);
                }
                this.f5754i += i6;
                this.f5750e -= i6;
                this.f5752g = 0;
            }
            int i10 = this.f5750e;
            int min = Math.min(bArr.length - i10, (Integer.MAX_VALUE - this.f5754i) - i10);
            FileInputStream fileInputStream = this.f5748c;
            try {
                int read = fileInputStream.read(bArr, i10, min);
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f5750e += read;
                    I();
                    if (this.f5750e >= i5) {
                        return true;
                    }
                    return L(i5);
                }
            } catch (C e6) {
                e6.f5646S = true;
                throw e6;
            }
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final void a(int i5) {
        if (this.f5753h != i5) {
            throw new C("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int b() {
        return this.f5754i + this.f5752g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final boolean c() {
        return this.f5752g == this.f5750e && !L(1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final void d(int i5) {
        this.j = i5;
        I();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int e(int i5) {
        if (i5 < 0) {
            throw C.d();
        }
        int i6 = this.f5754i + this.f5752g + i5;
        if (i6 < 0) {
            throw new C("Failed to parse the message.");
        }
        int i7 = this.j;
        if (i6 > i7) {
            throw C.e();
        }
        this.j = i6;
        I();
        return i7;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final boolean f() {
        return G() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final C0625h g() {
        int F5 = F();
        int i5 = this.f5750e;
        int i6 = this.f5752g;
        int i7 = i5 - i6;
        byte[] bArr = this.f5749d;
        if (F5 <= i7 && F5 > 0) {
            C0625h c6 = AbstractC0626i.c(bArr, i6, F5);
            this.f5752g += F5;
            return c6;
        }
        if (F5 == 0) {
            return AbstractC0626i.f5737T;
        }
        if (F5 < 0) {
            throw C.d();
        }
        byte[] B6 = B(F5);
        if (B6 != null) {
            return AbstractC0626i.c(B6, 0, B6.length);
        }
        int i8 = this.f5752g;
        int i9 = this.f5750e;
        int i10 = i9 - i8;
        this.f5754i += i9;
        this.f5752g = 0;
        this.f5750e = 0;
        ArrayList C4 = C(F5 - i10);
        byte[] bArr2 = new byte[F5];
        System.arraycopy(bArr, i8, bArr2, 0, i10);
        Iterator it = C4.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i10, bArr3.length);
            i10 += bArr3.length;
        }
        C0625h c0625h = AbstractC0626i.f5737T;
        return new C0625h(bArr2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final double h() {
        return Double.longBitsToDouble(E());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int i() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int j() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long k() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final float l() {
        return Float.intBitsToFloat(D());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int m() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long n() {
        return G();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int o() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long p() {
        return E();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int q() {
        int F5 = F();
        return (-(F5 & 1)) ^ (F5 >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long r() {
        long G5 = G();
        return (-(G5 & 1)) ^ (G5 >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final String s() {
        int F5 = F();
        byte[] bArr = this.f5749d;
        if (F5 > 0) {
            int i5 = this.f5750e;
            int i6 = this.f5752g;
            if (F5 <= i5 - i6) {
                String str = new String(bArr, i6, F5, A.f5644a);
                this.f5752g += F5;
                return str;
            }
        }
        if (F5 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (F5 < 0) {
            throw C.d();
        }
        if (F5 > this.f5750e) {
            return new String(A(F5), A.f5644a);
        }
        J(F5);
        String str2 = new String(bArr, this.f5752g, F5, A.f5644a);
        this.f5752g += F5;
        return str2;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final String t() {
        int F5 = F();
        int i5 = this.f5752g;
        int i6 = this.f5750e;
        int i7 = i6 - i5;
        byte[] bArr = this.f5749d;
        if (F5 <= i7 && F5 > 0) {
            this.f5752g = i5 + F5;
        } else {
            if (F5 == 0) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            if (F5 < 0) {
                throw C.d();
            }
            i5 = 0;
            if (F5 <= i6) {
                J(F5);
                this.f5752g = F5;
            } else {
                bArr = A(F5);
            }
        }
        return o0.f5778a.a(bArr, i5, F5);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int u() {
        if (c()) {
            this.f5753h = 0;
            return 0;
        }
        int F5 = F();
        this.f5753h = F5;
        if ((F5 >>> 3) != 0) {
            return F5;
        }
        throw new C("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int v() {
        return F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long w() {
        return G();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final boolean x(int i5) {
        int i6 = i5 & 7;
        int i7 = 0;
        if (i6 != 0) {
            if (i6 == 1) {
                K(8);
                return true;
            }
            if (i6 == 2) {
                K(F());
                return true;
            }
            if (i6 == 3) {
                y();
                a(((i5 >>> 3) << 3) | 4);
                return true;
            }
            if (i6 == 4) {
                return false;
            }
            if (i6 != 5) {
                throw C.b();
            }
            K(4);
            return true;
        }
        int i8 = this.f5750e - this.f5752g;
        byte[] bArr = this.f5749d;
        if (i8 >= 10) {
            while (i7 < 10) {
                int i9 = this.f5752g;
                this.f5752g = i9 + 1;
                if (bArr[i9] < 0) {
                    i7++;
                }
            }
            throw C.c();
        }
        while (i7 < 10) {
            if (this.f5752g == this.f5750e) {
                J(1);
            }
            int i10 = this.f5752g;
            this.f5752g = i10 + 1;
            if (bArr[i10] < 0) {
                i7++;
            }
        }
        throw C.c();
        return true;
    }
}
