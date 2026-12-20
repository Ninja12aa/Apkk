package yb;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.Vector;
import wb.c0;
import wb.q;
import wb.t;

/* loaded from: classes3.dex */
public class i implements h {

    /* renamed from: h, reason: collision with root package name */
    private int f36666h;

    /* renamed from: n, reason: collision with root package name */
    private boolean f36672n;

    /* renamed from: a, reason: collision with root package name */
    private Object[] f36659a = null;

    /* renamed from: b, reason: collision with root package name */
    private int[] f36660b = null;

    /* renamed from: c, reason: collision with root package name */
    private int[] f36661c = null;

    /* renamed from: d, reason: collision with root package name */
    private int f36662d = 0;

    /* renamed from: e, reason: collision with root package name */
    private boolean[] f36663e = null;

    /* renamed from: f, reason: collision with root package name */
    private qb.e[] f36664f = null;

    /* renamed from: g, reason: collision with root package name */
    private qb.d f36665g = null;

    /* renamed from: i, reason: collision with root package name */
    private e[] f36667i = null;

    /* renamed from: j, reason: collision with root package name */
    private int[] f36668j = null;

    /* renamed from: k, reason: collision with root package name */
    private int[][] f36669k = null;

    /* renamed from: l, reason: collision with root package name */
    private a[] f36670l = null;

    /* renamed from: m, reason: collision with root package name */
    private int f36671m = 0;

    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final int f36673a;

        /* renamed from: b, reason: collision with root package name */
        final int f36674b;

        /* renamed from: c, reason: collision with root package name */
        final int f36675c;

