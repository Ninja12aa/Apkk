package vc;

/* loaded from: classes3.dex */
public abstract class b implements uc.a {

    /* renamed from: g, reason: collision with root package name */
    private static long[] f35246g = {1, 32898, -9223372036854742902L, -9223372034707259392L, 32907, 2147483649L, -9223372034707259263L, -9223372036854743031L, 138, 136, 2147516425L, 2147483658L, 2147516555L, -9223372036854775669L, -9223372036854742903L, -9223372036854743037L, -9223372036854743038L, -9223372036854775680L, 32778, -9223372034707292150L, -9223372034707259263L, -9223372036854742912L, 2147483649L, -9223372034707259384L};

    /* renamed from: a, reason: collision with root package name */
    protected long[] f35247a = new long[25];

    /* renamed from: b, reason: collision with root package name */
    protected byte[] f35248b = new byte[192];

    /* renamed from: c, reason: collision with root package name */
    protected int f35249c;

    /* renamed from: d, reason: collision with root package name */
    protected int f35250d;

    /* renamed from: e, reason: collision with root package name */
    protected int f35251e;

    /* renamed from: f, reason: collision with root package name */
    protected boolean f35252f;

    public b(int i10) {
        k(i10);
    }

    private void f(byte[] bArr, int i10) {
        int i11 = this.f35249c >> 6;
        for (int i12 = 0; i12 < i11; i12++) {
            long[] jArr = this.f35247a;
            jArr[i12] = jArr[i12] ^ xd.e.f(bArr, i10);
            i10 += 8;
        }
        h();
    }

    private void g() {
        xd.e.j(this.f35247a, 0, this.f35249c >> 6, this.f35248b, 0);
    }

