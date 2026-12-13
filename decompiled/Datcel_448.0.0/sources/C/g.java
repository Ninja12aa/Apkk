package C;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g extends i {

    /* renamed from: A0, reason: collision with root package name */
    public float f568A0;

    /* renamed from: B0, reason: collision with root package name */
    public float f569B0;

    /* renamed from: C0, reason: collision with root package name */
    public int f570C0;

    /* renamed from: D0, reason: collision with root package name */
    public int f571D0;

    /* renamed from: E0, reason: collision with root package name */
    public int f572E0;

    /* renamed from: F0, reason: collision with root package name */
    public int f573F0;

    /* renamed from: G0, reason: collision with root package name */
    public int f574G0;

    /* renamed from: H0, reason: collision with root package name */
    public int f575H0;

    /* renamed from: I0, reason: collision with root package name */
    public int f576I0;

    /* renamed from: J0, reason: collision with root package name */
    public ArrayList f577J0;

    /* renamed from: K0, reason: collision with root package name */
    public d[] f578K0;

    /* renamed from: L0, reason: collision with root package name */
    public d[] f579L0;

    /* renamed from: M0, reason: collision with root package name */
    public int[] f580M0;

    /* renamed from: N0, reason: collision with root package name */
    public d[] f581N0;

    /* renamed from: O0, reason: collision with root package name */
    public int f582O0;

    /* renamed from: f0, reason: collision with root package name */
    public int f583f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f584g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f585h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f586i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f587j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f588k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f589l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f590m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f591n0;

    /* renamed from: o0, reason: collision with root package name */
    public D.b f592o0;

    /* renamed from: p0, reason: collision with root package name */
    public E.f f593p0;

    /* renamed from: q0, reason: collision with root package name */
    public int f594q0;

    /* renamed from: r0, reason: collision with root package name */
    public int f595r0;

    /* renamed from: s0, reason: collision with root package name */
    public int f596s0;

    /* renamed from: t0, reason: collision with root package name */
    public int f597t0;

    /* renamed from: u0, reason: collision with root package name */
    public int f598u0;

    /* renamed from: v0, reason: collision with root package name */
    public int f599v0;

    /* renamed from: w0, reason: collision with root package name */
    public float f600w0;

    /* renamed from: x0, reason: collision with root package name */
    public float f601x0;

    /* renamed from: y0, reason: collision with root package name */
    public float f602y0;

    /* renamed from: z0, reason: collision with root package name */
    public float f603z0;

    @Override // C.i
    public final void B() {
        for (int i9 = 0; i9 < this.f608e0; i9++) {
            d dVar = this.d0[i9];
        }
    }

    public final int C(d dVar, int i9) {
        d dVar2;
        if (dVar != null) {
            int[] iArr = dVar.f516c0;
            if (iArr[1] == 3) {
                int i10 = dVar.f524k;
                if (i10 != 0) {
                    if (i10 == 2) {
                        int i11 = (int) (dVar.f529r * i9);
                        if (i11 != dVar.i()) {
                            E(iArr[0], dVar.l(), 1, i11, dVar);
                        }
                        return i11;
                    }
                    dVar2 = dVar;
                    if (i10 == 1) {
                        return dVar2.i();
                    }
                    if (i10 == 3) {
                        return (int) ((dVar2.l() * dVar2.f497L) + 0.5f);
                    }
                }
            } else {
                dVar2 = dVar;
            }
            return dVar2.i();
        }
        return 0;
    }

    public final int D(d dVar, int i9) {
        d dVar2;
        if (dVar != null) {
            int[] iArr = dVar.f516c0;
            if (iArr[0] == 3) {
                int i10 = dVar.f523j;
                if (i10 != 0) {
                    if (i10 == 2) {
                        int i11 = (int) (dVar.f526o * i9);
                        if (i11 != dVar.l()) {
                            E(1, i11, iArr[1], dVar.i(), dVar);
                        }
                        return i11;
                    }
                    dVar2 = dVar;
                    if (i10 == 1) {
                        return dVar2.l();
                    }
                    if (i10 == 3) {
                        return (int) ((dVar2.i() * dVar2.f497L) + 0.5f);
                    }
                }
            } else {
                dVar2 = dVar;
            }
            return dVar2.l();
        }
        return 0;
    }

    public final void E(int i9, int i10, int i11, int i12, d dVar) {
        E.f fVar;
        d dVar2;
        while (true) {
            fVar = this.f593p0;
            if (fVar != null || (dVar2 = this.f494I) == null) {
                break;
            } else {
                this.f593p0 = ((e) dVar2).f540g0;
            }
        }
        D.b bVar = this.f592o0;
        bVar.f1194a = i9;
        bVar.f1195b = i11;
        bVar.f1196c = i10;
        bVar.f1197d = i12;
        fVar.d(dVar, bVar);
        dVar.y(bVar.f1198e);
        dVar.v(bVar.f1199f);
        dVar.f534w = bVar.f1201h;
        int i13 = bVar.f1200g;
        dVar.P = i13;
        dVar.f534w = i13 > 0;
    }

    @Override // C.d
    public final void a(B.e eVar) {
        d dVar;
        super.a(eVar);
        d dVar2 = this.f494I;
        boolean z8 = dVar2 != null ? ((e) dVar2).f541h0 : false;
        int i9 = this.f574G0;
        ArrayList arrayList = this.f577J0;
        if (i9 != 0) {
            if (i9 == 1) {
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    ((f) arrayList.get(i10)).b(i10, z8, i10 == size + (-1));
                    i10++;
                }
            } else if (i9 == 2 && this.f580M0 != null && this.f579L0 != null && this.f578K0 != null) {
                for (int i11 = 0; i11 < this.f582O0; i11++) {
                    this.f581N0[i11].t();
                }
                int[] iArr = this.f580M0;
                int i12 = iArr[0];
                int i13 = iArr[1];
                d dVar3 = null;
                for (int i14 = 0; i14 < i12; i14++) {
                    d dVar4 = this.f579L0[z8 ? (i12 - i14) - 1 : i14];
                    if (dVar4 != null && dVar4.f506V != 8) {
                        c cVar = dVar4.f535x;
                        if (i14 == 0) {
                            dVar4.e(cVar, this.f535x, this.f587j0);
                            dVar4.f508X = this.f594q0;
                            dVar4.f503S = this.f600w0;
                        }
                        if (i14 == i12 - 1) {
                            dVar4.e(dVar4.f537z, this.f537z, this.f588k0);
                        }
                        if (i14 > 0) {
                            dVar4.e(cVar, dVar3.f537z, this.f570C0);
                            dVar3.e(dVar3.f537z, cVar, 0);
                        }
                        dVar3 = dVar4;
                    }
                }
                for (int i15 = 0; i15 < i13; i15++) {
                    d dVar5 = this.f578K0[i15];
                    if (dVar5 != null && dVar5.f506V != 8) {
                        c cVar2 = dVar5.f536y;
                        if (i15 == 0) {
                            dVar5.e(cVar2, this.f536y, this.f583f0);
                            dVar5.f509Y = this.f595r0;
                            dVar5.f504T = this.f601x0;
                        }
                        if (i15 == i13 - 1) {
                            dVar5.e(dVar5.f486A, this.f486A, this.f584g0);
                        }
                        if (i15 > 0) {
                            dVar5.e(cVar2, dVar3.f486A, this.f571D0);
                            dVar3.e(dVar3.f486A, cVar2, 0);
                        }
                        dVar3 = dVar5;
                    }
                }
                for (int i16 = 0; i16 < i12; i16++) {
                    for (int i17 = 0; i17 < i13; i17++) {
                        int i18 = (i17 * i12) + i16;
                        if (this.f576I0 == 1) {
                            i18 = (i16 * i13) + i17;
                        }
                        d[] dVarArr = this.f581N0;
                        if (i18 < dVarArr.length && (dVar = dVarArr[i18]) != null && dVar.f506V != 8) {
                            d dVar6 = this.f579L0[i16];
                            d dVar7 = this.f578K0[i17];
                            if (dVar != dVar6) {
                                dVar.e(dVar.f535x, dVar6.f535x, 0);
                                dVar.e(dVar.f537z, dVar6.f537z, 0);
                            }
                            if (dVar != dVar7) {
                                dVar.e(dVar.f536y, dVar7.f536y, 0);
                                dVar.e(dVar.f486A, dVar7.f486A, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((f) arrayList.get(0)).b(0, z8, true);
        }
        this.f589l0 = false;
    }
}
