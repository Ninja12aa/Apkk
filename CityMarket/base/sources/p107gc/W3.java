package p107gc;

import I8.AbstractC0635c;

/* JADX INFO: loaded from: classes3.dex */
public class W3 extends AbstractC2748i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f28065n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28066d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f28073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int[] f28074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f28075m;

    public W3() {
        this.f28074l = new int[64];
        b();
    }

    public W3(W3 w10) {
        super(w10);
        this.f28074l = new int[64];
        l(w10);
    }

    public static int k(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    public static int m(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    public static int n(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    public static int o(int i10, int i11, int i12) {
        return ((i10 & i12) ^ (i10 & i11)) ^ (i11 & i12);
    }

    @Override // p107gc.InterfaceC2821u1
    public final int a(int i10, byte[] bArr) {
        i();
        AbstractC0635c.h(this.f28066d, i10, bArr);
        AbstractC0635c.h(this.f28067e, i10 + 4, bArr);
        AbstractC0635c.h(this.f28068f, i10 + 8, bArr);
        AbstractC0635c.h(this.f28069g, i10 + 12, bArr);
        AbstractC0635c.h(this.f28070h, i10 + 16, bArr);
        AbstractC0635c.h(this.f28071i, i10 + 20, bArr);
        AbstractC0635c.h(this.f28072j, i10 + 24, bArr);
        b();
        return 28;
    }

    @Override // p107gc.InterfaceC2821u1
    public final String a() {
        return "SHA-224";
    }

    @Override // p107gc.AbstractC2748i, p107gc.InterfaceC2821u1
    public final void b() {
        super.b();
        this.f28066d = -1056596264;
        this.f28067e = 914150663;
        this.f28068f = 812702999;
        this.f28069g = -150054599;
        this.f28070h = -4191439;
        this.f28071i = 1750603025;
        this.f28072j = 1694076839;
        this.f28073k = -1090891868;
        this.f28075m = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f28074l;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    @Override // p107gc.O1
    public final O1 c() {
        return new W3(this);
    }

    @Override // p107gc.InterfaceC2821u1
    public final int d() {
        return 28;
    }

    @Override // p107gc.O1
    public final void e(O1 o10) {
        l((W3) o10);
    }

    @Override // p107gc.AbstractC2748i
    public final void f(long j10) {
        if (this.f28075m > 14) {
            j();
        }
        int[] iArr = this.f28074l;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // p107gc.AbstractC2748i
    public final void h(int i10, byte[] bArr) {
        int i11 = (bArr[i10 + 3] & 255) | (bArr[i10] << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
        int i12 = this.f28075m;
        this.f28074l[i12] = i11;
        int i13 = i12 + 1;
        this.f28075m = i13;
        if (i13 == 16) {
            j();
        }
    }

    @Override // p107gc.AbstractC2748i
    public final void j() {
        int[] iArr;
        int i10 = 16;
        while (true) {
            iArr = this.f28074l;
            if (i10 > 63) {
                break;
            }
            int i11 = iArr[i10 - 2];
            int i12 = ((i11 >>> 10) ^ (((i11 >>> 17) | (i11 << 15)) ^ ((i11 >>> 19) | (i11 << 13)))) + iArr[i10 - 7];
            int i13 = iArr[i10 - 15];
            iArr[i10] = i12 + ((i13 >>> 3) ^ (((i13 >>> 7) | (i13 << 25)) ^ ((i13 >>> 18) | (i13 << 14)))) + iArr[i10 - 16];
            i10++;
        }
        int iO = this.f28066d;
        int iO2 = this.f28067e;
        int iO3 = this.f28068f;
        int iO4 = this.f28069g;
        int i14 = this.f28070h;
        int i15 = this.f28071i;
        int i16 = this.f28072j;
        int i17 = this.f28073k;
        int i18 = 0;
        for (int i19 = 0; i19 < 8; i19++) {
            int iM = m(i14, i15, i16) + n(i14);
            int[] iArr2 = f28065n;
            int i20 = iM + iArr2[i18] + iArr[i18] + i17;
            int i21 = iO4 + i20;
            int iO5 = o(iO, iO2, iO3) + k(iO) + i20;
            int i22 = i18 + 1;
            int iM2 = m(i21, i14, i15) + n(i21) + iArr2[i22] + iArr[i22] + i16;
            int i23 = iO3 + iM2;
            int iO6 = o(iO5, iO, iO2) + k(iO5) + iM2;
            int i24 = i18 + 2;
            int iM3 = m(i23, i21, i14) + n(i23) + iArr2[i24] + iArr[i24] + i15;
            int i25 = iO2 + iM3;
            int iO7 = o(iO6, iO5, iO) + k(iO6) + iM3;
            int i26 = i18 + 3;
            int iM4 = m(i25, i23, i21) + n(i25) + iArr2[i26] + iArr[i26] + i14;
            int i27 = iO + iM4;
            int iO8 = o(iO7, iO6, iO5) + k(iO7) + iM4;
            int i28 = i18 + 4;
            int iM5 = m(i27, i25, i23) + n(i27) + iArr2[i28] + iArr[i28] + i21;
            i17 = iO5 + iM5;
            iO4 = o(iO8, iO7, iO6) + k(iO8) + iM5;
            int i29 = i18 + 5;
            int iM6 = m(i17, i27, i25) + n(i17) + iArr2[i29] + iArr[i29] + i23;
            i16 = iO6 + iM6;
            iO3 = o(iO4, iO8, iO7) + k(iO4) + iM6;
            int i30 = i18 + 6;
            int iM7 = m(i16, i17, i27) + n(i16) + iArr2[i30] + iArr[i30] + i25;
            i15 = iO7 + iM7;
            iO2 = o(iO3, iO4, iO8) + k(iO3) + iM7;
            int i31 = i18 + 7;
            int iM8 = m(i15, i16, i17) + n(i15) + iArr2[i31] + iArr[i31] + i27;
            i14 = iO8 + iM8;
            iO = o(iO2, iO3, iO4) + k(iO2) + iM8;
            i18 += 8;
        }
        this.f28066d += iO;
        this.f28067e += iO2;
        this.f28068f += iO3;
        this.f28069g += iO4;
        this.f28070h += i14;
        this.f28071i += i15;
        this.f28072j += i16;
        this.f28073k += i17;
        this.f28075m = 0;
        for (int i32 = 0; i32 < 16; i32++) {
            iArr[i32] = 0;
        }
    }

    public final void l(W3 w10) {
        g(w10);
        this.f28066d = w10.f28066d;
        this.f28067e = w10.f28067e;
        this.f28068f = w10.f28068f;
        this.f28069g = w10.f28069g;
        this.f28070h = w10.f28070h;
        this.f28071i = w10.f28071i;
        this.f28072j = w10.f28072j;
        this.f28073k = w10.f28073k;
        int[] iArr = w10.f28074l;
        System.arraycopy(iArr, 0, this.f28074l, 0, iArr.length);
        this.f28075m = w10.f28075m;
    }
}
