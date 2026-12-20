package p107gc;

/* JADX INFO: renamed from: gc.z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2853z3 implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f28547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f28548b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f28549c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final H f28550d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28551e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f28552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f28553g;

    public C2853z3(H h10) {
        this.f28550d = h10;
        int iC = h10.c();
        this.f28552f = iC;
        this.f28547a = new byte[iC];
        this.f28548b = new byte[iC];
        this.f28549c = new byte[iC];
    }

    @Override // p107gc.H
    public final int a(int i10, int i11, byte[] bArr, byte[] bArr2) {
        boolean z10 = this.f28553g;
        byte[] bArr3 = this.f28548b;
        H h10 = this.f28550d;
        byte[] bArr4 = this.f28549c;
        int i12 = this.f28552f;
        int i13 = 0;
        int i14 = 2;
        if (z10) {
            if (i10 + i12 > bArr.length) {
                throw new Q0("input buffer too short");
            }
            if (i11 + i12 > bArr2.length) {
                throw new O3("output buffer too short");
            }
            int i15 = this.f28551e;
            if (i15 > i12) {
                int i16 = i12 - 2;
                byte b10 = b(bArr[i10], i16);
                bArr2[i11] = b10;
                bArr3[i16] = b10;
                int i17 = i12 - 1;
                byte b11 = b(bArr[i10 + 1], i17);
                bArr2[i11 + 1] = b11;
                bArr3[i17] = b11;
                h10.a(0, 0, bArr3, bArr4);
                while (i14 < i12) {
                    int i18 = i14 - 2;
                    byte b12 = b(bArr[i10 + i14], i18);
                    bArr2[i11 + i14] = b12;
                    bArr3[i18] = b12;
                    i14++;
                }
            } else {
                if (i15 == 0) {
                    h10.a(0, 0, bArr3, bArr4);
                    while (i13 < i12) {
                        byte b13 = b(bArr[i10 + i13], i13);
                        bArr2[i11 + i13] = b13;
                        bArr3[i13] = b13;
                        i13++;
                    }
                } else if (i15 == i12) {
                    h10.a(0, 0, bArr3, bArr4);
                    bArr2[i11] = b(bArr[i10], 0);
                    bArr2[i11 + 1] = b(bArr[i10 + 1], 1);
                    int i19 = i12 - 2;
                    System.arraycopy(bArr3, 2, bArr3, 0, i19);
                    System.arraycopy(bArr2, i11, bArr3, i19, 2);
                    h10.a(0, 0, bArr3, bArr4);
                    while (i14 < i12) {
                        int i20 = i14 - 2;
                        byte b14 = b(bArr[i10 + i14], i20);
                        bArr2[i11 + i14] = b14;
                        bArr3[i20] = b14;
                        i14++;
                    }
                }
                this.f28551e += i12;
            }
        } else {
            if (i10 + i12 > bArr.length) {
                throw new Q0("input buffer too short");
            }
            if (i11 + i12 > bArr2.length) {
                throw new O3("output buffer too short");
            }
            int i21 = this.f28551e;
            if (i21 > i12) {
                byte b15 = bArr[i10];
                int i22 = i12 - 2;
                bArr3[i22] = b15;
                bArr2[i11] = b(b15, i22);
                byte b16 = bArr[i10 + 1];
                int i23 = i12 - 1;
                bArr3[i23] = b16;
                bArr2[i11 + 1] = b(b16, i23);
                h10.a(0, 0, bArr3, bArr4);
                while (i14 < i12) {
                    byte b17 = bArr[i10 + i14];
                    int i24 = i14 - 2;
                    bArr3[i24] = b17;
                    bArr2[i11 + i14] = b(b17, i24);
                    i14++;
                }
            } else {
                if (i21 == 0) {
                    h10.a(0, 0, bArr3, bArr4);
                    while (i13 < i12) {
                        int i25 = i10 + i13;
                        bArr3[i13] = bArr[i25];
                        bArr2[i13] = b(bArr[i25], i13);
                        i13++;
                    }
                } else if (i21 == i12) {
                    h10.a(0, 0, bArr3, bArr4);
                    byte b18 = bArr[i10];
                    byte b19 = bArr[i10 + 1];
                    bArr2[i11] = b(b18, 0);
                    bArr2[i11 + 1] = b(b19, 1);
                    int i26 = i12 - 2;
                    System.arraycopy(bArr3, 2, bArr3, 0, i26);
                    bArr3[i26] = b18;
                    bArr3[i12 - 1] = b19;
                    h10.a(0, 0, bArr3, bArr4);
                    while (i14 < i12) {
                        byte b20 = bArr[i10 + i14];
                        int i27 = i14 - 2;
                        bArr3[i27] = b20;
                        bArr2[i11 + i14] = b(b20, i27);
                        i14++;
                    }
                }
                this.f28551e += i12;
            }
        }
        return i12;
    }

    @Override // p107gc.H
    public final String a() {
        return this.f28550d.a() + "/OpenPGPCFB";
    }

    public final byte b(byte b10, int i10) {
        return (byte) (b10 ^ this.f28549c[i10]);
    }

    @Override // p107gc.H
    public final void b() {
        this.f28551e = 0;
        byte[] bArr = this.f28548b;
        System.arraycopy(this.f28547a, 0, bArr, 0, bArr.length);
        this.f28550d.b();
    }

    @Override // p107gc.H
    public final int c() {
        return this.f28550d.c();
    }

    @Override // p107gc.H
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        this.f28553g = z10;
        b();
        this.f28550d.c(true, interfaceC2815t1);
    }
}
