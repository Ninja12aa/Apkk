package com.google.crypto.tink.shaded.protobuf;

import java.io.ByteArrayInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.utils.StringUtils;

/* renamed from: com.google.crypto.tink.shaded.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0595k extends E4.e {

    /* renamed from: c, reason: collision with root package name */
    public final ByteArrayInputStream f10880c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f10881d;

    /* renamed from: e, reason: collision with root package name */
    public int f10882e;

    /* renamed from: f, reason: collision with root package name */
    public int f10883f;

    /* renamed from: g, reason: collision with root package name */
    public int f10884g;

    /* renamed from: h, reason: collision with root package name */
    public int f10885h;

    /* renamed from: i, reason: collision with root package name */
    public int f10886i;

    /* renamed from: j, reason: collision with root package name */
    public int f10887j = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    public C0595k(ByteArrayInputStream byteArrayInputStream) {
        Charset charset = B.f10792a;
        this.f10880c = byteArrayInputStream;
        this.f10881d = new byte[4096];
        this.f10882e = 0;
        this.f10884g = 0;
        this.f10886i = 0;
    }

    @Override // E4.e
    public final String A() {
        int M8 = M();
        byte[] bArr = this.f10881d;
        if (M8 > 0) {
            int i9 = this.f10882e;
            int i10 = this.f10884g;
            if (M8 <= i9 - i10) {
                String str = new String(bArr, i10, M8, B.f10792a);
                this.f10884g += M8;
                return str;
            }
        }
        if (M8 == 0) {
            return StringUtils.EMPTY;
        }
        if (M8 > this.f10882e) {
            return new String(H(M8), B.f10792a);
        }
        Q(M8);
        String str2 = new String(bArr, this.f10884g, M8, B.f10792a);
        this.f10884g += M8;
        return str2;
    }

    @Override // E4.e
    public final String B() {
        int M8 = M();
        int i9 = this.f10884g;
        int i10 = this.f10882e;
        int i11 = i10 - i9;
        byte[] bArr = this.f10881d;
        if (M8 <= i11 && M8 > 0) {
            this.f10884g = i9 + M8;
        } else {
            if (M8 == 0) {
                return StringUtils.EMPTY;
            }
            i9 = 0;
            if (M8 <= i10) {
                Q(M8);
                this.f10884g = M8;
            } else {
                bArr = H(M8);
            }
        }
        return s0.f10915a.k(bArr, i9, M8);
    }

    @Override // E4.e
    public final int C() {
        if (g()) {
            this.f10885h = 0;
            return 0;
        }
        int M8 = M();
        this.f10885h = M8;
        if ((M8 >>> 3) != 0) {
            return M8;
        }
        throw D.a();
    }

    @Override // E4.e
    public final int D() {
        return M();
    }

    @Override // E4.e
    public final long E() {
        return N();
    }

    public final byte[] H(int i9) {
        byte[] I8 = I(i9);
        if (I8 != null) {
            return I8;
        }
        int i10 = this.f10884g;
        int i11 = this.f10882e;
        int i12 = i11 - i10;
        this.f10886i += i11;
        this.f10884g = 0;
        this.f10882e = 0;
        ArrayList J8 = J(i9 - i12);
        byte[] bArr = new byte[i9];
        System.arraycopy(this.f10881d, i10, bArr, 0, i12);
        Iterator it = J8.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            System.arraycopy(bArr2, 0, bArr, i12, bArr2.length);
            i12 += bArr2.length;
        }
        return bArr;
    }

    public final byte[] I(int i9) {
        if (i9 == 0) {
            return B.f10793b;
        }
        if (i9 < 0) {
            throw D.e();
        }
        int i10 = this.f10886i;
        int i11 = this.f10884g;
        int i12 = i10 + i11 + i9;
        if (i12 - com.google.android.gms.common.api.f.API_PRIORITY_OTHER > 0) {
            throw new D("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i13 = this.f10887j;
        if (i12 > i13) {
            R((i13 - i10) - i11);
            throw D.g();
        }
        int i14 = this.f10882e - i11;
        int i15 = i9 - i14;
        ByteArrayInputStream byteArrayInputStream = this.f10880c;
        if (i15 >= 4096) {
            try {
                if (i15 > byteArrayInputStream.available()) {
                    return null;
                }
            } catch (D e9) {
                e9.f10794a = true;
                throw e9;
            }
        }
        byte[] bArr = new byte[i9];
        System.arraycopy(this.f10881d, this.f10884g, bArr, 0, i14);
        this.f10886i += this.f10882e;
        this.f10884g = 0;
        this.f10882e = 0;
        while (i14 < i9) {
            try {
                int read = byteArrayInputStream.read(bArr, i14, i9 - i14);
                if (read == -1) {
                    throw D.g();
                }
                this.f10886i += read;
                i14 += read;
            } catch (D e10) {
                e10.f10794a = true;
                throw e10;
            }
        }
        return bArr;
    }

    public final ArrayList J(int i9) {
        ArrayList arrayList = new ArrayList();
        while (i9 > 0) {
            int min = Math.min(i9, 4096);
            byte[] bArr = new byte[min];
            int i10 = 0;
            while (i10 < min) {
                int read = this.f10880c.read(bArr, i10, min - i10);
                if (read == -1) {
                    throw D.g();
                }
                this.f10886i += read;
                i10 += read;
            }
            i9 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int K() {
        int i9 = this.f10884g;
        if (this.f10882e - i9 < 4) {
            Q(4);
            i9 = this.f10884g;
        }
        this.f10884g = i9 + 4;
        byte[] bArr = this.f10881d;
        return ((bArr[i9 + 3] & ForkServer.ERROR) << 24) | (bArr[i9] & ForkServer.ERROR) | ((bArr[i9 + 1] & ForkServer.ERROR) << 8) | ((bArr[i9 + 2] & ForkServer.ERROR) << 16);
    }

    public final long L() {
        int i9 = this.f10884g;
        if (this.f10882e - i9 < 8) {
            Q(8);
            i9 = this.f10884g;
        }
        this.f10884g = i9 + 8;
        byte[] bArr = this.f10881d;
        return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
    }

    public final int M() {
        int i9;
        int i10 = this.f10884g;
        int i11 = this.f10882e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f10881d;
            byte b9 = bArr[i10];
            if (b9 >= 0) {
                this.f10884g = i12;
                return b9;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                int i14 = (bArr[i12] << 7) ^ b9;
                if (i14 < 0) {
                    i9 = i14 ^ (-128);
                } else {
                    int i15 = i10 + 3;
                    int i16 = (bArr[i13] << 14) ^ i14;
                    if (i16 >= 0) {
                        i9 = i16 ^ 16256;
                    } else {
                        int i17 = i10 + 4;
                        int i18 = i16 ^ (bArr[i15] << 21);
                        if (i18 < 0) {
                            i9 = (-2080896) ^ i18;
                        } else {
                            i15 = i10 + 5;
                            byte b10 = bArr[i17];
                            int i19 = (i18 ^ (b10 << 28)) ^ 266354560;
                            if (b10 < 0) {
                                i17 = i10 + 6;
                                if (bArr[i15] < 0) {
                                    i15 = i10 + 7;
                                    if (bArr[i17] < 0) {
                                        i17 = i10 + 8;
                                        if (bArr[i15] < 0) {
                                            i15 = i10 + 9;
                                            if (bArr[i17] < 0) {
                                                int i20 = i10 + 10;
                                                if (bArr[i15] >= 0) {
                                                    i13 = i20;
                                                    i9 = i19;
                                                }
                                            }
                                        }
                                    }
                                }
                                i9 = i19;
                            }
                            i9 = i19;
                        }
                        i13 = i17;
                    }
                    i13 = i15;
                }
                this.f10884g = i13;
                return i9;
            }
        }
        return (int) O();
    }

    public final long N() {
        long j9;
        long j10;
        long j11;
        long j12;
        int i9 = this.f10884g;
        int i10 = this.f10882e;
        if (i10 != i9) {
            int i11 = i9 + 1;
            byte[] bArr = this.f10881d;
            byte b9 = bArr[i9];
            if (b9 >= 0) {
                this.f10884g = i11;
                return b9;
            }
            if (i10 - i11 >= 9) {
                int i12 = i9 + 2;
                int i13 = (bArr[i11] << 7) ^ b9;
                if (i13 < 0) {
                    j9 = i13 ^ (-128);
                } else {
                    int i14 = i9 + 3;
                    int i15 = (bArr[i12] << 14) ^ i13;
                    if (i15 >= 0) {
                        j9 = i15 ^ 16256;
                        i12 = i14;
                    } else {
                        int i16 = i9 + 4;
                        int i17 = i15 ^ (bArr[i14] << 21);
                        if (i17 < 0) {
                            j12 = (-2080896) ^ i17;
                        } else {
                            long j13 = i17;
                            i12 = i9 + 5;
                            long j14 = j13 ^ (bArr[i16] << 28);
                            if (j14 >= 0) {
                                j11 = 266354560;
                            } else {
                                i16 = i9 + 6;
                                long j15 = j14 ^ (bArr[i12] << 35);
                                if (j15 < 0) {
                                    j10 = -34093383808L;
                                } else {
                                    i12 = i9 + 7;
                                    j14 = j15 ^ (bArr[i16] << 42);
                                    if (j14 >= 0) {
                                        j11 = 4363953127296L;
                                    } else {
                                        i16 = i9 + 8;
                                        j15 = j14 ^ (bArr[i12] << 49);
                                        if (j15 < 0) {
                                            j10 = -558586000294016L;
                                        } else {
                                            i12 = i9 + 9;
                                            long j16 = (j15 ^ (bArr[i16] << 56)) ^ 71499008037633920L;
                                            if (j16 < 0) {
                                                int i18 = i9 + 10;
                                                if (bArr[i12] >= 0) {
                                                    i12 = i18;
                                                }
                                            }
                                            j9 = j16;
                                        }
                                    }
                                }
                                j12 = j10 ^ j15;
                            }
                            j9 = j11 ^ j14;
                        }
                        i12 = i16;
                        j9 = j12;
                    }
                }
                this.f10884g = i12;
                return j9;
            }
        }
        return O();
    }

    public final long O() {
        long j9 = 0;
        for (int i9 = 0; i9 < 64; i9 += 7) {
            if (this.f10884g == this.f10882e) {
                Q(1);
            }
            int i10 = this.f10884g;
            this.f10884g = i10 + 1;
            j9 |= (r3 & Byte.MAX_VALUE) << i9;
            if ((this.f10881d[i10] & 128) == 0) {
                return j9;
            }
        }
        throw D.d();
    }

    public final void P() {
        int i9 = this.f10882e + this.f10883f;
        this.f10882e = i9;
        int i10 = this.f10886i + i9;
        int i11 = this.f10887j;
        if (i10 <= i11) {
            this.f10883f = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f10883f = i12;
        this.f10882e = i9 - i12;
    }

    public final void Q(int i9) {
        if (S(i9)) {
            return;
        }
        if (i9 <= (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.f10886i) - this.f10884g) {
            throw D.g();
        }
        throw new D("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void R(int i9) {
        int i10 = this.f10882e;
        int i11 = this.f10884g;
        int i12 = i10 - i11;
        if (i9 <= i12 && i9 >= 0) {
            this.f10884g = i11 + i9;
            return;
        }
        ByteArrayInputStream byteArrayInputStream = this.f10880c;
        if (i9 < 0) {
            throw D.e();
        }
        int i13 = this.f10886i;
        int i14 = i13 + i11;
        int i15 = i14 + i9;
        int i16 = this.f10887j;
        if (i15 > i16) {
            R((i16 - i13) - i11);
            throw D.g();
        }
        this.f10886i = i14;
        this.f10882e = 0;
        this.f10884g = 0;
        while (i12 < i9) {
            long j9 = i9 - i12;
            try {
                try {
                    long skip = byteArrayInputStream.skip(j9);
                    if (skip < 0 || skip > j9) {
                        throw new IllegalStateException(byteArrayInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i12 += (int) skip;
                    }
                } catch (D e9) {
                    e9.f10794a = true;
                    throw e9;
                }
            } catch (Throwable th) {
                this.f10886i += i12;
                P();
                throw th;
            }
        }
        this.f10886i += i12;
        P();
        if (i12 >= i9) {
            return;
        }
        int i17 = this.f10882e;
        int i18 = i17 - this.f10884g;
        this.f10884g = i17;
        Q(1);
        while (true) {
            int i19 = i9 - i18;
            int i20 = this.f10882e;
            if (i19 <= i20) {
                this.f10884g = i19;
                return;
            } else {
                i18 += i20;
                this.f10884g = i20;
                Q(1);
            }
        }
    }

    public final boolean S(int i9) {
        int i10 = this.f10884g;
        int i11 = i10 + i9;
        int i12 = this.f10882e;
        if (i11 <= i12) {
            throw new IllegalStateException(U4.e.g("refillBuffer() called when ", i9, " bytes were already available in buffer"));
        }
        int i13 = this.f10886i;
        if (i9 <= (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - i13) - i10 && i13 + i10 + i9 <= this.f10887j) {
            byte[] bArr = this.f10881d;
            if (i10 > 0) {
                if (i12 > i10) {
                    System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
                }
                this.f10886i += i10;
                this.f10882e -= i10;
                this.f10884g = 0;
            }
            int i14 = this.f10882e;
            int min = Math.min(bArr.length - i14, (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.f10886i) - i14);
            ByteArrayInputStream byteArrayInputStream = this.f10880c;
            try {
                int read = byteArrayInputStream.read(bArr, i14, min);
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(byteArrayInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f10882e += read;
                    P();
                    if (this.f10882e >= i9) {
                        return true;
                    }
                    return S(i9);
                }
            } catch (D e9) {
                e9.f10794a = true;
                throw e9;
            }
        }
        return false;
    }

    @Override // E4.e
    public final void b(int i9) {
        if (this.f10885h != i9) {
            throw new D("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // E4.e
    public final int f() {
        return this.f10886i + this.f10884g;
    }

    @Override // E4.e
    public final boolean g() {
        return this.f10884g == this.f10882e && !S(1);
    }

    @Override // E4.e
    public final void j(int i9) {
        this.f10887j = i9;
        P();
    }

    @Override // E4.e
    public final int l(int i9) {
        if (i9 < 0) {
            throw D.e();
        }
        int i10 = this.f10886i + this.f10884g + i9;
        int i11 = this.f10887j;
        if (i10 > i11) {
            throw D.g();
        }
        this.f10887j = i10;
        P();
        return i11;
    }

    @Override // E4.e
    public final boolean m() {
        return N() != 0;
    }

    @Override // E4.e
    public final C0592h o() {
        int M8 = M();
        int i9 = this.f10882e;
        int i10 = this.f10884g;
        int i11 = i9 - i10;
        byte[] bArr = this.f10881d;
        if (M8 <= i11 && M8 > 0) {
            C0592h w9 = AbstractC0593i.w(bArr, i10, M8);
            this.f10884g += M8;
            return w9;
        }
        if (M8 == 0) {
            return AbstractC0593i.f10868b;
        }
        byte[] I8 = I(M8);
        if (I8 != null) {
            return AbstractC0593i.w(I8, 0, I8.length);
        }
        int i12 = this.f10884g;
        int i13 = this.f10882e;
        int i14 = i13 - i12;
        this.f10886i += i13;
        this.f10884g = 0;
        this.f10882e = 0;
        ArrayList J8 = J(M8 - i14);
        byte[] bArr2 = new byte[M8];
        System.arraycopy(bArr, i12, bArr2, 0, i14);
        Iterator it = J8.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i14, bArr3.length);
            i14 += bArr3.length;
        }
        C0592h c0592h = AbstractC0593i.f10868b;
        return new C0592h(bArr2);
    }

    @Override // E4.e
    public final double p() {
        return Double.longBitsToDouble(L());
    }

    @Override // E4.e
    public final int q() {
        return M();
    }

    @Override // E4.e
    public final int r() {
        return K();
    }

    @Override // E4.e
    public final long s() {
        return L();
    }

    @Override // E4.e
    public final float t() {
        return Float.intBitsToFloat(K());
    }

    @Override // E4.e
    public final int u() {
        return M();
    }

    @Override // E4.e
    public final long v() {
        return N();
    }

    @Override // E4.e
    public final int w() {
        return K();
    }

    @Override // E4.e
    public final long x() {
        return L();
    }

    @Override // E4.e
    public final int y() {
        return E4.e.d(M());
    }

    @Override // E4.e
    public final long z() {
        return E4.e.e(N());
    }
}
