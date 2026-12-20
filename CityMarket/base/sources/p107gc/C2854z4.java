package p107gc;

/* JADX INFO: renamed from: gc.z4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2854z4 implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f28557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H f28558e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f28560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f28562i;

    public C2854z4(H h10, boolean z10) {
        this.f28558e = h10;
        this.f28562i = z10;
        int iC = h10.c();
        this.f28560g = iC;
        this.f28554a = new byte[iC];
        this.f28555b = new byte[iC];
        this.f28556c = new byte[iC];
        this.f28557d = new byte[iC];
    }

    @Override // p107gc.H
    public final int a(int i10, int i11, byte[] bArr, byte[] bArr2) {
        byte[] bArr3;
        boolean z10 = this.f28562i;
        byte[] bArr4 = this.f28555b;
        H h10 = this.f28558e;
        byte[] bArr5 = this.f28556c;
        int i12 = this.f28560g;
        int i13 = 0;
        if (!z10) {
            if (this.f28561h) {
                if (i10 + i12 > bArr.length) {
                    throw new Q0("input buffer too short");
                }
                if (i11 + i12 > bArr2.length) {
                    throw new O3("output buffer too short");
                }
                h10.a(0, 0, bArr4, bArr5);
                for (int i14 = 0; i14 < i12; i14++) {
                    bArr2[i11 + i14] = b(bArr[i10 + i14], i14);
                }
                while (i13 < i12) {
                    bArr4[i13] = bArr2[i11 + i13];
                    i13++;
                }
            } else {
                if (i10 + i12 > bArr.length) {
                    throw new Q0("input buffer too short");
                }
                if (i11 + i12 > bArr2.length) {
                    throw new O3("output buffer too short");
                }
                h10.a(0, 0, bArr4, bArr5);
                for (int i15 = 0; i15 < i12; i15++) {
                    bArr2[i11 + i15] = b(bArr[i10 + i15], i15);
                }
                while (i13 < i12) {
                    bArr4[i13] = bArr[i10 + i13];
                    i13++;
                }
            }
            return i12;
        }
        if (this.f28561h) {
            if (i10 + i12 > bArr.length) {
                throw new Q0("input buffer too short");
            }
            int i16 = this.f28559f;
            if (i16 != 0) {
                if (i16 < i12 + 2) {
                    return i12;
                }
                if (i11 + i12 > bArr2.length) {
                    throw new O3("output buffer too short");
                }
                h10.a(0, 0, bArr4, bArr5);
                for (int i17 = 0; i17 < i12; i17++) {
                    bArr2[i11 + i17] = b(bArr[i10 + i17], i17);
                }
                System.arraycopy(bArr2, i11, bArr4, 0, i12);
                return i12;
            }
            int i18 = i12 * 2;
            if (i18 + i11 + 2 > bArr2.length) {
                throw new O3("output buffer too short");
            }
            h10.a(0, 0, bArr4, bArr5);
            int i19 = 0;
            while (true) {
                bArr3 = this.f28554a;
                if (i19 >= i12) {
                    break;
                }
                bArr2[i11 + i19] = b(bArr3[i19], i19);
                i19++;
            }
            System.arraycopy(bArr2, i11, bArr4, 0, i12);
            h10.a(0, 0, bArr4, bArr5);
            int i20 = i11 + i12;
            bArr2[i20] = b(bArr3[i12 - 2], 0);
            bArr2[i20 + 1] = b(bArr3[i12 - 1], 1);
            System.arraycopy(bArr2, i11 + 2, bArr4, 0, i12);
            h10.a(0, 0, bArr4, bArr5);
            for (int i21 = 0; i21 < i12; i21++) {
                bArr2[i20 + 2 + i21] = b(bArr[i10 + i21], i21);
            }
            System.arraycopy(bArr2, i20 + 2, bArr4, 0, i12);
            int i22 = i18 + 2;
            this.f28559f += i22;
            return i22;
        }
        if (i10 + i12 > bArr.length) {
            throw new Q0("input buffer too short");
        }
        if (i11 + i12 > bArr2.length) {
            throw new O3("output buffer too short");
        }
        int i23 = this.f28559f;
        if (i23 == 0) {
            for (int i24 = 0; i24 < i12; i24++) {
                bArr4[i24] = bArr[i10 + i24];
            }
            h10.a(0, 0, bArr4, bArr5);
            this.f28559f += i12;
            return 0;
        }
        byte[] bArr6 = this.f28557d;
        if (i23 == i12) {
            System.arraycopy(bArr, i10, bArr6, 0, i12);
            int i25 = i12 - 2;
            System.arraycopy(bArr4, 2, bArr4, 0, i25);
            bArr4[i25] = bArr6[0];
            bArr4[i12 - 1] = bArr6[1];
            h10.a(0, 0, bArr4, bArr5);
            for (int i26 = 0; i26 < i25; i26++) {
                bArr2[i11 + i26] = b(bArr6[i26 + 2], i26);
            }
            System.arraycopy(bArr6, 2, bArr4, 0, i25);
            this.f28559f += 2;
            return i25;
        }
        if (i23 < i12 + 2) {
            return i12;
        }
        System.arraycopy(bArr, i10, bArr6, 0, i12);
        int i27 = i12 - 2;
        bArr2[i11] = b(bArr6[0], i27);
        bArr2[i11 + 1] = b(bArr6[1], i12 - 1);
        System.arraycopy(bArr6, 0, bArr4, i27, 2);
        h10.a(0, 0, bArr4, bArr5);
        for (int i28 = 0; i28 < i27; i28++) {
            bArr2[i11 + i28 + 2] = b(bArr6[i28 + 2], i28);
        }
        System.arraycopy(bArr6, 2, bArr4, 0, i27);
        return i12;
    }

    @Override // p107gc.H
    public final String a() {
        StringBuilder sb2;
        String str;
        boolean z10 = this.f28562i;
        H h10 = this.f28558e;
        if (z10) {
            sb2 = new StringBuilder();
            sb2.append(h10.a());
            str = "/PGPCFBwithIV";
        } else {
            sb2 = new StringBuilder();
            sb2.append(h10.a());
            str = "/PGPCFB";
        }
        sb2.append(str);
        return sb2.toString();
    }

    public final byte b(byte b10, int i10) {
        return (byte) (b10 ^ this.f28556c[i10]);
    }

    @Override // p107gc.H
    public final void b() {
        this.f28559f = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f28555b;
            if (i10 == bArr.length) {
                this.f28558e.b();
                return;
            }
            if (this.f28562i) {
                bArr[i10] = 0;
            } else {
                bArr[i10] = this.f28554a[i10];
            }
            i10++;
        }
    }

    @Override // p107gc.H
    public final int c() {
        return this.f28558e.c();
    }

    @Override // p107gc.H
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        this.f28561h = z10;
        boolean z11 = interfaceC2815t1 instanceof C2819u;
        H h10 = this.f28558e;
        if (!z11) {
            b();
            h10.c(true, interfaceC2815t1);
            return;
        }
        C2819u c2819u = (C2819u) interfaceC2815t1;
        byte[] bArr = c2819u.f28430a;
        int length = bArr.length;
        byte[] bArr2 = this.f28554a;
        if (length < bArr2.length) {
            System.arraycopy(bArr, 0, bArr2, bArr2.length - bArr.length, bArr.length);
            for (int i10 = 0; i10 < bArr2.length - bArr.length; i10++) {
                bArr2[i10] = 0;
            }
        } else {
            System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
        }
        b();
        h10.c(true, c2819u.f28431b);
    }
}
