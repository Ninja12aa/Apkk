package p107gc;

import I8.AbstractC0635c;
import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: loaded from: classes3.dex */
public class V3 implements E3 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long[] f28050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f28051h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long[] f28052a = new long[25];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28053b = new byte[192];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28054c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28055d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28056e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f28057f;

    static {
        long[] jArr = new long[24];
        int i10 = 1;
        int i11 = 0;
        byte[] bArr = {1};
        for (int i12 = 0; i12 < 24; i12++) {
            jArr[i12] = 0;
            for (int i13 = 0; i13 < 7; i13++) {
                int i14 = (1 << i13) - 1;
                byte b10 = bArr[0];
                boolean z10 = (b10 & 1) != 0;
                int i15 = b10 & 128;
                int i16 = b10 << 1;
                if (i15 != 0) {
                    bArr[0] = (byte) (i16 ^ 113);
                } else {
                    bArr[0] = (byte) i16;
                }
                if (z10) {
                    jArr[i12] = jArr[i12] ^ (1 << i14);
                }
            }
        }
        f28050g = jArr;
        int[] iArr = new int[25];
        iArr[0] = 0;
        int i17 = 0;
        while (i11 < 24) {
            int i18 = i17 % 5;
            int i19 = i11 + 1;
            iArr[(i18 * 5) + (i10 % 5)] = (((i11 + 2) * i19) / 2) % 64;
            i17 = ((i17 * 3) + (i10 * 2)) % 5;
            i11 = i19;
            i10 = i18;
        }
        f28051h = iArr;
    }

    public V3(int i10) {
        h(i10);
    }

    public static long e(int i10, long j10) {
        return (j10 >>> (-i10)) | (j10 << i10);
    }

    @Override // p107gc.InterfaceC2821u1
    public int a(int i10, byte[] bArr) {
        g(bArr, i10, this.f28056e);
        b();
        return d();
    }

    @Override // p107gc.InterfaceC2821u1
    public final void b() {
        h(this.f28056e);
    }

    @Override // p107gc.InterfaceC2821u1
    public final void b(int i10, int i11, byte[] bArr) {
        k(i10, i11, bArr);
    }

    @Override // p107gc.InterfaceC2821u1
    public final void c(byte b10) {
        k(0, 1, new byte[]{b10});
    }

    @Override // p107gc.InterfaceC2821u1
    public final int d() {
        return this.f28056e / 8;
    }

    @Override // p107gc.E3
    public final int e() {
        return this.f28054c / 8;
    }

    public final void f(int i10, int i11) {
        if (i11 < 1 || i11 > 7) {
            throw new IllegalArgumentException("'bits' must be in the range 1 to 7");
        }
        int i12 = this.f28055d;
        if (i12 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f28057f) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        byte[] bArr = this.f28053b;
        bArr[i12 >> 3] = (byte) (i10 & ((1 << i11) - 1));
        this.f28055d = i12 + i11;
    }

    public final void g(byte[] bArr, int i10, long j10) {
        long[] jArr;
        boolean z10 = this.f28057f;
        byte[] bArr2 = this.f28053b;
        if (!z10) {
            int i11 = this.f28055d;
            int i12 = i11 >> 3;
            bArr2[i12] = (byte) (bArr2[i12] | ((byte) (1 << (i11 & 7))));
            int i13 = i11 + 1;
            this.f28055d = i13;
            int i14 = 0;
            if (i13 == this.f28054c) {
                i(0, bArr2);
                this.f28055d = 0;
            }
            int i15 = this.f28055d;
            int i16 = i15 >> 6;
            int i17 = i15 & 63;
            int i18 = 0;
            while (true) {
                jArr = this.f28052a;
                if (i14 >= i16) {
                    break;
                }
                jArr[i14] = jArr[i14] ^ AbstractC0635c.o(i18, bArr2);
                i18 += 8;
                i14++;
            }
            if (i17 > 0) {
                jArr[i16] = jArr[i16] ^ (AbstractC0635c.o(i18, bArr2) & ((1 << i17) - 1));
            }
            int i19 = (this.f28054c - 1) >> 6;
            jArr[i19] = jArr[i19] ^ Long.MIN_VALUE;
            l();
            j();
            this.f28055d = this.f28054c;
            this.f28057f = true;
        }
        long j11 = 0;
        if (j10 % 8 != 0) {
            throw new IllegalStateException("outputLength not a multiple of 8");
        }
        while (j11 < j10) {
            if (this.f28055d == 0) {
                l();
                j();
                this.f28055d = this.f28054c;
            }
            int iMin = (int) Math.min(this.f28055d, j10 - j11);
            System.arraycopy(bArr2, (this.f28054c - this.f28055d) / 8, bArr, i10 + ((int) (j11 / 8)), iMin / 8);
            this.f28055d -= iMin;
            j11 += (long) iMin;
        }
    }

    public final void h(int i10) {
        if (i10 != 128 && i10 != 224 && i10 != 256 && i10 != 288 && i10 != 384 && i10 != 512) {
            throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
        }
        int i11 = 1600 - (i10 << 1);
        if (i11 <= 0 || i11 >= 1600 || i11 % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.f28054c = i11;
        int i12 = 0;
        while (true) {
            long[] jArr = this.f28052a;
            if (i12 >= jArr.length) {
                C2761k0.b(this.f28053b);
                this.f28055d = 0;
                this.f28057f = false;
                this.f28056e = (1600 - i11) / 2;
                return;
            }
            jArr[i12] = 0;
            i12++;
        }
    }

    public final void i(int i10, byte[] bArr) {
        int i11 = this.f28054c >> 6;
        for (int i12 = 0; i12 < i11; i12++) {
            long[] jArr = this.f28052a;
            jArr[i12] = jArr[i12] ^ AbstractC0635c.o(i10, bArr);
            i10 += 8;
        }
        l();
    }

    public final void j() {
        int i10 = this.f28054c >> 6;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            long j10 = this.f28052a[i12];
            byte[] bArr = this.f28053b;
            AbstractC0635c.l((int) (KeyboardMap.kValueMask & j10), i11, bArr);
            AbstractC0635c.l((int) (j10 >>> 32), i11 + 4, bArr);
            i11 += 8;
        }
    }

    public final void k(int i10, int i11, byte[] bArr) {
        int i12;
        int i13 = this.f28055d;
        if (i13 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f28057f) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        int i14 = i13 >> 3;
        int i15 = this.f28054c >> 3;
        int i16 = 0;
        while (i16 < i11) {
            if (i14 != 0 || i16 > (i12 = i11 - i15)) {
                int iMin = Math.min(i15 - i14, i11 - i16);
                byte[] bArr2 = this.f28053b;
                System.arraycopy(bArr, i10 + i16, bArr2, i14, iMin);
                i14 += iMin;
                i16 += iMin;
                if (i14 == i15) {
                    i(0, bArr2);
                    i14 = 0;
                }
            } else {
                do {
                    i(i10 + i16, bArr);
                    i16 += i15;
                } while (i16 <= i12);
            }
        }
        this.f28055d = i14 << 3;
    }

    public final void l() {
        int i10 = 0;
        int i11 = 0;
        while (i11 < 24) {
            long[] jArr = this.f28052a;
            long j10 = (((jArr[i10] ^ jArr[5]) ^ jArr[10]) ^ jArr[15]) ^ jArr[20];
            long j11 = (((jArr[1] ^ jArr[6]) ^ jArr[11]) ^ jArr[16]) ^ jArr[21];
            long j12 = (((jArr[2] ^ jArr[7]) ^ jArr[12]) ^ jArr[17]) ^ jArr[22];
            long j13 = (((jArr[3] ^ jArr[8]) ^ jArr[13]) ^ jArr[18]) ^ jArr[23];
            long j14 = (((jArr[4] ^ jArr[9]) ^ jArr[14]) ^ jArr[19]) ^ jArr[24];
            long jE = e(1, j11) ^ j14;
            jArr[i10] = jArr[i10] ^ jE;
            jArr[5] = jArr[5] ^ jE;
            jArr[10] = jArr[10] ^ jE;
            jArr[15] = jArr[15] ^ jE;
            jArr[20] = jArr[20] ^ jE;
            long jE2 = e(1, j12) ^ j10;
            jArr[1] = jArr[1] ^ jE2;
            jArr[6] = jArr[6] ^ jE2;
            jArr[11] = jArr[11] ^ jE2;
            jArr[16] = jArr[16] ^ jE2;
            jArr[21] = jArr[21] ^ jE2;
            long jE3 = e(1, j13) ^ j11;
            jArr[2] = jArr[2] ^ jE3;
            jArr[7] = jArr[7] ^ jE3;
            jArr[12] = jArr[12] ^ jE3;
            jArr[17] = jArr[17] ^ jE3;
            jArr[22] = jArr[22] ^ jE3;
            long jE4 = e(1, j14) ^ j12;
            jArr[3] = jArr[3] ^ jE4;
            jArr[8] = jArr[8] ^ jE4;
            jArr[13] = jArr[13] ^ jE4;
            jArr[18] = jArr[18] ^ jE4;
            jArr[23] = jE4 ^ jArr[23];
            long jE5 = e(1, j10) ^ j13;
            jArr[4] = jArr[4] ^ jE5;
            jArr[9] = jArr[9] ^ jE5;
            jArr[14] = jArr[14] ^ jE5;
            jArr[19] = jArr[19] ^ jE5;
            jArr[24] = jE5 ^ jArr[24];
            for (int i12 = 1; i12 < 25; i12++) {
                jArr[i12] = e(f28051h[i12], jArr[i12]);
            }
            long j15 = jArr[1];
            jArr[1] = jArr[6];
            jArr[6] = jArr[9];
            jArr[9] = jArr[22];
            jArr[22] = jArr[14];
            jArr[14] = jArr[20];
            jArr[20] = jArr[2];
            jArr[2] = jArr[12];
            jArr[12] = jArr[13];
            jArr[13] = jArr[19];
            jArr[19] = jArr[23];
            jArr[23] = jArr[15];
            jArr[15] = jArr[4];
            jArr[4] = jArr[24];
            jArr[24] = jArr[21];
            jArr[21] = jArr[8];
            jArr[8] = jArr[16];
            jArr[16] = jArr[5];
            jArr[5] = jArr[3];
            jArr[3] = jArr[18];
            jArr[18] = jArr[17];
            jArr[17] = jArr[11];
            jArr[11] = jArr[7];
            jArr[7] = jArr[10];
            jArr[10] = j15;
            int i13 = i10;
            while (i13 < 25) {
                long j16 = jArr[i13];
                int i14 = i13 + 1;
                long j17 = jArr[i14];
                long j18 = ~j17;
                int i15 = i13 + 2;
                long j19 = jArr[i15];
                long j20 = (j18 & j19) ^ j16;
                long j21 = ~j19;
                int i16 = i13 + 3;
                long j22 = jArr[i16];
                long j23 = (j21 & j22) ^ j17;
                long j24 = ~j22;
                int i17 = i13 + 4;
                int i18 = i13;
                long j25 = jArr[i17];
                long j26 = j19 ^ (j24 & j25);
                long j27 = j22 ^ ((~j25) & j16);
                long j28 = j25 ^ ((~j16) & j17);
                jArr[i18] = j20;
                jArr[i14] = j23;
                jArr[i15] = j26;
                jArr[i16] = j27;
                jArr[i17] = j28;
                i13 = i18 + 5;
                i11 = i11;
                i10 = 0;
            }
            int i19 = i11;
            jArr[i10] = jArr[i10] ^ f28050g[i19];
            i11 = i19 + 1;
        }
    }
}