    private void h() {
        long[] jArr = this.f35247a;
        int i10 = 0;
        long j10 = jArr[0];
        char c10 = 1;
        long j11 = jArr[1];
        long j12 = jArr[2];
        char c11 = 3;
        long j13 = jArr[3];
        long j14 = jArr[4];
        long j15 = jArr[5];
        long j16 = jArr[6];
        long j17 = jArr[7];
        long j18 = jArr[8];
        long j19 = jArr[9];
        long j20 = jArr[10];
        long j21 = jArr[11];
        long j22 = jArr[12];
        long j23 = jArr[13];
        long j24 = jArr[14];
        long j25 = jArr[15];
        long j26 = jArr[16];
        long j27 = jArr[17];
        long j28 = jArr[18];
        long j29 = jArr[19];
        long j30 = jArr[20];
        long j31 = jArr[21];
        long j32 = jArr[22];
        long j33 = jArr[23];
        int i11 = 24;
        long j34 = jArr[24];
        while (i10 < i11) {
            long j35 = (((j10 ^ j15) ^ j20) ^ j25) ^ j30;
            long j36 = (((j11 ^ j16) ^ j21) ^ j26) ^ j31;
            long j37 = (((j12 ^ j17) ^ j22) ^ j27) ^ j32;
            long j38 = (((j13 ^ j18) ^ j23) ^ j28) ^ j33;
            long j39 = (((j14 ^ j19) ^ j24) ^ j29) ^ j34;
            long j40 = ((j36 << c10) | (j36 >>> (-1))) ^ j39;
            long j41 = ((j37 << c10) | (j37 >>> (-1))) ^ j35;
            long j42 = ((j38 << c10) | (j38 >>> (-1))) ^ j36;
            long j43 = ((j39 << c10) | (j39 >>> (-1))) ^ j37;
            long j44 = ((j35 << c10) | (j35 >>> (-1))) ^ j38;
            long j45 = j10 ^ j40;
            long j46 = j15 ^ j40;
            long j47 = j20 ^ j40;
            long j48 = j25 ^ j40;
            long j49 = j30 ^ j40;
            long j50 = j11 ^ j41;
            long j51 = j16 ^ j41;
            long j52 = j21 ^ j41;
            long j53 = j26 ^ j41;
            long j54 = j31 ^ j41;
            long j55 = j12 ^ j42;
            long j56 = j17 ^ j42;
            long j57 = j22 ^ j42;
            long j58 = j27 ^ j42;
            long j59 = j32 ^ j42;
            long j60 = j13 ^ j43;
            long j61 = j18 ^ j43;
            long j62 = j23 ^ j43;
            long j63 = j28 ^ j43;
            long j64 = j33 ^ j43;
            long j65 = j14 ^ j44;
            long j66 = j19 ^ j44;
            long j67 = j24 ^ j44;
            long j68 = j29 ^ j44;
            long j69 = j34 ^ j44;
            long j70 = (j50 << c10) | (j50 >>> 63);
            long j71 = (j51 << 44) | (j51 >>> 20);
            long j72 = (j66 << 20) | (j66 >>> 44);
            long j73 = (j59 << 61) | (j59 >>> c11);
            long j74 = (j67 << 39) | (j67 >>> 25);
            long j75 = (j49 << 18) | (j49 >>> 46);
            long j76 = (j55 << 62) | (j55 >>> 2);
            long j77 = (j57 << 43) | (j57 >>> 21);
            long j78 = (j62 << 25) | (j62 >>> 39);
            long j79 = (j68 << 8) | (j68 >>> 56);
            long j80 = (j64 << 56) | (j64 >>> 8);
            long j81 = (j48 << 41) | (j48 >>> 23);
            long j82 = (j65 << 27) | (j65 >>> 37);
            long j83 = (j69 << 14) | (j69 >>> 50);
            long j84 = (j54 << 2) | (j54 >>> 62);
            long j85 = (j61 << 55) | (j61 >>> 9);
            long j86 = (j53 << 45) | (j53 >>> 19);
            long j87 = (j46 << 36) | (j46 >>> 28);
            long j88 = (j60 << 28) | (j60 >>> 36);
            long j89 = (j63 << 21) | (j63 >>> 43);
            long j90 = (j58 << 15) | (j58 >>> 49);
            long j91 = (j52 << 10) | (j52 >>> 54);
            long j92 = (j56 << 6) | (j56 >>> 58);
            long j93 = (j47 << 3) | (j47 >>> 61);
            long j94 = ((~j71) & j77) ^ j45;
            long j95 = ((~j77) & j89) ^ j71;
            j12 = j77 ^ ((~j89) & j83);
            j13 = j89 ^ ((~j83) & j45);
            long j96 = j83 ^ ((~j45) & j71);
            long j97 = j88 ^ ((~j72) & j93);
            long j98 = ((~j93) & j86) ^ j72;
            long j99 = ((~j86) & j73) ^ j93;
            long j100 = j86 ^ ((~j73) & j88);
            long j101 = ((~j88) & j72) ^ j73;
            j20 = j70 ^ ((~j92) & j78);
            long j102 = ((~j78) & j79) ^ j92;
            long j103 = ((~j79) & j75) ^ j78;
            long j104 = j79 ^ ((~j75) & j70);
            long j105 = ((~j70) & j92) ^ j75;
            long j106 = j82 ^ ((~j87) & j91);
            long j107 = ((~j91) & j90) ^ j87;
            long j108 = j91 ^ ((~j90) & j80);
            long j109 = ((~j80) & j82) ^ j90;
            long j110 = ((~j82) & j87) ^ j80;
            long j111 = j76 ^ ((~j85) & j74);
            long j112 = ((~j74) & j81) ^ j85;
            j30 = j111;
            long j113 = j74 ^ ((~j81) & j84);
            long j114 = ((~j84) & j76) ^ j81;
            long j115 = ((~j76) & j85) ^ j84;
            long j116 = j94 ^ f35246g[i10];
            i10++;
            j16 = j98;
            j22 = j103;
            j21 = j102;
            j23 = j104;
            j31 = j112;
            c11 = 3;
            j33 = j114;
            j32 = j113;
            j19 = j101;
            jArr = jArr;
            j29 = j110;
            j24 = j105;
            j17 = j99;
            j18 = j100;
            j27 = j108;
            j25 = j106;
            j14 = j96;
            j15 = j97;
            i11 = 24;
            j28 = j109;
            j26 = j107;
            c10 = 1;
            j11 = j95;
            j34 = j115;
            j10 = j116;
        }
        long[] jArr2 = jArr;
        jArr2[0] = j10;
        jArr2[1] = j11;
        jArr2[2] = j12;
        jArr2[3] = j13;
        jArr2[4] = j14;
        jArr2[5] = j15;
        jArr2[6] = j16;
        jArr2[7] = j17;
        jArr2[8] = j18;
        jArr2[9] = j19;
        jArr2[10] = j20;
        jArr2[11] = j21;
        jArr2[12] = j22;
        jArr2[13] = j23;
        jArr2[14] = j24;
        jArr2[15] = j25;
        jArr2[16] = j26;
        jArr2[17] = j27;
        jArr2[18] = j28;
        jArr2[19] = j29;
        jArr2[20] = j30;
        jArr2[21] = j31;
        jArr2[22] = j32;
        jArr2[23] = j33;
        jArr2[24] = j34;
    }

