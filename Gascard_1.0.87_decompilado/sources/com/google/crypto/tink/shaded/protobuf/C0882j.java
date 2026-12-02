package com.google.crypto.tink.shaded.protobuf;

import B.AbstractC0025m0;
import androidx.datastore.preferences.protobuf.AbstractC0687j;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.crypto.tink.shaded.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0882j extends AbstractC0687j {

    /* renamed from: c, reason: collision with root package name */
    public final ByteArrayInputStream f7031c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f7032d;

    /* renamed from: e, reason: collision with root package name */
    public int f7033e;

    /* renamed from: f, reason: collision with root package name */
    public int f7034f;

    /* renamed from: g, reason: collision with root package name */
    public int f7035g;

    /* renamed from: h, reason: collision with root package name */
    public int f7036h;

    /* renamed from: i, reason: collision with root package name */
    public int f7037i;
    public int j = Integer.MAX_VALUE;

    public C0882j(ByteArrayInputStream byteArrayInputStream) {
        Charset charset = F.f6965a;
        this.f7031c = byteArrayInputStream;
        this.f7032d = new byte[RecognitionOptions.AZTEC];
        this.f7033e = 0;
        this.f7035g = 0;
        this.f7037i = 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final String A() {
        int M6 = M();
        byte[] bArr = this.f7032d;
        if (M6 > 0) {
            int i6 = this.f7033e;
            int i7 = this.f7035g;
            if (M6 <= i6 - i7) {
                String str = new String(bArr, i7, M6, F.f6965a);
                this.f7035g += M6;
                return str;
            }
        }
        if (M6 == 0) {
            return "";
        }
        if (M6 <= this.f7033e) {
            Q(M6);
            String str2 = new String(bArr, this.f7035g, M6, F.f6965a);
            this.f7035g += M6;
            return str2;
        }
        return new String(H(M6), F.f6965a);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final String B() {
        int M6 = M();
        int i6 = this.f7035g;
        int i7 = this.f7033e;
        int i8 = i7 - i6;
        byte[] bArr = this.f7032d;
        if (M6 <= i8 && M6 > 0) {
            this.f7035g = i6 + M6;
        } else {
            if (M6 == 0) {
                return "";
            }
            i6 = 0;
            if (M6 <= i7) {
                Q(M6);
                this.f7035g = M6;
            } else {
                bArr = H(M6);
            }
        }
        return x0.f7078a.a(bArr, i6, M6);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int C() {
        if (g()) {
            this.f7036h = 0;
            return 0;
        }
        int M6 = M();
        this.f7036h = M6;
        if ((M6 >>> 3) != 0) {
            return M6;
        }
        throw G.a();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int D() {
        return M();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long E() {
        return N();
    }

    public final byte[] H(int i6) {
        byte[] I4 = I(i6);
        if (I4 != null) {
            return I4;
        }
        int i7 = this.f7035g;
        int i8 = this.f7033e;
        int i9 = i8 - i7;
        this.f7037i += i8;
        this.f7035g = 0;
        this.f7033e = 0;
        ArrayList J6 = J(i6 - i9);
        byte[] bArr = new byte[i6];
        System.arraycopy(this.f7032d, i7, bArr, 0, i9);
        Iterator it = J6.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i9, bArr2.length);
            i9 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] I(int i6) {
        if (i6 == 0) {
            return F.f6966b;
        }
        if (i6 >= 0) {
            int i7 = this.f7037i;
            int i8 = this.f7035g;
            int i9 = i7 + i8 + i6;
            if (i9 - Integer.MAX_VALUE <= 0) {
                int i10 = this.j;
                if (i9 <= i10) {
                    int i11 = this.f7033e - i8;
                    int i12 = i6 - i11;
                    ByteArrayInputStream byteArrayInputStream = this.f7031c;
                    if (i12 >= 4096) {
                        try {
                            if (i12 > byteArrayInputStream.available()) {
                                return null;
                            }
                        } catch (G e5) {
                            e5.f6967H = true;
                            throw e5;
                        }
                    }
                    byte[] bArr = new byte[i6];
                    System.arraycopy(this.f7032d, this.f7035g, bArr, 0, i11);
                    this.f7037i += this.f7033e;
                    this.f7035g = 0;
                    this.f7033e = 0;
                    while (i11 < i6) {
                        try {
                            int read = byteArrayInputStream.read(bArr, i11, i6 - i11);
                            if (read != -1) {
                                this.f7037i += read;
                                i11 += read;
                            } else {
                                throw G.g();
                            }
                        } catch (G e6) {
                            e6.f6967H = true;
                            throw e6;
                        }
                    }
                    return bArr;
                }
                R((i10 - i7) - i8);
                throw G.g();
            }
            throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        throw G.e();
    }

    public final ArrayList J(int i6) {
        ArrayList arrayList = new ArrayList();
        while (i6 > 0) {
            int min = Math.min(i6, RecognitionOptions.AZTEC);
            byte[] bArr = new byte[min];
            int i7 = 0;
            while (i7 < min) {
                int read = this.f7031c.read(bArr, i7, min - i7);
                if (read != -1) {
                    this.f7037i += read;
                    i7 += read;
                } else {
                    throw G.g();
                }
            }
            i6 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int K() {
        int i6 = this.f7035g;
        if (this.f7033e - i6 < 4) {
            Q(4);
            i6 = this.f7035g;
        }
        this.f7035g = i6 + 4;
        byte[] bArr = this.f7032d;
        return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
    }

    public final long L() {
        int i6 = this.f7035g;
        if (this.f7033e - i6 < 8) {
            Q(8);
            i6 = this.f7035g;
        }
        this.f7035g = i6 + 8;
        byte[] bArr = this.f7032d;
        return ((bArr[i6 + 7] & 255) << 56) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48);
    }

    public final int M() {
        int i6;
        int i7 = this.f7035g;
        int i8 = this.f7033e;
        if (i8 != i7) {
            int i9 = i7 + 1;
            byte[] bArr = this.f7032d;
            byte b6 = bArr[i7];
            if (b6 >= 0) {
                this.f7035g = i9;
                return b6;
            }
            if (i8 - i9 >= 9) {
                int i10 = i7 + 2;
                int i11 = (bArr[i9] << 7) ^ b6;
                if (i11 < 0) {
                    i6 = i11 ^ (-128);
                } else {
                    int i12 = i7 + 3;
                    int i13 = (bArr[i10] << 14) ^ i11;
                    if (i13 >= 0) {
                        i6 = i13 ^ 16256;
                    } else {
                        int i14 = i7 + 4;
                        int i15 = i13 ^ (bArr[i12] << 21);
                        if (i15 < 0) {
                            i6 = (-2080896) ^ i15;
                        } else {
                            i12 = i7 + 5;
                            byte b7 = bArr[i14];
                            int i16 = (i15 ^ (b7 << 28)) ^ 266354560;
                            if (b7 < 0) {
                                i14 = i7 + 6;
                                if (bArr[i12] < 0) {
                                    i12 = i7 + 7;
                                    if (bArr[i14] < 0) {
                                        i14 = i7 + 8;
                                        if (bArr[i12] < 0) {
                                            i12 = i7 + 9;
                                            if (bArr[i14] < 0) {
                                                int i17 = i7 + 10;
                                                if (bArr[i12] >= 0) {
                                                    i10 = i17;
                                                    i6 = i16;
                                                }
                                            }
                                        }
                                    }
                                }
                                i6 = i16;
                            }
                            i6 = i16;
                        }
                        i10 = i14;
                    }
                    i10 = i12;
                }
                this.f7035g = i10;
                return i6;
            }
        }
        return (int) O();
    }

    public final long N() {
        long j;
        long j6;
        long j7;
        long j8;
        int i6 = this.f7035g;
        int i7 = this.f7033e;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f7032d;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f7035g = i8;
                return b6;
            }
            if (i7 - i8 >= 9) {
                int i9 = i6 + 2;
                int i10 = (bArr[i8] << 7) ^ b6;
                if (i10 < 0) {
                    j = i10 ^ (-128);
                } else {
                    int i11 = i6 + 3;
                    int i12 = (bArr[i9] << 14) ^ i10;
                    if (i12 >= 0) {
                        j = i12 ^ 16256;
                        i9 = i11;
                    } else {
                        int i13 = i6 + 4;
                        int i14 = i12 ^ (bArr[i11] << 21);
                        if (i14 < 0) {
                            j8 = (-2080896) ^ i14;
                        } else {
                            long j9 = i14;
                            i9 = i6 + 5;
                            long j10 = j9 ^ (bArr[i13] << 28);
                            if (j10 >= 0) {
                                j7 = 266354560;
                            } else {
                                i13 = i6 + 6;
                                long j11 = j10 ^ (bArr[i9] << 35);
                                if (j11 < 0) {
                                    j6 = -34093383808L;
                                } else {
                                    i9 = i6 + 7;
                                    j10 = j11 ^ (bArr[i13] << 42);
                                    if (j10 >= 0) {
                                        j7 = 4363953127296L;
                                    } else {
                                        i13 = i6 + 8;
                                        j11 = j10 ^ (bArr[i9] << 49);
                                        if (j11 < 0) {
                                            j6 = -558586000294016L;
                                        } else {
                                            i9 = i6 + 9;
                                            long j12 = (j11 ^ (bArr[i13] << 56)) ^ 71499008037633920L;
                                            if (j12 < 0) {
                                                int i15 = i6 + 10;
                                                if (bArr[i9] >= 0) {
                                                    i9 = i15;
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
                        i9 = i13;
                        j = j8;
                    }
                }
                this.f7035g = i9;
                return j;
            }
        }
        return O();
    }

    public final long O() {
        long j = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            if (this.f7035g == this.f7033e) {
                Q(1);
            }
            int i7 = this.f7035g;
            this.f7035g = i7 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i6;
            if ((this.f7032d[i7] & 128) == 0) {
                return j;
            }
        }
        throw G.d();
    }

    public final void P() {
        int i6 = this.f7033e + this.f7034f;
        this.f7033e = i6;
        int i7 = this.f7037i + i6;
        int i8 = this.j;
        if (i7 > i8) {
            int i9 = i7 - i8;
            this.f7034f = i9;
            this.f7033e = i6 - i9;
            return;
        }
        this.f7034f = 0;
    }

    public final void Q(int i6) {
        if (!S(i6)) {
            if (i6 > (Integer.MAX_VALUE - this.f7037i) - this.f7035g) {
                throw new IOException("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            throw G.g();
        }
    }

    public final void R(int i6) {
        int i7 = this.f7033e;
        int i8 = this.f7035g;
        int i9 = i7 - i8;
        if (i6 <= i9 && i6 >= 0) {
            this.f7035g = i8 + i6;
            return;
        }
        ByteArrayInputStream byteArrayInputStream = this.f7031c;
        if (i6 >= 0) {
            int i10 = this.f7037i;
            int i11 = i10 + i8;
            int i12 = i11 + i6;
            int i13 = this.j;
            if (i12 <= i13) {
                this.f7037i = i11;
                this.f7033e = 0;
                this.f7035g = 0;
                while (i9 < i6) {
                    long j = i6 - i9;
                    try {
                        try {
                            long skip = byteArrayInputStream.skip(j);
                            if (skip >= 0 && skip <= j) {
                                if (skip == 0) {
                                    break;
                                } else {
                                    i9 += (int) skip;
                                }
                            } else {
                                throw new IllegalStateException(byteArrayInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                            }
                        } catch (G e5) {
                            e5.f6967H = true;
                            throw e5;
                        }
                    } catch (Throwable th) {
                        this.f7037i += i9;
                        P();
                        throw th;
                    }
                }
                this.f7037i += i9;
                P();
                if (i9 < i6) {
                    int i14 = this.f7033e;
                    int i15 = i14 - this.f7035g;
                    this.f7035g = i14;
                    Q(1);
                    while (true) {
                        int i16 = i6 - i15;
                        int i17 = this.f7033e;
                        if (i16 > i17) {
                            i15 += i17;
                            this.f7035g = i17;
                            Q(1);
                        } else {
                            this.f7035g = i16;
                            return;
                        }
                    }
                }
            } else {
                R((i13 - i10) - i8);
                throw G.g();
            }
        } else {
            throw G.e();
        }
    }

    public final boolean S(int i6) {
        ByteArrayInputStream byteArrayInputStream = this.f7031c;
        int i7 = this.f7035g;
        int i8 = i7 + i6;
        int i9 = this.f7033e;
        if (i8 > i9) {
            int i10 = this.f7037i;
            if (i6 <= (Integer.MAX_VALUE - i10) - i7 && i10 + i7 + i6 <= this.j) {
                byte[] bArr = this.f7032d;
                if (i7 > 0) {
                    if (i9 > i7) {
                        System.arraycopy(bArr, i7, bArr, 0, i9 - i7);
                    }
                    this.f7037i += i7;
                    this.f7033e -= i7;
                    this.f7035g = 0;
                }
                int i11 = this.f7033e;
                try {
                    int read = byteArrayInputStream.read(bArr, i11, Math.min(bArr.length - i11, (Integer.MAX_VALUE - this.f7037i) - i11));
                    if (read != 0 && read >= -1 && read <= bArr.length) {
                        if (read > 0) {
                            this.f7033e += read;
                            P();
                            if (this.f7033e >= i6) {
                                return true;
                            }
                            return S(i6);
                        }
                    } else {
                        throw new IllegalStateException(byteArrayInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                    }
                } catch (G e5) {
                    e5.f6967H = true;
                    throw e5;
                }
            }
            return false;
        }
        throw new IllegalStateException(AbstractC0025m0.k("refillBuffer() called when ", i6, " bytes were already available in buffer"));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final void b(int i6) {
        if (this.f7036h == i6) {
        } else {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int f() {
        return this.f7037i + this.f7035g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final boolean g() {
        if (this.f7035g == this.f7033e && !S(1)) {
            return true;
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final void j(int i6) {
        this.j = i6;
        P();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int l(int i6) {
        if (i6 >= 0) {
            int i7 = this.f7037i + this.f7035g + i6;
            int i8 = this.j;
            if (i7 <= i8) {
                this.j = i7;
                P();
                return i8;
            }
            throw G.g();
        }
        throw G.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final boolean m() {
        if (N() != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final C0879g o() {
        int M6 = M();
        int i6 = this.f7033e;
        int i7 = this.f7035g;
        int i8 = i6 - i7;
        byte[] bArr = this.f7032d;
        if (M6 <= i8 && M6 > 0) {
            C0879g f2 = AbstractC0880h.f(bArr, i7, M6);
            this.f7035g += M6;
            return f2;
        }
        if (M6 == 0) {
            return AbstractC0880h.f7017L;
        }
        byte[] I4 = I(M6);
        if (I4 != null) {
            return AbstractC0880h.f(I4, 0, I4.length);
        }
        int i9 = this.f7035g;
        int i10 = this.f7033e;
        int i11 = i10 - i9;
        this.f7037i += i10;
        this.f7035g = 0;
        this.f7033e = 0;
        ArrayList J6 = J(M6 - i11);
        byte[] bArr2 = new byte[M6];
        System.arraycopy(bArr, i9, bArr2, 0, i11);
        Iterator it = J6.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i11, bArr3.length);
            i11 += bArr3.length;
        }
        C0879g c0879g = AbstractC0880h.f7017L;
        return new C0879g(bArr2);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final double p() {
        return Double.longBitsToDouble(L());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int q() {
        return M();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int r() {
        return K();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long s() {
        return L();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final float t() {
        return Float.intBitsToFloat(K());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int u() {
        return M();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long v() {
        return N();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int w() {
        return K();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long x() {
        return L();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int y() {
        return AbstractC0687j.d(M());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long z() {
        return AbstractC0687j.e(N());
    }
}
