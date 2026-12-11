package com.google.protobuf;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.nio.ByteBuffer;

/* renamed from: com.google.protobuf.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1242n extends AbstractC1244o {

    /* renamed from: c, reason: collision with root package name */
    public final ByteBuffer f8378c;

    /* renamed from: d, reason: collision with root package name */
    public final long f8379d;

    /* renamed from: e, reason: collision with root package name */
    public long f8380e;

    /* renamed from: f, reason: collision with root package name */
    public long f8381f;

    /* renamed from: g, reason: collision with root package name */
    public final long f8382g;

    /* renamed from: h, reason: collision with root package name */
    public int f8383h;

    /* renamed from: i, reason: collision with root package name */
    public int f8384i;
    public int j = Integer.MAX_VALUE;

    public C1242n(ByteBuffer byteBuffer, boolean z2) {
        this.f8378c = byteBuffer;
        long j = R0.f8292c.j(R0.f8296g, byteBuffer);
        this.f8379d = j;
        this.f8380e = byteBuffer.limit() + j;
        long position = j + byteBuffer.position();
        this.f8381f = position;
        this.f8382g = position;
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
        if (((int) (this.f8380e - this.f8381f)) >= 10) {
            while (i7 < 10) {
                long j = this.f8381f;
                this.f8381f = j + 1;
                if (R0.f8292c.e(j) < 0) {
                    i7++;
                }
            }
            throw X.d();
        }
        while (i7 < 10) {
            long j6 = this.f8381f;
            if (j6 == this.f8380e) {
                throw X.g();
            }
            this.f8381f = j6 + 1;
            if (R0.f8292c.e(j6) < 0) {
                i7++;
            }
        }
        throw X.d();
        return true;
    }

    public final int E() {
        long j = this.f8381f;
        if (this.f8380e - j < 4) {
            throw X.g();
        }
        this.f8381f = 4 + j;
        Q0 q0 = R0.f8292c;
        return ((q0.e(j + 3) & 255) << 24) | (q0.e(j) & 255) | ((q0.e(1 + j) & 255) << 8) | ((q0.e(2 + j) & 255) << 16);
    }

    public final long F() {
        long j = this.f8381f;
        if (this.f8380e - j < 8) {
            throw X.g();
        }
        this.f8381f = 8 + j;
        Q0 q0 = R0.f8292c;
        return ((q0.e(j + 7) & 255) << 56) | (q0.e(j) & 255) | ((q0.e(1 + j) & 255) << 8) | ((q0.e(2 + j) & 255) << 16) | ((q0.e(3 + j) & 255) << 24) | ((q0.e(4 + j) & 255) << 32) | ((q0.e(5 + j) & 255) << 40) | ((q0.e(6 + j) & 255) << 48);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0091, code lost:
    
        if (r4.e(r8) < 0) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int G() {
        /*
            r12 = this;
            long r0 = r12.f8381f
            long r2 = r12.f8380e
            int r2 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r2 != 0) goto La
            goto L93
        La:
            r2 = 1
            long r2 = r2 + r0
            com.google.protobuf.Q0 r4 = com.google.protobuf.R0.f8292c
            byte r5 = r4.e(r0)
            if (r5 < 0) goto L18
            r12.f8381f = r2
            return r5
        L18:
            long r6 = r12.f8380e
            long r6 = r6 - r2
            r8 = 9
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto L23
            goto L93
        L23:
            r6 = 2
            long r6 = r6 + r0
            byte r2 = r4.e(r2)
            int r2 = r2 << 7
            r2 = r2 ^ r5
            if (r2 >= 0) goto L33
            r0 = r2 ^ (-128(0xffffffffffffff80, float:NaN))
            goto La0
        L33:
            r10 = 3
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r3 = r3 << 14
            r2 = r2 ^ r3
            if (r2 < 0) goto L43
            r0 = r2 ^ 16256(0x3f80, float:2.278E-41)
        L41:
            r6 = r10
            goto La0
        L43:
            r5 = 4
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            int r3 = r3 << 21
            r2 = r2 ^ r3
            if (r2 >= 0) goto L55
            r0 = -2080896(0xffffffffffe03f80, float:NaN)
            r0 = r0 ^ r2
            goto La0
        L55:
            r10 = 5
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            int r5 = r3 << 28
            r2 = r2 ^ r5
            r5 = 266354560(0xfe03f80, float:2.2112565E-29)
            r2 = r2 ^ r5
            if (r3 >= 0) goto L9e
            r5 = 6
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            r10 = 7
            long r10 = r10 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9e
            r5 = 8
            long r6 = r0 + r5
            byte r3 = r4.e(r10)
            if (r3 >= 0) goto L99
            long r8 = r8 + r0
            byte r3 = r4.e(r6)
            if (r3 >= 0) goto L9b
            r5 = 10
            long r6 = r0 + r5
            byte r0 = r4.e(r8)
            if (r0 >= 0) goto L99
        L93:
            long r0 = r12.I()
            int r0 = (int) r0
            return r0
        L99:
            r0 = r2
            goto La0
        L9b:
            r0 = r2
            r6 = r8
            goto La0
        L9e:
            r0 = r2
            goto L41
        La0:
            r12.f8381f = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C1242n.G():int");
    }

    public final long H() {
        long j;
        long j6;
        long j7;
        int i5;
        long j8 = this.f8381f;
        if (this.f8380e != j8) {
            long j9 = 1 + j8;
            Q0 q0 = R0.f8292c;
            byte e6 = q0.e(j8);
            if (e6 >= 0) {
                this.f8381f = j9;
                return e6;
            }
            if (this.f8380e - j9 >= 9) {
                long j10 = 2 + j8;
                int e7 = (q0.e(j9) << 7) ^ e6;
                if (e7 >= 0) {
                    long j11 = 3 + j8;
                    int e8 = e7 ^ (q0.e(j10) << 14);
                    if (e8 >= 0) {
                        j = e8 ^ 16256;
                    } else {
                        j10 = j8 + 4;
                        int e9 = e8 ^ (q0.e(j11) << 21);
                        if (e9 < 0) {
                            i5 = (-2080896) ^ e9;
                        } else {
                            j11 = 5 + j8;
                            long e10 = e9 ^ (q0.e(j10) << 28);
                            if (e10 < 0) {
                                long j12 = 6 + j8;
                                long e11 = e10 ^ (q0.e(j11) << 35);
                                if (e11 < 0) {
                                    j6 = -34093383808L;
                                } else {
                                    j11 = 7 + j8;
                                    e10 = e11 ^ (q0.e(j12) << 42);
                                    if (e10 >= 0) {
                                        j7 = 4363953127296L;
                                    } else {
                                        j12 = 8 + j8;
                                        e11 = e10 ^ (q0.e(j11) << 49);
                                        if (e11 >= 0) {
                                            long j13 = j8 + 9;
                                            long e12 = (e11 ^ (q0.e(j12) << 56)) ^ 71499008037633920L;
                                            if (e12 < 0) {
                                                long j14 = j8 + 10;
                                                if (q0.e(j13) >= 0) {
                                                    j10 = j14;
                                                    j = e12;
                                                }
                                            } else {
                                                j = e12;
                                                j10 = j13;
                                            }
                                            this.f8381f = j10;
                                            return j;
                                        }
                                        j6 = -558586000294016L;
                                    }
                                }
                                j = j6 ^ e11;
                                j10 = j12;
                                this.f8381f = j10;
                                return j;
                            }
                            j7 = 266354560;
                            j = j7 ^ e10;
                        }
                    }
                    j10 = j11;
                    this.f8381f = j10;
                    return j;
                }
                i5 = e7 ^ (-128);
                j = i5;
                this.f8381f = j10;
                return j;
            }
        }
        return I();
    }

    public final long I() {
        long j = 0;
        for (int i5 = 0; i5 < 64; i5 += 7) {
            long j6 = this.f8381f;
            if (j6 == this.f8380e) {
                throw X.g();
            }
            this.f8381f = 1 + j6;
            j |= (r3 & Byte.MAX_VALUE) << i5;
            if ((R0.f8292c.e(j6) & 128) == 0) {
                return j;
            }
        }
        throw X.d();
    }

    public final void J() {
        long j = this.f8380e + this.f8383h;
        this.f8380e = j;
        int i5 = (int) (j - this.f8382g);
        int i6 = this.j;
        if (i5 <= i6) {
            this.f8383h = 0;
            return;
        }
        int i7 = i5 - i6;
        this.f8383h = i7;
        this.f8380e = j - i7;
    }

    public final void K(int i5) {
        if (i5 >= 0) {
            long j = this.f8380e;
            long j6 = this.f8381f;
            if (i5 <= ((int) (j - j6))) {
                this.f8381f = j6 + i5;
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
        if (this.f8384i != i5) {
            throw new X("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int d() {
        return (int) (this.f8381f - this.f8382g);
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final boolean e() {
        return this.f8381f == this.f8380e;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final void h(int i5) {
        this.j = i5;
        J();
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final int i(int i5) {
        if (i5 < 0) {
            throw X.e();
        }
        int d4 = d() + i5;
        int i6 = this.j;
        if (d4 > i6) {
            throw X.g();
        }
        this.j = d4;
        J();
        return i6;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final boolean j() {
        return H() != 0;
    }

    @Override // com.google.protobuf.AbstractC1244o
    public final C1234j k() {
        int G5 = G();
        if (G5 > 0) {
            long j = this.f8380e;
            long j6 = this.f8381f;
            if (G5 <= ((int) (j - j6))) {
                byte[] bArr = new byte[G5];
                long j7 = G5;
                R0.f8292c.c(j6, j7, bArr);
                this.f8381f += j7;
                C1234j c1234j = AbstractC1236k.f8359T;
                return new C1234j(bArr);
            }
        }
        if (G5 == 0) {
            return AbstractC1236k.f8359T;
        }
        if (G5 < 0) {
            throw X.e();
        }
        throw X.g();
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
            long j = this.f8380e;
            long j6 = this.f8381f;
            if (G5 <= ((int) (j - j6))) {
                byte[] bArr = new byte[G5];
                long j7 = G5;
                R0.f8292c.c(j6, j7, bArr);
                String str = new String(bArr, V.f8300a);
                this.f8381f += j7;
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
            long j = this.f8380e;
            long j6 = this.f8381f;
            if (G5 <= ((int) (j - j6))) {
                int i5 = (int) (j6 - this.f8379d);
                F0 f02 = U0.f8299a;
                f02.getClass();
                ByteBuffer byteBuffer = this.f8378c;
                String j7 = byteBuffer.hasArray() ? f02.j(byteBuffer.array(), byteBuffer.arrayOffset() + i5, G5) : byteBuffer.isDirect() ? f02.l(i5, byteBuffer, G5) : F0.k(i5, byteBuffer, G5);
                this.f8381f += G5;
                return j7;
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
            this.f8384i = 0;
            return 0;
        }
        int G5 = G();
        this.f8384i = G5;
        if ((G5 >>> 3) != 0) {
            return G5;
        }
        throw X.a();
    }
}
