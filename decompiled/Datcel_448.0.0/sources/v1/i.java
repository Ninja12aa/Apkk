package v1;

import C0.B0;
import H1.E;
import a1.AbstractC0350b;
import a1.K;
import java.util.ArrayList;
import java.util.Arrays;
import v0.AbstractC1341D;
import v0.C1340C;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.C1452M;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class i extends h {

    /* renamed from: n, reason: collision with root package name */
    public E f17080n;

    /* renamed from: o, reason: collision with root package name */
    public int f17081o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f17082p;

    /* renamed from: q, reason: collision with root package name */
    public E.f f17083q;

    /* renamed from: r, reason: collision with root package name */
    public C1452M f17084r;

    @Override // v1.h
    public final void a(long j9) {
        this.f17075g = j9;
        this.f17082p = j9 != 0;
        E.f fVar = this.f17083q;
        this.f17081o = fVar != null ? fVar.f1678e : 0;
    }

    @Override // v1.h
    public final long b(C1521p c1521p) {
        byte b9 = c1521p.f17717a[0];
        if ((b9 & 1) == 1) {
            return -1L;
        }
        E e9 = this.f17080n;
        AbstractC1506a.j(e9);
        boolean z8 = ((B0[]) e9.f2523f)[(b9 >> 1) & (255 >>> (8 - e9.f2519b))].f620b;
        E.f fVar = (E.f) e9.f2520c;
        int i9 = !z8 ? fVar.f1678e : fVar.f1679f;
        long j9 = this.f17082p ? (this.f17081o + i9) / 4 : 0;
        byte[] bArr = c1521p.f17717a;
        int length = bArr.length;
        int i10 = c1521p.f17719c + 4;
        if (length < i10) {
            byte[] copyOf = Arrays.copyOf(bArr, i10);
            c1521p.H(copyOf, copyOf.length);
        } else {
            c1521p.I(i10);
        }
        byte[] bArr2 = c1521p.f17717a;
        int i11 = c1521p.f17719c;
        bArr2[i11 - 4] = (byte) (j9 & 255);
        bArr2[i11 - 3] = (byte) ((j9 >>> 8) & 255);
        bArr2[i11 - 2] = (byte) ((j9 >>> 16) & 255);
        bArr2[i11 - 1] = (byte) ((j9 >>> 24) & 255);
        this.f17082p = true;
        this.f17081o = i9;
        return j9;
    }

    @Override // v1.h
    public final boolean c(C1521p c1521p, long j9, l5.g gVar) {
        E e9;
        int i9;
        if (this.f17080n != null) {
            ((C1372o) gVar.f14178b).getClass();
            return false;
        }
        E.f fVar = this.f17083q;
        int i10 = 1;
        int i11 = 4;
        if (fVar == null) {
            AbstractC0350b.A(1, c1521p, false);
            c1521p.p();
            int x8 = c1521p.x();
            int p9 = c1521p.p();
            int m = c1521p.m();
            int i12 = m <= 0 ? -1 : m;
            int m2 = c1521p.m();
            int i13 = m2 <= 0 ? -1 : m2;
            c1521p.m();
            int x9 = c1521p.x();
            int pow = (int) Math.pow(2.0d, x9 & 15);
            int pow2 = (int) Math.pow(2.0d, (x9 & 240) >> 4);
            c1521p.x();
            this.f17083q = new E.f(x8, p9, i12, i13, pow, pow2, Arrays.copyOf(c1521p.f17717a, c1521p.f17719c));
        } else {
            C1452M c1452m = this.f17084r;
            if (c1452m == null) {
                this.f17084r = AbstractC0350b.y(c1521p, true, true);
            } else {
                int i14 = c1521p.f17719c;
                byte[] bArr = new byte[i14];
                System.arraycopy(c1521p.f17717a, 0, bArr, 0, i14);
                int i15 = 5;
                AbstractC0350b.A(5, c1521p, false);
                int x10 = c1521p.x() + 1;
                K k2 = new K(c1521p.f17717a);
                int i16 = 8;
                k2.t(c1521p.f17718b * 8);
                int i17 = 0;
                while (true) {
                    int i18 = 2;
                    int i19 = 16;
                    if (i17 < x10) {
                        int i20 = i16;
                        if (k2.i(24) != 5653314) {
                            throw C1342E.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((k2.f8281d * 8) + k2.f8282e));
                        }
                        int i21 = k2.i(16);
                        int i22 = k2.i(24);
                        if (k2.h()) {
                            k2.t(5);
                            for (int i23 = 0; i23 < i22; i23 += k2.i(AbstractC0350b.o(i22 - i23))) {
                            }
                        } else {
                            boolean h9 = k2.h();
                            for (int i24 = 0; i24 < i22; i24++) {
                                if (!h9) {
                                    k2.t(5);
                                } else if (k2.h()) {
                                    k2.t(5);
                                }
                            }
                        }
                        int i25 = k2.i(4);
                        if (i25 > 2) {
                            throw C1342E.a(null, "lookup type greater than 2 not decodable: " + i25);
                        }
                        if (i25 == 1 || i25 == 2) {
                            k2.t(32);
                            k2.t(32);
                            int i26 = k2.i(4) + 1;
                            k2.t(1);
                            k2.t((int) ((i25 == 1 ? i21 != 0 ? (long) Math.floor(Math.pow(i22, 1.0d / i21)) : 0L : i21 * i22) * i26));
                        }
                        i17++;
                        i16 = i20;
                    } else {
                        int i27 = i16;
                        int i28 = 6;
                        int i29 = k2.i(6) + 1;
                        for (int i30 = 0; i30 < i29; i30++) {
                            if (k2.i(16) != 0) {
                                throw C1342E.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int i31 = k2.i(6) + 1;
                        int i32 = 0;
                        while (true) {
                            int i33 = 3;
                            if (i32 < i31) {
                                int i34 = k2.i(i19);
                                if (i34 == 0) {
                                    int i35 = i27;
                                    i9 = i10;
                                    k2.t(i35);
                                    k2.t(16);
                                    k2.t(16);
                                    k2.t(6);
                                    k2.t(i35);
                                    int i36 = k2.i(4) + 1;
                                    int i37 = 0;
                                    while (i37 < i36) {
                                        k2.t(i35);
                                        i37++;
                                        i35 = 8;
                                    }
                                } else {
                                    if (i34 != i10) {
                                        throw C1342E.a(null, "floor type greater than 1 not decodable: " + i34);
                                    }
                                    int i38 = k2.i(i15);
                                    i9 = i10;
                                    int[] iArr = new int[i38];
                                    int i39 = -1;
                                    for (int i40 = 0; i40 < i38; i40++) {
                                        int i41 = k2.i(i11);
                                        iArr[i40] = i41;
                                        if (i41 > i39) {
                                            i39 = i41;
                                        }
                                    }
                                    int i42 = i39 + 1;
                                    int[] iArr2 = new int[i42];
                                    int i43 = 0;
                                    while (i43 < i42) {
                                        iArr2[i43] = k2.i(i33) + 1;
                                        int i44 = k2.i(i18);
                                        int i45 = i27;
                                        if (i44 > 0) {
                                            k2.t(i45);
                                        }
                                        int i46 = 0;
                                        while (i46 < (i9 << i44)) {
                                            k2.t(i45);
                                            i46++;
                                            i45 = 8;
                                        }
                                        i43++;
                                        i27 = 8;
                                        i18 = 2;
                                        i33 = 3;
                                    }
                                    k2.t(i18);
                                    int i47 = k2.i(4);
                                    int i48 = 0;
                                    int i49 = 0;
                                    for (int i50 = 0; i50 < i38; i50++) {
                                        i48 += iArr2[iArr[i50]];
                                        while (i49 < i48) {
                                            k2.t(i47);
                                            i49++;
                                        }
                                    }
                                }
                                i32++;
                                i10 = i9;
                                i27 = 8;
                                i28 = 6;
                                i18 = 2;
                                i11 = 4;
                                i19 = 16;
                                i15 = 5;
                            } else {
                                int i51 = i10;
                                int i52 = k2.i(i28) + 1;
                                int i53 = 0;
                                while (i53 < i52) {
                                    if (k2.i(16) > 2) {
                                        throw C1342E.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    k2.t(24);
                                    k2.t(24);
                                    k2.t(24);
                                    int i54 = k2.i(i28) + 1;
                                    int i55 = 8;
                                    k2.t(8);
                                    int[] iArr3 = new int[i54];
                                    for (int i56 = 0; i56 < i54; i56++) {
                                        iArr3[i56] = ((k2.h() ? k2.i(5) : 0) * 8) + k2.i(3);
                                    }
                                    int i57 = 0;
                                    while (i57 < i54) {
                                        int i58 = 0;
                                        while (i58 < i55) {
                                            if ((iArr3[i57] & (i51 << i58)) != 0) {
                                                k2.t(i55);
                                            }
                                            i58++;
                                            i55 = 8;
                                        }
                                        i57++;
                                        i55 = 8;
                                    }
                                    i53++;
                                    i28 = 6;
                                }
                                int i59 = k2.i(i28) + 1;
                                int i60 = 0;
                                while (i60 < i59) {
                                    int i61 = k2.i(16);
                                    if (i61 != 0) {
                                        AbstractC1506a.m("VorbisUtil", "mapping type other than 0 not supported: " + i61);
                                    } else {
                                        int i62 = k2.h() ? k2.i(4) + 1 : i51;
                                        boolean h10 = k2.h();
                                        int i63 = fVar.f1674a;
                                        if (h10) {
                                            int i64 = k2.i(8) + 1;
                                            for (int i65 = 0; i65 < i64; i65++) {
                                                int i66 = i63 - 1;
                                                k2.t(AbstractC0350b.o(i66));
                                                k2.t(AbstractC0350b.o(i66));
                                            }
                                        }
                                        if (k2.i(2) != 0) {
                                            throw C1342E.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (i62 > i51) {
                                            for (int i67 = 0; i67 < i63; i67++) {
                                                k2.t(4);
                                            }
                                        }
                                        for (int i68 = 0; i68 < i62; i68++) {
                                            k2.t(8);
                                            k2.t(8);
                                            k2.t(8);
                                        }
                                    }
                                    i60++;
                                    i51 = 1;
                                }
                                int i69 = k2.i(6);
                                int i70 = i69 + 1;
                                B0[] b0Arr = new B0[i70];
                                for (int i71 = 0; i71 < i70; i71++) {
                                    boolean h11 = k2.h();
                                    k2.i(16);
                                    k2.i(16);
                                    k2.i(8);
                                    b0Arr[i71] = new B0(h11);
                                }
                                if (!k2.h()) {
                                    throw C1342E.a(null, "framing bit after modes not set as expected");
                                }
                                e9 = new E(fVar, c1452m, bArr, b0Arr, AbstractC0350b.o(i69));
                            }
                        }
                    }
                }
            }
        }
        e9 = null;
        this.f17080n = e9;
        if (e9 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        E.f fVar2 = (E.f) e9.f2520c;
        arrayList.add((byte[]) fVar2.f1680g);
        arrayList.add((byte[]) e9.f2522e);
        C1340C v9 = AbstractC0350b.v(AbstractC1451L.E((String[]) ((C1452M) e9.f2521d).f17500a));
        C1371n c1371n = new C1371n();
        c1371n.l = AbstractC1341D.n("audio/ogg");
        c1371n.m = AbstractC1341D.n("audio/vorbis");
        c1371n.f16927h = fVar2.f1677d;
        c1371n.f16928i = fVar2.f1676c;
        c1371n.f16910E = fVar2.f1674a;
        c1371n.f16911F = fVar2.f1675b;
        c1371n.f16933p = arrayList;
        c1371n.f16930k = v9;
        gVar.f14178b = new C1372o(c1371n);
        return true;
    }

    @Override // v1.h
    public final void d(boolean z8) {
        super.d(z8);
        if (z8) {
            this.f17080n = null;
            this.f17083q = null;
            this.f17084r = null;
        }
        this.f17081o = 0;
        this.f17082p = false;
    }
}
