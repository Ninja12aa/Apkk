package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0685h extends AbstractC0687j {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f5914c;

    /* renamed from: d, reason: collision with root package name */
    public int f5915d;

    /* renamed from: e, reason: collision with root package name */
    public int f5916e;

    /* renamed from: f, reason: collision with root package name */
    public int f5917f;

    /* renamed from: g, reason: collision with root package name */
    public final int f5918g;

    /* renamed from: h, reason: collision with root package name */
    public int f5919h;

    /* renamed from: i, reason: collision with root package name */
    public int f5920i = Integer.MAX_VALUE;

    public C0685h(byte[] bArr, int i6, int i7, boolean z3) {
        this.f5914c = bArr;
        this.f5915d = i7 + i6;
        this.f5917f = i6;
        this.f5918g = i6;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final String A() {
        int J6 = J();
        if (J6 > 0) {
            int i6 = this.f5915d;
            int i7 = this.f5917f;
            if (J6 <= i6 - i7) {
                String str = new String(this.f5914c, i7, J6, D.f5836a);
                this.f5917f += J6;
                return str;
            }
        }
        if (J6 == 0) {
            return "";
        }
        if (J6 < 0) {
            throw E.d();
        }
        throw E.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final String B() {
        int J6 = J();
        if (J6 > 0) {
            int i6 = this.f5915d;
            int i7 = this.f5917f;
            if (J6 <= i6 - i7) {
                String a6 = s0.f5965a.a(this.f5914c, i7, J6);
                this.f5917f += J6;
                return a6;
            }
        }
        if (J6 == 0) {
            return "";
        }
        if (J6 <= 0) {
            throw E.d();
        }
        throw E.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int C() {
        if (g()) {
            this.f5919h = 0;
            return 0;
        }
        int J6 = J();
        this.f5919h = J6;
        if ((J6 >>> 3) != 0) {
            return J6;
        }
        throw new IOException("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int D() {
        return J();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long E() {
        return K();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final boolean F(int i6) {
        int i7 = i6 & 7;
        int i8 = 0;
        if (i7 != 0) {
            if (i7 != 1) {
                if (i7 != 2) {
                    if (i7 != 3) {
                        if (i7 == 4) {
                            return false;
                        }
                        if (i7 == 5) {
                            N(4);
                            return true;
                        }
                        throw E.b();
                    }
                    G();
                    b(((i6 >>> 3) << 3) | 4);
                    return true;
                }
                N(J());
                return true;
            }
            N(8);
            return true;
        }
        int i9 = this.f5915d - this.f5917f;
        byte[] bArr = this.f5914c;
        if (i9 >= 10) {
            while (i8 < 10) {
                int i10 = this.f5917f;
                this.f5917f = i10 + 1;
                if (bArr[i10] < 0) {
                    i8++;
                }
            }
            throw E.c();
        }
        while (i8 < 10) {
            int i11 = this.f5917f;
            if (i11 != this.f5915d) {
                this.f5917f = i11 + 1;
                if (bArr[i11] < 0) {
                    i8++;
                }
            } else {
                throw E.e();
            }
        }
        throw E.c();
        return true;
    }

    public final int H() {
        int i6 = this.f5917f;
        if (this.f5915d - i6 >= 4) {
            this.f5917f = i6 + 4;
            byte[] bArr = this.f5914c;
            return ((bArr[i6 + 3] & 255) << 24) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16);
        }
        throw E.e();
    }

    public final long I() {
        int i6 = this.f5917f;
        if (this.f5915d - i6 >= 8) {
            this.f5917f = i6 + 8;
            byte[] bArr = this.f5914c;
            return ((bArr[i6 + 7] & 255) << 56) | (bArr[i6] & 255) | ((bArr[i6 + 1] & 255) << 8) | ((bArr[i6 + 2] & 255) << 16) | ((bArr[i6 + 3] & 255) << 24) | ((bArr[i6 + 4] & 255) << 32) | ((bArr[i6 + 5] & 255) << 40) | ((bArr[i6 + 6] & 255) << 48);
        }
        throw E.e();
    }

    public final int J() {
        int i6;
        int i7 = this.f5917f;
        int i8 = this.f5915d;
        if (i8 != i7) {
            int i9 = i7 + 1;
            byte[] bArr = this.f5914c;
            byte b6 = bArr[i7];
            if (b6 >= 0) {
                this.f5917f = i9;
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
                this.f5917f = i10;
                return i6;
            }
        }
        return (int) L();
    }

    public final long K() {
        long j;
        long j6;
        long j7;
        long j8;
        int i6 = this.f5917f;
        int i7 = this.f5915d;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f5914c;
            byte b6 = bArr[i6];
            if (b6 >= 0) {
                this.f5917f = i8;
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
                this.f5917f = i9;
                return j;
            }
        }
        return L();
    }

    public final long L() {
        long j = 0;
        for (int i6 = 0; i6 < 64; i6 += 7) {
            int i7 = this.f5917f;
            if (i7 != this.f5915d) {
                this.f5917f = i7 + 1;
                j |= (r3 & Byte.MAX_VALUE) << i6;
                if ((this.f5914c[i7] & 128) == 0) {
                    return j;
                }
            } else {
                throw E.e();
            }
        }
        throw E.c();
    }

    public final void M() {
        int i6 = this.f5915d + this.f5916e;
        this.f5915d = i6;
        int i7 = i6 - this.f5918g;
        int i8 = this.f5920i;
        if (i7 > i8) {
            int i9 = i7 - i8;
            this.f5916e = i9;
            this.f5915d = i6 - i9;
            return;
        }
        this.f5916e = 0;
    }

    public final void N(int i6) {
        if (i6 >= 0) {
            int i7 = this.f5915d;
            int i8 = this.f5917f;
            if (i6 <= i7 - i8) {
                this.f5917f = i8 + i6;
                return;
            }
        }
        if (i6 < 0) {
            throw E.d();
        }
        throw E.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final void b(int i6) {
        if (this.f5919h == i6) {
        } else {
            throw new IOException("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int f() {
        return this.f5917f - this.f5918g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final boolean g() {
        if (this.f5917f == this.f5915d) {
            return true;
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final void j(int i6) {
        this.f5920i = i6;
        M();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int l(int i6) {
        if (i6 >= 0) {
            int f2 = f() + i6;
            if (f2 >= 0) {
                int i7 = this.f5920i;
                if (f2 <= i7) {
                    this.f5920i = f2;
                    M();
                    return i7;
                }
                throw E.e();
            }
            throw new IOException("Failed to parse the message.");
        }
        throw E.d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final boolean m() {
        if (K() != 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final C0684g n() {
        byte[] bArr;
        int J6 = J();
        byte[] bArr2 = this.f5914c;
        if (J6 > 0) {
            int i6 = this.f5915d;
            int i7 = this.f5917f;
            if (J6 <= i6 - i7) {
                C0684g f2 = C0684g.f(bArr2, i7, J6);
                this.f5917f += J6;
                return f2;
            }
        }
        if (J6 == 0) {
            return C0684g.f5905M;
        }
        if (J6 > 0) {
            int i8 = this.f5915d;
            int i9 = this.f5917f;
            if (J6 <= i8 - i9) {
                int i10 = J6 + i9;
                this.f5917f = i10;
                bArr = Arrays.copyOfRange(bArr2, i9, i10);
                C0684g c0684g = C0684g.f5905M;
                return new C0684g(bArr);
            }
        }
        if (J6 <= 0) {
            if (J6 == 0) {
                bArr = D.f5837b;
                C0684g c0684g2 = C0684g.f5905M;
                return new C0684g(bArr);
            }
            throw E.d();
        }
        throw E.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final double p() {
        return Double.longBitsToDouble(I());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int q() {
        return J();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int r() {
        return H();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long s() {
        return I();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final float t() {
        return Float.intBitsToFloat(H());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int u() {
        return J();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long v() {
        return K();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int w() {
        return H();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long x() {
        return I();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final int y() {
        int J6 = J();
        return (-(J6 & 1)) ^ (J6 >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0687j
    public final long z() {
        long K6 = K();
        return (-(K6 & 1)) ^ (K6 >>> 1);
    }
}
