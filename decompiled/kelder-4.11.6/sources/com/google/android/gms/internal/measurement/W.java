package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class W extends X {

    /* renamed from: V, reason: collision with root package name */
    public final InputStream f7166V;

    /* renamed from: W, reason: collision with root package name */
    public final byte[] f7167W;

    /* renamed from: X, reason: collision with root package name */
    public int f7168X;

    /* renamed from: Y, reason: collision with root package name */
    public int f7169Y;

    /* renamed from: Z, reason: collision with root package name */
    public int f7170Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f7171a0;

    /* renamed from: b0, reason: collision with root package name */
    public int f7172b0;

    /* renamed from: c0, reason: collision with root package name */
    public int f7173c0 = Integer.MAX_VALUE;

    public /* synthetic */ W(InputStream inputStream, int i5) {
        this.f7166V = inputStream;
        this.f7167W = new byte[i5 < 8 ? 8 : i5];
        this.f7168X = 0;
        this.f7170Z = 0;
        this.f7172b0 = 0;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final byte[] A() {
        int H5 = H();
        int i5 = this.f7168X;
        int i6 = this.f7170Z;
        if (H5 > i5 - i6 || H5 <= 0) {
            if (H5 >= 0) {
                return M(H5);
            }
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] copyOfRange = Arrays.copyOfRange(this.f7167W, i6, i6 + H5);
        this.f7170Z += H5;
        return copyOfRange;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int B() {
        return H();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int C() {
        return H();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int D() {
        return Q();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long E() {
        return R();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int F() {
        return X.k(H());
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long G() {
        return X.l(I());
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int H() {
        int i5;
        int i6 = this.f7170Z;
        int i7 = this.f7168X;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f7167W;
            byte b2 = bArr[i6];
            if (b2 >= 0) {
                this.f7170Z = i8;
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
                this.f7170Z = i9;
                return i5;
            }
        }
        return (int) P();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long I() {
        long j;
        long j6;
        long j7;
        int i5 = this.f7170Z;
        int i6 = this.f7168X;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f7167W;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                this.f7170Z = i7;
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
                    } else {
                        int i12 = i5 + 4;
                        int i13 = i11 ^ (bArr[i10] << 21);
                        if (i13 < 0) {
                            long j8 = (-2080896) ^ i13;
                            i8 = i12;
                            j = j8;
                        } else {
                            i10 = i5 + 5;
                            long j9 = i13 ^ (bArr[i12] << 28);
                            if (j9 >= 0) {
                                j6 = 266354560;
                            } else {
                                int i14 = i5 + 6;
                                long j10 = j9 ^ (bArr[i10] << 35);
                                if (j10 < 0) {
                                    j7 = -34093383808L;
                                } else {
                                    i10 = i5 + 7;
                                    j9 = j10 ^ (bArr[i14] << 42);
                                    if (j9 >= 0) {
                                        j6 = 4363953127296L;
                                    } else {
                                        i14 = i5 + 8;
                                        j10 = j9 ^ (bArr[i10] << 49);
                                        if (j10 < 0) {
                                            j7 = -558586000294016L;
                                        } else {
                                            i10 = i5 + 9;
                                            j9 = j10 ^ (bArr[i14] << 56);
                                            if (j9 >= 0) {
                                                j6 = 71499008037633920L;
                                            } else {
                                                int i15 = i5 + 10;
                                                long j11 = j9 ^ (bArr[i10] << 63);
                                                if (j11 >= 0) {
                                                    j = j11 ^ (-9151873028817141888L);
                                                    i8 = i15;
                                                }
                                            }
                                        }
                                    }
                                }
                                j = j10 ^ j7;
                                i8 = i14;
                            }
                            j = j9 ^ j6;
                        }
                    }
                    i8 = i10;
                }
                this.f7170Z = i8;
                return j;
            }
        }
        return P();
    }

    public final void J() {
        int i5 = this.f7168X + this.f7169Y;
        this.f7168X = i5;
        int i6 = this.f7172b0 + i5;
        int i7 = this.f7173c0;
        if (i6 <= i7) {
            this.f7169Y = 0;
            return;
        }
        int i8 = i6 - i7;
        this.f7169Y = i8;
        this.f7168X = i5 - i8;
    }

    public final void K(int i5) {
        if (L(i5)) {
            return;
        }
        if (i5 <= (Integer.MAX_VALUE - this.f7172b0) - this.f7170Z) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new C0974v0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
    }

    public final boolean L(int i5) {
        InputStream inputStream = this.f7166V;
        int i6 = this.f7170Z;
        int i7 = i6 + i5;
        int i8 = this.f7168X;
        if (i7 <= i8) {
            StringBuilder sb = new StringBuilder(String.valueOf(i5).length() + 66);
            sb.append("refillBuffer() called when ");
            sb.append(i5);
            sb.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb.toString());
        }
        int i9 = this.f7172b0;
        if (i5 > (Integer.MAX_VALUE - i9) - i6 || i9 + i6 + i5 > this.f7173c0) {
            return false;
        }
        byte[] bArr = this.f7167W;
        if (i6 > 0) {
            if (i8 > i6) {
                System.arraycopy(bArr, i6, bArr, 0, i8 - i6);
            }
            i9 = this.f7172b0 + i6;
            this.f7172b0 = i9;
            i8 = this.f7168X - i6;
            this.f7168X = i8;
            this.f7170Z = 0;
        }
        try {
            int read = inputStream.read(bArr, i8, Math.min(bArr.length - i8, (Integer.MAX_VALUE - i9) - i8));
            if (read != 0 && read >= -1 && read <= bArr.length) {
                if (read <= 0) {
                    return false;
                }
                this.f7168X += read;
                J();
                return this.f7168X >= i5 || L(i5);
            }
            String valueOf = String.valueOf(inputStream.getClass());
            StringBuilder sb2 = new StringBuilder(String.valueOf(read).length() + valueOf.length() + 39 + 41);
            sb2.append(valueOf);
            sb2.append("#read(byte[]) returned invalid result: ");
            sb2.append(read);
            sb2.append("\nThe InputStream implementation is buggy.");
            throw new IllegalStateException(sb2.toString());
        } catch (C0974v0 e6) {
            e6.f7604S = true;
            throw e6;
        }
    }

    public final byte[] M(int i5) {
        byte[] N5 = N(i5);
        if (N5 != null) {
            return N5;
        }
        int i6 = this.f7170Z;
        int i7 = this.f7168X;
        int i8 = i7 - i6;
        this.f7172b0 += i7;
        this.f7170Z = 0;
        this.f7168X = 0;
        ArrayList O5 = O(i5 - i8);
        byte[] bArr = new byte[i5];
        System.arraycopy(this.f7167W, i6, bArr, 0, i8);
        Iterator it = O5.iterator();
        while (it.hasNext()) {
            byte[] bArr2 = (byte[]) it.next();
            int length = bArr2.length;
            System.arraycopy(bArr2, 0, bArr, i8, length);
            i8 += length;
        }
        return bArr;
    }

    public final byte[] N(int i5) {
        if (i5 == 0) {
            return AbstractC0938r0.f7526a;
        }
        int i6 = this.f7172b0;
        int i7 = this.f7170Z;
        int i8 = i6 + i7 + i5;
        if ((-2147483647) + i8 > 0) {
            throw new C0974v0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i9 = this.f7173c0;
        if (i8 > i9) {
            h((i9 - i6) - i7);
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        int i10 = this.f7168X - i7;
        int i11 = i5 - i10;
        InputStream inputStream = this.f7166V;
        if (i11 >= 4096) {
            try {
                if (i11 > inputStream.available()) {
                    return null;
                }
            } catch (C0974v0 e6) {
                e6.f7604S = true;
                throw e6;
            }
        }
        byte[] bArr = new byte[i5];
        System.arraycopy(this.f7167W, this.f7170Z, bArr, 0, i10);
        this.f7172b0 += this.f7168X;
        this.f7170Z = 0;
        this.f7168X = 0;
        while (i10 < i5) {
            try {
                int read = inputStream.read(bArr, i10, i5 - i10);
                if (read == -1) {
                    throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                }
                this.f7172b0 += read;
                i10 += read;
            } catch (C0974v0 e7) {
                e7.f7604S = true;
                throw e7;
            }
        }
        return bArr;
    }

    public final ArrayList O(int i5) {
        ArrayList arrayList = new ArrayList();
        while (i5 > 0) {
            int min = Math.min(i5, 4096);
            byte[] bArr = new byte[min];
            int i6 = 0;
            while (i6 < min) {
                try {
                    int read = this.f7166V.read(bArr, i6, min - i6);
                    if (read == -1) {
                        throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                    }
                    this.f7172b0 += read;
                    i6 += read;
                } catch (C0974v0 e6) {
                    e6.f7604S = true;
                    throw e6;
                }
            }
            i5 -= min;
            arrayList.add(bArr);
        }
        return arrayList;
    }

    public final long P() {
        long j = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            if (this.f7170Z == this.f7168X) {
                K(1);
            }
            int i6 = this.f7170Z;
            this.f7170Z = i6 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i5;
            if ((this.f7167W[i6] & 128) == 0) {
                return j;
            }
        }
        throw new C0974v0("CodedInputStream encountered a malformed varint.");
    }

    public final int Q() {
        int i5 = this.f7170Z;
        if (this.f7168X - i5 < 4) {
            K(4);
            i5 = this.f7170Z;
        }
        this.f7170Z = i5 + 4;
        byte[] bArr = this.f7167W;
        int i6 = bArr[i5] & 255;
        int i7 = bArr[i5 + 1] & 255;
        int i8 = bArr[i5 + 2] & 255;
        return ((bArr[i5 + 3] & 255) << 24) | (i7 << 8) | i6 | (i8 << 16);
    }

    public final long R() {
        int i5 = this.f7170Z;
        if (this.f7168X - i5 < 8) {
            K(8);
            i5 = this.f7170Z;
        }
        this.f7170Z = i5 + 8;
        byte[] bArr = this.f7167W;
        long j = bArr[i5];
        long j6 = bArr[i5 + 2];
        long j7 = bArr[i5 + 3];
        return ((bArr[i5 + 6] & 255) << 48) | (j & 255) | ((bArr[i5 + 1] & 255) << 8) | ((j6 & 255) << 16) | ((j7 & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 7] & 255) << 56);
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int b(int i5) {
        if (i5 < 0) {
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i6 = this.f7172b0 + this.f7170Z + i5;
        if (i6 < 0) {
            throw new C0974v0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i7 = this.f7173c0;
        if (i6 > i7) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f7173c0 = i6;
        J();
        return i7;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final void c(int i5) {
        this.f7173c0 = i5;
        J();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int d() {
        int i5 = this.f7173c0;
        if (i5 == Integer.MAX_VALUE) {
            return -1;
        }
        return i5 - (this.f7172b0 + this.f7170Z);
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final boolean e() {
        return this.f7170Z == this.f7168X && !L(1);
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int f() {
        return this.f7172b0 + this.f7170Z;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int g(byte[] bArr, int i5, int i6) {
        if ((bArr.length - i5) - i6 < 0 || (i5 | i6) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i6 == 0) {
            return 0;
        }
        int i7 = this.f7168X;
        int i8 = this.f7170Z;
        int i9 = i7 - i8;
        if (i9 > 0) {
            int min = Math.min(i6, i9);
            System.arraycopy(this.f7167W, this.f7170Z, bArr, i5, min);
            this.f7170Z += min;
            return min;
        }
        int min2 = Math.min(i6, (this.f7173c0 - this.f7172b0) - i8);
        if (min2 <= 0) {
            return -1;
        }
        try {
            int read = this.f7166V.read(bArr, i5, min2);
            if (read != -1) {
                this.f7172b0 += read;
            }
            return read;
        } catch (C0974v0 e6) {
            e6.f7604S = true;
            throw e6;
        }
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final void h(int i5) {
        InputStream inputStream = this.f7166V;
        int i6 = this.f7168X;
        int i7 = this.f7170Z;
        int i8 = i6 - i7;
        if (i5 <= i8 && i5 >= 0) {
            this.f7170Z = i7 + i5;
            return;
        }
        if (i5 < 0) {
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i9 = this.f7172b0;
        int i10 = i9 + i7;
        int i11 = this.f7173c0;
        if (i10 + i5 > i11) {
            h((i11 - i9) - i7);
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f7172b0 = i10;
        this.f7168X = 0;
        this.f7170Z = 0;
        while (i8 < i5) {
            long j = i5 - i8;
            try {
                try {
                    long skip = inputStream.skip(j);
                    if (skip < 0 || skip > j) {
                        String valueOf = String.valueOf(inputStream.getClass());
                        StringBuilder sb = new StringBuilder(valueOf.length() + 31 + String.valueOf(skip).length() + 41);
                        sb.append(valueOf);
                        sb.append("#skip returned invalid result: ");
                        sb.append(skip);
                        sb.append("\nThe InputStream implementation is buggy.");
                        throw new IllegalStateException(sb.toString());
                    }
                    if (skip == 0) {
                        break;
                    } else {
                        i8 += (int) skip;
                    }
                } catch (C0974v0 e6) {
                    e6.f7604S = true;
                    throw e6;
                }
            } catch (Throwable th) {
                this.f7172b0 += i8;
                J();
                throw th;
            }
        }
        this.f7172b0 += i8;
        J();
        if (i8 >= i5) {
            return;
        }
        int i12 = this.f7168X;
        int i13 = i12 - this.f7170Z;
        this.f7170Z = i12;
        K(1);
        while (true) {
            int i14 = i5 - i13;
            int i15 = this.f7168X;
            if (i14 <= i15) {
                this.f7170Z = i14;
                return;
            } else {
                i13 += i15;
                this.f7170Z = i15;
                K(1);
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int m() {
        if (e()) {
            this.f7171a0 = 0;
            return 0;
        }
        int H5 = H();
        this.f7171a0 = H5;
        if ((H5 >>> 3) != 0) {
            return H5;
        }
        throw new C0974v0("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final void n(int i5) {
        if (this.f7171a0 != i5) {
            throw new C0974v0("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final boolean o(int i5) {
        int i6 = i5 & 7;
        int i7 = 0;
        if (i6 != 0) {
            if (i6 == 1) {
                h(8);
                return true;
            }
            if (i6 == 2) {
                h(H());
                return true;
            }
            if (i6 == 3) {
                j();
                n(((i5 >>> 3) << 3) | 4);
                return true;
            }
            if (i6 == 4) {
                if (this.f7181T == 0) {
                    n(0);
                }
                return false;
            }
            if (i6 != 5) {
                throw new C0965u0();
            }
            h(4);
            return true;
        }
        int i8 = this.f7168X - this.f7170Z;
        byte[] bArr = this.f7167W;
        if (i8 >= 10) {
            while (i7 < 10) {
                int i9 = this.f7170Z;
                this.f7170Z = i9 + 1;
                if (bArr[i9] < 0) {
                    i7++;
                }
            }
            throw new C0974v0("CodedInputStream encountered a malformed varint.");
        }
        while (i7 < 10) {
            if (this.f7170Z == this.f7168X) {
                K(1);
            }
            int i10 = this.f7170Z;
            this.f7170Z = i10 + 1;
            if (bArr[i10] < 0) {
                i7++;
            }
        }
        throw new C0974v0("CodedInputStream encountered a malformed varint.");
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final double p() {
        return Double.longBitsToDouble(R());
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final float q() {
        return Float.intBitsToFloat(Q());
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long r() {
        return I();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long s() {
        return I();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int t() {
        return H();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long u() {
        return R();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int v() {
        return Q();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final boolean w() {
        return I() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final String x() {
        int H5 = H();
        byte[] bArr = this.f7167W;
        if (H5 > 0) {
            int i5 = this.f7168X;
            int i6 = this.f7170Z;
            if (H5 <= i5 - i6) {
                String str = new String(bArr, i6, H5, StandardCharsets.UTF_8);
                this.f7170Z += H5;
                return str;
            }
        }
        if (H5 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (H5 < 0) {
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (H5 > this.f7168X) {
            return new String(M(H5), StandardCharsets.UTF_8);
        }
        K(H5);
        String str2 = new String(bArr, this.f7170Z, H5, StandardCharsets.UTF_8);
        this.f7170Z += H5;
        return str2;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final String y() {
        int H5 = H();
        int i5 = this.f7170Z;
        int i6 = this.f7168X;
        int i7 = i6 - i5;
        byte[] bArr = this.f7167W;
        if (H5 <= i7 && H5 > 0) {
            this.f7170Z = i5 + H5;
        } else {
            if (H5 == 0) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
            }
            if (H5 < 0) {
                throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
            }
            i5 = 0;
            if (H5 <= i6) {
                K(H5);
                this.f7170Z = H5;
            } else {
                bArr = M(H5);
            }
        }
        return AbstractC0774a1.d(bArr, i5, H5);
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final T z() {
        int H5 = H();
        int i5 = this.f7168X;
        int i6 = this.f7170Z;
        int i7 = i5 - i6;
        byte[] bArr = this.f7167W;
        if (H5 <= i7 && H5 > 0) {
            T p6 = U.p(bArr, i6, H5);
            this.f7170Z += H5;
            return p6;
        }
        if (H5 == 0) {
            return U.f7135T;
        }
        if (H5 < 0) {
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        byte[] N5 = N(H5);
        if (N5 != null) {
            return U.p(N5, 0, N5.length);
        }
        int i8 = this.f7170Z;
        int i9 = this.f7168X;
        int i10 = i9 - i8;
        this.f7172b0 += i9;
        this.f7170Z = 0;
        this.f7168X = 0;
        ArrayList O5 = O(H5 - i10);
        byte[] bArr2 = new byte[H5];
        System.arraycopy(bArr, i8, bArr2, 0, i10);
        Iterator it = O5.iterator();
        while (it.hasNext()) {
            byte[] bArr3 = (byte[]) it.next();
            int length = bArr3.length;
            System.arraycopy(bArr3, 0, bArr2, i10, length);
            i10 += length;
        }
        try {
            T t3 = U.f7135T;
            return H5 == 0 ? U.f7135T : new T(bArr2);
        } catch (C0974v0 e6) {
            throw new AssertionError("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e6);
        }
    }
}
