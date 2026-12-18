package androidx.constraintlayout.core.widgets.analyzer;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class h extends n {
    public h(n.e eVar) {
        super(eVar);
        eVar.f13776e.f();
        eVar.f13778f.f();
        this.f2073f = ((n.h) eVar).s1();
    }

    private void q(d dVar) {
        this.f2075h.f2025k.add(dVar);
        dVar.f2026l.add(this.f2075h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n, androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void a(Dependency dependency) {
        d dVar = this.f2075h;
        if (!dVar.f2017c || dVar.f2024j) {
            return;
        }
        this.f2075h.d((int) ((((d) dVar.f2026l.get(0)).f2021g * ((n.h) this.f2069b).v1()) + 0.5f));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void d() {
        n.h hVar = (n.h) this.f2069b;
        int t12 = hVar.t1();
        int u12 = hVar.u1();
        hVar.v1();
        if (hVar.s1() == 1) {
            if (t12 != -1) {
                this.f2075h.f2026l.add(this.f2069b.f13769a0.f13776e.f2075h);
                this.f2069b.f13769a0.f13776e.f2075h.f2025k.add(this.f2075h);
                this.f2075h.f2020f = t12;
            } else if (u12 != -1) {
                this.f2075h.f2026l.add(this.f2069b.f13769a0.f13776e.f2076i);
                this.f2069b.f13769a0.f13776e.f2076i.f2025k.add(this.f2075h);
                this.f2075h.f2020f = -u12;
            } else {
                d dVar = this.f2075h;
                dVar.f2016b = true;
                dVar.f2026l.add(this.f2069b.f13769a0.f13776e.f2076i);
                this.f2069b.f13769a0.f13776e.f2076i.f2025k.add(this.f2075h);
            }
            q(this.f2069b.f13776e.f2075h);
            q(this.f2069b.f13776e.f2076i);
            return;
        }
        if (t12 != -1) {
            this.f2075h.f2026l.add(this.f2069b.f13769a0.f13778f.f2075h);
            this.f2069b.f13769a0.f13778f.f2075h.f2025k.add(this.f2075h);
            this.f2075h.f2020f = t12;
        } else if (u12 != -1) {
            this.f2075h.f2026l.add(this.f2069b.f13769a0.f13778f.f2076i);
            this.f2069b.f13769a0.f13778f.f2076i.f2025k.add(this.f2075h);
            this.f2075h.f2020f = -u12;
        } else {
            d dVar2 = this.f2075h;
            dVar2.f2016b = true;
            dVar2.f2026l.add(this.f2069b.f13769a0.f13778f.f2076i);
            this.f2069b.f13769a0.f13778f.f2076i.f2025k.add(this.f2075h);
        }
        q(this.f2069b.f13778f.f2075h);
        q(this.f2069b.f13778f.f2076i);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void e() {
        if (((n.h) this.f2069b).s1() == 1) {
            this.f2069b.m1(this.f2075h.f2021g);
        } else {
            this.f2069b.n1(this.f2075h.f2021g);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void f() {
        this.f2075h.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public boolean m() {
        return false;
    }
}
