package qb;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class h implements g {

    /* renamed from: d, reason: collision with root package name */
    private boolean f33101d;

    /* renamed from: i, reason: collision with root package name */
    private int f33106i;

    /* renamed from: p, reason: collision with root package name */
    private static String f33096p = "<<CMNODE_EPSILON>>".intern();

    /* renamed from: q, reason: collision with root package name */
    private static String f33097q = f33097q.intern();

    /* renamed from: q, reason: collision with root package name */
    private static String f33097q = f33097q.intern();

    /* renamed from: a, reason: collision with root package name */
    private ic.c[] f33098a = null;

    /* renamed from: b, reason: collision with root package name */
    private int[] f33099b = null;

    /* renamed from: c, reason: collision with root package name */
    private int f33100c = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f33102e = 0;

    /* renamed from: f, reason: collision with root package name */
    private boolean[] f33103f = null;

    /* renamed from: g, reason: collision with root package name */
    private e[] f33104g = null;

    /* renamed from: h, reason: collision with root package name */
    private d f33105h = null;

    /* renamed from: j, reason: collision with root package name */
    private c[] f33107j = null;

    /* renamed from: k, reason: collision with root package name */
    private int[] f33108k = null;

    /* renamed from: l, reason: collision with root package name */
    private int[][] f33109l = null;

    /* renamed from: m, reason: collision with root package name */
    private int f33110m = 0;

    /* renamed from: n, reason: collision with root package name */
    private boolean f33111n = false;

    /* renamed from: o, reason: collision with root package name */
    private final ic.c f33112o = new ic.c();

    public h(d dVar, int i10, boolean z10) {
        this.f33106i = 0;
        this.f33106i = i10;
        this.f33101d = z10;
        b(dVar);
    }

    private void b(d dVar) {
        int i10;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        ic.c cVar = this.f33112o;
        String str = f33097q;
        e eVar = null;
        cVar.c(null, str, str, null);
        c cVar2 = new c(this.f33112o);
        this.f33105h = new b(5, dVar, cVar2);
        int i14 = this.f33106i;
        this.f33102e = i14;
        this.f33106i = i14 + 1;
        cVar2.k(i14);
        int i15 = this.f33106i;
        this.f33107j = new c[i15];
        this.f33108k = new int[i15];
        e(this.f33105h, 0);
        this.f33104g = new e[this.f33106i];
        int i16 = 0;
        while (true) {
            int i17 = this.f33106i;
            if (i16 >= i17) {
                break;
            }
            this.f33104g[i16] = new e(i17);
            i16++;
        }
        c(this.f33105h);
        int i18 = this.f33106i;
        this.f33098a = new ic.c[i18];
        this.f33099b = new int[i18];
        this.f33100c = 0;
        int i19 = 0;
        while (true) {
            i10 = this.f33106i;
            i11 = 1;
            if (i19 >= i10) {
                break;
            }
            this.f33098a[i19] = new ic.c();
            ic.c j10 = this.f33107j[i19].j();
            int i20 = 0;
            while (true) {
                i13 = this.f33100c;
                if (i20 >= i13 || this.f33098a[i20].f29470c == j10.f29470c) {
                    break;
                } else {
                    i20++;
                }
            }
            if (i20 == i13) {
                this.f33098a[i13].b(j10);
                int[] iArr2 = this.f33099b;
                int i21 = this.f33100c;
                iArr2[i21] = this.f33108k[i19];
                this.f33100c = i21 + 1;
            }
            i19++;
        }
        int[] iArr3 = new int[i10 + this.f33100c];
        int i22 = 0;
        int i23 = 0;
        while (true) {
            i12 = -1;
            if (i22 >= this.f33100c) {
                break;
            }
            for (int i24 = 0; i24 < this.f33106i; i24++) {
                if (this.f33107j[i24].j().f29470c == this.f33098a[i22].f29470c) {
                    iArr3[i23] = i24;
                    i23++;
                }
            }
            iArr3[i23] = -1;
            i22++;
            i23++;
        }
        int i25 = this.f33106i * 4;
        e[] eVarArr = new e[i25];
        this.f33103f = new boolean[i25];
        this.f33109l = new int[i25][];
        e c10 = this.f33105h.c();
        this.f33109l[0] = d();
        eVarArr[0] = c10;
        HashMap hashMap = new HashMap();
        int i26 = 0;
        while (i26 < i11) {
            e eVar2 = eVarArr[i26];
            int[] iArr4 = this.f33109l[i26];
            this.f33103f[i26] = eVar2.a(this.f33102e);
            i26++;
            e eVar3 = eVar;
            int i27 = 0;
            int i28 = 0;
            while (i27 < this.f33100c) {
                if (eVar3 == null) {
                    eVar3 = new e(this.f33106i);
                } else {
                    eVar3.g();
                }
                int i29 = i28 + 1;
                int i30 = iArr3[i28];
                while (i30 != i12) {
                    if (eVar2.a(i30)) {
                        eVar3.f(this.f33104g[i30]);
                    }
                    i30 = iArr3[i29];
                    i29++;
                    i12 = -1;
                }
                if (!eVar3.b()) {
                    Integer num = (Integer) hashMap.get(eVar3);
                    int intValue = num == null ? i11 : num.intValue();
                    if (intValue == i11) {
                        eVarArr[i11] = eVar3;
                        this.f33109l[i11] = d();
                        hashMap.put(eVar3, new Integer(i11));
                        i11++;
                        eVar3 = eVar;
                    }
                    iArr4[i27] = intValue;
                    if (i11 == i25) {
                        int i31 = (int) (i25 * 1.5d);
                        e[] eVarArr2 = new e[i31];
                        boolean[] zArr = new boolean[i31];
                        int[][] iArr5 = new int[i31][];
                        iArr = iArr3;
                        System.arraycopy(eVarArr, 0, eVarArr2, 0, i25);
                        System.arraycopy(this.f33103f, 0, zArr, 0, i25);
                        System.arraycopy(this.f33109l, 0, iArr5, 0, i25);
                        this.f33103f = zArr;
                        this.f33109l = iArr5;
                        i25 = i31;
                        eVarArr = eVarArr2;
                        i27++;
                        i28 = i29;
                        iArr3 = iArr;
                        eVar = null;
                        i12 = -1;
                    }
                }
                iArr = iArr3;
                i27++;
                i28 = i29;
                iArr3 = iArr;
                eVar = null;
                i12 = -1;
            }
        }
        this.f33111n = ((b) this.f33105h).j().e();
        this.f33105h = null;
        this.f33107j = null;
        this.f33104g = null;
    }

    private void c(d dVar) {
        d j10;
        if (dVar.i() == 4) {
            b bVar = (b) dVar;
            c(bVar.j());
            j10 = bVar.k();
        } else {
            int i10 = 0;
            if (dVar.i() == 5) {
                b bVar2 = (b) dVar;
                c(bVar2.j());
                c(bVar2.k());
                e f10 = bVar2.j().f();
                e c10 = bVar2.k().c();
                while (i10 < this.f33106i) {
                    if (f10.a(i10)) {
                        this.f33104g[i10].f(c10);
                    }
                    i10++;
                }
                return;
            }
            if (dVar.i() == 2 || dVar.i() == 3) {
                c(((f) dVar).j());
                e c11 = dVar.c();
                e f11 = dVar.f();
                while (i10 < this.f33106i) {
                    if (f11.a(i10)) {
                        this.f33104g[i10].f(c11);
                    }
                    i10++;
                }
                return;
            }
            if (dVar.i() != 1) {
                return;
            } else {
                j10 = ((f) dVar).j();
            }
        }
        c(j10);
    }

    private int[] d() {
        int[] iArr = new int[this.f33100c];
        for (int i10 = 0; i10 < this.f33100c; i10++) {
            iArr[i10] = -1;
        }
        return iArr;
    }

    private int e(d dVar, int i10) {
        d k10;
        dVar.h(this.f33106i);
        if ((dVar.i() & 15) == 6 || (dVar.i() & 15) == 8 || (dVar.i() & 15) == 7) {
            a aVar = (a) dVar;
            this.f33107j[i10] = new c(new ic.c(null, null, null, aVar.k()), aVar.j());
            this.f33108k[i10] = dVar.i();
            return i10 + 1;
        }
        if (dVar.i() == 4 || dVar.i() == 5) {
            b bVar = (b) dVar;
            i10 = e(bVar.j(), i10);
            k10 = bVar.k();
        } else {
            if (dVar.i() != 2 && dVar.i() != 3 && dVar.i() != 1) {
                if (dVar.i() != 0) {
                    throw new RuntimeException("ImplementationMessages.VAL_NIICM: type=" + dVar.i());
                }
                c cVar = (c) dVar;
                if (cVar.j().f29469b == f33096p) {
                    return i10;
                }
                this.f33107j[i10] = cVar;
                this.f33108k[i10] = 0;
                return i10 + 1;
            }
            k10 = ((f) dVar).j();
        }
        return e(k10, i10);
    }

    @Override // qb.g
    public int a(ic.c[] cVarArr, int i10, int i11) {
        int i12;
        if (i11 == 0) {
            return this.f33111n ? -1 : 0;
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < i11) {
            ic.c cVar = cVarArr[i10 + i13];
            if (!this.f33101d || cVar.f29469b != null) {
                int i15 = 0;
                while (true) {
                    i12 = this.f33100c;
                    if (i15 >= i12) {
                        break;
                    }
                    int i16 = this.f33099b[i15] & 15;
                    if (i16 == 0) {
                        if (this.f33098a[i15].f29470c == cVar.f29470c) {
                            break;
                        }
                        i15++;
                    } else if (i16 == 6) {
                        String str = this.f33098a[i15].f29471d;
                        if (str == null || str == cVar.f29471d) {
                            break;
                        }
                        i15++;
                    } else if (i16 != 8) {
                        if (i16 == 7 && this.f33098a[i15].f29471d != cVar.f29471d) {
                            break;
                        }
                        i15++;
                    } else {
                        if (cVar.f29471d == null) {
                            break;
                        }
                        i15++;
                    }
                }
                if (i15 == i12 || (i14 = this.f33109l[i14][i15]) == -1) {
                    return i13;
                }
            }
            i13++;
        }
        if (this.f33103f[i14]) {
            return -1;
        }
        return i11;
    }
}
