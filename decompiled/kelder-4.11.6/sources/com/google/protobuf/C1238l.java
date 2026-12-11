package com.google.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* renamed from: com.google.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1238l extends AbstractC1244o {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f8362c;

    /* renamed from: d, reason: collision with root package name */
    public int f8363d;

    /* renamed from: e, reason: collision with root package name */
    public int f8364e;

    /* renamed from: f, reason: collision with root package name */
    public int f8365f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8366g;

    /* renamed from: h, reason: collision with root package name */
    public int f8367h;

    /* renamed from: i, reason: collision with root package name */
    public int f8368i = Integer.MAX_VALUE;

    public C1238l(byte[] bArr, int i5, int i6, boolean z2) {
        this.f8362c = bArr;
        this.f8363d = i6 + i5;
        this.f8365f = i5;
        this.f8366g = i5;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int A() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long B() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final boolean C(int i5) {
        int i6 = i5 & 7;
        int i7 = 0;
        if (i6 != 0) {
            if (i6 == 1) {
                K(8);
                return true;
            }
            if (i6 == 2) {
                K(G());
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
            K(4);
            return true;
        }
        int i8 = this.f8363d - this.f8365f;
        byte[] bArr = this.f8362c;
        if (i8 >= 10) {
            while (i7 < 10) {
                int i9 = this.f8365f;
                this.f8365f = i9 + 1;
                if (bArr[i9] < 0) {
                    i7++;
                }
            }
            throw X.d();
        }
        while (i7 < 10) {
            int i10 = this.f8365f;
            if (i10 == this.f8363d) {
                throw X.g();
            }
            this.f8365f = i10 + 1;
            if (bArr[i10] < 0) {
                i7++;
            }
        }
        throw X.d();
        return true;
    }

    public final int E() {
        int i5 = this.f8365f;
        if (this.f8363d - i5 < 4) {
            throw X.g();
        }
        this.f8365f = i5 + 4;
        byte[] bArr = this.f8362c;
        return ((bArr[i5 + 3] & 255) << 24) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16);
    }

    public final long F() {
        int i5 = this.f8365f;
        if (this.f8363d - i5 < 8) {
            throw X.g();
        }
        this.f8365f = i5 + 8;
        byte[] bArr = this.f8362c;
        return ((bArr[i5 + 7] & 255) << 56) | (bArr[i5] & 255) | ((bArr[i5 + 1] & 255) << 8) | ((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 3] & 255) << 24) | ((bArr[i5 + 4] & 255) << 32) | ((bArr[i5 + 5] & 255) << 40) | ((bArr[i5 + 6] & 255) << 48);
    }

    public final int G() {
        int i5;
        int i6 = this.f8365f;
        int i7 = this.f8363d;
        if (i7 != i6) {
            int i8 = i6 + 1;
            byte[] bArr = this.f8362c;
            byte b2 = bArr[i6];
            if (b2 >= 0) {
                this.f8365f = i8;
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
                this.f8365f = i9;
                return i5;
            }
        }
        return (int) I();
    }

    public final long H() {
        long j;
        long j6;
        long j7;
        long j8;
        int i5 = this.f8365f;
        int i6 = this.f8363d;
        if (i6 != i5) {
            int i7 = i5 + 1;
            byte[] bArr = this.f8362c;
            byte b2 = bArr[i5];
            if (b2 >= 0) {
                this.f8365f = i7;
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
                this.f8365f = i8;
                return j;
            }
        }
        return I();
    }

    public final long I() {
        long j = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            int i6 = this.f8365f;
            if (i6 == this.f8363d) {
                throw X.g();
            }
            this.f8365f = i6 + 1;
            j |= (r3 & Byte.MAX_VALUE) << i5;
            if ((this.f8362c[i6] & 128) == 0) {
                return j;
            }
        }
        throw X.d();
    }

    public final void J() {
        int i5 = this.f8363d + this.f8364e;
        this.f8363d = i5;
        int i6 = i5 - this.f8366g;
        int i7 = this.f8368i;
        if (i6 <= i7) {
            this.f8364e = 0;
            return;
        }
        int i8 = i6 - i7;
        this.f8364e = i8;
        this.f8363d = i5 - i8;
    }

    public final void K(int i5) {
        if (i5 >= 0) {
            int i6 = this.f8363d;
            int i7 = this.f8365f;
            if (i5 <= i6 - i7) {
                this.f8365f = i7 + i5;
                return;
            }
        }
        if (i5 >= 0) {
            throw X.g();
        }
        throw X.e();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final void a(int i5) {
        if (this.f8367h != i5) {
            throw new X("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int d() {
        return this.f8365f - this.f8366g;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final boolean e() {
        return this.f8365f == this.f8363d;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final void h(int i5) {
        this.f8368i = i5;
        J();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int i(int i5) {
        if (i5 < 0) {
            throw X.e();
        }
        int d4 = d() + i5;
        if (d4 < 0) {
            throw X.f();
        }
        int i6 = this.f8368i;
        if (d4 > i6) {
            throw X.g();
        }
        this.f8368i = d4;
        J();
        return i6;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final boolean j() {
        return H() != 0;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final C1234j k() {
        byte[] bArr;
        int G5 = G();
        byte[] bArr2 = this.f8362c;
        if (G5 > 0) {
            int i5 = this.f8363d;
            int i6 = this.f8365f;
            if (G5 <= i5 - i6) {
                C1234j c6 = AbstractC1236k.c(bArr2, i6, G5);
                this.f8365f += G5;
                return c6;
            }
        }
        if (G5 == 0) {
            return AbstractC1236k.f8359T;
        }
        if (G5 > 0) {
            int i7 = this.f8363d;
            int i8 = this.f8365f;
            if (G5 <= i7 - i8) {
                int i9 = G5 + i8;
                this.f8365f = i9;
                bArr = Arrays.copyOfRange(bArr2, i8, i9);
                C1234j c1234j = AbstractC1236k.f8359T;
                return new C1234j(bArr);
            }
        }
        if (G5 > 0) {
            throw X.g();
        }
        if (G5 != 0) {
            throw X.e();
        }
        bArr = V.f8301b;
        C1234j c1234j2 = AbstractC1236k.f8359T;
        return new C1234j(bArr);
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final double l() {
        return Double.longBitsToDouble(F());
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int m() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int n() {
        return E();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long o() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final float p() {
        return Float.intBitsToFloat(E());
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int q() {
        return G();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long r() {
        return H();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int t() {
        return E();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long u() {
        return F();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int v() {
        return AbstractC1244o.b(G());
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final long w() {
        return AbstractC1244o.c(H());
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final String x() {
        int G5 = G();
        if (G5 > 0) {
            int i5 = this.f8363d;
            int i6 = this.f8365f;
            if (G5 <= i5 - i6) {
                String str = new String(this.f8362c, i6, G5, V.f8300a);
                this.f8365f += G5;
                return str;
            }
        }
        if (G5 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (G5 < 0) {
            throw X.e();
        }
        throw X.g();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final String y() {
        int G5 = G();
        if (G5 > 0) {
            int i5 = this.f8363d;
            int i6 = this.f8365f;
            if (G5 <= i5 - i6) {
                String j = U0.f8299a.j(this.f8362c, i6, G5);
                this.f8365f += G5;
                return j;
            }
        }
        if (G5 == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        }
        if (G5 <= 0) {
            throw X.e();
        }
        throw X.g();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int z() {
        if (e()) {
            this.f8367h = 0;
            return 0;
        }
        int G5 = G();
        this.f8367h = G5;
        if ((G5 >>> 3) != 0) {
            return G5;
        }
        throw X.a();
    }
}
