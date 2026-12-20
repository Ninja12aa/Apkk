package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1448j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f14746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1449k f14747d;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$b */
    /* JADX INFO: compiled from: CodedInputStream.java */
    public static final class b extends AbstractC1448j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final byte[] f14748e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f14749f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14750g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f14751h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f14752i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f14753j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f14754k;

        private b(byte[] bArr, int i10, int i11, boolean z10) {
            super();
            this.f14754k = Integer.MAX_VALUE;
            this.f14748e = bArr;
            this.f14749f = i11 + i10;
            this.f14751h = i10;
            this.f14752i = i10;
        }

        public final int A() throws A {
            int i10 = this.f14751h;
            if (this.f14749f - i10 < 4) {
                throw A.e();
            }
            this.f14751h = i10 + 4;
            byte[] bArr = this.f14748e;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long B() throws A {
            int i10 = this.f14751h;
            if (this.f14749f - i10 < 8) {
                throw A.e();
            }
            this.f14751h = i10 + 8;
            byte[] bArr = this.f14748e;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public final int C() {
            int i10;
            int i11 = this.f14751h;
            int i12 = this.f14749f;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f14748e;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f14751h = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f14751h = i14;
                    return i10;
                }
            }
            return (int) E();
        }

        public final long D() {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f14751h;
            int i11 = this.f14749f;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f14748e;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f14751h = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                j13 = (-2080896) ^ i18;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    i17 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i17]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i17 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i19 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i19;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j13 = j11 ^ j16;
                                }
                                j10 = j12 ^ j15;
                            }
                            i13 = i17;
                            j10 = j13;
                        }
                    }
                    this.f14751h = i13;
                    return j10;
                }
            }
            return E();
        }

        public final long E() throws A {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f14751h;
                if (i11 == this.f14749f) {
                    throw A.e();
                }
                this.f14751h = i11 + 1;
                byte b10 = this.f14748e[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw A.c();
        }

        public final void F() {
            int i10 = this.f14749f + this.f14750g;
            this.f14749f = i10;
            int i11 = i10 - this.f14752i;
            int i12 = this.f14754k;
            if (i11 <= i12) {
                this.f14750g = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f14750g = i13;
            this.f14749f = i10 - i13;
        }

        public final void G(int i10) throws A {
            if (i10 >= 0) {
                int i11 = this.f14749f;
                int i12 = this.f14751h;
                if (i10 <= i11 - i12) {
                    this.f14751h = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw A.e();
            }
            throw A.d();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final void a(int i10) throws A {
            if (this.f14753j != i10) {
                throw new A("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int b() {
            return this.f14751h - this.f14752i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final boolean c() {
            return this.f14751h == this.f14749f;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final void e(int i10) {
            this.f14754k = i10;
            F();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int f(int i10) throws A {
            if (i10 < 0) {
                throw A.d();
            }
            int iB = b() + i10;
            if (iB < 0) {
                throw new A("Failed to parse the message.");
            }
            int i11 = this.f14754k;
            if (iB > i11) {
                throw A.e();
            }
            this.f14754k = iB;
            F();
            return i11;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final boolean g() {
            return D() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final AbstractC1447i.h h() throws A {
            byte[] bArrCopyOfRange;
            int iC = C();
            byte[] bArr = this.f14748e;
            if (iC > 0) {
                int i10 = this.f14749f;
                int i11 = this.f14751h;
                if (iC <= i10 - i11) {
                    AbstractC1447i.h hVarD = AbstractC1447i.d(i11, iC, bArr);
                    this.f14751h += iC;
                    return hVarD;
                }
            }
            if (iC == 0) {
                return AbstractC1447i.f14717b;
            }
            if (iC > 0) {
                int i12 = this.f14749f;
                int i13 = this.f14751h;
                if (iC <= i12 - i13) {
                    int i14 = iC + i13;
                    this.f14751h = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iC <= 0) {
                        throw A.e();
                    }
                    if (iC == 0) {
                        throw A.d();
                    }
                    bArrCopyOfRange = C1463z.f14838b;
                }
            } else {
                if (iC <= 0) {
                    throw A.e();
                }
                if (iC == 0) {
                    throw A.d();
                }
                bArrCopyOfRange = C1463z.f14838b;
            }
            AbstractC1447i.h hVar = AbstractC1447i.f14717b;
            return new AbstractC1447i.h(bArrCopyOfRange);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final double i() {
            return Double.longBitsToDouble(B());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int j() {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int k() {
            return A();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long l() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final float m() {
            return Float.intBitsToFloat(A());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int n() {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long o() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int p() {
            return A();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long q() {
            return B();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int r() {
            int iC = C();
            return (-(iC & 1)) ^ (iC >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long s() {
            long jD = D();
            return (-(jD & 1)) ^ (jD >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final String t() throws A {
            int iC = C();
            if (iC > 0) {
                int i10 = this.f14749f;
                int i11 = this.f14751h;
                if (iC <= i10 - i11) {
                    String str = new String(this.f14748e, i11, iC, C1463z.f14837a);
                    this.f14751h += iC;
                    return str;
                }
            }
            if (iC == 0) {
                return "";
            }
            if (iC < 0) {
                throw A.d();
            }
            throw A.e();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final String u() throws A {
            int iC = C();
            if (iC > 0) {
                int i10 = this.f14749f;
                int i11 = this.f14751h;
                if (iC <= i10 - i11) {
                    String strA = q0.f14808a.a(i11, iC, this.f14748e);
                    this.f14751h += iC;
                    return strA;
                }
            }
            if (iC == 0) {
                return "";
            }
            if (iC <= 0) {
                throw A.d();
            }
            throw A.e();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int v() throws A {
            if (c()) {
                this.f14753j = 0;
                return 0;
            }
            int iC = C();
            this.f14753j = iC;
            if ((iC >>> 3) != 0) {
                return iC;
            }
            throw new A("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int w() {
            return C();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long x() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final boolean y(int i10) throws A {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    G(8);
                    return true;
                }
                if (i11 == 2) {
                    G(C());
                    return true;
                }
                if (i11 == 3) {
                    z();
                    a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw A.b();
                }
                G(4);
                return true;
            }
            int i13 = this.f14749f - this.f14751h;
            byte[] bArr = this.f14748e;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f14751h;
                    this.f14751h = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw A.c();
            }
            while (i12 < 10) {
                int i15 = this.f14751h;
                if (i15 == this.f14749f) {
                    throw A.e();
                }
                this.f14751h = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw A.c();
            return true;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.j$c */
    /* JADX INFO: compiled from: CodedInputStream.java */
    public static final class c extends AbstractC1448j {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final InputStream f14755e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f14756f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f14757g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f14758h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f14759i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f14760j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f14761k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f14762l;

        private c(InputStream inputStream, int i10) {
            super();
            this.f14762l = Integer.MAX_VALUE;
            C1463z.a(inputStream, "input");
            this.f14755e = inputStream;
            this.f14756f = new byte[i10];
            this.f14757g = 0;
            this.f14759i = 0;
            this.f14761k = 0;
        }

        public final byte[] A(int i10) throws IOException {
            byte[] bArrB = B(i10);
            if (bArrB != null) {
                return bArrB;
            }
            int i11 = this.f14759i;
            int i12 = this.f14757g;
            int length = i12 - i11;
            this.f14761k += i12;
            this.f14759i = 0;
            this.f14757g = 0;
            ArrayList<byte[]> arrayListC = C(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f14756f, i11, bArr, 0, length);
            for (byte[] bArr2 : arrayListC) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public final byte[] B(int i10) throws IOException {
            if (i10 == 0) {
                return C1463z.f14838b;
            }
            if (i10 < 0) {
                throw A.d();
            }
            int i11 = this.f14761k;
            int i12 = this.f14759i;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f14746c > 0) {
                throw new A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
            }
            int i14 = this.f14762l;
            if (i13 > i14) {
                K((i14 - i11) - i12);
                throw A.e();
            }
            int i15 = this.f14757g - i12;
            int i16 = i10 - i15;
            InputStream inputStream = this.f14755e;
            if (i16 >= 4096) {
                try {
                    if (i16 > inputStream.available()) {
                        return null;
                    }
                } catch (A e10) {
                    e10.f14604a = true;
                    throw e10;
                }
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f14756f, this.f14759i, bArr, 0, i15);
            this.f14761k += this.f14757g;
            this.f14759i = 0;
            this.f14757g = 0;
            while (i15 < i10) {
                try {
                    int i17 = inputStream.read(bArr, i15, i10 - i15);
                    if (i17 == -1) {
                        throw A.e();
                    }
                    this.f14761k += i17;
                    i15 += i17;
                } catch (A e11) {
                    e11.f14604a = true;
                    throw e11;
                }
            }
            return bArr;
        }

        public final ArrayList C(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f14755e.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw A.e();
                    }
                    this.f14761k += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public final int D() throws A {
            int i10 = this.f14759i;
            if (this.f14757g - i10 < 4) {
                J(4);
                i10 = this.f14759i;
            }
            this.f14759i = i10 + 4;
            byte[] bArr = this.f14756f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long E() throws A {
            int i10 = this.f14759i;
            if (this.f14757g - i10 < 8) {
                J(8);
                i10 = this.f14759i;
            }
            this.f14759i = i10 + 8;
            byte[] bArr = this.f14756f;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public final int F() {
            int i10;
            int i11 = this.f14759i;
            int i12 = this.f14757g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f14756f;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f14759i = i13;
                    return b10;
                }
                if (i12 - i13 >= 9) {
                    int i14 = i11 + 2;
                    int i15 = (bArr[i13] << 7) ^ b10;
                    if (i15 < 0) {
                        i10 = i15 ^ (-128);
                    } else {
                        int i16 = i11 + 3;
                        int i17 = (bArr[i14] << 14) ^ i15;
                        if (i17 >= 0) {
                            i10 = i17 ^ 16256;
                        } else {
                            int i18 = i11 + 4;
                            int i19 = i17 ^ (bArr[i16] << 21);
                            if (i19 < 0) {
                                i10 = (-2080896) ^ i19;
                            } else {
                                i16 = i11 + 5;
                                byte b11 = bArr[i18];
                                int i20 = (i19 ^ (b11 << 28)) ^ 266354560;
                                if (b11 < 0) {
                                    i18 = i11 + 6;
                                    if (bArr[i16] < 0) {
                                        i16 = i11 + 7;
                                        if (bArr[i18] < 0) {
                                            i18 = i11 + 8;
                                            if (bArr[i16] < 0) {
                                                i16 = i11 + 9;
                                                if (bArr[i18] < 0) {
                                                    int i21 = i11 + 10;
                                                    if (bArr[i16] >= 0) {
                                                        i14 = i21;
                                                        i10 = i20;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    i10 = i20;
                                }
                                i10 = i20;
                            }
                            i14 = i18;
                        }
                        i14 = i16;
                    }
                    this.f14759i = i14;
                    return i10;
                }
            }
            return (int) H();
        }

        public final long G() {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f14759i;
            int i11 = this.f14757g;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f14756f;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f14759i = i12;
                    return b10;
                }
                if (i11 - i12 >= 9) {
                    int i13 = i10 + 2;
                    int i14 = (bArr[i12] << 7) ^ b10;
                    if (i14 < 0) {
                        j10 = i14 ^ (-128);
                    } else {
                        int i15 = i10 + 3;
                        int i16 = (bArr[i13] << 14) ^ i14;
                        if (i16 >= 0) {
                            j10 = i16 ^ 16256;
                            i13 = i15;
                        } else {
                            int i17 = i10 + 4;
                            int i18 = i16 ^ (bArr[i15] << 21);
                            if (i18 < 0) {
                                j13 = (-2080896) ^ i18;
                            } else {
                                long j14 = i18;
                                i13 = i10 + 5;
                                long j15 = j14 ^ (((long) bArr[i17]) << 28);
                                if (j15 >= 0) {
                                    j12 = 266354560;
                                } else {
                                    i17 = i10 + 6;
                                    long j16 = j15 ^ (((long) bArr[i13]) << 35);
                                    if (j16 < 0) {
                                        j11 = -34093383808L;
                                    } else {
                                        i13 = i10 + 7;
                                        j15 = j16 ^ (((long) bArr[i17]) << 42);
                                        if (j15 >= 0) {
                                            j12 = 4363953127296L;
                                        } else {
                                            i17 = i10 + 8;
                                            j16 = j15 ^ (((long) bArr[i13]) << 49);
                                            if (j16 < 0) {
                                                j11 = -558586000294016L;
                                            } else {
                                                i13 = i10 + 9;
                                                long j17 = (j16 ^ (((long) bArr[i17]) << 56)) ^ 71499008037633920L;
                                                if (j17 < 0) {
                                                    int i19 = i10 + 10;
                                                    if (bArr[i13] >= 0) {
                                                        i13 = i19;
                                                    }
                                                }
                                                j10 = j17;
                                            }
                                        }
                                    }
                                    j13 = j11 ^ j16;
                                }
                                j10 = j12 ^ j15;
                            }
                            i13 = i17;
                            j10 = j13;
                        }
                    }
                    this.f14759i = i13;
                    return j10;
                }
            }
            return H();
        }

        public final long H() throws A {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f14759i == this.f14757g) {
                    J(1);
                }
                int i11 = this.f14759i;
                this.f14759i = i11 + 1;
                byte b10 = this.f14756f[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw A.c();
        }

        public final void I() {
            int i10 = this.f14757g + this.f14758h;
            this.f14757g = i10;
            int i11 = this.f14761k + i10;
            int i12 = this.f14762l;
            if (i11 <= i12) {
                this.f14758h = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f14758h = i13;
            this.f14757g = i10 - i13;
        }

        public final void J(int i10) throws A {
            if (L(i10)) {
                return;
            }
            if (i10 <= (this.f14746c - this.f14761k) - this.f14759i) {
                throw A.e();
            }
            throw new A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
        }

        public final void K(int i10) throws A {
            int i11 = this.f14757g;
            int i12 = this.f14759i;
            if (i10 <= i11 - i12 && i10 >= 0) {
                this.f14759i = i12 + i10;
                return;
            }
            InputStream inputStream = this.f14755e;
            if (i10 < 0) {
                throw A.d();
            }
            int i13 = this.f14761k;
            int i14 = i13 + i12;
            int i15 = i14 + i10;
            int i16 = this.f14762l;
            if (i15 > i16) {
                K((i16 - i13) - i12);
                throw A.e();
            }
            this.f14761k = i14;
            int i17 = i11 - i12;
            this.f14757g = 0;
            this.f14759i = 0;
            while (i17 < i10) {
                long j10 = i10 - i17;
                try {
                    try {
                        long jSkip = inputStream.skip(j10);
                        if (jSkip < 0 || jSkip > j10) {
                            throw new IllegalStateException(inputStream.getClass() + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                        }
                        if (jSkip == 0) {
                            break;
                        } else {
                            i17 += (int) jSkip;
                        }
                    } catch (A e10) {
                        e10.f14604a = true;
                        throw e10;
                    }
                } catch (Throwable th) {
                    this.f14761k += i17;
                    I();
                    throw th;
                }
            }
            this.f14761k += i17;
            I();
            if (i17 >= i10) {
                return;
            }
            int i18 = this.f14757g;
            int i19 = i18 - this.f14759i;
            this.f14759i = i18;
            J(1);
            while (true) {
                int i20 = i10 - i19;
                int i21 = this.f14757g;
                if (i20 <= i21) {
                    this.f14759i = i20;
                    return;
                } else {
                    i19 += i21;
                    this.f14759i = i21;
                    J(1);
                }
            }
        }

        public final boolean L(int i10) throws IOException {
            int i11 = this.f14759i;
            int i12 = i11 + i10;
            int i13 = this.f14757g;
            if (i12 <= i13) {
                throw new IllegalStateException(p183l7.i.h("refillBuffer() called when ", i10, " bytes were already available in buffer"));
            }
            int i14 = this.f14761k;
            int i15 = this.f14746c;
            if (i10 > (i15 - i14) - i11 || i14 + i11 + i10 > this.f14762l) {
                return false;
            }
            byte[] bArr = this.f14756f;
            if (i11 > 0) {
                if (i13 > i11) {
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f14761k += i11;
                this.f14757g -= i11;
                this.f14759i = 0;
            }
            int i16 = this.f14757g;
            int iMin = Math.min(bArr.length - i16, (i15 - this.f14761k) - i16);
            InputStream inputStream = this.f14755e;
            try {
                int i17 = inputStream.read(bArr, i16, iMin);
                if (i17 == 0 || i17 < -1 || i17 > bArr.length) {
                    throw new IllegalStateException(inputStream.getClass() + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
                }
                if (i17 <= 0) {
                    return false;
                }
                this.f14757g += i17;
                I();
                if (this.f14757g >= i10) {
                    return true;
                }
                return L(i10);
            } catch (A e10) {
                e10.f14604a = true;
                throw e10;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final void a(int i10) throws A {
            if (this.f14760j != i10) {
                throw new A("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int b() {
            return this.f14761k + this.f14759i;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final boolean c() {
            return this.f14759i == this.f14757g && !L(1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final void e(int i10) {
            this.f14762l = i10;
            I();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int f(int i10) throws A {
            if (i10 < 0) {
                throw A.d();
            }
            int i11 = this.f14761k + this.f14759i + i10;
            if (i11 < 0) {
                throw new A("Failed to parse the message.");
            }
            int i12 = this.f14762l;
            if (i11 > i12) {
                throw A.e();
            }
            this.f14762l = i11;
            I();
            return i12;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final boolean g() {
            return G() != 0;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final AbstractC1447i.h h() throws IOException {
            int iF = F();
            int i10 = this.f14757g;
            int i11 = this.f14759i;
            int i12 = i10 - i11;
            byte[] bArr = this.f14756f;
            if (iF <= i12 && iF > 0) {
                AbstractC1447i.h hVarD = AbstractC1447i.d(i11, iF, bArr);
                this.f14759i += iF;
                return hVarD;
            }
            if (iF == 0) {
                return AbstractC1447i.f14717b;
            }
            if (iF < 0) {
                throw A.d();
            }
            byte[] bArrB = B(iF);
            if (bArrB != null) {
                return AbstractC1447i.d(0, bArrB.length, bArrB);
            }
            int i13 = this.f14759i;
            int i14 = this.f14757g;
            int length = i14 - i13;
            this.f14761k += i14;
            this.f14759i = 0;
            this.f14757g = 0;
            ArrayList<byte[]> arrayListC = C(iF - length);
            byte[] bArr2 = new byte[iF];
            System.arraycopy(bArr, i13, bArr2, 0, length);
            for (byte[] bArr3 : arrayListC) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            AbstractC1447i.h hVar = AbstractC1447i.f14717b;
            return new AbstractC1447i.h(bArr2);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final double i() {
            return Double.longBitsToDouble(E());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int j() {
            return F();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int k() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long l() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final float m() {
            return Float.intBitsToFloat(D());
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int n() {
            return F();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long o() {
            return G();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int p() {
            return D();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long q() {
            return E();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int r() {
            int iF = F();
            return (-(iF & 1)) ^ (iF >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long s() {
            long jG = G();
            return (-(jG & 1)) ^ (jG >>> 1);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final String t() throws A {
            int iF = F();
            byte[] bArr = this.f14756f;
            if (iF > 0) {
                int i10 = this.f14757g;
                int i11 = this.f14759i;
                if (iF <= i10 - i11) {
                    String str = new String(bArr, i11, iF, C1463z.f14837a);
                    this.f14759i += iF;
                    return str;
                }
            }
            if (iF == 0) {
                return "";
            }
            if (iF < 0) {
                throw A.d();
            }
            if (iF > this.f14757g) {
                return new String(A(iF), C1463z.f14837a);
            }
            J(iF);
            String str2 = new String(bArr, this.f14759i, iF, C1463z.f14837a);
            this.f14759i += iF;
            return str2;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final String u() throws IOException {
            int iF = F();
            int i10 = this.f14759i;
            int i11 = this.f14757g;
            int i12 = i11 - i10;
            byte[] bArrA = this.f14756f;
            if (iF <= i12 && iF > 0) {
                this.f14759i = i10 + iF;
            } else {
                if (iF == 0) {
                    return "";
                }
                if (iF < 0) {
                    throw A.d();
                }
                i10 = 0;
                if (iF <= i11) {
                    J(iF);
                    this.f14759i = iF;
                } else {
                    bArrA = A(iF);
                }
            }
            return q0.f14808a.a(i10, iF, bArrA);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int v() throws A {
            if (c()) {
                this.f14760j = 0;
                return 0;
            }
            int iF = F();
            this.f14760j = iF;
            if ((iF >>> 3) != 0) {
                return iF;
            }
            throw new A("Protocol message contained an invalid tag (zero).");
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final int w() {
            return F();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final long x() {
            return G();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC1448j
        public final boolean y(int i10) throws A {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    K(8);
                    return true;
                }
                if (i11 == 2) {
                    K(F());
                    return true;
                }
                if (i11 == 3) {
                    z();
                    a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    return false;
                }
                if (i11 != 5) {
                    throw A.b();
                }
                K(4);
                return true;
            }
            int i13 = this.f14757g - this.f14759i;
            byte[] bArr = this.f14756f;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f14759i;
                    this.f14759i = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw A.c();
            }
            while (i12 < 10) {
                if (this.f14759i == this.f14757g) {
                    J(1);
                }
                int i15 = this.f14759i;
                this.f14759i = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw A.c();
            return true;
        }
    }

    private AbstractC1448j() {
        this.f14745b = 100;
        this.f14746c = Integer.MAX_VALUE;
    }

    public static b d(byte[] bArr, int i10, int i11, boolean z10) {
        b bVar = new b(bArr, i10, i11, z10);
        try {
            bVar.f(i11);
            return bVar;
        } catch (A e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract void a(int i10);

    public abstract int b();

    public abstract boolean c();

    public abstract void e(int i10);

    public abstract int f(int i10);

    public abstract boolean g();

    public abstract AbstractC1447i.h h();

    public abstract double i();

    public abstract int j();

    public abstract int k();

    public abstract long l();

    public abstract float m();

    public abstract int n();

    public abstract long o();

    public abstract int p();

    public abstract long q();

    public abstract int r();

    public abstract long s();

    public abstract String t();

    public abstract String u();

    public abstract int v();

    public abstract int w();

    public abstract long x();

    public abstract boolean y(int i10);

    public final void z() throws A {
        boolean zY;
        do {
            int iV = v();
            if (iV == 0) {
                return;
            }
            int i10 = this.f14744a;
            if (i10 >= this.f14745b) {
                throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f14744a = i10 + 1;
            zY = y(iV);
            this.f14744a--;
        } while (zY);
    }
}