    private void k(int i10) {
        if (i10 != 128 && i10 != 224 && i10 != 256 && i10 != 288 && i10 != 384 && i10 != 512) {
            throw new IllegalArgumentException("bitLength must be one of 128, 224, 256, 288, 384, or 512.");
        }
        l(1600 - (i10 << 1));
    }

    private void l(int i10) {
        if (i10 <= 0 || i10 >= 1600 || i10 % 64 != 0) {
            throw new IllegalStateException("invalid rate value");
        }
        this.f35249c = i10;
        int i11 = 0;
        while (true) {
            long[] jArr = this.f35247a;
            if (i11 >= jArr.length) {
                xd.a.h(this.f35248b, (byte) 0);
                this.f35250d = 0;
                this.f35252f = false;
                this.f35251e = (1600 - i10) / 2;
                return;
            }
            jArr[i11] = 0;
            i11++;
        }
    }

    private void m() {
        byte[] bArr = this.f35248b;
        int i10 = this.f35250d;
        int i11 = i10 >> 3;
        bArr[i11] = (byte) (bArr[i11] | ((byte) (1 << (i10 & 7))));
        int i12 = i10 + 1;
        this.f35250d = i12;
        if (i12 == this.f35249c) {
            f(bArr, 0);
            this.f35250d = 0;
        }
        int i13 = this.f35250d;
        int i14 = i13 >> 6;
        int i15 = i13 & 63;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            long[] jArr = this.f35247a;
            jArr[i17] = jArr[i17] ^ xd.e.f(this.f35248b, i16);
            i16 += 8;
        }
        if (i15 > 0) {
            long j10 = (1 << i15) - 1;
            long[] jArr2 = this.f35247a;
            jArr2[i14] = jArr2[i14] ^ (xd.e.f(this.f35248b, i16) & j10);
        }
        long[] jArr3 = this.f35247a;
        int i18 = (this.f35249c - 1) >> 6;
        jArr3[i18] = jArr3[i18] ^ Long.MIN_VALUE;
        h();
        g();
        this.f35250d = this.f35249c;
        this.f35252f = true;
    }

    @Override // uc.a
    public void b(byte b10) {
        i(new byte[]{b10}, 0, 1);
    }

    @Override // uc.a
    public int e() {
        return this.f35251e / 8;
    }

    protected void i(byte[] bArr, int i10, int i11) {
        int i12;
        int i13 = this.f35250d;
        if (i13 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f35252f) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        int i14 = i13 >> 3;
        int i15 = this.f35249c >> 3;
        int i16 = 0;
        while (i16 < i11) {
            if (i14 != 0 || i16 > (i12 = i11 - i15)) {
                int min = Math.min(i15 - i14, i11 - i16);
                System.arraycopy(bArr, i10 + i16, this.f35248b, i14, min);
                i14 += min;
                i16 += min;
                if (i14 == i15) {
                    f(this.f35248b, 0);
                    i14 = 0;
                }
            } else {
                do {
                    f(bArr, i10 + i16);
                    i16 += i15;
                } while (i16 <= i12);
            }
        }
        this.f35250d = i14 << 3;
    }

    protected void j(int i10, int i11) {
        if (i11 < 1 || i11 > 7) {
            throw new IllegalArgumentException("'bits' must be in the range 1 to 7");
        }
        int i12 = this.f35250d;
        if (i12 % 8 != 0) {
            throw new IllegalStateException("attempt to absorb with odd length queue");
        }
        if (this.f35252f) {
            throw new IllegalStateException("attempt to absorb while squeezing");
        }
        this.f35248b[i12 >> 3] = (byte) (i10 & ((1 << i11) - 1));
        this.f35250d = i12 + i11;
    }

    public void n() {
        k(this.f35251e);
    }

    protected void o(byte[] bArr, int i10, long j10) {
        if (!this.f35252f) {
            m();
        }
        long j11 = 0;
        if (j10 % 8 != 0) {
            throw new IllegalStateException("outputLength not a multiple of 8");
        }
        while (j11 < j10) {
            if (this.f35250d == 0) {
                h();
                g();
                this.f35250d = this.f35249c;
            }
            int min = (int) Math.min(this.f35250d, j10 - j11);
            System.arraycopy(this.f35248b, (this.f35249c - this.f35250d) / 8, bArr, ((int) (j11 / 8)) + i10, min / 8);
            this.f35250d -= min;
            j11 += min;
        }
    }

    @Override // uc.a
    public void update(byte[] bArr, int i10, int i11) {
        i(bArr, i10, i11);
    }
}
