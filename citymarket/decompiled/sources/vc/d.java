package vc;

import com.google.common.base.Ascii;
import com.google.common.primitives.UnsignedBytes;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes3.dex */
public class d extends a {

    /* renamed from: d, reason: collision with root package name */
    private int f35268d;

    /* renamed from: e, reason: collision with root package name */
    private int f35269e;

    /* renamed from: f, reason: collision with root package name */
    private int f35270f;

    /* renamed from: g, reason: collision with root package name */
    private int f35271g;

    /* renamed from: h, reason: collision with root package name */
    private int f35272h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f35273i = new int[80];

    /* renamed from: j, reason: collision with root package name */
    private int f35274j;

    public d() {
        j();
    }

    private int k(int i10, int i11, int i12) {
        return ((~i10) & i12) | (i11 & i10);
    }

    private int l(int i10, int i11, int i12) {
        return (i10 & i12) | (i10 & i11) | (i11 & i12);
    }

    private int m(int i10, int i11, int i12) {
        return (i10 ^ i11) ^ i12;
    }

    @Override // uc.a
    public int a(byte[] bArr, int i10) {
        f();
        xd.e.c(this.f35268d, bArr, i10);
        xd.e.c(this.f35269e, bArr, i10 + 4);
        xd.e.c(this.f35270f, bArr, i10 + 8);
        xd.e.c(this.f35271g, bArr, i10 + 12);
        xd.e.c(this.f35272h, bArr, i10 + 16);
        j();
        return 20;
    }

    @Override // uc.a
    public String d() {
        return MessageDigestAlgorithms.SHA_1;
    }

    @Override // uc.a
    public int e() {
        return 20;
    }

