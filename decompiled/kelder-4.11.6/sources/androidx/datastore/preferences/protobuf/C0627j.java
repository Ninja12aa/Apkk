package androidx.datastore.preferences.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0627j extends AbstractC0629l {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f5741c;

    /* renamed from: d, reason: collision with root package name */
    public int f5742d;

    /* renamed from: e, reason: collision with root package name */
    public int f5743e;

    /* renamed from: f, reason: collision with root package name */
    public int f5744f;

    /* renamed from: g, reason: collision with root package name */
    public final int f5745g;

    /* renamed from: h, reason: collision with root package name */
    public int f5746h;

    /* renamed from: i, reason: collision with root package name */
    public int f5747i = Integer.MAX_VALUE;

    public C0627j(byte[] bArr, int i5, int i6, boolean z2) {
        this.f5741c = bArr;
        this.f5742d = i6 + i5;
        this.f5744f = i5;
        this.f5745g = i5;
    }

    public final int A() {
        int i5 = this.f5744f;
        if (this.f5742d - i5 < 4) {
            throw C.e();
        }
        this.f5744f = i5 + 4;
        byte[] bArr = this.f5741c;
        return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
    }

    public final long B() {
        int i5 = this.f5744f;
        if (this.f5742d - i5 < 8) {
            throw C.e();
        }
        this.f5744f = i5 + 8;
        byte[] bArr = this.f5741c;
        return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
    }

    public final int C() {
        int i5;
        int i6 = this.f5744f;
        int i7 = this.f5742d;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f5741c;
            byte b2 = bArr[i6];
            if (b2 >= 0) {
                this.f5744f = i8;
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
                this.f5744f = i9;
                return i5;
            }
        }
        return (int) E();
    }

    public final long D() {
        long j;
        long j6;
        long j7;
        long j8;
        int i5 = this.f5744f;
        int i6 = this.f5742d;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f5741c;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                this.f5744f = i7;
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
                this.f5744f = i8;
                return j;
            }
        }
        return E();
    }

    public final long E() {
        long j = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            int i6 = this.f5744f;
            if (i6 == this.f5742d) {
                throw C.e();
            }
            this.f5744f = i6 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i5;
            if ((this.f5741c[i6] & 128) == 0) {
                return j;
            }
        }
        throw C.c();
    }

    public final void F() {
        int i5 = this.f5742d + this.f5743e;
        this.f5742d = i5;
        int i6 = i5 - this.f5745g;
        int i7 = this.f5747i;
        if (i6 <= i7) {
            this.f5743e = 0;
            return;
        }
        int i8 = i6 - i7;
        this.f5743e = i8;
        this.f5742d = i5 - i8;
    }

    public final void G(int i5) {
        if (i5 >= 0) {
            int i6 = this.f5742d;
            int i7 = this.f5744f;
            if (i5 <= i6 - i7) {
                this.f5744f = i7 + i5;
                return;
            }
        }
        if (i5 >= 0) {
            throw C.e();
        }
        throw C.d();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final void a(int i5) {
        if (this.f5746h != i5) {
            throw new C("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int b() {
        return this.f5744f - this.f5745g;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final boolean c() {
        return this.f5744f == this.f5742d;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final void d(int i5) {
        this.f5747i = i5;
        F();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int e(int i5) {
        if (i5 < 0) {
            throw C.d();
        }
        int b2 = b() + i5;
        if (b2 < 0) {
            throw new C("Failed to parse the message.");
        }
        int i6 = this.f5747i;
        if (b2 > i6) {
            throw C.e();
        }
        this.f5747i = b2;
        F();
        return i6;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final boolean f() {
        return D() != 0;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final C0625h g() {
        byte[] bArr;
        int C4 = C();
        byte[] bArr2 = this.f5741c;
        if (C4 > 0) {
            int i5 = this.f5742d;
            int i6 = this.f5744f;
            if (C4 <= i5 - i6) {
                C0625h c6 = AbstractC0626i.c(bArr2, i6, C4);
                this.f5744f += C4;
                return c6;
            }
        }
        if (C4 == 0) {
            return AbstractC0626i.f5737T;
        }
        if (C4 > 0) {
            int i7 = this.f5742d;
            int i8 = this.f5744f;
            if (C4 <= i7 - i8) {
                int i9 = C4 + i8;
                this.f5744f = i9;
                bArr = Arrays.copyOfRange(bArr2, i8, i9);
                C0625h c0625h = AbstractC0626i.f5737T;
                return new C0625h(bArr);
            }
        }
        if (C4 > 0) {
            throw C.e();
        }
        if (C4 != 0) {
            throw C.d();
        }
        bArr = A.f5645b;
        C0625h c0625h2 = AbstractC0626i.f5737T;
        return new C0625h(bArr);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final double h() {
        return Double.longBitsToDouble(B());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int i() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int j() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long k() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final float l() {
        return Float.intBitsToFloat(A());
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int m() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long n() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int o() {
        return A();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long p() {
        return B();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int q() {
        int C4 = C();
        return (-(C4 & 1)) ^ (C4 >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long r() {
        long D5 = D();
        return (-(D5 & 1)) ^ (D5 >>> 1);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final String s() {
        int C4 = C();
        if (C4 > 0) {
            int i5 = this.f5742d;
            int i6 = this.f5744f;
            if (C4 <= i5 - i6) {
                String str = new String(this.f5741c, i6, C4, A.f5644a);
                this.f5744f += C4;
                return str;
            }
        }
        if (C4 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (C4 < 0) {
            throw C.d();
        }
        throw C.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final String t() {
        int C4 = C();
        if (C4 > 0) {
            int i5 = this.f5742d;
            int i6 = this.f5744f;
            if (C4 <= i5 - i6) {
                String a3 = o0.f5778a.a(this.f5741c, i6, C4);
                this.f5744f += C4;
                return a3;
            }
        }
        if (C4 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (C4 <= 0) {
            throw C.d();
        }
        throw C.e();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int u() {
        if (c()) {
            this.f5746h = 0;
            return 0;
        }
        int C4 = C();
        this.f5746h = C4;
        if ((C4 >>> 3) != 0) {
            return C4;
        }
        throw new C("Protocol message contained an invalid tag (zero).");
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final int v() {
        return C();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final long w() {
        return D();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0629l
    public final boolean x(int i5) {
        int i6 = i5 & 7;
        int i7 = 0;
        if (i6 != 0) {
            if (i6 == 1) {
                G(8);
                return true;
            }
            if (i6 == 2) {
                G(C());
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
            G(4);
            return true;
        }
        int i8 = this.f5742d - this.f5744f;
        byte[] bArr = this.f5741c;
        if (i8 >= 10) {
            while (i7 < 10) {
                int i9 = this.f5744f;
                this.f5744f = i9 + 1;
                if (bArr[i9] < 0) {
                    i7++;
                }
            }
            throw C.c();
        }
        while (i7 < 10) {
            int i10 = this.f5744f;
            if (i10 == this.f5742d) {
                throw C.e();
            }
            this.f5744f = i10 + 1;
            if (bArr[i10] < 0) {
                i7++;
            }
        }
        throw C.c();
        return true;
    }
}
