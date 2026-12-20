package t;

import java.util.ArrayList;
import t.e;

/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected e f34100a;

    /* renamed from: b, reason: collision with root package name */
    protected e f34101b;

    /* renamed from: c, reason: collision with root package name */
    protected e f34102c;

    /* renamed from: d, reason: collision with root package name */
    protected e f34103d;

    /* renamed from: e, reason: collision with root package name */
    protected e f34104e;

    /* renamed from: f, reason: collision with root package name */
    protected e f34105f;

    /* renamed from: g, reason: collision with root package name */
    protected e f34106g;

    /* renamed from: h, reason: collision with root package name */
    protected ArrayList f34107h;

    /* renamed from: i, reason: collision with root package name */
    protected int f34108i;

    /* renamed from: j, reason: collision with root package name */
    protected int f34109j;

    /* renamed from: k, reason: collision with root package name */
    protected float f34110k = 0.0f;

    /* renamed from: l, reason: collision with root package name */
    int f34111l;

    /* renamed from: m, reason: collision with root package name */
    int f34112m;

    /* renamed from: n, reason: collision with root package name */
    int f34113n;

    /* renamed from: o, reason: collision with root package name */
    boolean f34114o;

    /* renamed from: p, reason: collision with root package name */
    private int f34115p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f34116q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f34117r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f34118s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f34119t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f34120u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f34121v;

    public c(e eVar, int i10, boolean z10) {
        this.f34100a = eVar;
        this.f34115p = i10;
        this.f34116q = z10;
    }

    private void b() {
        int i10 = this.f34115p * 2;
        e eVar = this.f34100a;
        this.f34114o = true;
        e eVar2 = eVar;
        boolean z10 = false;
        while (!z10) {
            this.f34108i++;
            e[] eVarArr = eVar.f34178s0;
            int i11 = this.f34115p;
            e eVar3 = null;
            eVarArr[i11] = null;
            eVar.f34176r0[i11] = null;
            if (eVar.M() != 8) {
                this.f34111l++;
                e.b q10 = eVar.q(this.f34115p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (q10 != bVar) {
                    this.f34112m += eVar.y(this.f34115p);
                }
                int b10 = this.f34112m + eVar.J[i10].b();
                this.f34112m = b10;
                int i12 = i10 + 1;
                this.f34112m = b10 + eVar.J[i12].b();
                int b11 = this.f34113n + eVar.J[i10].b();
                this.f34113n = b11;
                this.f34113n = b11 + eVar.J[i12].b();
                if (this.f34101b == null) {
                    this.f34101b = eVar;
                }
                this.f34103d = eVar;
                e.b[] bVarArr = eVar.M;
                int i13 = this.f34115p;
                if (bVarArr[i13] == bVar) {
                    int i14 = eVar.f34167n[i13];
                    if (i14 == 0 || i14 == 3 || i14 == 2) {
                        this.f34109j++;
                        float f10 = eVar.f34174q0[i13];
                        if (f10 > 0.0f) {
                            this.f34110k += f10;
                        }
                        if (c(eVar, i13)) {
                            if (f10 < 0.0f) {
                                this.f34117r = true;
                            } else {
                                this.f34118s = true;
                            }
                            if (this.f34107h == null) {
                                this.f34107h = new ArrayList();
                            }
                            this.f34107h.add(eVar);
                        }
                        if (this.f34105f == null) {
                            this.f34105f = eVar;
                        }
                        e eVar4 = this.f34106g;
                        if (eVar4 != null) {
                            eVar4.f34176r0[this.f34115p] = eVar;
                        }
                        this.f34106g = eVar;
                    }
                    if (this.f34115p != 0 ? !(eVar.f34165m == 0 && eVar.f34175r == 0 && eVar.f34177s == 0) : !(eVar.f34163l == 0 && eVar.f34169o == 0 && eVar.f34171p == 0)) {
                        this.f34114o = false;
                    }
                    if (eVar.Q != 0.0f) {
                        this.f34114o = false;
                        this.f34120u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.f34178s0[this.f34115p] = eVar;
            }
            d dVar = eVar.J[i10 + 1].f34125d;
            if (dVar != null) {
                e eVar5 = dVar.f34123b;
                d dVar2 = eVar5.J[i10].f34125d;
                if (dVar2 != null && dVar2.f34123b == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z10 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f34101b;
        if (eVar6 != null) {
            this.f34112m -= eVar6.J[i10].b();
        }
        e eVar7 = this.f34103d;
        if (eVar7 != null) {
            this.f34112m -= eVar7.J[i10 + 1].b();
        }
        this.f34102c = eVar;
        if (this.f34115p == 0 && this.f34116q) {
            this.f34104e = eVar;
        } else {
            this.f34104e = this.f34100a;
        }
        this.f34119t = this.f34118s && this.f34117r;
    }

    private static boolean c(e eVar, int i10) {
        int i11;
        return eVar.M() != 8 && eVar.M[i10] == e.b.MATCH_CONSTRAINT && ((i11 = eVar.f34167n[i10]) == 0 || i11 == 3);
    }

    public void a() {
        if (!this.f34121v) {
            b();
        }
        this.f34121v = true;
    }
}