        public a(f fVar, int i10) {
            this.f36673a = fVar.n();
            this.f36674b = fVar.m();
            this.f36675c = i10;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("minOccurs=");
            sb2.append(this.f36673a);
            sb2.append(";maxOccurs=");
            int i10 = this.f36674b;
            sb2.append(i10 != -1 ? Integer.toString(i10) : "unbounded");
            return sb2.toString();
        }
    }

    public i(qb.d dVar, int i10) {
        this.f36666h = i10;
        this.f36672n = dVar.d();
        i(dVar);
    }

    private void i(qb.d dVar) {
        int i10;
        int i11;
        int i12;
        int i13 = this.f36666h;
        this.f36666h = i13 + 1;
        int i14 = 1;
        qb.e eVar = null;
        int i15 = -1;
        d dVar2 = new d(102, dVar, new e(1, null, -1, i13));
        this.f36665g = dVar2;
        int i16 = this.f36666h;
        this.f36667i = new e[i16];
        this.f36668j = new int[i16];
        n(dVar2);
        this.f36664f = new qb.e[this.f36666h];
        int i17 = 0;
        while (true) {
            int i18 = this.f36666h;
            if (i17 >= i18) {
                break;
            }
            this.f36664f[i17] = new qb.e(i18);
            i17++;
        }
        j(this.f36665g);
        int i19 = this.f36666h;
        this.f36659a = new Object[i19];
        this.f36660b = new int[i19];
        this.f36661c = new int[i19];
        this.f36662d = 0;
        a[] aVarArr = null;
        int i20 = 0;
        while (true) {
            i10 = this.f36666h;
            if (i20 >= i10) {
                break;
            }
            this.f36659a[i20] = null;
            int k10 = this.f36667i[i20].k();
            int i21 = 0;
            while (true) {
                i12 = this.f36662d;
                if (i21 >= i12 || k10 == this.f36661c[i21]) {
                    break;
                } else {
                    i21++;
                }
            }
            if (i21 == i12) {
                e eVar2 = this.f36667i[i20];
                this.f36659a[i12] = eVar2.j();
                if (eVar2 instanceof f) {
                    if (aVarArr == null) {
                        aVarArr = new a[this.f36666h];
                    }
                    int i22 = this.f36662d;
                    aVarArr[i22] = new a((f) eVar2, i22);
                }
                int[] iArr = this.f36660b;
                int i23 = this.f36662d;
                iArr[i23] = this.f36668j[i20];
                this.f36661c[i23] = k10;
                this.f36662d = i23 + 1;
            }
            i20++;
        }
        int i24 = this.f36662d - 1;
        this.f36662d = i24;
        int[] iArr2 = new int[i10 + i24];
        int i25 = 0;
        int i26 = 0;
        while (i25 < this.f36662d) {
            int i27 = this.f36661c[i25];
            for (int i28 = 0; i28 < this.f36666h; i28++) {
                if (i27 == this.f36667i[i28].k()) {
                    iArr2[i26] = i28;
                    i26++;
                }
            }
            iArr2[i26] = -1;
            i25++;
            i26++;
        }
        int i29 = this.f36666h * 4;
        qb.e[] eVarArr = new qb.e[i29];
        this.f36663e = new boolean[i29];
        this.f36669k = new int[i29][];
        qb.e c10 = this.f36665g.c();
        this.f36669k[0] = m();
        eVarArr[0] = c10;
        HashMap hashMap = new HashMap();
        int i30 = 0;
        while (i30 < i14) {
            qb.e eVar3 = eVarArr[i30];
            int[] iArr3 = this.f36669k[i30];
            this.f36663e[i30] = eVar3.a(i13);
            i30++;
            qb.e eVar4 = eVar;
            int i31 = 0;
            int i32 = 0;
            while (i31 < this.f36662d) {
                if (eVar4 == null) {
                    eVar4 = new qb.e(this.f36666h);
                } else {
                    eVar4.g();
                }
                int i33 = i32 + 1;
                int i34 = iArr2[i32];
                i32 = i33;
                int i35 = i34;
                while (i35 != i15) {
                    if (eVar3.a(i35)) {
                        eVar4.f(this.f36664f[i35]);
                    }
                    int i36 = iArr2[i32];
                    i32++;
                    i35 = i36;
                    i15 = -1;
                }
                if (eVar4.b()) {
                    i11 = i13;
                } else {
                    Integer num = (Integer) hashMap.get(eVar4);
                    int intValue = num == null ? i14 : num.intValue();
                    if (intValue == i14) {
                        eVarArr[i14] = eVar4;
                        this.f36669k[i14] = m();
                        hashMap.put(eVar4, new Integer(i14));
                        i14++;
                        eVar4 = null;
                    }
                    iArr3[i31] = intValue;
                    if (i14 == i29) {
                        int i37 = (int) (i29 * 1.5d);
                        qb.e[] eVarArr2 = new qb.e[i37];
                        i11 = i13;
                        boolean[] zArr = new boolean[i37];
                        int i38 = i14;
                        int[][] iArr4 = new int[i37][];
                        System.arraycopy(eVarArr, 0, eVarArr2, 0, i29);
                        System.arraycopy(this.f36663e, 0, zArr, 0, i29);
                        System.arraycopy(this.f36669k, 0, iArr4, 0, i29);
                        this.f36663e = zArr;
                        this.f36669k = iArr4;
                        i29 = i37;
                        eVarArr = eVarArr2;
                        i14 = i38;
                    } else {
                        i11 = i13;
                    }
                }
                i31++;
                i13 = i11;
                i15 = -1;
            }
            eVar = null;
        }
        if (aVarArr != null) {
            this.f36670l = new a[i14];
            for (int i39 = 0; i39 < i14; i39++) {
                int[] iArr5 = this.f36669k[i39];
                int i40 = 0;
                while (true) {
                    if (i40 >= iArr5.length) {
                        break;
                    }
                    if (i39 == iArr5[i40]) {
                        this.f36670l[i39] = aVarArr[i40];
                        break;
                    }
                    i40++;
                }
            }
        }
        this.f36665g = null;
        this.f36667i = null;
        this.f36664f = null;
        this.f36668j = null;
        this.f36661c = null;
    }

    private void j(qb.d dVar) {
        qb.d j10;
        if (dVar.i() == 101) {
            d dVar2 = (d) dVar;
            j(dVar2.j());
            j10 = dVar2.k();
        } else {
            int i10 = 0;
            if (dVar.i() == 102) {
                d dVar3 = (d) dVar;
                j(dVar3.j());
                j(dVar3.k());
                qb.e f10 = dVar3.j().f();
                qb.e c10 = dVar3.k().c();
                while (i10 < this.f36666h) {
                    if (f10.a(i10)) {
                        this.f36664f[i10].f(c10);
                    }
                    i10++;
                }
                return;
            }
            if (dVar.i() == 4 || dVar.i() == 6) {
                j(((g) dVar).j());
                qb.e c11 = dVar.c();
                qb.e f11 = dVar.f();
                while (i10 < this.f36666h) {
                    if (f11.a(i10)) {
                        this.f36664f[i10].f(c11);
                    }
                    i10++;
                }
                return;
            }
            if (dVar.i() != 5) {
                return;
            } else {
                j10 = ((g) dVar).j();
            }
        }
        j(j10);
    }

    private int[] m() {
        int[] iArr = new int[this.f36662d];
        for (int i10 = 0; i10 < this.f36662d; i10++) {
            iArr[i10] = -1;
        }
        return iArr;
    }

    private void n(qb.d dVar) {
        qb.d k10;
        dVar.h(this.f36666h);
        if (dVar.i() == 2) {
            e eVar = (e) dVar;
            int l10 = eVar.l();
            this.f36667i[l10] = eVar;
            this.f36668j[l10] = 2;
            return;
        }
        if (dVar.i() == 101 || dVar.i() == 102) {
            d dVar2 = (d) dVar;
            n(dVar2.j());
            k10 = dVar2.k();
        } else {
            if (dVar.i() != 4 && dVar.i() != 6 && dVar.i() != 5) {
                if (dVar.i() != 1) {
                    throw new RuntimeException("ImplementationMessages.VAL_NIICM");
                }
                e eVar2 = (e) dVar;
                int l11 = eVar2.l();
                this.f36667i[l11] = eVar2;
                this.f36668j[l11] = 1;
                return;
            }
            k10 = ((g) dVar).j();
        }
        n(k10);
    }

    @Override // yb.h
    public int[] a(int[] iArr) {
        a[] aVarArr = this.f36670l;
        if (aVarArr == null) {
            return null;
        }
        int i10 = iArr[0];
        if (i10 < 0) {
            i10 = iArr[1];
        }
        a aVar = aVarArr[i10];
        if (aVar != null) {
            return new int[]{aVar.f36673a, aVar.f36674b, iArr[2], aVar.f36675c};
        }
        return null;
    }

    @Override // yb.h
    public Vector b(int[] iArr) {
        int i10 = iArr[0];
        if (i10 < 0) {
            i10 = iArr[1];
        }
        a[] aVarArr = this.f36670l;
        a aVar = aVarArr != null ? aVarArr[i10] : null;
        int i11 = iArr[2];
        Vector vector = new Vector();
        for (int i12 = 0; i12 < this.f36662d; i12++) {
            int i13 = this.f36669k[i10][i12];
            if (i13 != -1) {
                if (aVar != null) {
                    if (i10 == i13) {
                        int i14 = aVar.f36674b;
                        if (i11 >= i14 && i14 != -1) {
                        }
                    } else if (i11 < aVar.f36673a) {
                    }
                }
                vector.addElement(this.f36659a[i12]);
            }
        }
        return vector;
    }

    @Override // yb.h
    public boolean c(int[] iArr) {
        a aVar;
        int i10 = iArr[0];
        if (!this.f36663e[i10]) {
            return false;
        }
        a[] aVarArr = this.f36670l;
        return aVarArr == null || (aVar = aVarArr[i10]) == null || iArr[2] >= aVar.f36673a;
    }

    @Override // yb.h
    public boolean d() {
        return this.f36672n;
    }

    @Override // yb.h
    public boolean e(wb.h hVar) {
        short s10;
        a aVar;
        int i10 = this.f36662d;
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i10, i10);
        int i11 = 0;
        while (true) {
            int[][] iArr = this.f36669k;
            if (i11 >= iArr.length || iArr[i11] == null) {
                break;
            }
            int i12 = 0;
            while (i12 < this.f36662d) {
                int i13 = i12 + 1;
                for (int i14 = i13; i14 < this.f36662d; i14++) {
                    int[] iArr2 = this.f36669k[i11];
                    if (iArr2[i12] != -1 && iArr2[i14] != -1 && bArr[i12][i14] == 0) {
                        Object[] objArr = this.f36659a;
                        if (q.v(objArr[i12], objArr[i14], hVar)) {
                            a[] aVarArr = this.f36670l;
                            if (aVarArr != null && (aVar = aVarArr[i11]) != null) {
                                int[] iArr3 = this.f36669k[i11];
                                if (((iArr3[i14] == i11) ^ (iArr3[i12] == i11)) && aVar.f36673a == aVar.f36674b) {
                                    bArr[i12][i14] = -1;
                                }
                            }
                            bArr[i12][i14] = 1;
                        } else {
                            bArr[i12][i14] = -1;
                        }
                    }
                }
                i12 = i13;
            }
            i11++;
        }
        for (int i15 = 0; i15 < this.f36662d; i15++) {
            for (int i16 = 0; i16 < this.f36662d; i16++) {
                if (bArr[i15][i16] == 1) {
                    throw new wb.i("cos-nonambig", new Object[]{this.f36659a[i15].toString(), this.f36659a[i16].toString()});
                }
            }
        }
        for (int i17 = 0; i17 < this.f36662d; i17++) {
            if (this.f36660b[i17] == 2 && ((s10 = ((c0) this.f36659a[i17]).f35509a) == 3 || s10 == 2)) {
                return true;
            }
        }
        return false;
    }

    @Override // yb.h
    public int[] f() {
        return new int[3];
    }

    @Override // yb.h
    public String g(int i10) {
        Object obj = this.f36659a[i10];
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    @Override // yb.h
    public Object h(ic.c cVar, int[] iArr, wb.h hVar) {
        int i10 = iArr[0];
        if (i10 == -1 || i10 == -2) {
            if (i10 == -1) {
                iArr[0] = -2;
            }
            return k(cVar, hVar);
        }
        Object obj = null;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= this.f36662d) {
                break;
            }
            i12 = this.f36669k[i10][i11];
            if (i12 != -1) {
                int i13 = this.f36660b[i11];
                if (i13 != 1) {
                    if (i13 == 2 && ((c0) this.f36659a[i11]).j(cVar.f29471d)) {
                        obj = this.f36659a[i11];
                        break;
                    }
                } else {
                    obj = hVar.c(cVar, (t) this.f36659a[i11]);
                    if (obj != null) {
                        break;
                    }
                }
            }
            i11++;
        }
        if (i11 != this.f36662d) {
            a[] aVarArr = this.f36670l;
            if (aVarArr != null) {
                a aVar = aVarArr[i10];
                if (aVar == null) {
                    a aVar2 = aVarArr[i12];
                    if (aVar2 != null) {
                        iArr[2] = i11 != aVar2.f36675c ? 0 : 1;
                    }
                } else if (i10 == i12) {
                    int i14 = iArr[2] + 1;
                    iArr[2] = i14;
                    int i15 = aVar.f36674b;
                    if (i14 > i15 && i15 != -1) {
                        return l(cVar, iArr, hVar, i11);
                    }
                } else if (iArr[2] < aVar.f36673a) {
                    iArr[1] = iArr[0];
                    iArr[0] = -1;
                } else {
                    a aVar3 = aVarArr[i12];
                    if (aVar3 != null) {
                        iArr[2] = i11 != aVar3.f36675c ? 0 : 1;
                    }
                }
            }
            iArr[0] = i12;
            return obj;
        }
        iArr[1] = iArr[0];
        iArr[0] = -1;
        return k(cVar, hVar);
    }

    Object k(ic.c cVar, wb.h hVar) {
        for (int i10 = 0; i10 < this.f36662d; i10++) {
            int i11 = this.f36660b[i10];
            if (i11 == 1) {
                t c10 = hVar.c(cVar, (t) this.f36659a[i10]);
                if (c10 != null) {
                    return c10;
                }
            } else if (i11 == 2 && ((c0) this.f36659a[i10]).j(cVar.f29471d)) {
                return this.f36659a[i10];
            }
        }
        return null;
    }

    Object l(ic.c cVar, int[] iArr, wb.h hVar, int i10) {
        int i11 = iArr[0];
        Object obj = null;
        int i12 = 0;
        while (true) {
            i10++;
            if (i10 >= this.f36662d) {
                break;
            }
            i12 = this.f36669k[i11][i10];
            if (i12 != -1) {
                int i13 = this.f36660b[i10];
                if (i13 != 1) {
                    if (i13 == 2 && ((c0) this.f36659a[i10]).j(cVar.f29471d)) {
                        obj = this.f36659a[i10];
                        break;
                    }
                } else {
                    obj = hVar.c(cVar, (t) this.f36659a[i10]);
                    if (obj != null) {
                        break;
                    }
                }
            }
        }
        if (i10 == this.f36662d) {
            iArr[1] = iArr[0];
            iArr[0] = -1;
            return k(cVar, hVar);
        }
        iArr[0] = i12;
        a aVar = this.f36670l[i12];
        if (aVar != null) {
            iArr[2] = i10 == aVar.f36675c ? 1 : 0;
        }
        return obj;
    }
}
