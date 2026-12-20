package p107gc;

/* JADX INFO: renamed from: gc.i2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2751i2 implements InterfaceC2733f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U4 f28256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f28257b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28258c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2702a1 f28259d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f28260e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final byte[] f28261f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f28262g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f28263h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f28264i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28265j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f28266k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f28267l;

    public C2751i2(H h10) {
        int iC = h10.c();
        this.f28258c = iC;
        C2702a1 c2702a1 = new C2702a1(h10);
        this.f28259d = c2702a1;
        this.f28262g = new byte[iC];
        int i10 = c2702a1.f28133g;
        this.f28261f = new byte[i10];
        this.f28260e = new byte[i10];
        this.f28256a = new U4(h10);
    }

    @Override // p107gc.InterfaceC2733f2
    public final int a(int i10, byte[] bArr) throws C2750i1 {
        i();
        int i11 = this.f28265j;
        byte[] bArr2 = this.f28264i;
        byte[] bArr3 = new byte[bArr2.length];
        this.f28265j = 0;
        boolean z10 = this.f28257b;
        byte[] bArr4 = this.f28262g;
        C2702a1 c2702a1 = this.f28259d;
        U4 u10 = this.f28256a;
        if (z10) {
            int i12 = i10 + i11;
            if (bArr.length < this.f28263h + i12) {
                throw new O3("Output buffer too short");
            }
            u10.d(bArr2, 0, u10.f28027c, bArr3, 0);
            System.arraycopy(bArr3, 0, bArr, i10, i11);
            c2702a1.b(0, i11, bArr3);
            g();
            System.arraycopy(bArr4, 0, bArr, i12, this.f28263h);
            h(false);
            return i11 + this.f28263h;
        }
        int i13 = this.f28263h;
        if (i11 < i13) {
            throw new C2750i1("data too short");
        }
        if (bArr.length < (i10 + i11) - i13) {
            throw new O3("Output buffer too short");
        }
        if (i11 > i13) {
            c2702a1.b(0, i11 - i13, bArr2);
            u10.a(0, 0, this.f28264i, bArr3);
            System.arraycopy(bArr3, 0, bArr, i10, i11 - this.f28263h);
        }
        g();
        byte[] bArr5 = this.f28264i;
        int i14 = i11 - this.f28263h;
        int i15 = 0;
        for (int i16 = 0; i16 < this.f28263h; i16++) {
            i15 |= bArr4[i16] ^ bArr5[i14 + i16];
        }
        if (i15 != 0) {
            throw new C2750i1("mac check in EAX failed");
        }
        h(false);
        return i11 - this.f28263h;
    }

    @Override // p107gc.InterfaceC2733f2
    public final H b() {
        return this.f28256a.f28367a;
    }

    @Override // p107gc.InterfaceC2733f2
    public final void b(int i10, int i11, byte[] bArr) {
        if (this.f28266k) {
            throw new IllegalStateException("AAD data cannot be added after encryption/decryption processing has begun.");
        }
        this.f28259d.b(i10, i11, bArr);
    }

    @Override // p107gc.InterfaceC2733f2
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        byte[] bArr;
        InterfaceC2815t1 interfaceC2815t2;
        this.f28257b = z10;
        boolean z11 = interfaceC2815t1 instanceof C2810s2;
        C2702a1 c2702a1 = this.f28259d;
        if (z11) {
            C2810s2 c2810s2 = (C2810s2) interfaceC2815t1;
            bArr = c2810s2.f28415b;
            this.f28267l = c2810s2.f28414a;
            this.f28263h = c2810s2.f28417d / 8;
            interfaceC2815t2 = c2810s2.f28416c;
        } else {
            if (!(interfaceC2815t1 instanceof C2819u)) {
                throw new IllegalArgumentException("invalid parameters passed to EAX");
            }
            C2819u c2819u = (C2819u) interfaceC2815t1;
            bArr = c2819u.f28430a;
            this.f28267l = null;
            this.f28263h = c2702a1.f28133g / 2;
            interfaceC2815t2 = c2819u.f28431b;
        }
        int i10 = this.f28258c;
        this.f28264i = new byte[z10 ? i10 : this.f28263h + i10];
        byte[] bArr2 = new byte[i10];
        if (interfaceC2815t2 != null) {
            c2702a1.getClass();
            if (!(interfaceC2815t2 instanceof C2801q4)) {
                throw new IllegalArgumentException("CMac mode only permits key to be set.");
            }
        }
        D0 d10 = c2702a1.f28132f;
        d10.c(true, interfaceC2815t2);
        byte[] bArr3 = c2702a1.f28128b;
        byte[] bArr4 = new byte[bArr3.length];
        d10.a(0, 0, bArr3, bArr4);
        byte[] bArrC = c2702a1.c(bArr4);
        c2702a1.f28134h = bArrC;
        c2702a1.f28135i = c2702a1.c(bArrC);
        c2702a1.d();
        bArr2[i10 - 1] = 0;
        c2702a1.b(0, i10, bArr2);
        c2702a1.b(0, bArr.length, bArr);
        byte[] bArr5 = this.f28260e;
        c2702a1.a(bArr5);
        this.f28256a.c(true, new C2819u(null, bArr5));
        h(true);
    }

    @Override // p107gc.InterfaceC2733f2
    public final byte[] c() {
        int i10 = this.f28263h;
        byte[] bArr = new byte[i10];
        System.arraycopy(this.f28262g, 0, bArr, 0, i10);
        return bArr;
    }

    @Override // p107gc.InterfaceC2733f2
    public final int d(int i10) {
        int i11 = i10 + this.f28265j;
        if (!this.f28257b) {
            int i12 = this.f28263h;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % this.f28258c);
    }

    @Override // p107gc.InterfaceC2733f2
    public final int e(int i10) {
        int i11 = i10 + this.f28265j;
        if (this.f28257b) {
            return i11 + this.f28263h;
        }
        int i12 = this.f28263h;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    @Override // p107gc.InterfaceC2733f2
    public final int f(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        int iA;
        i();
        if (bArr.length < i10 + i11) {
            throw new Q0("Input buffer too short");
        }
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i15 != i11) {
            byte b10 = bArr[i10 + i15];
            int i17 = i12 + i16;
            byte[] bArr3 = this.f28264i;
            int i18 = this.f28265j;
            int i19 = i18 + 1;
            this.f28265j = i19;
            bArr3[i18] = b10;
            if (i19 == bArr3.length) {
                int length = bArr2.length;
                int i20 = this.f28258c;
                if (length < i17 + i20) {
                    throw new O3("Output buffer is too short");
                }
                boolean z10 = this.f28257b;
                C2702a1 c2702a1 = this.f28259d;
                U4 u10 = this.f28256a;
                if (z10) {
                    u10.d(bArr3, i14, u10.f28027c, bArr2, i17);
                    c2702a1.b(i17, i20, bArr2);
                    iA = u10.f28027c;
                    i13 = 0;
                } else {
                    i13 = i14;
                    c2702a1.b(i13, i20, bArr3);
                    iA = u10.a(i13, i17, this.f28264i, bArr2);
                }
                this.f28265j = i13;
                if (!this.f28257b) {
                    byte[] bArr4 = this.f28264i;
                    System.arraycopy(bArr4, i20, bArr4, i13, this.f28263h);
                    this.f28265j = this.f28263h;
                }
            } else {
                i13 = i14;
                iA = i13;
            }
            i16 += iA;
            i15++;
            i14 = i13;
        }
        return i16;
    }

    public final void g() {
        byte[] bArr = new byte[this.f28258c];
        this.f28259d.a(bArr);
        int i10 = 0;
        while (true) {
            byte[] bArr2 = this.f28262g;
            if (i10 >= bArr2.length) {
                return;
            }
            bArr2[i10] = (byte) ((this.f28260e[i10] ^ this.f28261f[i10]) ^ bArr[i10]);
            i10++;
        }
    }

    public final void h(boolean z10) {
        this.f28256a.b();
        C2702a1 c2702a1 = this.f28259d;
        c2702a1.d();
        this.f28265j = 0;
        C2761k0.b(this.f28264i);
        if (z10) {
            C2761k0.b(this.f28262g);
        }
        int i10 = this.f28258c;
        byte[] bArr = new byte[i10];
        bArr[i10 - 1] = 1;
        c2702a1.b(0, i10, bArr);
        this.f28266k = false;
        byte[] bArr2 = this.f28267l;
        if (bArr2 != null) {
            b(0, bArr2.length, bArr2);
        }
    }

    public final void i() {
        if (this.f28266k) {
            return;
        }
        this.f28266k = true;
        C2702a1 c2702a1 = this.f28259d;
        c2702a1.a(this.f28261f);
        int i10 = this.f28258c;
        byte[] bArr = new byte[i10];
        bArr[i10 - 1] = 2;
        c2702a1.b(0, i10, bArr);
    }
}
