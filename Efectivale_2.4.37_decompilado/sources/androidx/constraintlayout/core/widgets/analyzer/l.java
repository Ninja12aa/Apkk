package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.analyzer.d;
import androidx.constraintlayout.core.widgets.analyzer.n;
import n.d;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class l extends n {

    /* renamed from: k, reason: collision with root package name */
    public d f2050k;

    /* renamed from: l, reason: collision with root package name */
    e f2051l;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2052a;

        static {
            int[] iArr = new int[n.b.values().length];
            f2052a = iArr;
            try {
                iArr[n.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2052a[n.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2052a[n.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public l(n.e eVar) {
        super(eVar);
        d dVar = new d(this);
        this.f2050k = dVar;
        this.f2051l = null;
        this.f2075h.f2019e = d.a.TOP;
        this.f2076i.f2019e = d.a.BOTTOM;
        dVar.f2019e = d.a.BASELINE;
        this.f2073f = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n, androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void a(Dependency dependency) {
        float f6;
        float v6;
        float f7;
        int i6;
        int i7 = a.f2052a[this.f2077j.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    n.e eVar = this.f2069b;
                    n(dependency, eVar.P, eVar.R, 1);
                    return;
                }
            } else {
                o(dependency);
            }
        } else {
            p(dependency);
        }
        e eVar2 = this.f2072e;
        if (eVar2.f2017c && !eVar2.f2024j && this.f2071d == e.b.MATCH_CONSTRAINT) {
            n.e eVar3 = this.f2069b;
            int i8 = eVar3.f13817x;
            if (i8 != 2) {
                if (i8 == 3 && eVar3.f13779e.f2072e.f2024j) {
                    int w6 = eVar3.w();
                    if (w6 != -1) {
                        if (w6 != 0) {
                            if (w6 != 1) {
                                i6 = 0;
                                this.f2072e.d(i6);
                            } else {
                                n.e eVar4 = this.f2069b;
                                f6 = eVar4.f13779e.f2072e.f2021g;
                                v6 = eVar4.v();
                            }
                        } else {
                            f7 = r7.f13779e.f2072e.f2021g * this.f2069b.v();
                            i6 = (int) (f7 + 0.5f);
                            this.f2072e.d(i6);
                        }
                    } else {
                        n.e eVar5 = this.f2069b;
                        f6 = eVar5.f13779e.f2072e.f2021g;
                        v6 = eVar5.v();
                    }
                    f7 = f6 / v6;
                    i6 = (int) (f7 + 0.5f);
                    this.f2072e.d(i6);
                }
            } else {
                n.e K = eVar3.K();
                if (K != null) {
                    if (K.f13781f.f2072e.f2024j) {
                        this.f2072e.d((int) ((r7.f2021g * this.f2069b.E) + 0.5f));
                    }
                }
            }
        }
        d dVar = this.f2075h;
        if (dVar.f2017c) {
            d dVar2 = this.f2076i;
            if (dVar2.f2017c) {
                if (!dVar.f2024j || !dVar2.f2024j || !this.f2072e.f2024j) {
                    if (!this.f2072e.f2024j && this.f2071d == e.b.MATCH_CONSTRAINT) {
                        n.e eVar6 = this.f2069b;
                        if (eVar6.f13815w == 0 && !eVar6.k0()) {
                            d dVar3 = (d) this.f2075h.f2026l.get(0);
                            d dVar4 = (d) this.f2076i.f2026l.get(0);
                            int i9 = dVar3.f2021g;
                            d dVar5 = this.f2075h;
                            int i10 = i9 + dVar5.f2020f;
                            int i11 = dVar4.f2021g + this.f2076i.f2020f;
                            dVar5.d(i10);
                            this.f2076i.d(i11);
                            this.f2072e.d(i11 - i10);
                            return;
                        }
                    }
                    if (!this.f2072e.f2024j && this.f2071d == e.b.MATCH_CONSTRAINT && this.f2068a == 1 && this.f2075h.f2026l.size() > 0 && this.f2076i.f2026l.size() > 0) {
                        d dVar6 = (d) this.f2075h.f2026l.get(0);
                        int i12 = (((d) this.f2076i.f2026l.get(0)).f2021g + this.f2076i.f2020f) - (dVar6.f2021g + this.f2075h.f2020f);
                        e eVar7 = this.f2072e;
                        int i13 = eVar7.f2036m;
                        if (i12 < i13) {
                            eVar7.d(i12);
                        } else {
                            eVar7.d(i13);
                        }
                    }
                    if (this.f2072e.f2024j && this.f2075h.f2026l.size() > 0 && this.f2076i.f2026l.size() > 0) {
                        d dVar7 = (d) this.f2075h.f2026l.get(0);
                        d dVar8 = (d) this.f2076i.f2026l.get(0);
                        int i14 = dVar7.f2021g + this.f2075h.f2020f;
                        int i15 = dVar8.f2021g + this.f2076i.f2020f;
                        float R = this.f2069b.R();
                        if (dVar7 == dVar8) {
                            i14 = dVar7.f2021g;
                            i15 = dVar8.f2021g;
                            R = 0.5f;
                        }
                        this.f2075h.d((int) (i14 + 0.5f + (((i15 - i14) - this.f2072e.f2021g) * R)));
                        this.f2076i.d(this.f2075h.f2021g + this.f2072e.f2021g);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void d() {
        n.e K;
        n.e K2;
        n.e eVar = this.f2069b;
        if (eVar.f13771a) {
            this.f2072e.d(eVar.x());
        }
        if (!this.f2072e.f2024j) {
            this.f2071d = this.f2069b.T();
            if (this.f2069b.Z()) {
                this.f2051l = new androidx.constraintlayout.core.widgets.analyzer.a(this);
            }
            e.b bVar = this.f2071d;
            if (bVar != e.b.MATCH_CONSTRAINT) {
                if (bVar == e.b.MATCH_PARENT && (K2 = this.f2069b.K()) != null && K2.T() == e.b.FIXED) {
                    int x6 = (K2.x() - this.f2069b.P.f()) - this.f2069b.R.f();
                    b(this.f2075h, K2.f13781f.f2075h, this.f2069b.P.f());
                    b(this.f2076i, K2.f13781f.f2076i, -this.f2069b.R.f());
                    this.f2072e.d(x6);
                    return;
                }
                if (this.f2071d == e.b.FIXED) {
                    this.f2072e.d(this.f2069b.x());
                }
            }
        } else if (this.f2071d == e.b.MATCH_PARENT && (K = this.f2069b.K()) != null && K.T() == e.b.FIXED) {
            b(this.f2075h, K.f13781f.f2075h, this.f2069b.P.f());
            b(this.f2076i, K.f13781f.f2076i, -this.f2069b.R.f());
            return;
        }
        e eVar2 = this.f2072e;
        boolean z6 = eVar2.f2024j;
        if (z6) {
            n.e eVar3 = this.f2069b;
            if (eVar3.f13771a) {
                n.d[] dVarArr = eVar3.W;
                n.d dVar = dVarArr[2];
                n.d dVar2 = dVar.f13756f;
                if (dVar2 != null && dVarArr[3].f13756f != null) {
                    if (eVar3.k0()) {
                        this.f2075h.f2020f = this.f2069b.W[2].f();
                        this.f2076i.f2020f = -this.f2069b.W[3].f();
                    } else {
                        d h6 = h(this.f2069b.W[2]);
                        if (h6 != null) {
                            b(this.f2075h, h6, this.f2069b.W[2].f());
                        }
                        d h7 = h(this.f2069b.W[3]);
                        if (h7 != null) {
                            b(this.f2076i, h7, -this.f2069b.W[3].f());
                        }
                        this.f2075h.f2016b = true;
                        this.f2076i.f2016b = true;
                    }
                    if (this.f2069b.Z()) {
                        b(this.f2050k, this.f2075h, this.f2069b.p());
                        return;
                    }
                    return;
                }
                if (dVar2 != null) {
                    d h8 = h(dVar);
                    if (h8 != null) {
                        b(this.f2075h, h8, this.f2069b.W[2].f());
                        b(this.f2076i, this.f2075h, this.f2072e.f2021g);
                        if (this.f2069b.Z()) {
                            b(this.f2050k, this.f2075h, this.f2069b.p());
                            return;
                        }
                        return;
                    }
                    return;
                }
                n.d dVar3 = dVarArr[3];
                if (dVar3.f13756f != null) {
                    d h9 = h(dVar3);
                    if (h9 != null) {
                        b(this.f2076i, h9, -this.f2069b.W[3].f());
                        b(this.f2075h, this.f2076i, -this.f2072e.f2021g);
                    }
                    if (this.f2069b.Z()) {
                        b(this.f2050k, this.f2075h, this.f2069b.p());
                        return;
                    }
                    return;
                }
                n.d dVar4 = dVarArr[4];
                if (dVar4.f13756f != null) {
                    d h10 = h(dVar4);
                    if (h10 != null) {
                        b(this.f2050k, h10, 0);
                        b(this.f2075h, this.f2050k, -this.f2069b.p());
                        b(this.f2076i, this.f2075h, this.f2072e.f2021g);
                        return;
                    }
                    return;
                }
                if (!(eVar3 instanceof Helper) && eVar3.K() != null && this.f2069b.o(d.b.CENTER).f13756f == null) {
                    b(this.f2075h, this.f2069b.K().f13781f.f2075h, this.f2069b.Y());
                    b(this.f2076i, this.f2075h, this.f2072e.f2021g);
                    if (this.f2069b.Z()) {
                        b(this.f2050k, this.f2075h, this.f2069b.p());
                        return;
                    }
                    return;
                }
                return;
            }
        }
        if (!z6 && this.f2071d == e.b.MATCH_CONSTRAINT) {
            n.e eVar4 = this.f2069b;
            int i6 = eVar4.f13817x;
            if (i6 != 2) {
                if (i6 == 3 && !eVar4.k0()) {
                    n.e eVar5 = this.f2069b;
                    if (eVar5.f13815w != 3) {
                        e eVar6 = eVar5.f13779e.f2072e;
                        this.f2072e.f2026l.add(eVar6);
                        eVar6.f2025k.add(this.f2072e);
                        e eVar7 = this.f2072e;
                        eVar7.f2016b = true;
                        eVar7.f2025k.add(this.f2075h);
                        this.f2072e.f2025k.add(this.f2076i);
                    }
                }
            } else {
                n.e K3 = eVar4.K();
                if (K3 != null) {
                    e eVar8 = K3.f13781f.f2072e;
                    this.f2072e.f2026l.add(eVar8);
                    eVar8.f2025k.add(this.f2072e);
                    e eVar9 = this.f2072e;
                    eVar9.f2016b = true;
                    eVar9.f2025k.add(this.f2075h);
                    this.f2072e.f2025k.add(this.f2076i);
                }
            }
        } else {
            eVar2.b(this);
        }
        n.e eVar10 = this.f2069b;
        n.d[] dVarArr2 = eVar10.W;
        n.d dVar5 = dVarArr2[2];
        n.d dVar6 = dVar5.f13756f;
        if (dVar6 != null && dVarArr2[3].f13756f != null) {
            if (eVar10.k0()) {
                this.f2075h.f2020f = this.f2069b.W[2].f();
                this.f2076i.f2020f = -this.f2069b.W[3].f();
            } else {
                d h11 = h(this.f2069b.W[2]);
                d h12 = h(this.f2069b.W[3]);
                if (h11 != null) {
                    h11.b(this);
                }
                if (h12 != null) {
                    h12.b(this);
                }
                this.f2077j = n.b.CENTER;
            }
            if (this.f2069b.Z()) {
                c(this.f2050k, this.f2075h, 1, this.f2051l);
            }
        } else if (dVar6 != null) {
            d h13 = h(dVar5);
            if (h13 != null) {
                b(this.f2075h, h13, this.f2069b.W[2].f());
                c(this.f2076i, this.f2075h, 1, this.f2072e);
                if (this.f2069b.Z()) {
                    c(this.f2050k, this.f2075h, 1, this.f2051l);
                }
                e.b bVar2 = this.f2071d;
                e.b bVar3 = e.b.MATCH_CONSTRAINT;
                if (bVar2 == bVar3 && this.f2069b.v() > 0.0f) {
                    j jVar = this.f2069b.f13779e;
                    if (jVar.f2071d == bVar3) {
                        jVar.f2072e.f2025k.add(this.f2072e);
                        this.f2072e.f2026l.add(this.f2069b.f13779e.f2072e);
                        this.f2072e.f2015a = this;
                    }
                }
            }
        } else {
            n.d dVar7 = dVarArr2[3];
            if (dVar7.f13756f != null) {
                d h14 = h(dVar7);
                if (h14 != null) {
                    b(this.f2076i, h14, -this.f2069b.W[3].f());
                    c(this.f2075h, this.f2076i, -1, this.f2072e);
                    if (this.f2069b.Z()) {
                        c(this.f2050k, this.f2075h, 1, this.f2051l);
                    }
                }
            } else {
                n.d dVar8 = dVarArr2[4];
                if (dVar8.f13756f != null) {
                    d h15 = h(dVar8);
                    if (h15 != null) {
                        b(this.f2050k, h15, 0);
                        c(this.f2075h, this.f2050k, -1, this.f2051l);
                        c(this.f2076i, this.f2075h, 1, this.f2072e);
                    }
                } else if (!(eVar10 instanceof Helper) && eVar10.K() != null) {
                    b(this.f2075h, this.f2069b.K().f13781f.f2075h, this.f2069b.Y());
                    c(this.f2076i, this.f2075h, 1, this.f2072e);
                    if (this.f2069b.Z()) {
                        c(this.f2050k, this.f2075h, 1, this.f2051l);
                    }
                    e.b bVar4 = this.f2071d;
                    e.b bVar5 = e.b.MATCH_CONSTRAINT;
                    if (bVar4 == bVar5 && this.f2069b.v() > 0.0f) {
                        j jVar2 = this.f2069b.f13779e;
                        if (jVar2.f2071d == bVar5) {
                            jVar2.f2072e.f2025k.add(this.f2072e);
                            this.f2072e.f2026l.add(this.f2069b.f13779e.f2072e);
                            this.f2072e.f2015a = this;
                        }
                    }
                }
            }
        }
        if (this.f2072e.f2026l.size() == 0) {
            this.f2072e.f2017c = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void e() {
        d dVar = this.f2075h;
        if (dVar.f2024j) {
            this.f2069b.n1(dVar.f2021g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void f() {
        this.f2070c = null;
        this.f2075h.c();
        this.f2076i.c();
        this.f2050k.c();
        this.f2072e.c();
        this.f2074g = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public boolean m() {
        if (this.f2071d != e.b.MATCH_CONSTRAINT || this.f2069b.f13817x == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q() {
        this.f2074g = false;
        this.f2075h.c();
        this.f2075h.f2024j = false;
        this.f2076i.c();
        this.f2076i.f2024j = false;
        this.f2050k.c();
        this.f2050k.f2024j = false;
        this.f2072e.f2024j = false;
    }

    public String toString() {
        return "VerticalRun " + this.f2069b.t();
    }
}
