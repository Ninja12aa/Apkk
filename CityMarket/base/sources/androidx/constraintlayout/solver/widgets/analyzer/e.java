package androidx.constraintlayout.solver.widgets.analyzer;

/* JADX INFO: compiled from: DimensionDependency.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends DependencyNode {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f14193m;

    public e(WidgetRun widgetRun) {
        super(widgetRun);
        if (widgetRun instanceof h) {
            this.f14164e = DependencyNode.Type.HORIZONTAL_DIMENSION;
        } else {
            this.f14164e = DependencyNode.Type.VERTICAL_DIMENSION;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.DependencyNode
    public final void d(int i10) {
        if (this.f14169j) {
            return;
        }
        this.f14169j = true;
        this.f14166g = i10;
        for (c cVar : this.f14170k) {
            cVar.a(cVar);
        }
    }
}
