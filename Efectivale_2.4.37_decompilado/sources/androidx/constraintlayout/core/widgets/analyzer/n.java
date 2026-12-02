package androidx.constraintlayout.core.widgets.analyzer;

import n.d;
import n.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class n implements Dependency {

    /* renamed from: a, reason: collision with root package name */
    public int f2068a;

    /* renamed from: b, reason: collision with root package name */
    n.e f2069b;

    /* renamed from: c, reason: collision with root package name */
    k f2070c;

    /* renamed from: d, reason: collision with root package name */
    protected e.b f2071d;

    /* renamed from: e, reason: collision with root package name */
    e f2072e = new e(this);

    /* renamed from: f, reason: collision with root package name */
    public int f2073f = 0;

    /* renamed from: g, reason: collision with root package name */
    boolean f2074g = false;

    /* renamed from: h, reason: collision with root package name */
    public d f2075h = new d(this);

    /* renamed from: i, reason: collision with root package name */
    public d f2076i = new d(this);

    /* renamed from: j, reason: collision with root package name */
    protected b f2077j = b.NONE;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2078a;

        static {
            int[] iArr = new int[d.b.values().length];
            f2078a = iArr;
            try {
                iArr[d.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2078a[d.b.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2078a[d.b.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2078a[d.b.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2078a[d.b.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    enum b {
        NONE,
        START,
        END,
        CENTER
    }

    public n(n.e eVar) {
        this.f2069b = eVar;
    }

    private void l(int i6, int i7) {
        n nVar;
        float f6;
        int i8;
        int i9 = this.f2068a;
        if (i9 != 0) {
            if (i9 != 1) {
                if (i9 != 2) {
                    if (i9 == 3) {
                        n.e eVar = this.f2069b;
                        n nVar2 = eVar.f13779e;
                        e.b bVar = nVar2.f2071d;
                        e.b bVar2 = e.b.MATCH_CONSTRAINT;
                        if (bVar == bVar2 && nVar2.f2068a == 3) {
                            l lVar = eVar.f13781f;
                            if (lVar.f2071d == bVar2 && lVar.f2068a == 3) {
                                return;
                            }
                        }
                        if (i6 == 0) {
                            nVar2 = eVar.f13781f;
                        }
                        if (nVar2.f2072e.f2024j) {
                            float v6 = eVar.v();
                            if (i6 == 1) {
                                i8 = (int) ((nVar2.f2072e.f2021g / v6) + 0.5f);
                            } else {
                                i8 = (int) ((v6 * nVar2.f2072e.f2021g) + 0.5f);
                            }
                            this.f2072e.d(i8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                n.e K = this.f2069b.K();
                if (K != null) {
                    if (i6 == 0) {
                        nVar = K.f13779e;
                    } else {
                        nVar = K.f13781f;
                    }
                    if (nVar.f2072e.f2024j) {
                        n.e eVar2 = this.f2069b;
                        if (i6 == 0) {
                            f6 = eVar2.B;
                        } else {
                            f6 = eVar2.E;
                        }
                        this.f2072e.d(g((int) ((r9.f2021g * f6) + 0.5f), i6));
                        return;
                    }
                    return;
                }
                return;
            }
            this.f2072e.d(Math.min(g(this.f2072e.f2036m, i6), i7));
            return;
        }
        this.f2072e.d(g(i7, i6));
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public abstract void a(Dependency dependency);

    /* JADX INFO: Access modifiers changed from: protected */
    public final void b(d dVar, d dVar2, int i6) {
        dVar.f2026l.add(dVar2);
        dVar.f2020f = i6;
        dVar2.f2025k.add(dVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void c(d dVar, d dVar2, int i6, e eVar) {
        dVar.f2026l.add(dVar2);
        dVar.f2026l.add(this.f2072e);
        dVar.f2022h = i6;
        dVar.f2023i = eVar;
        dVar2.f2025k.add(dVar);
        eVar.f2025k.add(dVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void d();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void e();

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract void f();

    /* JADX INFO: Access modifiers changed from: protected */
    public final int g(int i6, int i7) {
        if (i7 == 0) {
            n.e eVar = this.f2069b;
            int i8 = eVar.A;
            int max = Math.max(eVar.f13821z, i6);
            if (i8 > 0) {
                max = Math.min(i8, i6);
            }
            if (max != i6) {
                return max;
            }
        } else {
            n.e eVar2 = this.f2069b;
            int i9 = eVar2.D;
            int max2 = Math.max(eVar2.C, i6);
            if (i9 > 0) {
                max2 = Math.min(i9, i6);
            }
            if (max2 != i6) {
                return max2;
            }
        }
        return i6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final d h(n.d dVar) {
        n.d dVar2 = dVar.f13756f;
        if (dVar2 == null) {
            return null;
        }
        n.e eVar = dVar2.f13754d;
        int i6 = a.f2078a[dVar2.f13755e.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 != 4) {
                        if (i6 != 5) {
                            return null;
                        }
                        return eVar.f13781f.f2076i;
                    }
                    return eVar.f13781f.f2050k;
                }
                return eVar.f13781f.f2075h;
            }
            return eVar.f13779e.f2076i;
        }
        return eVar.f13779e.f2075h;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final d i(n.d dVar, int i6) {
        n nVar;
        n.d dVar2 = dVar.f13756f;
        if (dVar2 == null) {
            return null;
        }
        n.e eVar = dVar2.f13754d;
        if (i6 == 0) {
            nVar = eVar.f13779e;
        } else {
            nVar = eVar.f13781f;
        }
        int i7 = a.f2078a[dVar2.f13755e.ordinal()];
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 5) {
                        return null;
                    }
                }
            }
            return nVar.f2076i;
        }
        return nVar.f2075h;
    }

    public long j() {
        if (this.f2072e.f2024j) {
            return r0.f2021g;
        }
        return 0L;
    }

    public boolean k() {
        return this.f2074g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public abstract boolean m();

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(Dependency dependency, n.d dVar, n.d dVar2, int i6) {
        float R;
        d h6 = h(dVar);
        d h7 = h(dVar2);
        if (h6.f2024j && h7.f2024j) {
            int f6 = h6.f2021g + dVar.f();
            int f7 = h7.f2021g - dVar2.f();
            int i7 = f7 - f6;
            if (!this.f2072e.f2024j && this.f2071d == e.b.MATCH_CONSTRAINT) {
                l(i6, i7);
            }
            e eVar = this.f2072e;
            if (eVar.f2024j) {
                if (eVar.f2021g == i7) {
                    this.f2075h.d(f6);
                    this.f2076i.d(f7);
                    return;
                }
                n.e eVar2 = this.f2069b;
                if (i6 == 0) {
                    R = eVar2.y();
                } else {
                    R = eVar2.R();
                }
                if (h6 == h7) {
                    f6 = h6.f2021g;
                    f7 = h7.f2021g;
                    R = 0.5f;
                }
                this.f2075h.d((int) (f6 + 0.5f + (((f7 - f6) - this.f2072e.f2021g) * R)));
                this.f2076i.d(this.f2075h.f2021g + this.f2072e.f2021g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void o(Dependency dependency) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(Dependency dependency) {
    }
}
