package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.utils.StringUtils;

/* renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0374j extends E4.e {

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f8959c;

    /* renamed from: d, reason: collision with root package name */
    public int f8960d;

    /* renamed from: e, reason: collision with root package name */
    public int f8961e;

    /* renamed from: f, reason: collision with root package name */
    public int f8962f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8963g;

    /* renamed from: h, reason: collision with root package name */
    public int f8964h;

    /* renamed from: i, reason: collision with root package name */
    public int f8965i = com.google.android.gms.common.api.f.API_PRIORITY_OTHER;

    public C0374j(byte[] bArr, int i9, int i10, boolean z8) {
        this.f8959c = bArr;
        this.f8960d = i10 + i9;
        this.f8962f = i9;
        this.f8963g = i9;
    }

    @Override // E4.e
    public final String A() {
        int J8 = J();
        if (J8 > 0) {
            int i9 = this.f8960d;
            int i10 = this.f8962f;
            if (J8 <= i9 - i10) {
                String str = new String(this.f8959c, i10, J8, AbstractC0389z.f9030a);
                this.f8962f += J8;
                return str;
            }
        }
        if (J8 == 0) {
            return StringUtils.EMPTY;
        }
        if (J8 < 0) {
            throw B.d();
        }
        throw B.e();
    }

    @Override // E4.e
    public final String B() {
        int J8 = J();
        if (J8 > 0) {
            int i9 = this.f8960d;
            int i10 = this.f8962f;
            if (J8 <= i9 - i10) {
                String b9 = n0.f8995a.b(this.f8959c, i10, J8);
                this.f8962f += J8;
                return b9;
            }
        }
        if (J8 == 0) {
            return StringUtils.EMPTY;
        }
        if (J8 <= 0) {
            throw B.d();
        }
        throw B.e();
    }

    @Override // E4.e
    public final int C() {
        if (g()) {
            this.f8964h = 0;
            return 0;
        }
        int J8 = J();
        this.f8964h = J8;
        if ((J8 >>> 3) != 0) {
            return J8;
        }
        throw new B("Protocol message contained an invalid tag (zero).");
    }

    @Override // E4.e
    public final int D() {
        return J();
    }

    @Override // E4.e
    public final long E() {
        return K();
    }

    @Override // E4.e
    public final boolean F(int i9) {
        int i10 = i9 & 7;
        int i11 = 0;
        if (i10 != 0) {
            if (i10 == 1) {
                N(8);
                return true;
            }
            if (i10 == 2) {
                N(J());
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
            N(4);
            return true;
        }
        int i12 = this.f8960d - this.f8962f;
        byte[] bArr = this.f8959c;
        if (i12 >= 10) {
            while (i11 < 10) {
                int i13 = this.f8962f;
                this.f8962f = i13 + 1;
                if (bArr[i13] < 0) {
                    i11++;
                }
            }
            throw B.c();
        }
        while (i11 < 10) {
            int i14 = this.f8962f;
            if (i14 == this.f8960d) {
                throw B.e();
            }
            this.f8962f = i14 + 1;
            if (bArr[i14] < 0) {
                i11++;
            }
        }
        throw B.c();
        return true;
    }

    public final int H() {
        int i9 = this.f8962f;
        if (this.f8960d - i9 < 4) {
            throw B.e();
        }
        this.f8962f = i9 + 4;
        byte[] bArr = this.f8959c;
        return ((bArr[i9 + 3] & ForkServer.ERROR) << 24) | (bArr[i9] & ForkServer.ERROR) | ((bArr[i9 + 1] & ForkServer.ERROR) << 8) | ((bArr[i9 + 2] & ForkServer.ERROR) << 16);
    }

    public final long I() {
        int i9 = this.f8962f;
        if (this.f8960d - i9 < 8) {
            throw B.e();
        }
        this.f8962f = i9 + 8;
        byte[] bArr = this.f8959c;
        return ((bArr[i9 + 7] & 255) << 56) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16) | ((bArr[i9 + 3] & 255) << 24) | ((bArr[i9 + 4] & 255) << 32) | ((bArr[i9 + 5] & 255) << 40) | ((bArr[i9 + 6] & 255) << 48);
    }

    public final int J() {
        int i9;
        int i10 = this.f8962f;
        int i11 = this.f8960d;
        if (i11 != i10) {
            int i12 = i10 + 1;
            byte[] bArr = this.f8959c;
            byte b9 = bArr[i10];
            if (b9 >= 0) {
                this.f8962f = i12;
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
                this.f8962f = i13;
                return i9;
            }
        }
        return (int) L();
    }

    public final long K() {
        long j9;
        long j10;
        long j11;
        long j12;
        int i9 = this.f8962f;
        int i10 = this.f8960d;
        if (i10 != i9) {
            int i11 = i9 + 1;
            byte[] bArr = this.f8959c;
            byte b9 = bArr[i9];
            if (b9 >= 0) {
                this.f8962f = i11;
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
                this.f8962f = i12;
                return j9;
            }
        }
        return L();
    }

    public final long L() {
        long j9 = 0;
        for (int i9 = 0; i9 < 64; i9 += 7) {
            int i10 = this.f8962f;
            if (i10 == this.f8960d) {
                throw B.e();
            }
            this.f8962f = i10 + 1;
            j9 |= (r3 & Byte.MAX_VALUE) << i9;
            if ((this.f8959c[i10] & 128) == 0) {
                return j9;
            }
        }
        throw B.c();
    }

    public final void M() {
        int i9 = this.f8960d + this.f8961e;
        this.f8960d = i9;
        int i10 = i9 - this.f8963g;
        int i11 = this.f8965i;
        if (i10 <= i11) {
            this.f8961e = 0;
            return;
        }
        int i12 = i10 - i11;
        this.f8961e = i12;
        this.f8960d = i9 - i12;
    }

    public final void N(int i9) {
        if (i9 >= 0) {
            int i10 = this.f8960d;
            int i11 = this.f8962f;
            if (i9 <= i10 - i11) {
                this.f8962f = i11 + i9;
                return;
            }
        }
        if (i9 >= 0) {
            throw B.e();
        }
        throw B.d();
    }

    @Override // E4.e
    public final void b(int i9) {
        if (this.f8964h != i9) {
            throw new B("Protocol message end-group tag did not match expected tag.");
        }
    }

    @Override // E4.e
    public final int f() {
        return this.f8962f - this.f8963g;
    }

    @Override // E4.e
    public final boolean g() {
        return this.f8962f == this.f8960d;
    }

    @Override // E4.e
    public final void j(int i9) {
        this.f8965i = i9;
        M();
    }

    @Override // E4.e
    public final int l(int i9) {
        if (i9 < 0) {
            throw B.d();
        }
        int f9 = f() + i9;
        if (f9 < 0) {
            throw new B("Failed to parse the message.");
        }
        int i10 = this.f8965i;
        if (f9 > i10) {
            throw B.e();
        }
        this.f8965i = f9;
        M();
        return i10;
    }

    @Override // E4.e
    public final boolean m() {
        return K() != 0;
    }

    @Override // E4.e
    public final C0372h n() {
        byte[] bArr;
        int J8 = J();
        byte[] bArr2 = this.f8959c;
        if (J8 > 0) {
            int i9 = this.f8960d;
            int i10 = this.f8962f;
            if (J8 <= i9 - i10) {
                C0372h w9 = AbstractC0373i.w(bArr2, i10, J8);
                this.f8962f += J8;
                return w9;
            }
        }
        if (J8 == 0) {
            return AbstractC0373i.f8956b;
        }
        if (J8 > 0) {
            int i11 = this.f8960d;
            int i12 = this.f8962f;
            if (J8 <= i11 - i12) {
                int i13 = J8 + i12;
                this.f8962f = i13;
                bArr = Arrays.copyOfRange(bArr2, i12, i13);
                C0372h c0372h = AbstractC0373i.f8956b;
                return new C0372h(bArr);
            }
        }
        if (J8 > 0) {
            throw B.e();
        }
        if (J8 != 0) {
            throw B.d();
        }
        bArr = AbstractC0389z.f9031b;
        C0372h c0372h2 = AbstractC0373i.f8956b;
        return new C0372h(bArr);
    }

    @Override // E4.e
    public final double p() {
        return Double.longBitsToDouble(I());
    }

    @Override // E4.e
    public final int q() {
        return J();
    }

    @Override // E4.e
    public final int r() {
        return H();
    }

    @Override // E4.e
    public final long s() {
        return I();
    }

    @Override // E4.e
    public final float t() {
        return Float.intBitsToFloat(H());
    }

    @Override // E4.e
    public final int u() {
        return J();
    }

    @Override // E4.e
    public final long v() {
        return K();
    }

    @Override // E4.e
    public final int w() {
        return H();
    }

    @Override // E4.e
    public final long x() {
        return I();
    }

    @Override // E4.e
    public final int y() {
        int J8 = J();
        return (-(J8 & 1)) ^ (J8 >>> 1);
    }

    @Override // E4.e
    public final long z() {
        long K8 = K();
        return (-(K8 & 1)) ^ (K8 >>> 1);
    }
}
