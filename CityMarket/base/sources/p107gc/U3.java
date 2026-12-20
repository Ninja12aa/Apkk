package p107gc;

import Dc.a;
import I8.AbstractC0635c;
import java.lang.reflect.Array;
import java.util.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class U3 implements InterfaceC2733f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f28002a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC2747h4 f28003b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C2725e0 f28004c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f28005d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f28006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f28008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f28009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f28010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f28011j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public byte[] f28012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f28013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f28014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public byte[] f28015n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f28016o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public byte[] f28017p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public byte[] f28018q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f28019r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f28020s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f28021t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public byte[] f28022u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f28023v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public long f28024w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f28025x;

    public U3(H h10) {
        this(h10, null);
    }

    public U3(H h10, InterfaceC2747h4 interfaceC2747h4) {
        if (h10.c() != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
        interfaceC2747h4 = interfaceC2747h4 == null ? new C2755j0() : interfaceC2747h4;
        this.f28002a = h10;
        this.f28003b = interfaceC2747h4;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00fc A[EDGE_INSN: B:62:0x00fc->B:63:0x0108 BREAK  A[LOOP:4: B:57:0x00f0->B:61:0x00f9]] */
    @Override // p107gc.InterfaceC2733f2
    public final int a(int i10, byte[] bArr) throws C2750i1 {
        int i11;
        InterfaceC2747h4 interfaceC2747h4 = this.f28003b;
        int i12 = 1;
        g();
        if (this.f28021t == 0) {
            i();
        }
        int i13 = this.f28020s;
        if (!this.f28005d) {
            int i14 = this.f28007f;
            if (i13 < i14) {
                throw new C2750i1("data too short");
            }
            i13 -= i14;
            if (bArr.length < i10 + i13) {
                throw new O3("Output buffer too short");
            }
        } else if (bArr.length < i10 + i13 + this.f28007f) {
            throw new O3("Output buffer too short");
        }
        if (i13 > 0) {
            byte[] bArr2 = this.f28013l;
            byte[] bArrH = h();
            int[] iArr = AbstractC2842x4.f28513a;
            int i15 = i13;
            while (true) {
                i15--;
                if (i15 < 0) {
                    break;
                }
                bArrH[i15] = (byte) (bArrH[i15] ^ bArr2[i15]);
            }
            System.arraycopy(bArrH, 0, bArr, i10, i13);
            byte[] bArr3 = this.f28015n;
            if (this.f28005d) {
                bArr2 = bArrH;
            }
            int[] iArr2 = AbstractC2842x4.f28513a;
            int i16 = i13;
            while (true) {
                i16--;
                if (i16 < 0) {
                    break;
                }
                bArr3[i16] = (byte) (bArr3[i16] ^ bArr2[i16]);
            }
            ((C2755j0) interfaceC2747h4).a(bArr3);
            this.f28021t += (long) i13;
        }
        long j10 = this.f28024w;
        int i17 = this.f28023v;
        long j11 = j10 + ((long) i17);
        this.f28024w = j11;
        if (j11 > this.f28025x) {
            if (i17 > 0) {
                byte[] bArr4 = this.f28016o;
                byte[] bArr5 = this.f28022u;
                int[] iArr3 = AbstractC2842x4.f28513a;
                while (true) {
                    i17--;
                    if (i17 < 0) {
                        break;
                    }
                    bArr4[i17] = (byte) (bArr4[i17] ^ bArr5[i17]);
                }
                ((C2755j0) interfaceC2747h4).a(bArr4);
            }
            if (this.f28025x > 0) {
                AbstractC2842x4.b(this.f28016o, this.f28017p);
            }
            byte[] bArr6 = new byte[16];
            if (this.f28004c == null) {
                C2725e0 c2725e0 = new C2725e0();
                this.f28004c = c2725e0;
                byte[] bArr7 = this.f28011j;
                int[] iArr4 = AbstractC2842x4.f28513a;
                int[] iArr5 = new int[4];
                int i18 = 0;
                for (int i19 = 0; i19 < 4; i19++) {
                    iArr5[i19] = AbstractC0635c.a(i18, bArr7);
                    i18 += 4;
                }
                Vector vector = c2725e0.f28212a;
                if (vector == null) {
                    Vector vector2 = new Vector(8);
                    c2725e0.f28212a = vector2;
                    vector2.addElement(iArr5);
                    break;
                }
                int[] iArr6 = (int[]) vector.elementAt(0);
                if (iArr5 != iArr6) {
                    if (iArr6 == null || 4 != iArr6.length) {
                        Vector vector3 = new Vector(8);
                        c2725e0.f28212a = vector3;
                        vector3.addElement(iArr5);
                        break;
                    }
                    for (int i20 = 0; i20 != 4; i20++) {
                        if (iArr5[i20] != iArr6[i20]) {
                            Vector vector4 = new Vector(8);
                            c2725e0.f28212a = vector4;
                            vector4.addElement(iArr5);
                            break;
                        }
                    }
                }
            }
            C2725e0 c2725e1 = this.f28004c;
            c2725e1.getClass();
            int[] iArr7 = AbstractC2842x4.f28513a;
            int[] iArr8 = new int[4];
            iArr8[0] = Integer.MIN_VALUE;
            int i21 = 0;
            for (long j12 = ((this.f28021t * 8) + 127) >>> 7; j12 > 0; j12 >>>= i12) {
                if ((j12 & 1) != 0) {
                    int size = c2725e1.f28212a.size();
                    if (size <= i21) {
                        int[] iArr9 = (int[]) c2725e1.f28212a.elementAt(size - 1);
                        do {
                            if (iArr9 == null) {
                                iArr9 = null;
                            } else {
                                int[] iArr10 = new int[iArr9.length];
                                System.arraycopy(iArr9, 0, iArr10, 0, iArr9.length);
                                iArr9 = iArr10;
                            }
                            AbstractC2842x4.a(iArr9, iArr9);
                            c2725e1.f28212a.addElement(iArr9);
                            i12 = 1;
                            size++;
                        } while (size <= i21);
                    }
                    AbstractC2842x4.a(iArr8, (int[]) c2725e1.f28212a.elementAt(i21));
                }
                i21 += i12;
            }
            AbstractC0635c.k(iArr8, bArr6);
            byte[] bArr8 = this.f28016o;
            int[] iArr11 = new int[4];
            int i22 = 0;
            for (int i23 = 0; i23 < 4; i23++) {
                iArr11[i23] = AbstractC0635c.a(i22, bArr8);
                i22 += 4;
            }
            int[] iArr12 = new int[4];
            int i24 = 0;
            for (int i25 = 0; i25 < 4; i25++) {
                iArr12[i25] = AbstractC0635c.a(i24, bArr6);
                i24 += 4;
            }
            AbstractC2842x4.a(iArr11, iArr12);
            AbstractC0635c.k(iArr11, bArr8);
            AbstractC2842x4.b(this.f28015n, this.f28016o);
            i11 = 16;
        } else {
            i11 = 16;
        }
        byte[] bArr9 = new byte[i11];
        AbstractC0635c.j(bArr9, 0, this.f28024w * 8);
        AbstractC0635c.j(bArr9, 8, this.f28021t * 8);
        byte[] bArr10 = this.f28015n;
        AbstractC2842x4.b(bArr10, bArr9);
        ((C2755j0) interfaceC2747h4).a(bArr10);
        byte[] bArr11 = new byte[16];
        byte[] bArr12 = this.f28012k;
        H h10 = this.f28002a;
        h10.a(0, 0, bArr12, bArr11);
        AbstractC2842x4.b(bArr11, this.f28015n);
        int i26 = this.f28007f;
        byte[] bArr13 = new byte[i26];
        this.f28014m = bArr13;
        System.arraycopy(bArr11, 0, bArr13, 0, i26);
        if (this.f28005d) {
            System.arraycopy(this.f28014m, 0, bArr, i10 + this.f28020s, this.f28007f);
            i13 += this.f28007f;
        } else {
            int i27 = this.f28007f;
            byte[] bArr14 = new byte[i27];
            System.arraycopy(this.f28013l, i13, bArr14, 0, i27);
            if (!C2761k0.i(this.f28014m, bArr14)) {
                throw new C2750i1("mac check in GCM failed");
            }
        }
        h10.b();
        this.f28015n = new byte[16];
        this.f28016o = new byte[16];
        this.f28017p = new byte[16];
        this.f28022u = new byte[16];
        this.f28023v = 0;
        this.f28024w = 0L;
        this.f28025x = 0L;
        this.f28018q = C2761k0.d(this.f28012k);
        this.f28019r = -2;
        this.f28020s = 0;
        this.f28021t = 0L;
        byte[] bArr15 = this.f28013l;
        if (bArr15 != null) {
            C2761k0.b(bArr15);
        }
        if (this.f28005d) {
            this.f28006e = false;
        } else {
            byte[] bArr16 = this.f28010i;
            if (bArr16 != null) {
                b(0, bArr16.length, bArr16);
            }
        }
        return i13;
    }

    @Override // p107gc.InterfaceC2733f2
    public final H b() {
        return this.f28002a;
    }

    @Override // p107gc.InterfaceC2733f2
    public final void b(int i10, int i11, byte[] bArr) {
        g();
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.f28022u;
            int i13 = this.f28023v;
            bArr2[i13] = bArr[i10 + i12];
            int i14 = i13 + 1;
            this.f28023v = i14;
            if (i14 == 16) {
                byte[] bArr3 = this.f28016o;
                AbstractC2842x4.b(bArr3, bArr2);
                ((C2755j0) this.f28003b).a(bArr3);
                this.f28023v = 0;
                this.f28024w += 16;
            }
        }
    }

    @Override // p107gc.InterfaceC2733f2
    public final void c(boolean z10, InterfaceC2815t1 interfaceC2815t1) {
        byte[] bArr;
        C2801q4 c2801q4;
        byte[] bArr2;
        InterfaceC2747h4 interfaceC2747h4 = this.f28003b;
        this.f28005d = z10;
        this.f28014m = null;
        this.f28006e = true;
        if (interfaceC2815t1 instanceof C2810s2) {
            C2810s2 c2810s2 = (C2810s2) interfaceC2815t1;
            bArr = c2810s2.f28415b;
            this.f28010i = c2810s2.f28414a;
            int i10 = c2810s2.f28417d;
            if (i10 < 32 || i10 > 128 || i10 % 8 != 0) {
                throw new IllegalArgumentException(a.k(i10, "Invalid value for MAC size: "));
            }
            this.f28007f = i10 / 8;
            c2801q4 = c2810s2.f28416c;
        } else {
            if (!(interfaceC2815t1 instanceof C2819u)) {
                throw new IllegalArgumentException("invalid parameters passed to GCM");
            }
            C2819u c2819u = (C2819u) interfaceC2815t1;
            bArr = c2819u.f28430a;
            this.f28010i = null;
            this.f28007f = 16;
            c2801q4 = (C2801q4) c2819u.f28431b;
        }
        this.f28013l = new byte[z10 ? 16 : this.f28007f + 16];
        if (bArr == null || bArr.length < 1) {
            throw new IllegalArgumentException("IV must be at least 1 byte");
        }
        if (z10 && (bArr2 = this.f28009h) != null && C2761k0.c(bArr2, bArr)) {
            if (c2801q4 == null) {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
            byte[] bArr3 = this.f28008g;
            if (bArr3 != null && C2761k0.c(bArr3, c2801q4.f28402a)) {
                throw new IllegalArgumentException("cannot reuse nonce for GCM encryption");
            }
        }
        this.f28009h = bArr;
        if (c2801q4 != null) {
            this.f28008g = c2801q4.f28402a;
        }
        if (c2801q4 != null) {
            H h10 = this.f28002a;
            h10.c(true, c2801q4);
            byte[] bArr4 = new byte[16];
            this.f28011j = bArr4;
            h10.a(0, 0, bArr4, bArr4);
            byte[] bArr5 = this.f28011j;
            C2755j0 c2755j0 = (C2755j0) interfaceC2747h4;
            if (c2755j0.f28277b == null) {
                c2755j0.f28277b = (int[][][]) Array.newInstance((Class<?>) Integer.TYPE, 32, 16, 4);
            } else {
                C2725e0 c2725e0 = C2761k0.c(c2755j0.f28276a, bArr5) ? null : null;
                this.f28004c = c2725e0;
            }
            c2755j0.f28276a = C2761k0.d(bArr5);
            int[] iArr = c2755j0.f28277b[1][8];
            int[] iArr2 = AbstractC2842x4.f28513a;
            int i11 = 0;
            for (int i12 = 0; i12 < iArr.length; i12++) {
                iArr[i12] = AbstractC0635c.a(i11, bArr5);
                i11 += 4;
            }
            for (int i13 = 4; i13 >= 1; i13 >>= 1) {
                int[][] iArr3 = c2755j0.f28277b[1];
                AbstractC2842x4.c(iArr3[i13 + i13], iArr3[i13]);
            }
            int[][][] iArr4 = c2755j0.f28277b;
            AbstractC2842x4.c(iArr4[1][1], iArr4[0][8]);
            for (int i14 = 4; i14 >= 1; i14 >>= 1) {
                int[][] iArr5 = c2755j0.f28277b[0];
                AbstractC2842x4.c(iArr5[i14 + i14], iArr5[i14]);
            }
            int i15 = 0;
            while (true) {
                for (int i16 = 2; i16 < 16; i16 += i16) {
                    for (int i17 = 1; i17 < i16; i17++) {
                        int[][] iArr6 = c2755j0.f28277b[i15];
                        int[] iArr7 = iArr6[i16];
                        int[] iArr8 = iArr6[i17];
                        int[] iArr9 = iArr6[i16 + i17];
                        iArr9[0] = iArr7[0] ^ iArr8[0];
                        iArr9[1] = iArr7[1] ^ iArr8[1];
                        iArr9[2] = iArr7[2] ^ iArr8[2];
                        iArr9[3] = iArr7[3] ^ iArr8[3];
                    }
                }
                int i18 = i15 + 1;
                if (i18 == 32) {
                    break;
                }
                if (i18 > 1) {
                    for (int i19 = 8; i19 > 0; i19 >>= 1) {
                        int[][][] iArr10 = c2755j0.f28277b;
                        int[] iArr11 = iArr10[i15 - 1][i19];
                        int[] iArr12 = iArr10[i18][i19];
                        int i20 = iArr11[0];
                        int i21 = i20 >>> 8;
                        iArr12[0] = i21;
                        int i22 = iArr11[1];
                        iArr12[1] = (i22 >>> 8) | (i20 << 24);
                        int i23 = i22 << 24;
                        int i24 = iArr11[2];
                        iArr12[2] = (i24 >>> 8) | i23;
                        int i25 = iArr11[3];
                        iArr12[3] = (i25 >>> 8) | (i24 << 24);
                        iArr12[0] = i21 ^ AbstractC2842x4.f28513a[(i25 << 24) >>> 24];
                    }
                }
                i15 = i18;
            }
            this.f28004c = c2725e0;
        } else if (this.f28011j == null) {
            throw new IllegalArgumentException("Key must be specified in initial init");
        }
        byte[] bArr6 = new byte[16];
        this.f28012k = bArr6;
        byte[] bArr7 = this.f28009h;
        if (bArr7.length == 12) {
            System.arraycopy(bArr7, 0, bArr6, 0, bArr7.length);
            this.f28012k[15] = 1;
        } else {
            int length = bArr7.length;
            for (int i26 = 0; i26 < length; i26 += 16) {
                int iMin = Math.min(length - i26, 16);
                int[] iArr13 = AbstractC2842x4.f28513a;
                while (true) {
                    iMin--;
                    if (iMin >= 0) {
                        bArr6[iMin] = (byte) (bArr6[iMin] ^ bArr7[i26 + iMin]);
                    }
                }
                ((C2755j0) interfaceC2747h4).a(bArr6);
            }
            byte[] bArr8 = new byte[16];
            AbstractC0635c.j(bArr8, 8, ((long) this.f28009h.length) * 8);
            byte[] bArr9 = this.f28012k;
            AbstractC2842x4.b(bArr9, bArr8);
            ((C2755j0) interfaceC2747h4).a(bArr9);
        }
        this.f28015n = new byte[16];
        this.f28016o = new byte[16];
        this.f28017p = new byte[16];
        this.f28022u = new byte[16];
        this.f28023v = 0;
        this.f28024w = 0L;
        this.f28025x = 0L;
        this.f28018q = C2761k0.d(this.f28012k);
        this.f28019r = -2;
        this.f28020s = 0;
        this.f28021t = 0L;
        byte[] bArr10 = this.f28010i;
        if (bArr10 != null) {
            b(0, bArr10.length, bArr10);
        }
    }

    @Override // p107gc.InterfaceC2733f2
    public final byte[] c() {
        byte[] bArr = this.f28014m;
        return bArr == null ? new byte[this.f28007f] : C2761k0.d(bArr);
    }

    @Override // p107gc.InterfaceC2733f2
    public final int d(int i10) {
        int i11 = i10 + this.f28020s;
        if (!this.f28005d) {
            int i12 = this.f28007f;
            if (i11 < i12) {
                return 0;
            }
            i11 -= i12;
        }
        return i11 - (i11 % 16);
    }

    @Override // p107gc.InterfaceC2733f2
    public final int e(int i10) {
        int i11 = i10 + this.f28020s;
        if (this.f28005d) {
            return i11 + this.f28007f;
        }
        int i12 = this.f28007f;
        if (i11 < i12) {
            return 0;
        }
        return i11 - i12;
    }

    @Override // p107gc.InterfaceC2733f2
    public final int f(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        g();
        if (bArr.length < i10 + i11) {
            throw new Q0("Input buffer too short");
        }
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            byte[] bArr3 = this.f28013l;
            int i15 = this.f28020s;
            bArr3[i15] = bArr[i10 + i14];
            int i16 = i15 + 1;
            this.f28020s = i16;
            if (i16 == bArr3.length) {
                int i17 = i12 + i13;
                if (bArr2.length < i17 + 16) {
                    throw new O3("Output buffer too short");
                }
                if (this.f28021t == 0) {
                    i();
                }
                byte[] bArr4 = this.f28013l;
                byte[] bArrH = h();
                AbstractC2842x4.b(bArrH, bArr4);
                System.arraycopy(bArrH, 0, bArr2, i17, 16);
                byte[] bArr5 = this.f28015n;
                if (this.f28005d) {
                    bArr4 = bArrH;
                }
                AbstractC2842x4.b(bArr5, bArr4);
                ((C2755j0) this.f28003b).a(bArr5);
                this.f28021t += 16;
                if (this.f28005d) {
                    this.f28020s = 0;
                } else {
                    byte[] bArr6 = this.f28013l;
                    System.arraycopy(bArr6, 16, bArr6, 0, this.f28007f);
                    this.f28020s = this.f28007f;
                }
                i13 += 16;
            }
        }
        return i13;
    }

    public final void g() {
        if (this.f28006e) {
            return;
        }
        if (!this.f28005d) {
            throw new IllegalStateException("GCM cipher needs to be initialised");
        }
        throw new IllegalStateException("GCM cipher cannot be reused for encryption");
    }

    public final byte[] h() {
        int i10 = this.f28019r;
        if (i10 == 0) {
            throw new IllegalStateException("Attempt to process too many blocks");
        }
        this.f28019r = i10 - 1;
        byte[] bArr = this.f28018q;
        int i11 = (bArr[15] & 255) + 1;
        bArr[15] = (byte) i11;
        int i12 = (i11 >>> 8) + (bArr[14] & 255);
        bArr[14] = (byte) i12;
        int i13 = (i12 >>> 8) + (bArr[13] & 255);
        bArr[13] = (byte) i13;
        bArr[12] = (byte) ((i13 >>> 8) + (bArr[12] & 255));
        byte[] bArr2 = new byte[16];
        this.f28002a.a(0, 0, bArr, bArr2);
        return bArr2;
    }

    public final void i() {
        if (this.f28024w > 0) {
            System.arraycopy(this.f28016o, 0, this.f28017p, 0, 16);
            this.f28025x = this.f28024w;
        }
        int i10 = this.f28023v;
        if (i10 > 0) {
            byte[] bArr = this.f28017p;
            byte[] bArr2 = this.f28022u;
            int[] iArr = AbstractC2842x4.f28513a;
            while (true) {
                i10--;
                if (i10 < 0) {
                    break;
                } else {
                    bArr[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
                }
            }
            ((C2755j0) this.f28003b).a(bArr);
            this.f28025x += (long) this.f28023v;
        }
        if (this.f28025x > 0) {
            System.arraycopy(this.f28017p, 0, this.f28015n, 0, 16);
        }
    }
}
