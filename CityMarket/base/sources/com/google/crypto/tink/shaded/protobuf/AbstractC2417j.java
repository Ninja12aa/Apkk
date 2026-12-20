package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CodedInputStream.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2417j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21319b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f21320c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21321d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C2418k f21322e;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j$a */
    /* JADX INFO: compiled from: CodedInputStream.java */
    public static final class a extends AbstractC2417j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final byte[] f21323f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f21324g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f21325h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f21326i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f21327j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f21328k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f21329l;

        private a(byte[] bArr, int i10, int i11, boolean z10) {
            super(0);
            this.f21329l = Integer.MAX_VALUE;
            this.f21323f = bArr;
            this.f21324g = i11 + i10;
            this.f21326i = i10;
            this.f21327j = i10;
        }

        public /* synthetic */ a(byte[] bArr, int i10, int i11, boolean z10, int i12) {
            this(bArr, i10, i11, z10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final boolean A(int i10) throws A {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    I(8);
                    return true;
                }
                if (i11 == 2) {
                    I(E());
                    return true;
                }
                if (i11 == 3) {
                    B();
                    a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    if (this.f21319b == 0) {
                        a(0);
                    }
                    return false;
                }
                if (i11 != 5) {
                    throw A.c();
                }
                I(4);
                return true;
            }
            int i13 = this.f21324g - this.f21326i;
            byte[] bArr = this.f21323f;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f21326i;
                    this.f21326i = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw A.d();
            }
            while (i12 < 10) {
                int i15 = this.f21326i;
                if (i15 == this.f21324g) {
                    throw A.g();
                }
                this.f21326i = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw A.d();
            return true;
        }

        public final int C() throws A {
            int i10 = this.f21326i;
            if (this.f21324g - i10 < 4) {
                throw A.g();
            }
            this.f21326i = i10 + 4;
            byte[] bArr = this.f21323f;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long D() throws A {
            int i10 = this.f21326i;
            if (this.f21324g - i10 < 8) {
                throw A.g();
            }
            this.f21326i = i10 + 8;
            byte[] bArr = this.f21323f;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public final int E() {
            int i10;
            int i11 = this.f21326i;
            int i12 = this.f21324g;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f21323f;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f21326i = i13;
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
                    this.f21326i = i14;
                    return i10;
                }
            }
            return (int) G();
        }

        public final long F() {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f21326i;
            int i11 = this.f21324g;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f21323f;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f21326i = i12;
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
                    this.f21326i = i13;
                    return j10;
                }
            }
            return G();
        }

        public final long G() throws A {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                int i11 = this.f21326i;
                if (i11 == this.f21324g) {
                    throw A.g();
                }
                this.f21326i = i11 + 1;
                byte b10 = this.f21323f[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw A.d();
        }

        public final void H() {
            int i10 = this.f21324g + this.f21325h;
            this.f21324g = i10;
            int i11 = i10 - this.f21327j;
            int i12 = this.f21329l;
            if (i11 <= i12) {
                this.f21325h = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f21325h = i13;
            this.f21324g = i10 - i13;
        }

        public final void I(int i10) throws A {
            if (i10 >= 0) {
                int i11 = this.f21324g;
                int i12 = this.f21326i;
                if (i10 <= i11 - i12) {
                    this.f21326i = i12 + i10;
                    return;
                }
            }
            if (i10 >= 0) {
                throw A.g();
            }
            throw A.e();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final void a(int i10) throws A {
            if (this.f21328k != i10) {
                throw new A("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int d() {
            return this.f21326i - this.f21327j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final boolean e() {
            return this.f21326i == this.f21324g;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final void g(int i10) {
            this.f21329l = i10;
            H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int h(int i10) throws A {
            if (i10 < 0) {
                throw A.e();
            }
            int iD = d() + i10;
            if (iD < 0) {
                throw new A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
            int i11 = this.f21329l;
            if (iD > i11) {
                throw A.g();
            }
            this.f21329l = iD;
            H();
            return i11;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final boolean i() {
            return F() != 0;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002f A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:16:0x0031 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:17:0x0033  */
        /* JADX WARN: Code duplicated, block: B:20:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x0042  */
        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final AbstractC2416i.h j() throws A {
            byte[] bArrCopyOfRange;
            int iE = E();
            byte[] bArr = this.f21323f;
            if (iE > 0) {
                int i10 = this.f21324g;
                int i11 = this.f21326i;
                if (iE <= i10 - i11) {
                    AbstractC2416i.h hVarD = AbstractC2416i.d(i11, iE, bArr);
                    this.f21326i += iE;
                    return hVarD;
                }
            }
            if (iE == 0) {
                return AbstractC2416i.f21305b;
            }
            if (iE > 0) {
                int i12 = this.f21324g;
                int i13 = this.f21326i;
                if (iE <= i12 - i13) {
                    int i14 = iE + i13;
                    this.f21326i = i14;
                    bArrCopyOfRange = Arrays.copyOfRange(bArr, i13, i14);
                } else {
                    if (iE <= 0) {
                        throw A.g();
                    }
                    if (iE == 0) {
                        throw A.e();
                    }
                    bArrCopyOfRange = C2432z.f21407b;
                }
            } else {
                if (iE <= 0) {
                    throw A.g();
                }
                if (iE == 0) {
                    throw A.e();
                }
                bArrCopyOfRange = C2432z.f21407b;
            }
            AbstractC2416i.h hVar = AbstractC2416i.f21305b;
            return new AbstractC2416i.h(bArrCopyOfRange);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final double k() {
            return Double.longBitsToDouble(D());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int l() {
            return E();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int m() {
            return C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long n() {
            return D();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final float o() {
            return Float.intBitsToFloat(C());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int p() {
            return E();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long q() {
            return F();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int r() {
            return C();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long s() {
            return D();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int t() {
            return AbstractC2417j.b(E());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long u() {
            return AbstractC2417j.c(F());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final String v() throws A {
            int iE = E();
            if (iE > 0) {
                int i10 = this.f21324g;
                int i11 = this.f21326i;
                if (iE <= i10 - i11) {
                    String str = new String(this.f21323f, i11, iE, C2432z.f21406a);
                    this.f21326i += iE;
                    return str;
                }
            }
            if (iE == 0) {
                return "";
            }
            if (iE < 0) {
                throw A.e();
            }
            throw A.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final String w() throws A {
            int iE = E();
            if (iE > 0) {
                int i10 = this.f21324g;
                int i11 = this.f21326i;
                if (iE <= i10 - i11) {
                    String strA = p0.f21370a.a(i11, iE, this.f21323f);
                    this.f21326i += iE;
                    return strA;
                }
            }
            if (iE == 0) {
                return "";
            }
            if (iE <= 0) {
                throw A.e();
            }
            throw A.g();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int x() throws A {
            if (e()) {
                this.f21328k = 0;
                return 0;
            }
            int iE = E();
            this.f21328k = iE;
            if ((iE >>> 3) != 0) {
                return iE;
            }
            throw A.a();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int y() {
            return E();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long z() {
            return F();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.j$b */
    /* JADX INFO: compiled from: CodedInputStream.java */
    public static final class b extends AbstractC2417j {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final InputStream f21330f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final byte[] f21331g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f21332h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f21333i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f21334j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public int f21335k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public int f21336l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f21337m;

        public /* synthetic */ b(InputStream inputStream) {
            this(inputStream, 4096);
        }

        private b(InputStream inputStream, int i10) {
            super(0);
            this.f21337m = Integer.MAX_VALUE;
            C2432z.a(inputStream, "input");
            this.f21330f = inputStream;
            this.f21331g = new byte[i10];
            this.f21332h = 0;
            this.f21334j = 0;
            this.f21336l = 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final boolean A(int i10) throws A {
            int i11 = i10 & 7;
            int i12 = 0;
            if (i11 != 0) {
                if (i11 == 1) {
                    M(8);
                    return true;
                }
                if (i11 == 2) {
                    M(H());
                    return true;
                }
                if (i11 == 3) {
                    B();
                    a(((i10 >>> 3) << 3) | 4);
                    return true;
                }
                if (i11 == 4) {
                    if (this.f21319b == 0) {
                        a(0);
                    }
                    return false;
                }
                if (i11 != 5) {
                    throw A.c();
                }
                M(4);
                return true;
            }
            int i13 = this.f21332h - this.f21334j;
            byte[] bArr = this.f21331g;
            if (i13 >= 10) {
                while (i12 < 10) {
                    int i14 = this.f21334j;
                    this.f21334j = i14 + 1;
                    if (bArr[i14] < 0) {
                        i12++;
                    }
                }
                throw A.d();
            }
            while (i12 < 10) {
                if (this.f21334j == this.f21332h) {
                    L(1);
                }
                int i15 = this.f21334j;
                this.f21334j = i15 + 1;
                if (bArr[i15] < 0) {
                    i12++;
                }
            }
            throw A.d();
            return true;
        }

        public final byte[] C(int i10) throws IOException {
            byte[] bArrD = D(i10);
            if (bArrD != null) {
                return bArrD;
            }
            int i11 = this.f21334j;
            int i12 = this.f21332h;
            int length = i12 - i11;
            this.f21336l += i12;
            this.f21334j = 0;
            this.f21332h = 0;
            ArrayList<byte[]> arrayListE = E(i10 - length);
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f21331g, i11, bArr, 0, length);
            for (byte[] bArr2 : arrayListE) {
                System.arraycopy(bArr2, 0, bArr, length, bArr2.length);
                length += bArr2.length;
            }
            return bArr;
        }

        public final byte[] D(int i10) throws IOException {
            if (i10 == 0) {
                return C2432z.f21407b;
            }
            if (i10 < 0) {
                throw A.e();
            }
            int i11 = this.f21336l;
            int i12 = this.f21334j;
            int i13 = i11 + i12 + i10;
            if (i13 - this.f21321d > 0) {
                throw new A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
            int i14 = this.f21337m;
            if (i13 > i14) {
                M((i14 - i11) - i12);
                throw A.g();
            }
            int i15 = this.f21332h - i12;
            int i16 = i10 - i15;
            InputStream inputStream = this.f21330f;
            if (i16 >= 4096) {
                try {
                    if (i16 > inputStream.available()) {
                        return null;
                    }
                } catch (A e10) {
                    e10.f21161a = true;
                    throw e10;
                }
            }
            byte[] bArr = new byte[i10];
            System.arraycopy(this.f21331g, this.f21334j, bArr, 0, i15);
            this.f21336l += this.f21332h;
            this.f21334j = 0;
            this.f21332h = 0;
            while (i15 < i10) {
                try {
                    int i17 = inputStream.read(bArr, i15, i10 - i15);
                    if (i17 == -1) {
                        throw A.g();
                    }
                    this.f21336l += i17;
                    i15 += i17;
                } catch (A e11) {
                    e11.f21161a = true;
                    throw e11;
                }
            }
            return bArr;
        }

        public final ArrayList E(int i10) throws IOException {
            ArrayList arrayList = new ArrayList();
            while (i10 > 0) {
                int iMin = Math.min(i10, 4096);
                byte[] bArr = new byte[iMin];
                int i11 = 0;
                while (i11 < iMin) {
                    int i12 = this.f21330f.read(bArr, i11, iMin - i11);
                    if (i12 == -1) {
                        throw A.g();
                    }
                    this.f21336l += i12;
                    i11 += i12;
                }
                i10 -= iMin;
                arrayList.add(bArr);
            }
            return arrayList;
        }

        public final int F() throws A {
            int i10 = this.f21334j;
            if (this.f21332h - i10 < 4) {
                L(4);
                i10 = this.f21334j;
            }
            this.f21334j = i10 + 4;
            byte[] bArr = this.f21331g;
            return ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        }

        public final long G() throws A {
            int i10 = this.f21334j;
            if (this.f21332h - i10 < 8) {
                L(8);
                i10 = this.f21334j;
            }
            this.f21334j = i10 + 8;
            byte[] bArr = this.f21331g;
            return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
        }

        public final int H() {
            int i10;
            int i11 = this.f21334j;
            int i12 = this.f21332h;
            if (i12 != i11) {
                int i13 = i11 + 1;
                byte[] bArr = this.f21331g;
                byte b10 = bArr[i11];
                if (b10 >= 0) {
                    this.f21334j = i13;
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
                    this.f21334j = i14;
                    return i10;
                }
            }
            return (int) J();
        }

        public final long I() {
            long j10;
            long j11;
            long j12;
            long j13;
            int i10 = this.f21334j;
            int i11 = this.f21332h;
            if (i11 != i10) {
                int i12 = i10 + 1;
                byte[] bArr = this.f21331g;
                byte b10 = bArr[i10];
                if (b10 >= 0) {
                    this.f21334j = i12;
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
                    this.f21334j = i13;
                    return j10;
                }
            }
            return J();
        }

        public final long J() throws A {
            long j10 = 0;
            for (int i10 = 0; i10 < 64; i10 += 7) {
                if (this.f21334j == this.f21332h) {
                    L(1);
                }
                int i11 = this.f21334j;
                this.f21334j = i11 + 1;
                byte b10 = this.f21331g[i11];
                j10 |= ((long) (b10 & 127)) << i10;
                if ((b10 & 128) == 0) {
                    return j10;
                }
            }
            throw A.d();
        }

        public final void K() {
            int i10 = this.f21332h + this.f21333i;
            this.f21332h = i10;
            int i11 = this.f21336l + i10;
            int i12 = this.f21337m;
            if (i11 <= i12) {
                this.f21333i = 0;
                return;
            }
            int i13 = i11 - i12;
            this.f21333i = i13;
            this.f21332h = i10 - i13;
        }

        public final void L(int i10) throws A {
            if (N(i10)) {
                return;
            }
            if (i10 <= (this.f21321d - this.f21336l) - this.f21334j) {
                throw A.g();
            }
            throw new A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
        }

        public final void M(int i10) throws A {
            int i11 = this.f21332h;
            int i12 = this.f21334j;
            if (i10 <= i11 - i12 && i10 >= 0) {
                this.f21334j = i12 + i10;
                return;
            }
            InputStream inputStream = this.f21330f;
            if (i10 < 0) {
                throw A.e();
            }
            int i13 = this.f21336l;
            int i14 = i13 + i12;
            int i15 = i14 + i10;
            int i16 = this.f21337m;
            if (i15 > i16) {
                M((i16 - i13) - i12);
                throw A.g();
            }
            this.f21336l = i14;
            int i17 = i11 - i12;
            this.f21332h = 0;
            this.f21334j = 0;
            while (i17 < i10) {
                long j10 = i10 - i17;
                try {
                    try {
                        long jSkip = inputStream.skip(j10);
                        if (jSkip < 0 || jSkip > j10) {
                            throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#skip returned invalid result: " + jSkip + "\nThe InputStream implementation is buggy.");
                        }
                        if (jSkip == 0) {
                            break;
                        } else {
                            i17 += (int) jSkip;
                        }
                    } catch (A e10) {
                        e10.f21161a = true;
                        throw e10;
                    }
                } catch (Throwable th) {
                    this.f21336l += i17;
                    K();
                    throw th;
                }
            }
            this.f21336l += i17;
            K();
            if (i17 >= i10) {
                return;
            }
            int i18 = this.f21332h;
            int i19 = i18 - this.f21334j;
            this.f21334j = i18;
            L(1);
            while (true) {
                int i20 = i10 - i19;
                int i21 = this.f21332h;
                if (i20 <= i21) {
                    this.f21334j = i20;
                    return;
                } else {
                    i19 += i21;
                    this.f21334j = i21;
                    L(1);
                }
            }
        }

        public final boolean N(int i10) throws IOException {
            int i11 = this.f21334j;
            int i12 = i11 + i10;
            int i13 = this.f21332h;
            if (i12 <= i13) {
                throw new IllegalStateException(p183l7.i.h("refillBuffer() called when ", i10, " bytes were already available in buffer"));
            }
            int i14 = this.f21336l;
            int i15 = this.f21321d;
            if (i10 > (i15 - i14) - i11 || i14 + i11 + i10 > this.f21337m) {
                return false;
            }
            byte[] bArr = this.f21331g;
            if (i11 > 0) {
                if (i13 > i11) {
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f21336l += i11;
                this.f21332h -= i11;
                this.f21334j = 0;
            }
            int i16 = this.f21332h;
            int iMin = Math.min(bArr.length - i16, (i15 - this.f21336l) - i16);
            InputStream inputStream = this.f21330f;
            try {
                int i17 = inputStream.read(bArr, i16, iMin);
                if (i17 != 0 && i17 >= -1 && i17 <= bArr.length) {
                    if (i17 <= 0) {
                        return false;
                    }
                    this.f21332h += i17;
                    K();
                    return this.f21332h >= i10 || N(i10);
                }
                throw new IllegalStateException(String.valueOf(inputStream.getClass()) + "#read(byte[]) returned invalid result: " + i17 + "\nThe InputStream implementation is buggy.");
            } catch (A e10) {
                e10.f21161a = true;
                throw e10;
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final void a(int i10) throws A {
            if (this.f21335k != i10) {
                throw new A("Protocol message end-group tag did not match expected tag.");
            }
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int d() {
            return this.f21336l + this.f21334j;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final boolean e() {
            return this.f21334j == this.f21332h && !N(1);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final void g(int i10) {
            this.f21337m = i10;
            K();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int h(int i10) throws A {
            if (i10 < 0) {
                throw A.e();
            }
            int i11 = this.f21336l + this.f21334j + i10;
            if (i11 < 0) {
                throw new A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit. If reading multiple messages, consider resetting the counter between each message using CodedInputStream.resetSizeCounter().");
            }
            int i12 = this.f21337m;
            if (i11 > i12) {
                throw A.g();
            }
            this.f21337m = i11;
            K();
            return i12;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final boolean i() {
            return I() != 0;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final AbstractC2416i.h j() throws IOException {
            int iH = H();
            int i10 = this.f21332h;
            int i11 = this.f21334j;
            int i12 = i10 - i11;
            byte[] bArr = this.f21331g;
            if (iH <= i12 && iH > 0) {
                AbstractC2416i.h hVarD = AbstractC2416i.d(i11, iH, bArr);
                this.f21334j += iH;
                return hVarD;
            }
            if (iH == 0) {
                return AbstractC2416i.f21305b;
            }
            if (iH < 0) {
                throw A.e();
            }
            byte[] bArrD = D(iH);
            if (bArrD != null) {
                return AbstractC2416i.d(0, bArrD.length, bArrD);
            }
            int i13 = this.f21334j;
            int i14 = this.f21332h;
            int length = i14 - i13;
            this.f21336l += i14;
            this.f21334j = 0;
            this.f21332h = 0;
            ArrayList<byte[]> arrayListE = E(iH - length);
            byte[] bArr2 = new byte[iH];
            System.arraycopy(bArr, i13, bArr2, 0, length);
            for (byte[] bArr3 : arrayListE) {
                System.arraycopy(bArr3, 0, bArr2, length, bArr3.length);
                length += bArr3.length;
            }
            AbstractC2416i.h hVar = AbstractC2416i.f21305b;
            return new AbstractC2416i.h(bArr2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final double k() {
            return Double.longBitsToDouble(G());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int l() {
            return H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int m() {
            return F();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long n() {
            return G();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final float o() {
            return Float.intBitsToFloat(F());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int p() {
            return H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long q() {
            return I();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int r() {
            return F();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long s() {
            return G();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int t() {
            return AbstractC2417j.b(H());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long u() {
            return AbstractC2417j.c(I());
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final String v() throws A {
            int iH = H();
            byte[] bArr = this.f21331g;
            if (iH > 0) {
                int i10 = this.f21332h;
                int i11 = this.f21334j;
                if (iH <= i10 - i11) {
                    String str = new String(bArr, i11, iH, C2432z.f21406a);
                    this.f21334j += iH;
                    return str;
                }
            }
            if (iH == 0) {
                return "";
            }
            if (iH < 0) {
                throw A.e();
            }
            if (iH > this.f21332h) {
                return new String(C(iH), C2432z.f21406a);
            }
            L(iH);
            String str2 = new String(bArr, this.f21334j, iH, C2432z.f21406a);
            this.f21334j += iH;
            return str2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final String w() throws IOException {
            int iH = H();
            int i10 = this.f21334j;
            int i11 = this.f21332h;
            int i12 = i11 - i10;
            byte[] bArrC = this.f21331g;
            if (iH <= i12 && iH > 0) {
                this.f21334j = i10 + iH;
            } else {
                if (iH == 0) {
                    return "";
                }
                if (iH < 0) {
                    throw A.e();
                }
                i10 = 0;
                if (iH <= i11) {
                    L(iH);
                    this.f21334j = iH;
                } else {
                    bArrC = C(iH);
                }
            }
            return p0.f21370a.a(i10, iH, bArrC);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int x() throws A {
            if (e()) {
                this.f21335k = 0;
                return 0;
            }
            int iH = H();
            this.f21335k = iH;
            if ((iH >>> 3) != 0) {
                return iH;
            }
            throw A.a();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final int y() {
            return H();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2417j
        public final long z() {
            return I();
        }
    }

    private AbstractC2417j() {
        this.f21320c = 100;
        this.f21321d = Integer.MAX_VALUE;
    }

    public /* synthetic */ AbstractC2417j(int i10) {
        this();
    }

    public static int b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public static long c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static a f(byte[] bArr, int i10, int i11, boolean z10) {
        a aVar = new a(bArr, i10, i11, z10, 0);
        try {
            aVar.h(i11);
            return aVar;
        } catch (A e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public abstract boolean A(int i10);

    public final void B() throws A {
        boolean zA;
        do {
            int iX = x();
            if (iX == 0) {
                return;
            }
            int i10 = this.f21318a;
            int i11 = this.f21319b;
            if (i10 + i11 >= this.f21320c) {
                throw new A("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            }
            this.f21319b = i11 + 1;
            zA = A(iX);
            this.f21319b--;
        } while (zA);
    }

    public abstract void a(int i10);

    public abstract int d();

    public abstract boolean e();

    public abstract void g(int i10);

    public abstract int h(int i10);

    public abstract boolean i();

    public abstract AbstractC2416i.h j();

    public abstract double k();

    public abstract int l();

    public abstract int m();

    public abstract long n();

    public abstract float o();

    public abstract int p();

    public abstract long q();

    public abstract int r();

    public abstract long s();

    public abstract int t();

    public abstract long u();

    public abstract String v();

    public abstract String w();

    public abstract int x();

    public abstract int y();

    public abstract long z();
}
