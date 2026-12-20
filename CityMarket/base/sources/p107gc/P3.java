package p107gc;

import I8.AbstractC0635c;
import p246p8.a;

/* JADX INFO: loaded from: classes3.dex */
public class P3 extends AbstractC2748i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27916d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27918f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27919g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27920h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f27921i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f27922j;

    public P3() {
        this.f27921i = new int[80];
        b();
    }

    public P3(P3 p10) {
        super(p10);
        this.f27921i = new int[80];
        k(p10);
    }

    @Override // p107gc.InterfaceC2821u1
    public final int a(int i10, byte[] bArr) {
        i();
        AbstractC0635c.h(this.f27916d, i10, bArr);
        AbstractC0635c.h(this.f27917e, i10 + 4, bArr);
        AbstractC0635c.h(this.f27918f, i10 + 8, bArr);
        AbstractC0635c.h(this.f27919g, i10 + 12, bArr);
        AbstractC0635c.h(this.f27920h, i10 + 16, bArr);
        b();
        return 20;
    }

    @Override // p107gc.InterfaceC2821u1
    public final String a() {
        return "SHA-1";
    }

    @Override // p107gc.AbstractC2748i, p107gc.InterfaceC2821u1
    public final void b() {
        super.b();
        this.f27916d = 1732584193;
        this.f27917e = -271733879;
        this.f27918f = -1732584194;
        this.f27919g = 271733878;
        this.f27920h = -1009589776;
        this.f27922j = 0;
        int i10 = 0;
        while (true) {
            int[] iArr = this.f27921i;
            if (i10 == iArr.length) {
                return;
            }
            iArr[i10] = 0;
            i10++;
        }
    }

    @Override // p107gc.O1
    public final O1 c() {
        return new P3(this);
    }

    @Override // p107gc.InterfaceC2821u1
    public final int d() {
        return 20;
    }

    @Override // p107gc.O1
    public final void e(O1 o10) {
        P3 p10 = (P3) o10;
        g(p10);
        k(p10);
    }

    @Override // p107gc.AbstractC2748i
    public final void f(long j10) {
        if (this.f27922j > 14) {
            j();
        }
        int[] iArr = this.f27921i;
        iArr[14] = (int) (j10 >>> 32);
        iArr[15] = (int) j10;
    }

    @Override // p107gc.AbstractC2748i
    public final void h(int i10, byte[] bArr) {
        int i11 = (bArr[i10 + 3] & 255) | (bArr[i10] << 24) | ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10 + 2] & 255) << 8);
        int i12 = this.f27922j;
        this.f27921i[i12] = i11;
        int i13 = i12 + 1;
        this.f27922j = i13;
        if (i13 == 16) {
            j();
        }
    }

    @Override // p107gc.AbstractC2748i
    public final void j() {
        int[] iArr;
        int i10 = 16;
        while (true) {
            iArr = this.f27921i;
            if (i10 >= 80) {
                break;
            }
            int i11 = ((iArr[i10 - 3] ^ iArr[i10 - 8]) ^ iArr[i10 - 14]) ^ iArr[i10 - 16];
            iArr[i10] = (i11 >>> 31) | (i11 << 1);
            i10++;
        }
        int iE = this.f27916d;
        int iE2 = this.f27917e;
        int i12 = this.f27918f;
        int i13 = this.f27919g;
        int i14 = this.f27920h;
        int i15 = 0;
        for (int i16 = 0; i16 < 4; i16++) {
            int iE3 = a.e(((iE2 & i12) | ((~iE2) & i13)) + ((iE << 5) | (iE >>> 27)), iArr[i15], 1518500249, i14);
            int i17 = (iE2 >>> 2) | (iE2 << 30);
            int iE4 = a.e(((iE & i17) | ((~iE) & i12)) + ((iE3 << 5) | (iE3 >>> 27)), iArr[i15 + 1], 1518500249, i13);
            int i18 = (iE >>> 2) | (iE << 30);
            int iE5 = a.e(((iE3 & i18) | ((~iE3) & i17)) + ((iE4 << 5) | (iE4 >>> 27)), iArr[i15 + 2], 1518500249, i12);
            i14 = (iE3 >>> 2) | (iE3 << 30);
            int i19 = i15 + 4;
            iE2 = a.e(((iE4 & i14) | ((~iE4) & i18)) + ((iE5 << 5) | (iE5 >>> 27)), iArr[i15 + 3], 1518500249, i17);
            i13 = (iE4 >>> 2) | (iE4 << 30);
            i15 += 5;
            iE = a.e(((iE5 & i13) | ((~iE5) & i14)) + ((iE2 << 5) | (iE2 >>> 27)), iArr[i19], 1518500249, i18);
            i12 = (iE5 >>> 2) | (iE5 << 30);
        }
        for (int i20 = 0; i20 < 4; i20++) {
            int iE6 = a.e(((iE << 5) | (iE >>> 27)) + ((iE2 ^ i12) ^ i13), iArr[i15], 1859775393, i14);
            int i21 = (iE2 >>> 2) | (iE2 << 30);
            int iE7 = a.e(((iE6 << 5) | (iE6 >>> 27)) + ((iE ^ i21) ^ i12), iArr[i15 + 1], 1859775393, i13);
            int i22 = (iE >>> 2) | (iE << 30);
            int iE8 = a.e(((iE7 << 5) | (iE7 >>> 27)) + ((iE6 ^ i22) ^ i21), iArr[i15 + 2], 1859775393, i12);
            i14 = (iE6 >>> 2) | (iE6 << 30);
            int i23 = i15 + 4;
            iE2 = a.e(((iE8 << 5) | (iE8 >>> 27)) + ((iE7 ^ i14) ^ i22), iArr[i15 + 3], 1859775393, i21);
            i13 = (iE7 >>> 2) | (iE7 << 30);
            i15 += 5;
            iE = a.e(((iE2 << 5) | (iE2 >>> 27)) + ((iE8 ^ i13) ^ i14), iArr[i23], 1859775393, i22);
            i12 = (iE8 >>> 2) | (iE8 << 30);
        }
        for (int i24 = 0; i24 < 4; i24++) {
            int iE9 = a.e((((i12 | i13) & iE2) | (i12 & i13)) + ((iE << 5) | (iE >>> 27)), iArr[i15], -1894007588, i14);
            int i25 = (iE2 >>> 2) | (iE2 << 30);
            int iE10 = a.e((((i25 | i12) & iE) | (i25 & i12)) + ((iE9 << 5) | (iE9 >>> 27)), iArr[i15 + 1], -1894007588, i13);
            int i26 = (iE >>> 2) | (iE << 30);
            int iE11 = a.e((((i26 | i25) & iE9) | (i26 & i25)) + ((iE10 << 5) | (iE10 >>> 27)), iArr[i15 + 2], -1894007588, i12);
            i14 = (iE9 >>> 2) | (iE9 << 30);
            int i27 = i15 + 4;
            iE2 = a.e((((i14 | i26) & iE10) | (i14 & i26)) + ((iE11 << 5) | (iE11 >>> 27)), iArr[i15 + 3], -1894007588, i25);
            i13 = (iE10 >>> 2) | (iE10 << 30);
            i15 += 5;
            iE = a.e((((i13 | i14) & iE11) | (i13 & i14)) + ((iE2 << 5) | (iE2 >>> 27)), iArr[i27], -1894007588, i26);
            i12 = (iE11 >>> 2) | (iE11 << 30);
        }
        for (int i28 = 0; i28 <= 3; i28++) {
            int iE12 = a.e(((iE << 5) | (iE >>> 27)) + ((iE2 ^ i12) ^ i13), iArr[i15], -899497514, i14);
            int i29 = (iE2 >>> 2) | (iE2 << 30);
            int iE13 = a.e(((iE12 << 5) | (iE12 >>> 27)) + ((iE ^ i29) ^ i12), iArr[i15 + 1], -899497514, i13);
            int i30 = (iE >>> 2) | (iE << 30);
            int iE14 = a.e(((iE13 << 5) | (iE13 >>> 27)) + ((iE12 ^ i30) ^ i29), iArr[i15 + 2], -899497514, i12);
            i14 = (iE12 >>> 2) | (iE12 << 30);
            int i31 = i15 + 4;
            iE2 = a.e(((iE14 << 5) | (iE14 >>> 27)) + ((iE13 ^ i14) ^ i30), iArr[i15 + 3], -899497514, i29);
            i13 = (iE13 >>> 2) | (iE13 << 30);
            i15 += 5;
            iE = a.e(((iE2 << 5) | (iE2 >>> 27)) + ((iE14 ^ i13) ^ i14), iArr[i31], -899497514, i30);
            i12 = (iE14 >>> 2) | (iE14 << 30);
        }
        this.f27916d += iE;
        this.f27917e += iE2;
        this.f27918f += i12;
        this.f27919g += i13;
        this.f27920h += i14;
        this.f27922j = 0;
        for (int i32 = 0; i32 < 16; i32++) {
            iArr[i32] = 0;
        }
    }

    public final void k(P3 p10) {
        this.f27916d = p10.f27916d;
        this.f27917e = p10.f27917e;
        this.f27918f = p10.f27918f;
        this.f27919g = p10.f27919g;
        this.f27920h = p10.f27920h;
        int[] iArr = p10.f27921i;
        System.arraycopy(iArr, 0, this.f27921i, 0, iArr.length);
        this.f27922j = p10.f27922j;
    }
}
