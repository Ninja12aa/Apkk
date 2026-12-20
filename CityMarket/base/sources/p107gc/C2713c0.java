package p107gc;

import androidx.datastore.preferences.protobuf.C1443e;

/* JADX INFO: renamed from: gc.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2713c0 extends AbstractC2748i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28159g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f28160h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28161i;

    public C2713c0() {
        this.f28160h = new int[16];
        b();
    }

    public C2713c0(C2713c0 c2713c0) {
        super(c2713c0);
        this.f28160h = new int[16];
        m(c2713c0);
    }

    public static int k(int i10, int i11) {
        return (i10 >>> (32 - i11)) | (i10 << i11);
    }

    public static int l(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    public static void n(int i10, int i11, byte[] bArr) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public static int o(int i10, int i11, int i12) {
        return (i10 & i12) | (i11 & (~i12));
    }

    @Override // p107gc.InterfaceC2821u1
    public final int a(int i10, byte[] bArr) {
        i();
        n(this.f28156d, i10, bArr);
        n(this.f28157e, i10 + 4, bArr);
        n(this.f28158f, i10 + 8, bArr);
        n(this.f28159g, i10 + 12, bArr);
        b();
        return 16;
    }

    @Override // p107gc.InterfaceC2821u1
    public final String a() {
        return "MD5";
    }

    @Override // p107gc.AbstractC2748i, p107gc.InterfaceC2821u1
    public final void b() {
        super.b();
        this.f28156d = 1732584193;
        this.f28157e = -271733879;
        this.f28158f = -1732584194;
        this.f28159g = 271733878;
        this.f28161i = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f28160h;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    @Override // p107gc.O1
    public final O1 c() {
        return new C2713c0(this);
    }

    @Override // p107gc.InterfaceC2821u1
    public final int d() {
        return 16;
    }

    @Override // p107gc.O1
    public final void e(O1 o10) {
        m((C2713c0) o10);
    }

    @Override // p107gc.AbstractC2748i
    public final void f(long j10) {
        if (this.f28161i > 14) {
            j();
        }
        int[] iArr = this.f28160h;
        iArr[14] = (int) j10;
        iArr[15] = (int) (j10 >>> 32);
    }

    @Override // p107gc.AbstractC2748i
    public final void h(int i10, byte[] bArr) {
        int i11 = this.f28161i;
        int i12 = i11 + 1;
        this.f28161i = i12;
        this.f28160h[i11] = ((bArr[i10 + 3] & 255) << 24) | (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16);
        if (i12 == 16) {
            j();
        }
    }

    @Override // p107gc.AbstractC2748i
    public final void j() {
        int i10 = this.f28156d;
        int i11 = this.f28157e;
        int i12 = this.f28158f;
        int i13 = this.f28159g;
        int iL = l(i11, i12, i13) + i10;
        int[] iArr = this.f28160h;
        int iJ = C1443e.j(iL, iArr[0], -680876936, 7, i11);
        int iJ2 = C1443e.j(l(iJ, i11, i12) + i13, iArr[1], -389564586, 12, iJ);
        int iJ3 = C1443e.j(l(iJ2, iJ, i11) + i12, iArr[2], 606105819, 17, iJ2);
        int iJ4 = C1443e.j(l(iJ3, iJ2, iJ) + i11, iArr[3], -1044525330, 22, iJ3);
        int iJ5 = C1443e.j(l(iJ4, iJ3, iJ2) + iJ, iArr[4], -176418897, 7, iJ4);
        int iJ6 = C1443e.j(l(iJ5, iJ4, iJ3) + iJ2, iArr[5], 1200080426, 12, iJ5);
        int iJ7 = C1443e.j(l(iJ6, iJ5, iJ4) + iJ3, iArr[6], -1473231341, 17, iJ6);
        int iJ8 = C1443e.j(l(iJ7, iJ6, iJ5) + iJ4, iArr[7], -45705983, 22, iJ7);
        int iJ9 = C1443e.j(l(iJ8, iJ7, iJ6) + iJ5, iArr[8], 1770035416, 7, iJ8);
        int iJ10 = C1443e.j(l(iJ9, iJ8, iJ7) + iJ6, iArr[9], -1958414417, 12, iJ9);
        int iJ11 = C1443e.j(l(iJ10, iJ9, iJ8) + iJ7, iArr[10], -42063, 17, iJ10);
        int iJ12 = C1443e.j(l(iJ11, iJ10, iJ9) + iJ8, iArr[11], -1990404162, 22, iJ11);
        int iJ13 = C1443e.j(l(iJ12, iJ11, iJ10) + iJ9, iArr[12], 1804603682, 7, iJ12);
        int iJ14 = C1443e.j(l(iJ13, iJ12, iJ11) + iJ10, iArr[13], -40341101, 12, iJ13);
        int iJ15 = C1443e.j(l(iJ14, iJ13, iJ12) + iJ11, iArr[14], -1502002290, 17, iJ14);
        int iJ16 = C1443e.j(l(iJ15, iJ14, iJ13) + iJ12, iArr[15], 1236535329, 22, iJ15);
        int iJ17 = C1443e.j(o(iJ16, iJ15, iJ14) + iJ13, iArr[1], -165796510, 5, iJ16);
        int iJ18 = C1443e.j(o(iJ17, iJ16, iJ15) + iJ14, iArr[6], -1069501632, 9, iJ17);
        int iJ19 = C1443e.j(o(iJ18, iJ17, iJ16) + iJ15, iArr[11], 643717713, 14, iJ18);
        int iJ20 = C1443e.j(o(iJ19, iJ18, iJ17) + iJ16, iArr[0], -373897302, 20, iJ19);
        int iJ21 = C1443e.j(o(iJ20, iJ19, iJ18) + iJ17, iArr[5], -701558691, 5, iJ20);
        int iJ22 = C1443e.j(o(iJ21, iJ20, iJ19) + iJ18, iArr[10], 38016083, 9, iJ21);
        int iJ23 = C1443e.j(o(iJ22, iJ21, iJ20) + iJ19, iArr[15], -660478335, 14, iJ22);
        int iJ24 = C1443e.j(o(iJ23, iJ22, iJ21) + iJ20, iArr[4], -405537848, 20, iJ23);
        int iJ25 = C1443e.j(o(iJ24, iJ23, iJ22) + iJ21, iArr[9], 568446438, 5, iJ24);
        int iJ26 = C1443e.j(o(iJ25, iJ24, iJ23) + iJ22, iArr[14], -1019803690, 9, iJ25);
        int iJ27 = C1443e.j(o(iJ26, iJ25, iJ24) + iJ23, iArr[3], -187363961, 14, iJ26);
        int iJ28 = C1443e.j(o(iJ27, iJ26, iJ25) + iJ24, iArr[8], 1163531501, 20, iJ27);
        int iJ29 = C1443e.j(o(iJ28, iJ27, iJ26) + iJ25, iArr[13], -1444681467, 5, iJ28);
        int iJ30 = C1443e.j(o(iJ29, iJ28, iJ27) + iJ26, iArr[2], -51403784, 9, iJ29);
        int iJ31 = C1443e.j(o(iJ30, iJ29, iJ28) + iJ27, iArr[7], 1735328473, 14, iJ30);
        int iJ32 = C1443e.j(o(iJ31, iJ30, iJ29) + iJ28, iArr[12], -1926607734, 20, iJ31);
        int iJ33 = C1443e.j(iJ29 + ((iJ32 ^ iJ31) ^ iJ30), iArr[5], -378558, 4, iJ32);
        int iJ34 = C1443e.j(iJ30 + ((iJ33 ^ iJ32) ^ iJ31), iArr[8], -2022574463, 11, iJ33);
        int iJ35 = C1443e.j(iJ31 + ((iJ34 ^ iJ33) ^ iJ32), iArr[11], 1839030562, 16, iJ34);
        int iJ36 = C1443e.j(iJ32 + ((iJ35 ^ iJ34) ^ iJ33), iArr[14], -35309556, 23, iJ35);
        int iJ37 = C1443e.j(iJ33 + ((iJ36 ^ iJ35) ^ iJ34), iArr[1], -1530992060, 4, iJ36);
        int iJ38 = C1443e.j(iJ34 + ((iJ37 ^ iJ36) ^ iJ35), iArr[4], 1272893353, 11, iJ37);
        int iJ39 = C1443e.j(iJ35 + ((iJ38 ^ iJ37) ^ iJ36), iArr[7], -155497632, 16, iJ38);
        int iJ40 = C1443e.j(iJ36 + ((iJ39 ^ iJ38) ^ iJ37), iArr[10], -1094730640, 23, iJ39);
        int iJ41 = C1443e.j(iJ37 + ((iJ40 ^ iJ39) ^ iJ38), iArr[13], 681279174, 4, iJ40);
        int iJ42 = C1443e.j(iJ38 + ((iJ41 ^ iJ40) ^ iJ39), iArr[0], -358537222, 11, iJ41);
        int iJ43 = C1443e.j(iJ39 + ((iJ42 ^ iJ41) ^ iJ40), iArr[3], -722521979, 16, iJ42);
        int iK = k(iJ40 + ((iJ43 ^ iJ42) ^ iJ41) + iArr[6] + 76029189, 23) + iJ43;
        int iJ44 = C1443e.j(iJ41 + ((iK ^ iJ43) ^ iJ42), iArr[9], -640364487, 4, iK);
        int iJ45 = C1443e.j(iJ42 + ((iJ44 ^ iK) ^ iJ43), iArr[12], -421815835, 11, iJ44);
        int iJ46 = C1443e.j(iJ43 + ((iJ45 ^ iJ44) ^ iK), iArr[15], 530742520, 16, iJ45);
        int iJ47 = C1443e.j(iK + ((iJ46 ^ iJ45) ^ iJ44), iArr[2], -995338651, 23, iJ46);
        int iJ48 = C1443e.j(iJ44 + (((~iJ45) | iJ47) ^ iJ46), iArr[0], -198630844, 6, iJ47);
        int iJ49 = C1443e.j(iJ45 + (((~iJ46) | iJ48) ^ iJ47), iArr[7], 1126891415, 10, iJ48);
        int iJ50 = C1443e.j(iJ46 + (((~iJ47) | iJ49) ^ iJ48), iArr[14], -1416354905, 15, iJ49);
        int iJ51 = C1443e.j(iJ47 + (((~iJ48) | iJ50) ^ iJ49), iArr[5], -57434055, 21, iJ50);
        int iJ52 = C1443e.j(iJ48 + (((~iJ49) | iJ51) ^ iJ50), iArr[12], 1700485571, 6, iJ51);
        int iJ53 = C1443e.j(iJ49 + (((~iJ50) | iJ52) ^ iJ51), iArr[3], -1894986606, 10, iJ52);
        int iK2 = k(((iJ50 + (((~iJ51) | iJ53) ^ iJ52)) + iArr[10]) - 1051523, 15) + iJ53;
        int iJ54 = C1443e.j(iJ51 + (((~iJ52) | iK2) ^ iJ53), iArr[1], -2054922799, 21, iK2);
        int iJ55 = C1443e.j(iJ52 + (((~iJ53) | iJ54) ^ iK2), iArr[8], 1873313359, 6, iJ54);
        int iJ56 = C1443e.j(iJ53 + (((~iK2) | iJ55) ^ iJ54), iArr[15], -30611744, 10, iJ55);
        int iJ57 = C1443e.j(iK2 + (((~iJ54) | iJ56) ^ iJ55), iArr[6], -1560198380, 15, iJ56);
        int iJ58 = C1443e.j(iJ54 + (((~iJ55) | iJ57) ^ iJ56), iArr[13], 1309151649, 21, iJ57);
        int iJ59 = C1443e.j(iJ55 + (((~iJ56) | iJ58) ^ iJ57), iArr[4], -145523070, 6, iJ58);
        int iJ60 = C1443e.j(iJ56 + (((~iJ57) | iJ59) ^ iJ58), iArr[11], -1120210379, 10, iJ59);
        int iJ61 = C1443e.j(iJ57 + (((~iJ58) | iJ60) ^ iJ59), iArr[2], 718787259, 15, iJ60);
        int iJ62 = C1443e.j(iJ58 + (((~iJ59) | iJ61) ^ iJ60), iArr[9], -343485551, 21, iJ61);
        this.f28156d += iJ59;
        this.f28157e += iJ62;
        this.f28158f += iJ61;
        this.f28159g += iJ60;
        this.f28161i = 0;
        for (int i14 = 0; i14 != iArr.length; i14++) {
            iArr[i14] = 0;
        }
    }

    public final void m(C2713c0 c2713c0) {
        g(c2713c0);
        this.f28156d = c2713c0.f28156d;
        this.f28157e = c2713c0.f28157e;
        this.f28158f = c2713c0.f28158f;
        this.f28159g = c2713c0.f28159g;
        int[] iArr = c2713c0.f28160h;
        System.arraycopy(iArr, 0, this.f28160h, 0, iArr.length);
        this.f28161i = c2713c0.f28161i;
    }
}
