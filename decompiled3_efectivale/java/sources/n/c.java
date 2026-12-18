package n;

import java.util.ArrayList;
import n.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    protected e f13726a;

    /* renamed from: b, reason: collision with root package name */
    protected e f13727b;

    /* renamed from: c, reason: collision with root package name */
    protected e f13728c;

    /* renamed from: d, reason: collision with root package name */
    protected e f13729d;

    /* renamed from: e, reason: collision with root package name */
    protected e f13730e;

    /* renamed from: f, reason: collision with root package name */
    protected e f13731f;

    /* renamed from: g, reason: collision with root package name */
    protected e f13732g;

    /* renamed from: h, reason: collision with root package name */
    protected ArrayList f13733h;

    /* renamed from: i, reason: collision with root package name */
    protected int f13734i;

    /* renamed from: j, reason: collision with root package name */
    protected int f13735j;

    /* renamed from: k, reason: collision with root package name */
    protected float f13736k = 0.0f;

    /* renamed from: l, reason: collision with root package name */
    int f13737l;

    /* renamed from: m, reason: collision with root package name */
    int f13738m;

    /* renamed from: n, reason: collision with root package name */
    int f13739n;

    /* renamed from: o, reason: collision with root package name */
    boolean f13740o;

    /* renamed from: p, reason: collision with root package name */
    private int f13741p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f13742q;

    /* renamed from: r, reason: collision with root package name */
    protected boolean f13743r;

    /* renamed from: s, reason: collision with root package name */
    protected boolean f13744s;

    /* renamed from: t, reason: collision with root package name */
    protected boolean f13745t;

    /* renamed from: u, reason: collision with root package name */
    protected boolean f13746u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f13747v;

    public c(e eVar, int i6, boolean z6) {
        this.f13726a = eVar;
        this.f13741p = i6;
        this.f13742q = z6;
    }

    private void b() {
        int i6 = this.f13741p * 2;
        e eVar = this.f13726a;
        boolean z6 = true;
        this.f13740o = true;
        e eVar2 = eVar;
        boolean z7 = false;
        while (!z7) {
            this.f13734i++;
            e[] eVarArr = eVar.F0;
            int i7 = this.f13741p;
            e eVar3 = null;
            eVarArr[i7] = null;
            eVar.E0[i7] = null;
            if (eVar.V() != 8) {
                this.f13737l++;
                e.b u6 = eVar.u(this.f13741p);
                e.b bVar = e.b.MATCH_CONSTRAINT;
                if (u6 != bVar) {
                    this.f13738m += eVar.E(this.f13741p);
                }
                int f6 = this.f13738m + eVar.W[i6].f();
                this.f13738m = f6;
                int i8 = i6 + 1;
                this.f13738m = f6 + eVar.W[i8].f();
                int f7 = this.f13739n + eVar.W[i6].f();
                this.f13739n = f7;
                this.f13739n = f7 + eVar.W[i8].f();
                if (this.f13727b == null) {
                    this.f13727b = eVar;
                }
                this.f13729d = eVar;
                e.b[] bVarArr = eVar.Z;
                int i9 = this.f13741p;
                if (bVarArr[i9] == bVar) {
                    int i10 = eVar.f13816y[i9];
                    if (i10 == 0 || i10 == 3 || i10 == 2) {
                        this.f13735j++;
                        float f8 = eVar.D0[i9];
                        if (f8 > 0.0f) {
                            this.f13736k += f8;
                        }
                        if (c(eVar, i9)) {
                            if (f8 < 0.0f) {
                                this.f13743r = true;
                            } else {
                                this.f13744s = true;
                            }
                            if (this.f13733h == null) {
                                this.f13733h = new ArrayList();
                            }
                            this.f13733h.add(eVar);
                        }
                        if (this.f13731f == null) {
                            this.f13731f = eVar;
                        }
                        e eVar4 = this.f13732g;
                        if (eVar4 != null) {
                            eVar4.E0[this.f13741p] = eVar;
                        }
                        this.f13732g = eVar;
                    }
                    if (this.f13741p == 0) {
                        if (eVar.f13812w != 0) {
                            this.f13740o = false;
                        } else if (eVar.f13818z != 0 || eVar.A != 0) {
                            this.f13740o = false;
                        }
                    } else if (eVar.f13814x != 0) {
                        this.f13740o = false;
                    } else if (eVar.C != 0 || eVar.D != 0) {
                        this.f13740o = false;
                    }
                    if (eVar.f13775d0 != 0.0f) {
                        this.f13740o = false;
                        this.f13746u = true;
                    }
                }
            }
            if (eVar2 != eVar) {
                eVar2.F0[this.f13741p] = eVar;
            }
            d dVar = eVar.W[i6 + 1].f13753f;
            if (dVar != null) {
                e eVar5 = dVar.f13751d;
                d dVar2 = eVar5.W[i6].f13753f;
                if (dVar2 != null && dVar2.f13751d == eVar) {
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
        e eVar6 = this.f13727b;
        if (eVar6 != null) {
            this.f13738m -= eVar6.W[i6].f();
        }
        e eVar7 = this.f13729d;
        if (eVar7 != null) {
            this.f13738m -= eVar7.W[i6 + 1].f();
        }
        this.f13728c = eVar;
        if (this.f13741p == 0 && this.f13742q) {
            this.f13730e = eVar;
        } else {
            this.f13730e = this.f13726a;
        }
        if (!this.f13744s || !this.f13743r) {
            z6 = false;
        }
        this.f13745t = z6;
    }

    private static boolean c(e eVar, int i6) {
        if (eVar.V() != 8 && eVar.Z[i6] == e.b.MATCH_CONSTRAINT) {
            int i7 = eVar.f13816y[i6];
            if (i7 == 0 || i7 == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void a() {
        if (!this.f13747v) {
            b();
        }
        this.f13747v = true;
    }
}
