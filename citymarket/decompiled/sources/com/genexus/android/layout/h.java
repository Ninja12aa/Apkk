package com.genexus.android.layout;

/* loaded from: classes.dex */
public final class h implements k3.s {

    /* renamed from: e, reason: collision with root package name */
    public static final a f7700e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private boolean f7701a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7702b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f7703c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f7704d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        public final boolean a(k3.v vVar) {
            aa.g gVar = null;
            if ((vVar != null ? vVar.r() : null) == null) {
                return false;
            }
            h hVar = new h(gVar);
            vVar.r().L(hVar);
            return hVar.d();
        }

        public final boolean b(k3.w wVar) {
            if (wVar == null) {
                return false;
            }
            h hVar = new h(null);
            wVar.L(hVar);
            return hVar.e();
        }
    }

    private h() {
    }

    public /* synthetic */ h(aa.g gVar) {
        this();
    }

    private final boolean f(k3.w wVar) {
        if (ha.q.n(wVar.getType(), "Grid", true)) {
            aa.k.d(wVar, "null cannot be cast to non-null type com.genexus.android.core.base.metadata.layout.GridDefinition");
            k3.n nVar = (k3.n) wVar;
            j5.w e10 = nVar.W0() != null ? j5.v.e(nVar.W0().N0()) : null;
            if (e10 != null) {
                if (e10.f29707d && (!nVar.w1() || !e10.f29708e)) {
                    return true;
                }
            } else if (!nVar.w1()) {
                return true;
            }
        }
        return false;
    }

    private final boolean g(k3.w wVar) {
        return ha.q.n(wVar.getType(), "Component", true) ? !wVar.w1() : ha.q.n(wVar.getType(), "OneContent", true);
    }

    private final boolean h(k3.w wVar) {
        String N0;
        if (!ha.q.n(wVar.getType(), "Data", true)) {
            return ha.q.n(wVar.getType(), "AllContent", true);
        }
        k3.m W0 = wVar.W0();
        if (W0 != null && (N0 = W0.N0()) != null) {
            j5.w e10 = j5.v.e(N0);
            Boolean valueOf = e10 != null ? Boolean.valueOf(e10.f29707d) : null;
            if (valueOf != null) {
                return valueOf.booleanValue();
            }
        }
        return false;
    }

    private final boolean i(k3.w wVar) {
        return ha.q.n(wVar.getType(), "Data", true) && aa.k.a(wVar.X0(), "WebView") && !wVar.w1() && !wVar.C1();
    }

    @Override // k3.s
    public void a(k3.w wVar) {
        aa.k.f(wVar, "visitable");
    }

    @Override // k3.s
    public void b(k3.w wVar) {
        aa.k.f(wVar, "visitable");
    }

    @Override // k3.s
    public void c(k3.w wVar) {
        aa.k.f(wVar, "visitable");
        if (f(wVar)) {
            this.f7701a = true;
            this.f7702b = true;
        }
        if (h(wVar)) {
            this.f7702b = true;
        }
        if (g(wVar)) {
            this.f7703c = true;
        }
        if (i(wVar)) {
            this.f7704d = true;
        }
    }

    public final boolean d() {
        return this.f7701a || this.f7702b || this.f7703c || this.f7704d;
    }

    public final boolean e() {
        return this.f7702b;
    }
}