    @Override // vc.a
    protected void g() {
        for (int i10 = 16; i10 < 80; i10++) {
            int[] iArr = this.f35273i;
            int i11 = ((iArr[i10 - 3] ^ iArr[i10 - 8]) ^ iArr[i10 - 14]) ^ iArr[i10 - 16];
            iArr[i10] = (i11 >>> 31) | (i11 << 1);
        }
        int i12 = this.f35268d;
        int i13 = this.f35269e;
        int i14 = this.f35270f;
        int i15 = this.f35271g;
        int i16 = this.f35272h;
        int i17 = 0;
        for (int i18 = 0; i18 < 4; i18++) {
            int k10 = i16 + ((i12 << 5) | (i12 >>> 27)) + k(i13, i14, i15) + this.f35273i[i17] + 1518500249;
            int i19 = (i13 >>> 2) | (i13 << 30);
            int k11 = i15 + ((k10 << 5) | (k10 >>> 27)) + k(i12, i19, i14) + this.f35273i[i17 + 1] + 1518500249;
            int i20 = (i12 >>> 2) | (i12 << 30);
            int k12 = i14 + ((k11 << 5) | (k11 >>> 27)) + k(k10, i20, i19) + this.f35273i[i17 + 2] + 1518500249;
            i16 = (k10 >>> 2) | (k10 << 30);
            int i21 = i17 + 4;
            i13 = i19 + ((k12 << 5) | (k12 >>> 27)) + k(k11, i16, i20) + this.f35273i[i17 + 3] + 1518500249;
            i15 = (k11 >>> 2) | (k11 << 30);
            i17 += 5;
            i12 = i20 + ((i13 << 5) | (i13 >>> 27)) + k(k12, i15, i16) + this.f35273i[i21] + 1518500249;
            i14 = (k12 >>> 2) | (k12 << 30);
        }
        for (int i22 = 0; i22 < 4; i22++) {
            int m10 = i16 + ((i12 << 5) | (i12 >>> 27)) + m(i13, i14, i15) + this.f35273i[i17] + 1859775393;
            int i23 = (i13 >>> 2) | (i13 << 30);
            int m11 = i15 + ((m10 << 5) | (m10 >>> 27)) + m(i12, i23, i14) + this.f35273i[i17 + 1] + 1859775393;
            int i24 = (i12 >>> 2) | (i12 << 30);
            int m12 = i14 + ((m11 << 5) | (m11 >>> 27)) + m(m10, i24, i23) + this.f35273i[i17 + 2] + 1859775393;
            i16 = (m10 >>> 2) | (m10 << 30);
            int i25 = i17 + 4;
            i13 = i23 + ((m12 << 5) | (m12 >>> 27)) + m(m11, i16, i24) + this.f35273i[i17 + 3] + 1859775393;
            i15 = (m11 >>> 2) | (m11 << 30);
            i17 += 5;
            i12 = i24 + ((i13 << 5) | (i13 >>> 27)) + m(m12, i15, i16) + this.f35273i[i25] + 1859775393;
            i14 = (m12 >>> 2) | (m12 << 30);
        }
        for (int i26 = 0; i26 < 4; i26++) {
            int l10 = i16 + (((((i12 << 5) | (i12 >>> 27)) + l(i13, i14, i15)) + this.f35273i[i17]) - 1894007588);
            int l11 = i15 + (((((l10 << 5) | (l10 >>> 27)) + l(i12, r2, i14)) + this.f35273i[i17 + 1]) - 1894007588);
            int l12 = i14 + (((((l11 << 5) | (l11 >>> 27)) + l(l10, r1, r2)) + this.f35273i[i17 + 2]) - 1894007588);
            i16 = (l10 >>> 2) | (l10 << 30);
            int i27 = i17 + 4;
            i13 = ((i13 >>> 2) | (i13 << 30)) + (((((l12 << 5) | (l12 >>> 27)) + l(l11, i16, r1)) + this.f35273i[i17 + 3]) - 1894007588);
            i15 = (l11 >>> 2) | (l11 << 30);
            i17 += 5;
            i12 = ((i12 >>> 2) | (i12 << 30)) + (((((i13 << 5) | (i13 >>> 27)) + l(l12, i15, i16)) + this.f35273i[i27]) - 1894007588);
            i14 = (l12 >>> 2) | (l12 << 30);
        }
        for (int i28 = 0; i28 <= 3; i28++) {
            int m13 = i16 + (((((i12 << 5) | (i12 >>> 27)) + m(i13, i14, i15)) + this.f35273i[i17]) - 899497514);
            int m14 = i15 + (((((m13 << 5) | (m13 >>> 27)) + m(i12, r2, i14)) + this.f35273i[i17 + 1]) - 899497514);
            int m15 = i14 + (((((m14 << 5) | (m14 >>> 27)) + m(m13, r1, r2)) + this.f35273i[i17 + 2]) - 899497514);
            i16 = (m13 >>> 2) | (m13 << 30);
            int i29 = i17 + 4;
            i13 = ((i13 >>> 2) | (i13 << 30)) + (((((m15 << 5) | (m15 >>> 27)) + m(m14, i16, r1)) + this.f35273i[i17 + 3]) - 899497514);
            i15 = (m14 >>> 2) | (m14 << 30);
            i17 += 5;
            i12 = ((i12 >>> 2) | (i12 << 30)) + (((((i13 << 5) | (i13 >>> 27)) + m(m15, i15, i16)) + this.f35273i[i29]) - 899497514);
            i14 = (m15 >>> 2) | (m15 << 30);
        }
        this.f35268d += i12;
        this.f35269e += i13;
        this.f35270f += i14;
        this.f35271g += i15;
        this.f35272h += i16;
        this.f35274j = 0;
        for (int i30 = 0; i30 < 16; i30++) {
            this.f35273i[i30] = 0;
        }
    }

    @Override // vc.a
    protected void h(long j10) {
        if (this.f35274j > 14) {
            g();
        }
        int[] iArr = this.f35273i;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // vc.a
    protected void i(byte[] bArr, int i10) {
        int i11 = (bArr[i10 + 3] & UnsignedBytes.MAX_VALUE) | (bArr[i10] << Ascii.CAN) | ((bArr[i10 + 1] & UnsignedBytes.MAX_VALUE) << 16) | ((bArr[i10 + 2] & UnsignedBytes.MAX_VALUE) << 8);
        int[] iArr = this.f35273i;
        int i12 = this.f35274j;
        iArr[i12] = i11;
        int i13 = i12 + 1;
        this.f35274j = i13;
        if (i13 == 16) {
            g();
        }
    }

    @Override // vc.a
    public void j() {
        super.j();
        this.f35268d = 1732584193;
        this.f35269e = -271733879;
        this.f35270f = -1732584194;
        this.f35271g = 271733878;
        this.f35272h = -1009589776;
        this.f35274j = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f35273i;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }
}
