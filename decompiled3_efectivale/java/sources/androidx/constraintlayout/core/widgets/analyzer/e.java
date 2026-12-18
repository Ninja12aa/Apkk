package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.analyzer.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class e extends d {

    /* renamed from: m, reason: collision with root package name */
    public int f2036m;

    public e(n nVar) {
        super(nVar);
        if (nVar instanceof j) {
            this.f2019e = d.a.HORIZONTAL_DIMENSION;
        } else {
            this.f2019e = d.a.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.d
    public void d(int i6) {
        if (!this.f2024j) {
            this.f2024j = true;
            this.f2021g = i6;
            for (Dependency dependency : this.f2025k) {
                dependency.a(dependency);
            }
        }
    }
}
