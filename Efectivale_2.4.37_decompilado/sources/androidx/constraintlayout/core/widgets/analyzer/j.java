package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Helper;
import androidx.constraintlayout.core.widgets.analyzer.d;
import androidx.constraintlayout.core.widgets.analyzer.n;
import n.d;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class j extends n {

    /* renamed from: k, reason: collision with root package name */
    private static int[] f2040k = new int[2];

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2041a;

        static {
            int[] iArr = new int[n.b.values().length];
            f2041a = iArr;
            try {
                iArr[n.b.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2041a[n.b.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2041a[n.b.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(n.e eVar) {
        super(eVar);
        this.f2075h.f2019e = d.a.LEFT;
        this.f2076i.f2019e = d.a.RIGHT;
        this.f2073f = 0;
    }

    private void q(int[] iArr, int i6, int i7, int i8, int i9, float f6, int i10) {
        int i11 = i7 - i6;
        int i12 = i9 - i8;
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 == 1) {
                    iArr[0] = i11;
                    iArr[1] = (int) ((i11 * f6) + 0.5f);
                    return;
                }
                return;
            }
            iArr[0] = (int) ((i12 * f6) + 0.5f);
            iArr[1] = i12;
            return;
        }
        int i13 = (int) ((i12 * f6) + 0.5f);
        int i14 = (int) ((i11 / f6) + 0.5f);
        if (i13 <= i11) {
            iArr[0] = i13;
            iArr[1] = i12;
        } else if (i14 <= i12) {
            iArr[0] = i11;
            iArr[1] = i14;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x02a5, code lost:
    
        if (r7 != 1) goto L131;
     */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n, androidx.constraintlayout.core.widgets.analyzer.Dependency
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(Dependency dependency) {
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        float f6;
        float v6;
        float f7;
        int i6;
        int i7 = a.f2041a[this.f2077j.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 == 3) {
                    n.e eVar = this.f2069b;
                    n(dependency, eVar.O, eVar.Q, 0);
                    return;
                }
            } else {
                o(dependency);
            }
        } else {
            p(dependency);
        }
        if (!this.f2072e.f2024j && this.f2071d == e.b.MATCH_CONSTRAINT) {
            n.e eVar2 = this.f2069b;
            int i8 = eVar2.f13815w;
            if (i8 != 2) {
                if (i8 == 3) {
                    int i9 = eVar2.f13817x;
                    if (i9 != 0 && i9 != 3) {
                        int w6 = eVar2.w();
                        if (w6 != -1) {
                            if (w6 != 0) {
                                if (w6 != 1) {
                                    i6 = 0;
                                    this.f2072e.d(i6);
                                } else {
                                    n.e eVar3 = this.f2069b;
                                    f6 = eVar3.f13781f.f2072e.f2021g;
                                    v6 = eVar3.v();
                                }
                            } else {
                                f7 = r1.f13781f.f2072e.f2021g / this.f2069b.v();
                                i6 = (int) (f7 + 0.5f);
                                this.f2072e.d(i6);
                            }
                        } else {
                            n.e eVar4 = this.f2069b;
                            f6 = eVar4.f13781f.f2072e.f2021g;
                            v6 = eVar4.v();
                        }
                        f7 = f6 * v6;
                        i6 = (int) (f7 + 0.5f);
                        this.f2072e.d(i6);
                    } else {
                        l lVar = eVar2.f13781f;
                        d dVar = lVar.f2075h;
                        d dVar2 = lVar.f2076i;
                        if (eVar2.O.f13756f != null) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (eVar2.P.f13756f != null) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (eVar2.Q.f13756f != null) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (eVar2.R.f13756f != null) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        int w7 = eVar2.w();
                        if (z6 && z7 && z8 && z9) {
                            float v7 = this.f2069b.v();
                            if (dVar.f2024j && dVar2.f2024j) {
                                d dVar3 = this.f2075h;
                                if (dVar3.f2017c && this.f2076i.f2017c) {
                                    q(f2040k, this.f2075h.f2020f + ((d) dVar3.f2026l.get(0)).f2021g, ((d) this.f2076i.f2026l.get(0)).f2021g - this.f2076i.f2020f, dVar.f2020f + dVar.f2021g, dVar2.f2021g - dVar2.f2020f, v7, w7);
                                    this.f2072e.d(f2040k[0]);
                                    this.f2069b.f13781f.f2072e.d(f2040k[1]);
                                    return;
                                }
                                return;
                            }
                            d dVar4 = this.f2075h;
                            if (dVar4.f2024j) {
                                d dVar5 = this.f2076i;
                                if (dVar5.f2024j) {
                                    if (dVar.f2017c && dVar2.f2017c) {
                                        q(f2040k, dVar4.f2021g + dVar4.f2020f, dVar5.f2021g - dVar5.f2020f, dVar.f2020f + ((d) dVar.f2026l.get(0)).f2021g, ((d) dVar2.f2026l.get(0)).f2021g - dVar2.f2020f, v7, w7);
                                        this.f2072e.d(f2040k[0]);
                                        this.f2069b.f13781f.f2072e.d(f2040k[1]);
                                    } else {
                                        return;
                                    }
                                }
                            }
                            d dVar6 = this.f2075h;
                            if (dVar6.f2017c && this.f2076i.f2017c && dVar.f2017c && dVar2.f2017c) {
                                q(f2040k, this.f2075h.f2020f + ((d) dVar6.f2026l.get(0)).f2021g, ((d) this.f2076i.f2026l.get(0)).f2021g - this.f2076i.f2020f, dVar.f2020f + ((d) dVar.f2026l.get(0)).f2021g, ((d) dVar2.f2026l.get(0)).f2021g - dVar2.f2020f, v7, w7);
                                this.f2072e.d(f2040k[0]);
                                this.f2069b.f13781f.f2072e.d(f2040k[1]);
                            } else {
                                return;
                            }
                        } else if (z6 && z8) {
                            if (this.f2075h.f2017c && this.f2076i.f2017c) {
                                float v8 = this.f2069b.v();
                                int i10 = ((d) this.f2075h.f2026l.get(0)).f2021g + this.f2075h.f2020f;
                                int i11 = ((d) this.f2076i.f2026l.get(0)).f2021g - this.f2076i.f2020f;
                                if (w7 != -1 && w7 != 0) {
                                    if (w7 == 1) {
                                        int g6 = g(i11 - i10, 0);
                                        int i12 = (int) ((g6 / v8) + 0.5f);
                                        int g7 = g(i12, 1);
                                        if (i12 != g7) {
                                            g6 = (int) ((g7 * v8) + 0.5f);
                                        }
                                        this.f2072e.d(g6);
                                        this.f2069b.f13781f.f2072e.d(g7);
                                    }
                                } else {
                                    int g8 = g(i11 - i10, 0);
                                    int i13 = (int) ((g8 * v8) + 0.5f);
                                    int g9 = g(i13, 1);
                                    if (i13 != g9) {
                                        g8 = (int) ((g9 / v8) + 0.5f);
                                    }
                                    this.f2072e.d(g8);
                                    this.f2069b.f13781f.f2072e.d(g9);
                                }
                            } else {
                                return;
                            }
                        } else if (z7 && z9) {
                            if (dVar.f2017c && dVar2.f2017c) {
                                float v9 = this.f2069b.v();
                                int i14 = ((d) dVar.f2026l.get(0)).f2021g + dVar.f2020f;
                                int i15 = ((d) dVar2.f2026l.get(0)).f2021g - dVar2.f2020f;
                                if (w7 != -1) {
                                    if (w7 == 0) {
                                        int g10 = g(i15 - i14, 1);
                                        int i16 = (int) ((g10 * v9) + 0.5f);
                                        int g11 = g(i16, 0);
                                        if (i16 != g11) {
                                            g10 = (int) ((g11 / v9) + 0.5f);
                                        }
                                        this.f2072e.d(g11);
                                        this.f2069b.f13781f.f2072e.d(g10);
                                    }
                                }
                                int g12 = g(i15 - i14, 1);
                                int i17 = (int) ((g12 / v9) + 0.5f);
                                int g13 = g(i17, 0);
                                if (i17 != g13) {
                                    g12 = (int) ((g13 * v9) + 0.5f);
                                }
                                this.f2072e.d(g13);
                                this.f2069b.f13781f.f2072e.d(g12);
                            } else {
                                return;
                            }
                        }
                    }
                }
            } else {
                n.e K = eVar2.K();
                if (K != null) {
                    if (K.f13779e.f2072e.f2024j) {
                        this.f2072e.d((int) ((r1.f2021g * this.f2069b.B) + 0.5f));
                    }
                }
            }
        }
        d dVar7 = this.f2075h;
        if (dVar7.f2017c) {
            d dVar8 = this.f2076i;
            if (dVar8.f2017c) {
                if (!dVar7.f2024j || !dVar8.f2024j || !this.f2072e.f2024j) {
                    if (!this.f2072e.f2024j && this.f2071d == e.b.MATCH_CONSTRAINT) {
                        n.e eVar5 = this.f2069b;
                        if (eVar5.f13815w == 0 && !eVar5.i0()) {
                            d dVar9 = (d) this.f2075h.f2026l.get(0);
                            d dVar10 = (d) this.f2076i.f2026l.get(0);
                            int i18 = dVar9.f2021g;
                            d dVar11 = this.f2075h;
                            int i19 = i18 + dVar11.f2020f;
                            int i20 = dVar10.f2021g + this.f2076i.f2020f;
                            dVar11.d(i19);
                            this.f2076i.d(i20);
                            this.f2072e.d(i20 - i19);
                            return;
                        }
                    }
                    if (!this.f2072e.f2024j && this.f2071d == e.b.MATCH_CONSTRAINT && this.f2068a == 1 && this.f2075h.f2026l.size() > 0 && this.f2076i.f2026l.size() > 0) {
                        d dVar12 = (d) this.f2075h.f2026l.get(0);
                        int min = Math.min((((d) this.f2076i.f2026l.get(0)).f2021g + this.f2076i.f2020f) - (dVar12.f2021g + this.f2075h.f2020f), this.f2072e.f2036m);
                        n.e eVar6 = this.f2069b;
                        int i21 = eVar6.A;
                        int max = Math.max(eVar6.f13821z, min);
                        if (i21 > 0) {
                            max = Math.min(i21, max);
                        }
                        this.f2072e.d(max);
                    }
                    if (this.f2072e.f2024j) {
                        d dVar13 = (d) this.f2075h.f2026l.get(0);
                        d dVar14 = (d) this.f2076i.f2026l.get(0);
                        int i22 = dVar13.f2021g + this.f2075h.f2020f;
                        int i23 = dVar14.f2021g + this.f2076i.f2020f;
                        float y6 = this.f2069b.y();
                        if (dVar13 == dVar14) {
                            i22 = dVar13.f2021g;
                            i23 = dVar14.f2021g;
                            y6 = 0.5f;
                        }
                        this.f2075h.d((int) (i22 + 0.5f + (((i23 - i22) - this.f2072e.f2021g) * y6)));
                        this.f2076i.d(this.f2075h.f2021g + this.f2072e.f2021g);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    void d() {
        n.e K;
        n.e K2;
        n.e eVar = this.f2069b;
        if (eVar.f13771a) {
            this.f2072e.d(eVar.W());
        }
        if (!this.f2072e.f2024j) {
            e.b A = this.f2069b.A();
            this.f2071d = A;
            if (A != e.b.MATCH_CONSTRAINT) {
                e.b bVar = e.b.MATCH_PARENT;
                if (A == bVar && (K2 = this.f2069b.K()) != null && (K2.A() == e.b.FIXED || K2.A() == bVar)) {
                    int W = (K2.W() - this.f2069b.O.f()) - this.f2069b.Q.f();
                    b(this.f2075h, K2.f13779e.f2075h, this.f2069b.O.f());
                    b(this.f2076i, K2.f13779e.f2076i, -this.f2069b.Q.f());
                    this.f2072e.d(W);
                    return;
                }
                if (this.f2071d == e.b.FIXED) {
                    this.f2072e.d(this.f2069b.W());
                }
            }
        } else {
            e.b bVar2 = this.f2071d;
            e.b bVar3 = e.b.MATCH_PARENT;
            if (bVar2 == bVar3 && (K = this.f2069b.K()) != null && (K.A() == e.b.FIXED || K.A() == bVar3)) {
                b(this.f2075h, K.f13779e.f2075h, this.f2069b.O.f());
                b(this.f2076i, K.f13779e.f2076i, -this.f2069b.Q.f());
                return;
            }
        }
        e eVar2 = this.f2072e;
        if (eVar2.f2024j) {
            n.e eVar3 = this.f2069b;
            if (eVar3.f13771a) {
                n.d[] dVarArr = eVar3.W;
                n.d dVar = dVarArr[0];
                n.d dVar2 = dVar.f13756f;
                if (dVar2 != null && dVarArr[1].f13756f != null) {
                    if (eVar3.i0()) {
                        this.f2075h.f2020f = this.f2069b.W[0].f();
                        this.f2076i.f2020f = -this.f2069b.W[1].f();
                        return;
                    }
                    d h6 = h(this.f2069b.W[0]);
                    if (h6 != null) {
                        b(this.f2075h, h6, this.f2069b.W[0].f());
                    }
                    d h7 = h(this.f2069b.W[1]);
                    if (h7 != null) {
                        b(this.f2076i, h7, -this.f2069b.W[1].f());
                    }
                    this.f2075h.f2016b = true;
                    this.f2076i.f2016b = true;
                    return;
                }
                if (dVar2 != null) {
                    d h8 = h(dVar);
                    if (h8 != null) {
                        b(this.f2075h, h8, this.f2069b.W[0].f());
                        b(this.f2076i, this.f2075h, this.f2072e.f2021g);
                        return;
                    }
                    return;
                }
                n.d dVar3 = dVarArr[1];
                if (dVar3.f13756f != null) {
                    d h9 = h(dVar3);
                    if (h9 != null) {
                        b(this.f2076i, h9, -this.f2069b.W[1].f());
                        b(this.f2075h, this.f2076i, -this.f2072e.f2021g);
                        return;
                    }
                    return;
                }
                if (!(eVar3 instanceof Helper) && eVar3.K() != null && this.f2069b.o(d.b.CENTER).f13756f == null) {
                    b(this.f2075h, this.f2069b.K().f13779e.f2075h, this.f2069b.X());
                    b(this.f2076i, this.f2075h, this.f2072e.f2021g);
                    return;
                }
                return;
            }
        }
        if (this.f2071d == e.b.MATCH_CONSTRAINT) {
            n.e eVar4 = this.f2069b;
            int i6 = eVar4.f13815w;
            if (i6 != 2) {
                if (i6 == 3) {
                    if (eVar4.f13817x == 3) {
                        this.f2075h.f2015a = this;
                        this.f2076i.f2015a = this;
                        l lVar = eVar4.f13781f;
                        lVar.f2075h.f2015a = this;
                        lVar.f2076i.f2015a = this;
                        eVar2.f2015a = this;
                        if (eVar4.k0()) {
                            this.f2072e.f2026l.add(this.f2069b.f13781f.f2072e);
                            this.f2069b.f13781f.f2072e.f2025k.add(this.f2072e);
                            l lVar2 = this.f2069b.f13781f;
                            lVar2.f2072e.f2015a = this;
                            this.f2072e.f2026l.add(lVar2.f2075h);
                            this.f2072e.f2026l.add(this.f2069b.f13781f.f2076i);
                            this.f2069b.f13781f.f2075h.f2025k.add(this.f2072e);
                            this.f2069b.f13781f.f2076i.f2025k.add(this.f2072e);
                        } else if (this.f2069b.i0()) {
                            this.f2069b.f13781f.f2072e.f2026l.add(this.f2072e);
                            this.f2072e.f2025k.add(this.f2069b.f13781f.f2072e);
                        } else {
                            this.f2069b.f13781f.f2072e.f2026l.add(this.f2072e);
                        }
                    } else {
                        e eVar5 = eVar4.f13781f.f2072e;
                        eVar2.f2026l.add(eVar5);
                        eVar5.f2025k.add(this.f2072e);
                        this.f2069b.f13781f.f2075h.f2025k.add(this.f2072e);
                        this.f2069b.f13781f.f2076i.f2025k.add(this.f2072e);
                        e eVar6 = this.f2072e;
                        eVar6.f2016b = true;
                        eVar6.f2025k.add(this.f2075h);
                        this.f2072e.f2025k.add(this.f2076i);
                        this.f2075h.f2026l.add(this.f2072e);
                        this.f2076i.f2026l.add(this.f2072e);
                    }
                }
            } else {
                n.e K3 = eVar4.K();
                if (K3 != null) {
                    e eVar7 = K3.f13781f.f2072e;
                    this.f2072e.f2026l.add(eVar7);
                    eVar7.f2025k.add(this.f2072e);
                    e eVar8 = this.f2072e;
                    eVar8.f2016b = true;
                    eVar8.f2025k.add(this.f2075h);
                    this.f2072e.f2025k.add(this.f2076i);
                }
            }
        }
        n.e eVar9 = this.f2069b;
        n.d[] dVarArr2 = eVar9.W;
        n.d dVar4 = dVarArr2[0];
        n.d dVar5 = dVar4.f13756f;
        if (dVar5 != null && dVarArr2[1].f13756f != null) {
            if (eVar9.i0()) {
                this.f2075h.f2020f = this.f2069b.W[0].f();
                this.f2076i.f2020f = -this.f2069b.W[1].f();
                return;
            }
            d h10 = h(this.f2069b.W[0]);
            d h11 = h(this.f2069b.W[1]);
            if (h10 != null) {
                h10.b(this);
            }
            if (h11 != null) {
                h11.b(this);
            }
            this.f2077j = n.b.CENTER;
            return;
        }
        if (dVar5 != null) {
            d h12 = h(dVar4);
            if (h12 != null) {
                b(this.f2075h, h12, this.f2069b.W[0].f());
                c(this.f2076i, this.f2075h, 1, this.f2072e);
                return;
            }
            return;
        }
        n.d dVar6 = dVarArr2[1];
        if (dVar6.f13756f != null) {
            d h13 = h(dVar6);
            if (h13 != null) {
                b(this.f2076i, h13, -this.f2069b.W[1].f());
                c(this.f2075h, this.f2076i, -1, this.f2072e);
                return;
            }
            return;
        }
        if (!(eVar9 instanceof Helper) && eVar9.K() != null) {
            b(this.f2075h, this.f2069b.K().f13779e.f2075h, this.f2069b.X());
            c(this.f2076i, this.f2075h, 1, this.f2072e);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void e() {
        d dVar = this.f2075h;
        if (dVar.f2024j) {
            this.f2069b.m1(dVar.f2021g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void f() {
        this.f2070c = null;
        this.f2075h.c();
        this.f2076i.c();
        this.f2072e.c();
        this.f2074g = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    boolean m() {
        if (this.f2071d != e.b.MATCH_CONSTRAINT || this.f2069b.f13815w == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        this.f2074g = false;
        this.f2075h.c();
        this.f2075h.f2024j = false;
        this.f2076i.c();
        this.f2076i.f2024j = false;
        this.f2072e.f2024j = false;
    }

    public String toString() {
        return "HorizontalRun " + this.f2069b.t();
    }
}
