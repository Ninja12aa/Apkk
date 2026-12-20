package p107gc;

import Dc.a;
import java.util.Vector;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
public class D2 implements InterfaceC2733f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f27661a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H f27662b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27663c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27664d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f27665e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Vector f27666f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f27667g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f27668h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f27672l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f27673m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f27674n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f27675o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f27676p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f27677q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public byte[] f27678r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public byte[] f27679s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte[] f27681u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public byte[] f27682v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f27669i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f27670j = new byte[24];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final byte[] f27671k = new byte[16];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final byte[] f27680t = new byte[16];

    public D2(H h10, H h11) {
        if (h10 == null) {
            throw new IllegalArgumentException("'hashCipher' cannot be null");
        }
        if (h10.c() != 16) {
            throw new IllegalArgumentException("'hashCipher' must have a block size of 16");
        }
        if (h11 == null) {
            throw new IllegalArgumentException("'mainCipher' cannot be null");
        }
        if (h11.c() != 16) {
            throw new IllegalArgumentException("'mainCipher' must have a block size of 16");
        }
        if (!h10.a().equals(h11.a())) {
            throw new IllegalArgumentException("'hashCipher' and 'mainCipher' must be the same algorithm");
        }
        this.f27661a = h10;
        this.f27662b = h11;
    }

    public static byte[] g(byte[] bArr) {
        int i10 = 16;
        byte[] bArr2 = new byte[16];
        int i11 = 0;
        while (true) {
            i10--;
            if (i10 < 0) {
                bArr2[15] = (byte) (bArr2[15] ^ (135 >>> ((1 - i11) << 3)));
                return bArr2;
            }
            int i12 = bArr[i10] & 255;
            bArr2[i10] = (byte) (i11 | (i12 << 1));
            i11 = (i12 >>> 7) & 1;
        }
    }

    public static void h(int i10, byte[] bArr) {
        bArr[i10] = -128;
        while (true) {
            i10++;
            if (i10 >= 16) {
                return;
            } else {
                bArr[i10] = 0;
            }
        }
    }

    public static void i(byte[] bArr, byte[] bArr2) {
        for (int i10 = 15; i10 >= 0; i10--) {
            bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
    }

    @Override // p107gc.InterfaceC2733f2
    public final int a(int i10, byte[] bArr) throws C2750i1 {
        byte[] bArr2;
        if (this.f27663c) {
            bArr2 = null;
        } else {
            int i11 = this.f27675o;
            int i12 = this.f27664d;
            if (i11 < i12) {
                throw new C2750i1("data too short");
            }
            int i13 = i11 - i12;
            this.f27675o = i13;
            bArr2 = new byte[i12];
            System.arraycopy(this.f27673m, i13, bArr2, 0, i12);
        }
        int i14 = this.f27674n;
        if (i14 > 0) {
            h(i14, this.f27672l);
            i(this.f27678r, this.f27667g);
            i(this.f27672l, this.f27678r);
            byte[] bArr3 = this.f27672l;
            this.f27661a.a(0, 0, bArr3, bArr3);
            i(this.f27679s, this.f27672l);
        }
        int i15 = this.f27675o;
        H h10 = this.f27661a;
        byte[] bArr4 = this.f27680t;
        if (i15 > 0) {
            if (this.f27663c) {
                h(i15, this.f27673m);
                i(this.f27681u, this.f27673m);
            }
            i(bArr4, this.f27667g);
            byte[] bArr5 = new byte[16];
            h10.a(0, 0, bArr4, bArr5);
            i(this.f27673m, bArr5);
            int length = bArr.length;
            int i16 = this.f27675o;
            if (length < i10 + i16) {
                throw new O3("Output buffer too short");
            }
            System.arraycopy(this.f27673m, 0, bArr, i10, i16);
            if (!this.f27663c) {
                h(this.f27675o, this.f27673m);
                i(this.f27681u, this.f27673m);
            }
        }
        i(this.f27681u, bArr4);
        i(this.f27681u, this.f27668h);
        byte[] bArr6 = this.f27681u;
        h10.a(0, 0, bArr6, bArr6);
        i(this.f27681u, this.f27679s);
        int i17 = this.f27664d;
        byte[] bArr7 = new byte[i17];
        this.f27682v = bArr7;
        System.arraycopy(this.f27681u, 0, bArr7, 0, i17);
        int i18 = this.f27675o;
        if (this.f27663c) {
            int length2 = bArr.length;
            int i19 = i10 + i18;
            int i20 = this.f27664d;
            if (length2 < i19 + i20) {
                throw new O3("Output buffer too short");
            }
            System.arraycopy(this.f27682v, 0, bArr, i19, i20);
            i18 += this.f27664d;
        } else if (!C2761k0.i(this.f27682v, bArr2)) {
            throw new C2750i1("mac check in OCB failed");
        }
        h10.b();
        this.f27662b.b();
        byte[] bArr8 = this.f27672l;
        if (bArr8 != null) {
            C2761k0.b(bArr8);
        }
        byte[] bArr9 = this.f27673m;
        if (bArr9 != null) {
            C2761k0.b(bArr9);
        }
        this.f27674n = 0;
        this.f27675o = 0;
        this.f27676p = 0L;
        this.f27677q = 0L;
        byte[] bArr10 = this.f27678r;
        if (bArr10 != null) {
            C2761k0.b(bArr10);
        }
        byte[] bArr11 = this.f27679s;
        if (bArr11 != null) {
            C2761k0.b(bArr11);
        }
        System.arraycopy(this.f27671k, 0, bArr4, 0, 16);
        byte[] bArr12 = this.f27681u;
        if (bArr12 != null) {
            C2761k0.b(bArr12);
        }
        byte[] bArr13 = this.f27665e;
        if (bArr13 != null) {
            b(0, bArr13.length, bArr13);
        }
        return i18;
    }

    @Override // p107gc.InterfaceC2733f2
    public final H b() {
        return this.f27662b;
    }

    @Override // p107gc.InterfaceC2733f2
    public final void b(int i10, int i11, byte[] bArr) {
        int i12;
        for (int i13 = 0; i13 < i11; i13++) {
            byte[] bArr2 = this.f27672l;
            int i14 = this.f27674n;
            bArr2[i14] = bArr[i10 + i13];
            int i15 = i14 + 1;
            this.f27674n = i15;
            if (i15 == bArr2.length) {
                long j10 = this.f27676p + 1;
                this.f27676p = j10;
                if (j10 == 0) {
                    i12 = 64;
                } else {
                    int i16 = 0;
                    while ((j10 & 1) == 0) {
                        i16++;
                        j10 >>>= 1;
                    }
                    i12 = i16;
                }
                i(this.f27678r, j(i12));
                i(this.f27672l, this.f27678r);
                byte[] bArr3 = this.f27672l;
                this.f27661a.a(0, 0, bArr3, bArr3);
                i(this.f27679s, this.f27672l);
                this.f27674n = 0;
            }
        }
    }

    @Override // p107gc.InterfaceC2733f2
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        byte[] bArr;
        C2801q4 c2801q4;
        boolean z11 = this.f27663c;
        this.f27663c = z10;
        this.f27682v = null;
        if (interfaceC2815t1 instanceof C2810s2) {
            C2810s2 c2810s2 = (C2810s2) interfaceC2815t1;
            bArr = c2810s2.f28415b;
            this.f27665e = c2810s2.f28414a;
            int i10 = c2810s2.f28417d;
            if (i10 < 64 || i10 > 128 || i10 % 8 != 0) {
                throw new IllegalArgumentException(a.k(i10, "Invalid value for MAC size: "));
            }
            this.f27664d = i10 / 8;
            c2801q4 = c2810s2.f28416c;
        } else {
            if (!(interfaceC2815t1 instanceof C2819u)) {
                throw new IllegalArgumentException("invalid parameters passed to OCB");
            }
            C2819u c2819u = (C2819u) interfaceC2815t1;
            bArr = c2819u.f28430a;
            this.f27665e = null;
            this.f27664d = 16;
            c2801q4 = (C2801q4) c2819u.f28431b;
        }
        this.f27672l = new byte[16];
        this.f27673m = new byte[z10 ? 16 : this.f27664d + 16];
        if (bArr == null) {
            bArr = new byte[0];
        }
        if (bArr.length > 15) {
            throw new IllegalArgumentException("IV must be no more than 15 bytes");
        }
        H h10 = this.f27661a;
        if (c2801q4 != null) {
            h10.c(true, c2801q4);
            this.f27662b.c(z10, c2801q4);
            this.f27669i = null;
        } else if (z11 != z10) {
            throw new IllegalArgumentException("cannot change encrypting state without providing key.");
        }
        byte[] bArr2 = new byte[16];
        this.f27667g = bArr2;
        h10.a(0, 0, bArr2, bArr2);
        this.f27668h = g(this.f27667g);
        Vector vector = new Vector();
        this.f27666f = vector;
        vector.addElement(g(this.f27668h));
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr, 0, bArr3, 16 - bArr.length, bArr.length);
        bArr3[0] = (byte) (this.f27664d << 4);
        int length = 15 - bArr.length;
        bArr3[length] = (byte) (bArr3[length] | 1);
        byte b10 = bArr3[15];
        int i11 = b10 & Utf8.REPLACEMENT_BYTE;
        bArr3[15] = (byte) (b10 & 192);
        byte[] bArr4 = this.f27669i;
        byte[] bArr5 = this.f27670j;
        if (bArr4 == null || !C2761k0.c(bArr3, bArr4)) {
            byte[] bArr6 = new byte[16];
            this.f27669i = bArr3;
            h10.a(0, 0, bArr3, bArr6);
            System.arraycopy(bArr6, 0, bArr5, 0, 16);
            int i12 = 0;
            while (i12 < 8) {
                int i13 = i12 + 16;
                byte b11 = bArr6[i12];
                i12++;
                bArr5[i13] = (byte) (b11 ^ bArr6[i12]);
            }
        }
        int i14 = i11 % 8;
        int i15 = i11 / 8;
        byte[] bArr7 = this.f27671k;
        if (i14 == 0) {
            System.arraycopy(bArr5, i15, bArr7, 0, 16);
        } else {
            for (int i16 = 0; i16 < 16; i16++) {
                int i17 = bArr5[i15] & 255;
                i15++;
                bArr7[i16] = (byte) ((i17 << i14) | ((bArr5[i15] & 255) >>> (8 - i14)));
            }
        }
        this.f27674n = 0;
        this.f27675o = 0;
        this.f27676p = 0L;
        this.f27677q = 0L;
        this.f27678r = new byte[16];
        this.f27679s = new byte[16];
        System.arraycopy(bArr7, 0, this.f27680t, 0, 16);
        this.f27681u = new byte[16];
        byte[] bArr8 = this.f27665e;
        if (bArr8 != null) {
            b(0, bArr8.length, bArr8);
        }
    }

    @Override // p107gc.InterfaceC2733f2
    public final byte[] c() {
        byte[] bArr = this.f27682v;
        return bArr == null ? new byte[this.f27664d] : C2761k0.d(bArr);
    }

    @Override // p107gc.InterfaceC2733f2
    public final int d(int i10) {
        int i11 = i10 + this.f27675o;
        if (!this.f27663c) {
            int i12 = this.f27664d;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % 16);
    }

    @Override // p107gc.InterfaceC2733f2
    public final int e(int i10) {
        int i11 = i10 + this.f27675o;
        if (this.f27663c) {
            return i11 + this.f27664d;
        }
        int i12 = this.f27664d;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    @Override // p107gc.InterfaceC2733f2
    public final int f(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13;
        if (bArr.length < i10 + i11) {
            throw new Q0("Input buffer too short");
        }
        int i14 = 0;
        for (int i15 = 0; i15 < i11; i15++) {
            byte[] bArr3 = this.f27673m;
            int i16 = this.f27675o;
            bArr3[i16] = bArr[i10 + i15];
            int i17 = i16 + 1;
            this.f27675o = i17;
            if (i17 == bArr3.length) {
                int i18 = i12 + i14;
                if (bArr2.length < i18 + 16) {
                    throw new O3("Output buffer too short");
                }
                if (this.f27663c) {
                    i(this.f27681u, bArr3);
                    this.f27675o = 0;
                }
                long j10 = this.f27677q + 1;
                this.f27677q = j10;
                if (j10 == 0) {
                    i13 = 64;
                } else {
                    i13 = 0;
                    while ((j10 & 1) == 0) {
                        i13++;
                        j10 >>>= 1;
                    }
                }
                byte[] bArrJ = j(i13);
                byte[] bArr4 = this.f27680t;
                i(bArr4, bArrJ);
                i(this.f27673m, bArr4);
                H h10 = this.f27662b;
                byte[] bArr5 = this.f27673m;
                h10.a(0, 0, bArr5, bArr5);
                i(this.f27673m, bArr4);
                System.arraycopy(this.f27673m, 0, bArr2, i18, 16);
                if (!this.f27663c) {
                    i(this.f27681u, this.f27673m);
                    byte[] bArr6 = this.f27673m;
                    System.arraycopy(bArr6, 16, bArr6, 0, this.f27664d);
                    this.f27675o = this.f27664d;
                }
                i14 += 16;
            }
        }
        return i14;
    }

    public final byte[] j(int i10) {
        while (i10 >= this.f27666f.size()) {
            Vector vector = this.f27666f;
            vector.addElement(g((byte[]) vector.lastElement()));
        }
        return (byte[]) this.f27666f.elementAt(i10);
    }
}
