package C;

import B.k;
import D.l;
import D.m;
import J5.B;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class e extends d {
    public ArrayList d0 = new ArrayList();

    /* renamed from: e0, reason: collision with root package name */
    public final p2.b f538e0 = new p2.b(this);

    /* renamed from: f0, reason: collision with root package name */
    public final D.e f539f0;

    /* renamed from: g0, reason: collision with root package name */
    public E.f f540g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f541h0;

    /* renamed from: i0, reason: collision with root package name */
    public final B.e f542i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f543j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f544k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f545l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f546m0;

    /* renamed from: n0, reason: collision with root package name */
    public b[] f547n0;

    /* renamed from: o0, reason: collision with root package name */
    public b[] f548o0;

    /* renamed from: p0, reason: collision with root package name */
    public int f549p0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f550q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f551r0;

    public e() {
        D.e eVar = new D.e();
        eVar.f1205a = true;
        eVar.f1206b = true;
        eVar.f1209e = new ArrayList();
        new ArrayList();
        eVar.f1211g = null;
        eVar.f1212h = new D.b();
        eVar.f1210f = new ArrayList();
        eVar.f1207c = this;
        eVar.f1208d = this;
        this.f539f0 = eVar;
        this.f540g0 = null;
        this.f541h0 = false;
        this.f542i0 = new B.e();
        this.f545l0 = 0;
        this.f546m0 = 0;
        this.f547n0 = new b[4];
        this.f548o0 = new b[4];
        this.f549p0 = 263;
        this.f550q0 = false;
        this.f551r0 = false;
    }

    public final void B(d dVar, int i9) {
        if (i9 == 0) {
            int i10 = this.f545l0 + 1;
            b[] bVarArr = this.f548o0;
            if (i10 >= bVarArr.length) {
                this.f548o0 = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
            }
            b[] bVarArr2 = this.f548o0;
            int i11 = this.f545l0;
            bVarArr2[i11] = new b(dVar, 0, this.f541h0);
            this.f545l0 = i11 + 1;
            return;
        }
        if (i9 == 1) {
            int i12 = this.f546m0 + 1;
            b[] bVarArr3 = this.f547n0;
            if (i12 >= bVarArr3.length) {
                this.f547n0 = (b[]) Arrays.copyOf(bVarArr3, bVarArr3.length * 2);
            }
            b[] bVarArr4 = this.f547n0;
            int i13 = this.f546m0;
            bVarArr4[i13] = new b(dVar, 1, this.f541h0);
            this.f546m0 = i13 + 1;
        }
    }

    public final void C(B.e eVar) {
        a(eVar);
        int size = this.d0.size();
        boolean z8 = false;
        for (int i9 = 0; i9 < size; i9++) {
            d dVar = (d) this.d0.get(i9);
            boolean[] zArr = dVar.f493H;
            zArr[0] = false;
            zArr[1] = false;
            if (dVar instanceof a) {
                z8 = true;
            }
        }
        if (z8) {
            for (int i10 = 0; i10 < size; i10++) {
                d dVar2 = (d) this.d0.get(i10);
                if (dVar2 instanceof a) {
                    a aVar = (a) dVar2;
                    for (int i11 = 0; i11 < aVar.f608e0; i11++) {
                        d dVar3 = aVar.d0[i11];
                        int i12 = aVar.f461f0;
                        if (i12 == 0 || i12 == 1) {
                            dVar3.f493H[0] = true;
                        } else if (i12 == 2 || i12 == 3) {
                            dVar3.f493H[1] = true;
                        }
                    }
                }
            }
        }
        for (int i13 = 0; i13 < size; i13++) {
            d dVar4 = (d) this.d0.get(i13);
            dVar4.getClass();
            if ((dVar4 instanceof g) || (dVar4 instanceof h)) {
                dVar4.a(eVar);
            }
        }
        for (int i14 = 0; i14 < size; i14++) {
            d dVar5 = (d) this.d0.get(i14);
            if (dVar5 instanceof e) {
                int[] iArr = dVar5.f516c0;
                int i15 = iArr[0];
                int i16 = iArr[1];
                if (i15 == 2) {
                    dVar5.w(1);
                }
                if (i16 == 2) {
                    dVar5.x(1);
                }
                dVar5.a(eVar);
                if (i15 == 2) {
                    dVar5.w(i15);
                }
                if (i16 == 2) {
                    dVar5.x(i16);
                }
            } else {
                dVar5.f521h = -1;
                dVar5.f522i = -1;
                int[] iArr2 = this.f516c0;
                int i17 = iArr2[0];
                int[] iArr3 = dVar5.f516c0;
                if (i17 != 2 && iArr3[0] == 4) {
                    c cVar = dVar5.f535x;
                    int i18 = cVar.f483e;
                    int l = l();
                    c cVar2 = dVar5.f537z;
                    int i19 = l - cVar2.f483e;
                    cVar.f485g = eVar.j(cVar);
                    cVar2.f485g = eVar.j(cVar2);
                    eVar.d(cVar.f485g, i18);
                    eVar.d(cVar2.f485g, i19);
                    dVar5.f521h = 2;
                    dVar5.f499N = i18;
                    int i20 = i19 - i18;
                    dVar5.f495J = i20;
                    int i21 = dVar5.f501Q;
                    if (i20 < i21) {
                        dVar5.f495J = i21;
                    }
                }
                if (iArr2[1] != 2 && iArr3[1] == 4) {
                    c cVar3 = dVar5.f536y;
                    int i22 = cVar3.f483e;
                    int i23 = i();
                    c cVar4 = dVar5.f486A;
                    int i24 = i23 - cVar4.f483e;
                    cVar3.f485g = eVar.j(cVar3);
                    cVar4.f485g = eVar.j(cVar4);
                    eVar.d(cVar3.f485g, i22);
                    eVar.d(cVar4.f485g, i24);
                    if (dVar5.P > 0 || dVar5.f506V == 8) {
                        c cVar5 = dVar5.f487B;
                        k j9 = eVar.j(cVar5);
                        cVar5.f485g = j9;
                        eVar.d(j9, dVar5.P + i22);
                    }
                    dVar5.f522i = 2;
                    dVar5.f500O = i22;
                    int i25 = i24 - i22;
                    dVar5.f496K = i25;
                    int i26 = dVar5.f502R;
                    if (i25 < i26) {
                        dVar5.f496K = i26;
                    }
                }
                if (!(dVar5 instanceof g) && !(dVar5 instanceof h)) {
                    dVar5.a(eVar);
                }
            }
        }
        if (this.f545l0 > 0) {
            j.a(this, eVar, 0);
        }
        if (this.f546m0 > 0) {
            j.a(this, eVar, 1);
        }
    }

    public final boolean D(int i9, boolean z8) {
        boolean z9;
        boolean z10;
        boolean z11;
        boolean z12;
        D.e eVar = this.f539f0;
        e eVar2 = (e) eVar.f1207c;
        int h9 = eVar2.h(0);
        int h10 = eVar2.h(1);
        int m = eVar2.m();
        int n2 = eVar2.n();
        ArrayList arrayList = (ArrayList) eVar.f1209e;
        l lVar = eVar2.f518e;
        D.j jVar = eVar2.f517d;
        if (z8 && (h9 == 2 || h10 == 2)) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z12 = z8;
                    break;
                }
                m mVar = (m) it.next();
                if (mVar.f1233f == i9 && !mVar.k()) {
                    z12 = false;
                    break;
                }
            }
            if (i9 == 0) {
                if (z12 && h9 == 2) {
                    eVar2.w(1);
                    eVar2.y(eVar.d(eVar2, 0));
                    jVar.f1232e.d(eVar2.l());
                }
            } else if (z12 && h10 == 2) {
                eVar2.x(1);
                eVar2.v(eVar.d(eVar2, 1));
                lVar.f1232e.d(eVar2.i());
            }
        }
        int[] iArr = eVar2.f516c0;
        if (i9 == 0) {
            z9 = false;
            int i10 = iArr[0];
            if (i10 == 1 || i10 == 4) {
                int l = eVar2.l() + m;
                jVar.f1236i.d(l);
                jVar.f1232e.d(l - m);
                z10 = true;
            }
            z10 = z9;
        } else {
            z9 = false;
            int i11 = iArr[1];
            if (i11 == 1 || i11 == 4) {
                int i12 = eVar2.i() + n2;
                lVar.f1236i.d(i12);
                lVar.f1232e.d(i12 - n2);
                z10 = true;
            }
            z10 = z9;
        }
        eVar.g();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            m mVar2 = (m) it2.next();
            if (mVar2.f1233f == i9 && (mVar2.f1229b != eVar2 || mVar2.f1234g)) {
                mVar2.e();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            m mVar3 = (m) it3.next();
            if (mVar3.f1233f == i9 && (z10 || mVar3.f1229b != eVar2)) {
                if (!mVar3.f1235h.f1222j || !mVar3.f1236i.f1222j || (!(mVar3 instanceof D.c) && !mVar3.f1232e.f1222j)) {
                    z11 = z9;
                    break;
                }
            }
        }
        z11 = true;
        eVar2.w(h9);
        eVar2.x(h10);
        return z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x011a  */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E() {
        boolean z8;
        ?? r19;
        int i9;
        boolean z9;
        int max;
        int max2;
        ?? r22;
        ?? r23 = 0;
        this.f499N = 0;
        this.f500O = 0;
        int max3 = Math.max(0, l());
        int max4 = Math.max(0, i());
        this.f550q0 = false;
        this.f551r0 = false;
        int i10 = this.f549p0;
        boolean z10 = true;
        boolean z11 = ((i10 & 64) == 64) || (i10 & 128) == 128;
        B.e eVar = this.f542i0;
        eVar.getClass();
        eVar.f198f = false;
        if (this.f549p0 != 0 && z11) {
            eVar.f198f = true;
        }
        int[] iArr = this.f516c0;
        int i11 = iArr[1];
        int i12 = iArr[0];
        ArrayList arrayList = this.d0;
        int i13 = 2;
        boolean z12 = i12 == 2 || i11 == 2;
        this.f545l0 = 0;
        this.f546m0 = 0;
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            d dVar = (d) this.d0.get(i14);
            if (dVar instanceof e) {
                ((e) dVar).E();
            }
        }
        int i15 = 0;
        boolean z13 = false;
        boolean z14 = true;
        while (z14) {
            boolean z15 = z10;
            int i16 = i15 + 1;
            try {
                eVar.r();
                this.f545l0 = r23;
                this.f546m0 = r23;
                f(eVar);
                int i17 = r23;
                while (i17 < size) {
                    z8 = r23;
                    try {
                        ((d) this.d0.get(i17)).f(eVar);
                        i17++;
                        r23 = z8 ? 1 : 0;
                    } catch (Exception e9) {
                        e = e9;
                        e.printStackTrace();
                        i9 = i13;
                        r19 = iArr;
                        System.out.println("EXCEPTION : " + e);
                        boolean[] zArr = j.f609a;
                        if (z14) {
                        }
                        if (z12) {
                        }
                        z9 = z8 ? 1 : 0;
                        max = Math.max(this.f501Q, l());
                        if (max > l()) {
                        }
                        max2 = Math.max(this.f502R, i());
                        if (max2 > i()) {
                        }
                        if (z13) {
                        }
                        z14 = z9;
                        i15 = i16;
                        r23 = z8 ? 1 : 0;
                        iArr = r19;
                        z10 = true;
                    }
                }
                z8 = r23;
                C(eVar);
            } catch (Exception e10) {
                e = e10;
                z8 = r23;
            }
            try {
                B.i iVar = eVar.f194b;
                if (eVar.f198f) {
                    int i18 = z8 ? 1 : 0;
                    while (true) {
                        if (i18 >= eVar.f201i) {
                            for (int i19 = z8 ? 1 : 0; i19 < eVar.f201i; i19++) {
                                B.c cVar = eVar.f197e[i19];
                                cVar.f186a.f221e = cVar.f187b;
                            }
                        } else {
                            if (!eVar.f197e[i18].f190e) {
                                eVar.o(iVar);
                                break;
                            }
                            i18++;
                        }
                    }
                } else {
                    eVar.o(iVar);
                }
                r19 = iArr;
                i9 = i13;
                z14 = z15 ? 1 : 0;
            } catch (Exception e11) {
                e = e11;
                z14 = z15 ? 1 : 0;
                e.printStackTrace();
                i9 = i13;
                r19 = iArr;
                System.out.println("EXCEPTION : " + e);
                boolean[] zArr2 = j.f609a;
                if (z14) {
                }
                if (z12) {
                }
                z9 = z8 ? 1 : 0;
                max = Math.max(this.f501Q, l());
                if (max > l()) {
                }
                max2 = Math.max(this.f502R, i());
                if (max2 > i()) {
                }
                if (z13) {
                }
                z14 = z9;
                i15 = i16;
                r23 = z8 ? 1 : 0;
                iArr = r19;
                z10 = true;
            }
            boolean[] zArr22 = j.f609a;
            if (z14) {
                zArr22[i9] = z8;
                A(eVar);
                int size2 = this.d0.size();
                for (int i20 = z8 ? 1 : 0; i20 < size2; i20++) {
                    ((d) this.d0.get(i20)).A(eVar);
                }
            } else {
                A(eVar);
                for (int i21 = z8 ? 1 : 0; i21 < size; i21++) {
                    ((d) this.d0.get(i21)).A(eVar);
                }
            }
            if (z12 || i16 >= 8 || !zArr22[i9]) {
                z9 = z8 ? 1 : 0;
            } else {
                int i22 = z8 ? 1 : 0;
                int i23 = i22;
                int i24 = i23;
                while (i22 < size) {
                    d dVar2 = (d) this.d0.get(i22);
                    i23 = Math.max(i23, dVar2.l() + dVar2.f499N);
                    i24 = Math.max(i24, dVar2.i() + dVar2.f500O);
                    i22++;
                }
                int max5 = Math.max(this.f501Q, i23);
                int max6 = Math.max(this.f502R, i24);
                int i25 = i9;
                if (i12 != i25 || l() >= max5) {
                    z9 = z8 ? 1 : 0;
                } else {
                    y(max5);
                    r19[z8 ? 1 : 0] = i25;
                    z9 = z15 ? 1 : 0;
                    z13 = z9;
                }
                if (i11 == i25 && i() < max6) {
                    v(max6);
                    r19[z15 ? 1 : 0] = i25;
                    z9 = z15 ? 1 : 0;
                    z13 = z9;
                }
            }
            max = Math.max(this.f501Q, l());
            if (max > l()) {
                y(max);
                r19[z8 ? 1 : 0] = z15 ? 1 : 0;
                z9 = z15 ? 1 : 0;
                z13 = z9;
            }
            max2 = Math.max(this.f502R, i());
            if (max2 > i()) {
                v(max2);
                r19[z15 ? 1 : 0] = z15 ? 1 : 0;
                z9 = z15 ? 1 : 0;
                z13 = z9;
            }
            if (z13) {
                i13 = 2;
            } else {
                if (r19[z8 ? 1 : 0] != 2 || max3 <= 0 || l() <= max3) {
                    r22 = z15 ? 1 : 0;
                } else {
                    boolean z16 = z15 ? 1 : 0;
                    this.f550q0 = z16;
                    r19[z8 ? 1 : 0] = z16 ? 1 : 0;
                    y(max3);
                    z9 = z16 ? 1 : 0;
                    z13 = z9;
                    r22 = z16;
                }
                i13 = 2;
                if (r19[r22] == 2 && max4 > 0 && i() > max4) {
                    this.f551r0 = r22;
                    r19[r22] = r22;
                    v(max4);
                    z14 = true;
                    z13 = true;
                    i15 = i16;
                    r23 = z8 ? 1 : 0;
                    iArr = r19;
                    z10 = true;
                }
            }
            z14 = z9;
            i15 = i16;
            r23 = z8 ? 1 : 0;
            iArr = r19;
            z10 = true;
        }
        char c3 = r23;
        int[] iArr2 = iArr;
        this.d0 = arrayList;
        if (z13) {
            iArr2[c3] = i12;
            iArr2[1] = i11;
        }
        u(eVar.f203k);
    }

    @Override // C.d
    public final void s() {
        this.f542i0.r();
        this.f543j0 = 0;
        this.f544k0 = 0;
        this.d0.clear();
        super.s();
    }

    @Override // C.d
    public final void u(B b9) {
        super.u(b9);
        int size = this.d0.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((d) this.d0.get(i9)).u(b9);
        }
    }

    @Override // C.d
    public final void z(boolean z8, boolean z9) {
        super.z(z8, z9);
        int size = this.d0.size();
        for (int i9 = 0; i9 < size; i9++) {
            ((d) this.d0.get(i9)).z(z8, z9);
        }
    }
}
