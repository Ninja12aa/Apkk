package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: compiled from: GuidelineReference.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends WidgetRun {
    public f(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        constraintWidget.f14118d.f();
        constraintWidget.f14120e.f();
        this.f14177f = ((androidx.constraintlayout.solver.widgets.f) constraintWidget).f14279i0;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.c
    public final void a(c cVar) {
        DependencyNode dependencyNode = this.f14179h;
        if (dependencyNode.f14162c && !dependencyNode.f14169j) {
            dependencyNode.d((int) ((((DependencyNode) dependencyNode.f14171l.get(0)).f14166g * ((androidx.constraintlayout.solver.widgets.f) this.f14173b).f14275e0) + 0.5f));
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ConstraintWidget constraintWidget = this.f14173b;
        androidx.constraintlayout.solver.widgets.f fVar = (androidx.constraintlayout.solver.widgets.f) constraintWidget;
        int i10 = fVar.f14276f0;
        int i11 = fVar.f14277g0;
        int i12 = fVar.f14279i0;
        DependencyNode dependencyNode = this.f14179h;
        if (i12 == 1) {
            if (i10 != -1) {
                dependencyNode.f14171l.add(constraintWidget.f14096K.f14118d.f14179h);
                this.f14173b.f14096K.f14118d.f14179h.f14170k.add(dependencyNode);
                dependencyNode.f14165f = i10;
            } else if (i11 != -1) {
                dependencyNode.f14171l.add(constraintWidget.f14096K.f14118d.f14180i);
                this.f14173b.f14096K.f14118d.f14180i.f14170k.add(dependencyNode);
                dependencyNode.f14165f = -i11;
            } else {
                dependencyNode.f14161b = true;
                dependencyNode.f14171l.add(constraintWidget.f14096K.f14118d.f14180i);
                this.f14173b.f14096K.f14118d.f14180i.f14170k.add(dependencyNode);
            }
            m(this.f14173b.f14118d.f14179h);
            m(this.f14173b.f14118d.f14180i);
            return;
        }
        if (i10 != -1) {
            dependencyNode.f14171l.add(constraintWidget.f14096K.f14120e.f14179h);
            this.f14173b.f14096K.f14120e.f14179h.f14170k.add(dependencyNode);
            dependencyNode.f14165f = i10;
        } else if (i11 != -1) {
            dependencyNode.f14171l.add(constraintWidget.f14096K.f14120e.f14180i);
            this.f14173b.f14096K.f14120e.f14180i.f14170k.add(dependencyNode);
            dependencyNode.f14165f = -i11;
        } else {
            dependencyNode.f14161b = true;
            dependencyNode.f14171l.add(constraintWidget.f14096K.f14120e.f14180i);
            this.f14173b.f14096K.f14120e.f14180i.f14170k.add(dependencyNode);
        }
        m(this.f14173b.f14120e.f14179h);
        m(this.f14173b.f14120e.f14180i);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        ConstraintWidget constraintWidget = this.f14173b;
        int i10 = ((androidx.constraintlayout.solver.widgets.f) constraintWidget).f14279i0;
        DependencyNode dependencyNode = this.f14179h;
        if (i10 == 1) {
            constraintWidget.f14101P = dependencyNode.f14166g;
        } else {
            constraintWidget.f14102Q = dependencyNode.f14166g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f14179h.c();
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return false;
    }

    public final void m(DependencyNode dependencyNode) {
        DependencyNode dependencyNode2 = this.f14179h;
        dependencyNode2.f14170k.add(dependencyNode);
        dependencyNode.f14171l.add(dependencyNode2);
    }
}
