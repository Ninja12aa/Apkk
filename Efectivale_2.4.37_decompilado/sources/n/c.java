package n;

import java.util.ArrayList;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected e f13729a;

    /* renamed from: b, reason: collision with root package name */
    protected e f13730b;

    /* renamed from: c, reason: collision with root package name */
    protected e f13731c;

    /* renamed from: d, reason: collision with root package name */
    protected e f13732d;

    /* renamed from: e, reason: collision with root package name */
    protected e f13733e;

    /* renamed from: f, reason: collision with root package name */
    protected e f13734f;

    /* renamed from: g, reason: collision with root package name */
    protected e f13735g;

    /* renamed from: h, reason: collision with root package name */
    protected ArrayList f13736h;

    /* renamed from: i, reason: collision with root package name */
    protected int f13737i;

    /* renamed from: j, reason: collision with root package name */
    protected int f13738j;

    /* renamed from: k, reason: collision with root package name */
    protected float f13739k = 0.0f;

    /* renamed from: l, reason: collision with root package name */
    int f13740l;

    /* renamed from: m, reason: collision with root package name */
    int f13741m;

    /* renamed from: n, reason: collision with root package name */
    int f13742n;

    /* renamed from: o, reason: collision with root package name */
    boolean f13743o;

    /* renamed from: p, reason: collision with root package name */
    private int f13744p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f13745q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f13746r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f13747s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f13748t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f13749u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f13750v;

    public c(e eVar, int i6, boolean z6) {
        this.f13729a = eVar;
        this.f13744p = i6;
        this.f13745q = z6;
    }

    private void b() {
        int i6 = this.f13744p * 2;
        e eVar = this.f13729a;
        boolean z6 = true;
        this.f13743o = true;
        e eVar2 = eVar;
        boolean z7 = false;
        while (!z7) {
            this.f13737i++;
            e[] eVarArr = eVar.F0;
            int i7 = this.f13744p;
            e eVar3 = null;
            eVarArr[i7] = null;
            eVar.E0[i7] = null;
            if (eVar.V() != 8) {
                this.f13740l++;
                e.b u6 = eVar.u(this.f13744p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (u6 != bVar) {
                    this.f13741m += eVar.E(this.f13744p);
                }
                int f6 = this.f13741m + eVar.W[i6].f();
                this.f13741m = f6;
                int i8 = i6 + 1;
                this.f13741m = f6 + eVar.W[i8].f();
                int f7 = this.f13742n + eVar.W[i6].f();
                this.f13742n = f7;
                this.f13742n = f7 + eVar.W[i8].f();
                if (this.f13730b == null) {
                    this.f13730b = eVar;
                }
                this.f13732d = eVar;
                e.b[] bVarArr = eVar.Z;
                int i9 = this.f13744p;
                if (bVarArr[i9] == bVar) {
                    int i10 = eVar.f13819y[i9];
                    if (i10 == 0 || i10 == 3 || i10 == 2) {
                        this.f13738j++;
                        float f8 = eVar.D0[i9];
                        if (f8 > 0.0f) {
                            this.f13739k += f8;
                        }
                        if (c(eVar, i9)) {
                            if (f8 < 0.0f) {
                                this.f13746r = true;
                            } else {
                                this.f13747s = true;
                            }
                            if (this.f13736h == null) {
                                this.f13736h = new ArrayList();
                            }
                            this.f13736h.add(eVar);
                        }
                        if (this.f13734f == null) {
                            this.f13734f = eVar;
                        }
                        e eVar4 = this.f13735g;
                        if (eVar4 != null) {
                            eVar4.E0[this.f13744p] = eVar;
                        }
                        this.f13735g = eVar;
                    }
                    if (this.f13744p == 0) {
                        if (eVar.f13815w != 0) {
                            this.f13743o = false;
                        } else if (eVar.f13821z != 0 || eVar.A != 0) {
                            this.f13743o = false;
                        }
                    } else if (eVar.f13817x != 0) {
                        this.f13743o = false;
                    } else if (eVar.C != 0 || eVar.D != 0) {
                        this.f13743o = false;
                    }
                    if (eVar.f13778d0 != 0.0f) {
                        this.f13743o = false;
                        this.f13749u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.F0[this.f13744p] = eVar;
            }
            d dVar = eVar.W[i6 + 1].f13756f;
            if (dVar != null) {
                e eVar5 = dVar.f13754d;
                d dVar2 = eVar5.W[i6].f13756f;
                if (dVar2 != null && dVar2.f13754d == eVar) {
                    eVar3 = eVar5;
                }
            }
            if (eVar3 == null) {
                eVar3 = eVar;
                z7 = true;
            }
            eVar2 = eVar;
            eVar = eVar3;
        }
        e eVar6 = this.f13730b;
        if (eVar6 != null) {
            this.f13741m -= eVar6.W[i6].f();
        }
        e eVar7 = this.f13732d;
        if (eVar7 != null) {
            this.f13741m -= eVar7.W[i6 + 1].f();
        }
        this.f13731c = eVar;
        if (this.f13744p == 0 && this.f13745q) {
            this.f13733e = eVar;
        } else {
            this.f13733e = this.f13729a;
        }
        if (!this.f13747s || !this.f13746r) {
            z6 = false;
        }
        this.f13748t = z6;
    }

    private static boolean c(e eVar, int i6) {
        if (eVar.V() != 8 && eVar.Z[i6] == e.b.MATCH_CONSTRAINT) {
            int i7 = eVar.f13819y[i6];
            if (i7 == 0 || i7 == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void a() {
        if (!this.f13750v) {
            b();
        }
        this.f13750v = true;
    }
}
