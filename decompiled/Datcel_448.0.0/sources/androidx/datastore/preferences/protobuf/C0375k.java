package androidx.datastore.preferences.protobuf;

import java.io.FileInputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.utils.StringUtils;

/* renamed from: androidx.datastore.preferences.protobuf.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0375k extends E4.e {

    /* renamed from: c, reason: collision with root package name */
    public final FileInputStream f8967c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f8968d;

    /* renamed from: e, reason: collision with root package name */
    public int f8969e;

    /* renamed from: f, reason: collision with root package name */
    public int f8970f;

    /* renamed from: g, reason: collision with root package name */
    public int f8971g;

    /* renamed from: h, reason: collision with root package name */
    public int f8972h;

    /* renamed from: i, reason: collision with root package name */
    public int f8973i;

    /* renamed from: j, reason: collision with root package name */
    public int f8974j = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    public C0375k(FileInputStream fileInputStream) {
        Charset charset = AbstractC0389z.f9030a;
        this.f8967c = fileInputStream;
        this.f8968d = new byte[4096];
        this.f8969e = 0;
        this.f8971g = 0;
        this.f8973i = 0;
    }

    @Override // E4.e
    public final String A() {
        int M8 = M();
        byte[] bArr = this.f8968d;
        if (M8 > 0) {
            int i9 = this.f8969e;
            int i10 = this.f8971g;
            if (M8 <= i9 - i10) {
                String str = new String(bArr, i10, M8, AbstractC0389z.f9030a);
                this.f8971g += M8;
                return str;
            }
        }
        if (M8 == 0) {
            return StringUtils.EMPTY;
        }
        if (M8 < 0) {
            throw B.d();
        }
        if (M8 > this.f8969e) {
            return new String(H(M8), AbstractC0389z.f9030a);
        }
        Q(M8);
        String str2 = new String(bArr, this.f8971g, M8, AbstractC0389z.f9030a);
        this.f8971g += M8;
        return str2;
    }

    @Override // E4.e
    public final String B() {
        int M8 = M();
        int i9 = this.f8971g;
        int i10 = this.f8969e;
        int i11 = i10 - i9;
        byte[] bArr = this.f8968d;
        if (M8 <= i11 && M8 > 0) {
            this.f8971g = i9 + M8;
        } else {
            if (M8 == 0) {
                return StringUtils.EMPTY;
            }
            if (M8 < 0) {
                throw B.d();
            }
            i9 = 0;
            if (M8 <= i10) {
                Q(M8);
                this.f8971g = M8;
            } else {
                bArr = H(M8);
            }
        }
        return n0.f8995a.b(bArr, i9, M8);
    }

    @Override // E4.e
    public final int C() {
        if (g()) {
            this.f8972h = 0;
            return 0;
        }
        int M8 = M();
        this.f8972h = M8;
        if ((M8 >>> 3) != 0) {
            return M8;
        }
        throw new B("Protocol message contained an invalid tag (zero).");
    }

    @Override // E4.e
    public final int D() {
        return M();
    }

    @Override // E4.e
    public final long E() {
        return N();
    }

    @Override // E4.e
    public final boolean F(int i9) {
        int i10 = i9 & 7;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 == 1) {
                R(8);
                return true;
            }
            if (i10 == 2) {
                R(M());
                return true;
            }
            if (i10 == 3) {
                G();
                b(((i9 >>> 3) << 3) | 4);
                return true;
            }
            if (i10 == 4) {
                return false;
            }
            if (i10 != 5) {
                throw B.b();
            }
            R(4);
            return true;
        }
        int i12 = this.f8969e - this.f8971g;
        byte[] bArr = this.f8968d;
        if (i12 >= 10) {
            while (i11 < 10) {
                int i13 = this.f8971g;
                this.f8971g = i13 + 1;
                if (bArr[i13] < 0) {
                    i11++;
                }
            }
            throw B.c();
        }
        while (i11 < 10) {
            if (this.f8971g == this.f8969e) {
                Q(1);
            }
            int i14 = this.f8971g;
            this.f8971g = i14 + 1;
            if (bArr[i14] < 0) {
                i11++;
            }
        }
        throw B.c();
        return true;
    }

    public final byte[] H(int i9) {
        byte[] I8 = I(i9);
        if (I8 != null) {
            return I8;
        }
        int i10 = this.f8971g;
        int i11 = this.f8969e;
        int i12 = i11 - i10;
        this.f8973i += i11;
        this.f8971g = 0;
        this.f8969e = 0;
        ArrayList J8 = J(i9 - i12);
        byte[] bArr = new byte[i9];
        System.arraycopy(this.f8968d, i10, bArr, 0, i12);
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
            return AbstractC0389z.f9031b;
        }
        if (i9 < 0) {
            throw B.d();
        }
        int i10 = this.f8973i;
        int i11 = this.f8971g;
        int i12 = i10 + i11 + i9;
        if (i12 - com.google.android.gms.common.api.f.API_PRIORITY_OTHER > 0) {
            throw new B("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }
        int i13 = this.f8974j;
        if (i12 > i13) {
            R((i13 - i10) - i11);
            throw B.e();
        }
        int i14 = this.f8969e - i11;
        int i15 = i9 - i14;
        FileInputStream fileInputStream = this.f8967c;
        if (i15 >= 4096) {
            try {
                if (i15 > fileInputStream.available()) {
                    return null;
                }
            } catch (B e9) {
                e9.f8864a = true;
                throw e9;
            }
        }
        byte[] bArr = new byte[i9];
        System.arraycopy(this.f8968d, this.f8971g, bArr, 0, i14);
        this.f8973i += this.f8969e;
        this.f8971g = 0;
        this.f8969e = 0;
        while (i14 < i9) {
            try {
                int read = fileInputStream.read(bArr, i14, i9 - i14);
                if (read == -1) {
                    throw B.e();
                }
                this.f8973i += read;
                i14 += read;
            } catch (B e10) {
                e10.f8864a = true;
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
                int read = this.f8967c.read(bArr, i10, min - i10);
                if (read == -1) {
                    throw B.e();
                }
                this.f8973i += read;
                i10 += read;
            }
            i9 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final int K() {
        int i9 = this.f8971g;
        if (this.f8969e - i9 < 4) {
            Q(4);
            i9 = this.f8971g;
        }
        this.f8971g = i9 + 4;
        byte[] bArr = this.f8968d;
        return ((bArr[i9 + 3] & ForkServer.ERROR) << 24) | (bArr[i9] & ForkServer.ERROR) | ((bArr[i9 + 1] & ForkServer.ERROR) << 8) | ((bArr[i9 + 2] & ForkServer.ERROR) << 16);
    }

    public final long L() {
        int i9 = this.f8971g;
        if (this.f8969e - i9 < 8) {
            Q(8);
            i9 = this.f8971g;
        }
        this.f8971g = i9 + 8;
        byte[] bArr = this.f8968d;
        return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
    }

    public final int M() {
        int i9;
        int i10 = this.f8971g;
        int i11 = this.f8969e;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f8968d;
            byte b9 = bArr[i10];
            if (b9 >= 0) {
                this.f8971g = i12;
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
                this.f8971g = i13;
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
        int i9 = this.f8971g;
        int i10 = this.f8969e;
        if (i10 != i9) {
            int i11 = i9 + 1;
            byte[] bArr = this.f8968d;
            byte b9 = bArr[i9];
            if (b9 >= 0) {
                this.f8971g = i11;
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
                this.f8971g = i12;
                return j9;
            }
        }
        return O();
    }

    public final long O() {
        long j9 = 0;
        for (int i9 = 0; i9 < 64; i9 += 7) {
            if (this.f8971g == this.f8969e) {
                Q(1);
            }
            int i10 = this.f8971g;
            this.f8971g = i10 + 1;
            j9 |= (r3 & Byte.MAX_VALUE) << i9;
            if ((this.f8968d[i10] & 128) == 0) {
                return j9;
            }
        }
        throw B.c();
    }

    public final void P() {
        int i9 = this.f8969e + this.f8970f;
        this.f8969e = i9;
        int i10 = this.f8973i + i9;
        int i11 = this.f8974j;
        if (i10 <= i11) {
            this.f8970f = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f8970f = i12;
        this.f8969e = i9 - i12;
    }

    public final void Q(int i9) {
        if (S(i9)) {
            return;
        }
        if (i9 <= (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.f8973i) - this.f8971g) {
            throw B.e();
        }
        throw new B("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    public final void R(int i9) {
        int i10 = this.f8969e;
        int i11 = this.f8971g;
        int i12 = i10 - i11;
        if (i9 <= i12 && i9 >= 0) {
            this.f8971g = i11 + i9;
            return;
        }
        FileInputStream fileInputStream = this.f8967c;
        if (i9 < 0) {
            throw B.d();
        }
        int i13 = this.f8973i;
        int i14 = i13 + i11;
        int i15 = i14 + i9;
        int i16 = this.f8974j;
        if (i15 > i16) {
            R((i16 - i13) - i11);
            throw B.e();
        }
        this.f8973i = i14;
        this.f8969e = 0;
        this.f8971g = 0;
        while (i12 < i9) {
            long j9 = i9 - i12;
            try {
                try {
                    long skip = fileInputStream.skip(j9);
                    if (skip < 0 || skip > j9) {
                        throw new IllegalStateException(fileInputStream.getClass() + "#skip returned invalid result: " + skip + "\nThe InputStream implementation is buggy.");
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i12 += (int) skip;
                    }
                } catch (B e9) {
                    e9.f8864a = true;
                    throw e9;
                }
            } catch (Throwable th) {
                this.f8973i += i12;
                P();
                throw th;
            }
        }
        this.f8973i += i12;
        P();
        if (i12 >= i9) {
            return;
        }
        int i17 = this.f8969e;
        int i18 = i17 - this.f8971g;
        this.f8971g = i17;
        Q(1);
        while (true) {
            int i19 = i9 - i18;
            int i20 = this.f8969e;
            if (i19 <= i20) {
                this.f8971g = i19;
                return;
            } else {
                i18 += i20;
                this.f8971g = i20;
                Q(1);
            }
        }
    }

    public final boolean S(int i9) {
        int i10 = this.f8971g;
        int i11 = i10 + i9;
        int i12 = this.f8969e;
        if (i11 <= i12) {
            throw new IllegalStateException(U4.e.g("refillBuffer() called when ", i9, " bytes were already available in buffer"));
        }
        int i13 = this.f8973i;
        if (i9 <= (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - i13) - i10 && i13 + i10 + i9 <= this.f8974j) {
            byte[] bArr = this.f8968d;
            if (i10 > 0) {
                if (i12 > i10) {
                    System.arraycopy(bArr, i10, bArr, 0, i12 - i10);
                }
                this.f8973i += i10;
                this.f8969e -= i10;
                this.f8971g = 0;
            }
            int i14 = this.f8969e;
            int min = Math.min(bArr.length - i14, (com.google.android.gms.common.api.f.API_PRIORITY_OTHER - this.f8973i) - i14);
            FileInputStream fileInputStream = this.f8967c;
            try {
                int read = fileInputStream.read(bArr, i14, min);
                if (read == 0 || read < -1 || read > bArr.length) {
                    throw new IllegalStateException(fileInputStream.getClass() + "#read(byte[]) returned invalid result: " + read + "\nThe InputStream implementation is buggy.");
                }
                if (read > 0) {
                    this.f8969e += read;
                    P();
                    if (this.f8969e >= i9) {
                        return true;
                    }
                    return S(i9);
                }
            } catch (B e9) {
                e9.f8864a = true;
                throw e9;
            }
        }
        return false;
    }

    @Override // E4.e
    public final void b(int i9) {
        if (this.f8972h != i9) {
            throw new B("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // E4.e
    public final int f() {
        return this.f8973i + this.f8971g;
    }

    @Override // E4.e
    public final boolean g() {
        return this.f8971g == this.f8969e && !S(1);
    }

    @Override // E4.e
    public final void j(int i9) {
        this.f8974j = i9;
        P();
    }

    @Override // E4.e
    public final int l(int i9) {
        if (i9 < 0) {
            throw B.d();
        }
        int i10 = this.f8973i + this.f8971g + i9;
        if (i10 < 0) {
            throw new B("Failed to parse the message.");
        }
        int i11 = this.f8974j;
        if (i10 > i11) {
            throw B.e();
        }
        this.f8974j = i10;
        P();
        return i11;
    }

    @Override // E4.e
    public final boolean m() {
        return N() != 0;
    }

    @Override // E4.e
    public final C0372h n() {
        int M8 = M();
        int i9 = this.f8969e;
        int i10 = this.f8971g;
        int i11 = i9 - i10;
        byte[] bArr = this.f8968d;
        if (M8 <= i11 && M8 > 0) {
            C0372h w9 = AbstractC0373i.w(bArr, i10, M8);
            this.f8971g += M8;
            return w9;
        }
        if (M8 == 0) {
            return AbstractC0373i.f8956b;
        }
        if (M8 < 0) {
            throw B.d();
        }
        byte[] I8 = I(M8);
        if (I8 != null) {
            return AbstractC0373i.w(I8, 0, I8.length);
        }
        int i12 = this.f8971g;
        int i13 = this.f8969e;
        int i14 = i13 - i12;
        this.f8973i += i13;
        this.f8971g = 0;
        this.f8969e = 0;
        ArrayList J8 = J(M8 - i14);
        byte[] bArr2 = new byte[M8];
        System.arraycopy(bArr, i12, bArr2, 0, i14);
        Iterator it = J8.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            System.arraycopy(bArr3, 0, bArr2, i14, bArr3.length);
            i14 += bArr3.length;
        }
        C0372h c0372h = AbstractC0373i.f8956b;
        return new C0372h(bArr2);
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
        int M8 = M();
        return (-(M8 & 1)) ^ (M8 >>> 1);
    }

    @Override // E4.e
    public final long z() {
        long N8 = N();
        return (-(N8 & 1)) ^ (N8 >>> 1);
    }
}
