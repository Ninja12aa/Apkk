package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.d;
import java.util.Iterator;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class i extends n {
    public i(n.e eVar) {
        super(eVar);
    }

    private void q(d dVar) {
        this.f2075h.f2025k.add(dVar);
        dVar.f2026l.add(this.f2075h);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n, androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void a(Dependency dependency) {
        n.a aVar = (n.a) this.f2069b;
        int v12 = aVar.v1();
        Iterator it = this.f2075h.f2026l.iterator();
        int i6 = 0;
        int i7 = -1;
        while (it.hasNext()) {
            int i8 = ((d) it.next()).f2021g;
            if (i7 == -1 || i8 < i7) {
                i7 = i8;
            }
            if (i6 < i8) {
                i6 = i8;
            }
        }
        if (v12 != 0 && v12 != 2) {
            this.f2075h.d(i6 + aVar.w1());
        } else {
            this.f2075h.d(i7 + aVar.w1());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void d() {
        n.e eVar = this.f2069b;
        if (eVar instanceof n.a) {
            this.f2075h.f2016b = true;
            n.a aVar = (n.a) eVar;
            int v12 = aVar.v1();
            boolean u12 = aVar.u1();
            int i6 = 0;
            if (v12 != 0) {
                if (v12 != 1) {
                    if (v12 != 2) {
                        if (v12 == 3) {
                            this.f2075h.f2019e = d.a.BOTTOM;
                            while (i6 < aVar.M0) {
                                n.e eVar2 = aVar.L0[i6];
                                if (u12 || eVar2.V() != 8) {
                                    d dVar = eVar2.f13778f.f2076i;
                                    dVar.f2025k.add(this.f2075h);
                                    this.f2075h.f2026l.add(dVar);
                                }
                                i6++;
                            }
                            q(this.f2069b.f13778f.f2075h);
                            q(this.f2069b.f13778f.f2076i);
                            return;
                        }
                        return;
                    }
                    this.f2075h.f2019e = d.a.TOP;
                    while (i6 < aVar.M0) {
                        n.e eVar3 = aVar.L0[i6];
                        if (u12 || eVar3.V() != 8) {
                            d dVar2 = eVar3.f13778f.f2075h;
                            dVar2.f2025k.add(this.f2075h);
                            this.f2075h.f2026l.add(dVar2);
                        }
                        i6++;
                    }
                    q(this.f2069b.f13778f.f2075h);
                    q(this.f2069b.f13778f.f2076i);
                    return;
                }
                this.f2075h.f2019e = d.a.RIGHT;
                while (i6 < aVar.M0) {
                    n.e eVar4 = aVar.L0[i6];
                    if (u12 || eVar4.V() != 8) {
                        d dVar3 = eVar4.f13776e.f2076i;
                        dVar3.f2025k.add(this.f2075h);
                        this.f2075h.f2026l.add(dVar3);
                    }
                    i6++;
                }
                q(this.f2069b.f13776e.f2075h);
                q(this.f2069b.f13776e.f2076i);
                return;
            }
            this.f2075h.f2019e = d.a.LEFT;
            while (i6 < aVar.M0) {
                n.e eVar5 = aVar.L0[i6];
                if (u12 || eVar5.V() != 8) {
                    d dVar4 = eVar5.f13776e.f2075h;
                    dVar4.f2025k.add(this.f2075h);
                    this.f2075h.f2026l.add(dVar4);
                }
                i6++;
            }
            q(this.f2069b.f13776e.f2075h);
            q(this.f2069b.f13776e.f2076i);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void e() {
        n.e eVar = this.f2069b;
        if (eVar instanceof n.a) {
            int v12 = ((n.a) eVar).v1();
            if (v12 != 0 && v12 != 1) {
                this.f2069b.n1(this.f2075h.f2021g);
            } else {
                this.f2069b.m1(this.f2075h.f2021g);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public void f() {
        this.f2070c = null;
        this.f2075h.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // androidx.constraintlayout.core.widgets.analyzer.n
    public boolean m() {
        return false;
    }
}
