package vc;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public class f extends a {

    /* renamed from: n, reason: collision with root package name */
    static final int[] f35286n = {1116352408, 1899447441, -1245643825, -373957723, 961987163, 1508970993, -1841331548, -1424204075, -670586216, 310598401, 607225278, 1426881987, 1925078388, -2132889090, -1680079193, -1046744716, -459576895, -272742522, 264347078, 604807628, 770255983, 1249150122, 1555081692, 1996064986, -1740746414, -1473132947, -1341970488, -1084653625, -958395405, -710438585, 113926993, 338241895, 666307205, 773529912, 1294757372, 1396182291, 1695183700, 1986661051, -2117940946, -1838011259, -1564481375, -1474664885, -1035236496, -949202525, -778901479, -694614492, -200395387, 275423344, 430227734, 506948616, 659060556, 883997877, 958139571, 1322822218, 1537002063, 1747873779, 1955562222, 2024104815, -2067236844, -1933114872, -1866530822, -1538233109, -1090935817, -965641998};

    /* renamed from: d, reason: collision with root package name */
    private int f35287d;

    /* renamed from: e, reason: collision with root package name */
    private int f35288e;

    /* renamed from: f, reason: collision with root package name */
    private int f35289f;

    /* renamed from: g, reason: collision with root package name */
    private int f35290g;

    /* renamed from: h, reason: collision with root package name */
    private int f35291h;

    /* renamed from: i, reason: collision with root package name */
    private int f35292i;

    /* renamed from: j, reason: collision with root package name */
    private int f35293j;

    /* renamed from: k, reason: collision with root package name */
    private int f35294k;

    /* renamed from: l, reason: collision with root package name */
    private int[] f35295l = new int[64];

    /* renamed from: m, reason: collision with root package name */
    private int f35296m;

    public f() {
        j();
    }

    private static int k(int i10, int i11, int i12) {
        return ((~i10) & i12) ^ (i11 & i10);
    }

    private static int l(int i10, int i11, int i12) {
        return ((i10 ^ i11) & i12) | (i10 & i11);
    }

    private static int m(int i10) {
        return ((i10 << 10) | (i10 >>> 22)) ^ (((i10 >>> 2) | (i10 << 30)) ^ ((i10 >>> 13) | (i10 << 19)));
    }

    private static int n(int i10) {
        return ((i10 << 7) | (i10 >>> 25)) ^ (((i10 >>> 6) | (i10 << 26)) ^ ((i10 >>> 11) | (i10 << 21)));
    }

    private static int o(int i10) {
        return (i10 >>> 3) ^ (((i10 >>> 7) | (i10 << 25)) ^ ((i10 >>> 18) | (i10 << 14)));
    }

    private static int p(int i10) {
        return (i10 >>> 10) ^ (((i10 >>> 17) | (i10 << 15)) ^ ((i10 >>> 19) | (i10 << 13)));
    }

    @Override // uc.a
    public int a(byte[] bArr, int i10) {
        f();
        xd.e.c(this.f35287d, bArr, i10);
        xd.e.c(this.f35288e, bArr, i10 + 4);
        xd.e.c(this.f35289f, bArr, i10 + 8);
        xd.e.c(this.f35290g, bArr, i10 + 12);
        xd.e.c(this.f35291h, bArr, i10 + 16);
        xd.e.c(this.f35292i, bArr, i10 + 20);
        xd.e.c(this.f35293j, bArr, i10 + 24);
        xd.e.c(this.f35294k, bArr, i10 + 28);
        j();
        return 32;
    }

    @Override // uc.a
    public String d() {
        return MessageDigestAlgorithms.SHA_256;
    }

    @Override // uc.a
    public int e() {
        return 32;
    }

    @Override // vc.a
    protected void g() {
        for (int i10 = 16; i10 <= 63; i10++) {
            int[] iArr = this.f35295l;
            int p10 = p(iArr[i10 - 2]);
            int[] iArr2 = this.f35295l;
            iArr[i10] = p10 + iArr2[i10 - 7] + o(iArr2[i10 - 15]) + this.f35295l[i10 - 16];
        }
        int i11 = this.f35287d;
        int i12 = this.f35288e;
        int i13 = this.f35289f;
        int i14 = this.f35290g;
        int i15 = this.f35291h;
        int i16 = this.f35292i;
        int i17 = this.f35293j;
        int i18 = this.f35294k;
        int i19 = 0;
        for (int i20 = 0; i20 < 8; i20++) {
            int n10 = n(i15) + k(i15, i16, i17);
            int[] iArr3 = f35286n;
            int i21 = i18 + n10 + iArr3[i19] + this.f35295l[i19];
            int i22 = i14 + i21;
            int m10 = i21 + m(i11) + l(i11, i12, i13);
            int i23 = i19 + 1;
            int n11 = i17 + n(i22) + k(i22, i15, i16) + iArr3[i23] + this.f35295l[i23];
            int i24 = i13 + n11;
            int m11 = n11 + m(m10) + l(m10, i11, i12);
            int i25 = i19 + 2;
            int n12 = i16 + n(i24) + k(i24, i22, i15) + iArr3[i25] + this.f35295l[i25];
            int i26 = i12 + n12;
            int m12 = n12 + m(m11) + l(m11, m10, i11);
            int i27 = i19 + 3;
            int n13 = i15 + n(i26) + k(i26, i24, i22) + iArr3[i27] + this.f35295l[i27];
            int i28 = i11 + n13;
            int m13 = n13 + m(m12) + l(m12, m11, m10);
            int i29 = i19 + 4;
            int n14 = i22 + n(i28) + k(i28, i26, i24) + iArr3[i29] + this.f35295l[i29];
            i18 = m10 + n14;
            i14 = n14 + m(m13) + l(m13, m12, m11);
            int i30 = i19 + 5;
            int n15 = i24 + n(i18) + k(i18, i28, i26) + iArr3[i30] + this.f35295l[i30];
            i17 = m11 + n15;
            i13 = n15 + m(i14) + l(i14, m13, m12);
            int i31 = i19 + 6;
            int n16 = i26 + n(i17) + k(i17, i18, i28) + iArr3[i31] + this.f35295l[i31];
            i16 = m12 + n16;
            i12 = n16 + m(i13) + l(i13, i14, m13);
            int i32 = i19 + 7;
            int n17 = i28 + n(i16) + k(i16, i17, i18) + iArr3[i32] + this.f35295l[i32];
            i15 = m13 + n17;
            i11 = n17 + m(i12) + l(i12, i13, i14);
            i19 += 8;
        }
        this.f35287d += i11;
        this.f35288e += i12;
        this.f35289f += i13;
        this.f35290g += i14;
        this.f35291h += i15;
        this.f35292i += i16;
        this.f35293j += i17;
        this.f35294k += i18;
        this.f35296m = 0;
        for (int i33 = 0; i33 < 16; i33++) {
            this.f35295l[i33] = 0;
        }
    }

    @Override // vc.a
    protected void h(long j10) {
        if (this.f35296m > 14) {
            g();
        }
        int[] iArr = this.f35295l;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // vc.a
    protected void i(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) | (bArr[i10] << Ascii.CAN) | ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 8);
        int[] iArr = this.f35295l;
        int i12 = this.f35296m;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.f35296m = i13;
        if (i13 == 16) {
            g();
        }
    }

    @Override // vc.a
    public void j() {
        super.j();
        this.f35287d = 1779033703;
        this.f35288e = -1150833019;
        this.f35289f = 1013904242;
        this.f35290g = -1521486534;
        this.f35291h = 1359893119;
        this.f35292i = -1694144372;
        this.f35293j = 528734635;
        this.f35294k = 1541459225;
        this.f35296m = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f35295l;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }
}
