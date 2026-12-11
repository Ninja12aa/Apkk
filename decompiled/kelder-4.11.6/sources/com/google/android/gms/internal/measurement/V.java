package com.google.android.gms.internal.measurement;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class V extends X {

    /* renamed from: V, reason: collision with root package name */
    public final byte[] f7149V;

    /* renamed from: X, reason: collision with root package name */
    public int f7151X;

    /* renamed from: Z, reason: collision with root package name */
    public int f7153Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f7154a0 = Integer.MAX_VALUE;

    /* renamed from: W, reason: collision with root package name */
    public int f7150W = 0;

    /* renamed from: Y, reason: collision with root package name */
    public int f7152Y = 0;

    public /* synthetic */ V(byte[] bArr) {
        this.f7149V = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final byte[] A() {
        return M(N());
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int B() {
        return N();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int C() {
        return N();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int D() {
        return K();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long E() {
        return L();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int F() {
        return X.k(N());
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long G() {
        return X.l(I());
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int H() {
        return N();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long I() {
        long j;
        long j6;
        long j7;
        int i5 = this.f7152Y;
        int i6 = this.f7150W;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f7149V;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                this.f7152Y = i7;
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
                this.f7152Y = i8;
                return j;
            }
        }
        return J();
    }

    public final long J() {
        long j = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            int i6 = this.f7152Y;
            if (i6 == this.f7150W) {
                throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f7152Y = i6 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i5;
            if ((this.f7149V[i6] & 128) == 0) {
                return j;
            }
        }
        throw new C0974v0("CodedInputStream encountered a malformed varint.");
    }

    public final int K() {
        int i5 = this.f7152Y;
        if (this.f7150W - i5 < 4) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f7152Y = i5 + 4;
        byte[] bArr = this.f7149V;
        int i6 = bArr[i5] & 255;
        int i7 = bArr[i5 + 1] & 255;
        int i8 = bArr[i5 + 2] & 255;
        return ((bArr[i5 + 3] & 255) << 24) | (i7 << 8) | i6 | (i8 << 16);
    }

    public final long L() {
        int i5 = this.f7152Y;
        if (this.f7150W - i5 < 8) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f7152Y = i5 + 8;
        byte[] bArr = this.f7149V;
        long j = bArr[i5];
        long j6 = bArr[i5 + 2];
        long j7 = bArr[i5 + 3];
        return ((bArr[i5 + 6] & 255) << 48) | (j & 255) | ((bArr[i5 + 1] & 255) << 8) | ((j6 & 255) << 16) | ((j7 & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 7] & 255) << 56);
    }

    public final byte[] M(int i5) {
        if (i5 > 0) {
            int i6 = this.f7150W;
            int i7 = this.f7152Y;
            if (i5 <= i6 - i7) {
                int i8 = i5 + i7;
                this.f7152Y = i8;
                return Arrays.copyOfRange(this.f7149V, i7, i8);
            }
        }
        if (i5 > 0) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        if (i5 == 0) {
            return AbstractC0938r0.f7526a;
        }
        throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    public final int N() {
        int i5;
        int i6 = this.f7152Y;
        int i7 = this.f7150W;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f7149V;
            byte b2 = bArr[i6];
            if (b2 >= 0) {
                this.f7152Y = i8;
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
                this.f7152Y = i9;
                return i5;
            }
        }
        return (int) J();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int b(int i5) {
        if (i5 < 0) {
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        int i6 = i5 + this.f7152Y;
        if (i6 < 0) {
            throw new C0974v0("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }
        int i7 = this.f7154a0;
        if (i6 > i7) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        this.f7154a0 = i6;
        int i8 = this.f7150W + this.f7151X;
        this.f7150W = i8;
        if (i8 <= i6) {
            this.f7151X = 0;
            return i7;
        }
        int i9 = i8 - i6;
        this.f7151X = i9;
        this.f7150W = i8 - i9;
        return i7;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final void c(int i5) {
        this.f7154a0 = i5;
        int i6 = this.f7150W + this.f7151X;
        this.f7150W = i6;
        if (i6 <= i5) {
            this.f7151X = 0;
            return;
        }
        int i7 = i6 - i5;
        this.f7151X = i7;
        this.f7150W = i6 - i7;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int d() {
        int i5 = this.f7154a0;
        if (i5 == Integer.MAX_VALUE) {
            return -1;
        }
        return i5 - this.f7152Y;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final boolean e() {
        return this.f7152Y == this.f7150W;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int f() {
        return this.f7152Y;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int g(byte[] bArr, int i5, int i6) {
        if ((bArr.length - i5) - i6 < 0 || (i5 | i6) < 0) {
            throw new IndexOutOfBoundsException();
        }
        if (i6 == 0) {
            return 0;
        }
        int min = Math.min(i6, this.f7150W - this.f7152Y);
        if (min == 0) {
            return -1;
        }
        System.arraycopy(this.f7149V, this.f7152Y, bArr, i5, min);
        this.f7152Y += min;
        return min;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final void h(int i5) {
        if (i5 >= 0) {
            int i6 = this.f7150W;
            int i7 = this.f7152Y;
            if (i5 <= i6 - i7) {
                this.f7152Y = i7 + i5;
                return;
            }
        }
        if (i5 >= 0) {
            throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int m() {
        if (e()) {
            this.f7153Z = 0;
            return 0;
        }
        int N5 = N();
        this.f7153Z = N5;
        if ((N5 >>> 3) != 0) {
            return N5;
        }
        throw new C0974v0("Protocol message contained an invalid tag (zero).");
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final void n(int i5) {
        if (this.f7153Z != i5) {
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
                h(N());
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
        int i8 = this.f7150W - this.f7152Y;
        byte[] bArr = this.f7149V;
        if (i8 >= 10) {
            while (i7 < 10) {
                int i9 = this.f7152Y;
                this.f7152Y = i9 + 1;
                if (bArr[i9] < 0) {
                    i7++;
                }
            }
            throw new C0974v0("CodedInputStream encountered a malformed varint.");
        }
        while (i7 < 10) {
            int i10 = this.f7152Y;
            if (i10 == this.f7150W) {
                throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            }
            this.f7152Y = i10 + 1;
            if (bArr[i10] < 0) {
                i7++;
            }
        }
        throw new C0974v0("CodedInputStream encountered a malformed varint.");
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final double p() {
        return Double.longBitsToDouble(L());
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final float q() {
        return Float.intBitsToFloat(K());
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
        return N();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final long u() {
        return L();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final int v() {
        return K();
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final boolean w() {
        return I() != 0;
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final String x() {
        int N5 = N();
        if (N5 > 0) {
            int i5 = this.f7150W;
            int i6 = this.f7152Y;
            if (N5 <= i5 - i6) {
                String str = new String(this.f7149V, i6, N5, StandardCharsets.UTF_8);
                this.f7152Y += N5;
                return str;
            }
        }
        if (N5 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (N5 < 0) {
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final String y() {
        int N5 = N();
        if (N5 > 0) {
            int i5 = this.f7150W;
            int i6 = this.f7152Y;
            if (N5 <= i5 - i6) {
                String d4 = AbstractC0774a1.d(this.f7149V, i6, N5);
                this.f7152Y += N5;
                return d4;
            }
        }
        if (N5 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (N5 <= 0) {
            throw new C0974v0("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        throw new C0974v0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.measurement.X
    public final T z() {
        int N5 = N();
        if (N5 > 0) {
            int i5 = this.f7150W;
            int i6 = this.f7152Y;
            if (N5 <= i5 - i6) {
                T p6 = U.p(this.f7149V, i6, N5);
                this.f7152Y += N5;
                return p6;
            }
        }
        if (N5 == 0) {
            return U.f7135T;
        }
        byte[] M5 = M(N5);
        T t3 = U.f7135T;
        return M5.length == 0 ? U.f7135T : new T(M5);
    }
}
