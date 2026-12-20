package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.Iterator;

/* JADX INFO: compiled from: HelperReferences.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends WidgetRun {
    public g(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.c
    public final void a(c cVar) {
        androidx.constraintlayout.solver.widgets.a aVar = (androidx.constraintlayout.solver.widgets.a) this.f14173b;
        int i10 = aVar.f14144g0;
        DependencyNode dependencyNode = this.f14179h;
        Iterator it = dependencyNode.f14171l.iterator();
        int i11 = 0;
        int i12 = -1;
        while (it.hasNext()) {
            int i13 = ((DependencyNode) it.next()).f14166g;
            if (i12 == -1 || i13 < i12) {
                i12 = i13;
            }
            if (i11 < i13) {
                i11 = i13;
            }
        }
        if (i10 == 0 || i10 == 2) {
            dependencyNode.d(i12 + aVar.f14146i0);
        } else {
            dependencyNode.d(i11 + aVar.f14146i0);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ConstraintWidget constraintWidget = this.f14173b;
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            DependencyNode dependencyNode = this.f14179h;
            dependencyNode.f14161b = true;
            androidx.constraintlayout.solver.widgets.a aVar = (androidx.constraintlayout.solver.widgets.a) constraintWidget;
            int i10 = aVar.f14144g0;
            boolean z10 = aVar.f14145h0;
            int i11 = 0;
            if (i10 == 0) {
                dependencyNode.f14164e = DependencyNode.Type.LEFT;
                while (i11 < aVar.f31001f0) {
                    ConstraintWidget constraintWidget2 = aVar.f31000e0[i11];
                    if (z10 || constraintWidget2.f14109X != 8) {
                        DependencyNode dependencyNode2 = constraintWidget2.f14118d.f14179h;
                        dependencyNode2.f14170k.add(dependencyNode);
                        dependencyNode.f14171l.add(dependencyNode2);
                    }
                    i11++;
                }
                m(this.f14173b.f14118d.f14179h);
                m(this.f14173b.f14118d.f14180i);
                return;
            }
            if (i10 == 1) {
                dependencyNode.f14164e = DependencyNode.Type.RIGHT;
                while (i11 < aVar.f31001f0) {
                    ConstraintWidget constraintWidget3 = aVar.f31000e0[i11];
                    if (z10 || constraintWidget3.f14109X != 8) {
                        DependencyNode dependencyNode3 = constraintWidget3.f14118d.f14180i;
                        dependencyNode3.f14170k.add(dependencyNode);
                        dependencyNode.f14171l.add(dependencyNode3);
                    }
                    i11++;
                }
                m(this.f14173b.f14118d.f14179h);
                m(this.f14173b.f14118d.f14180i);
                return;
            }
            if (i10 == 2) {
                dependencyNode.f14164e = DependencyNode.Type.TOP;
                while (i11 < aVar.f31001f0) {
                    ConstraintWidget constraintWidget4 = aVar.f31000e0[i11];
                    if (z10 || constraintWidget4.f14109X != 8) {
                        DependencyNode dependencyNode4 = constraintWidget4.f14120e.f14179h;
                        dependencyNode4.f14170k.add(dependencyNode);
                        dependencyNode.f14171l.add(dependencyNode4);
                    }
                    i11++;
                }
                m(this.f14173b.f14120e.f14179h);
                m(this.f14173b.f14120e.f14180i);
                return;
            }
            if (i10 != 3) {
                return;
            }
            dependencyNode.f14164e = DependencyNode.Type.BOTTOM;
            while (i11 < aVar.f31001f0) {
                ConstraintWidget constraintWidget5 = aVar.f31000e0[i11];
                if (z10 || constraintWidget5.f14109X != 8) {
                    DependencyNode dependencyNode5 = constraintWidget5.f14120e.f14180i;
                    dependencyNode5.f14170k.add(dependencyNode);
                    dependencyNode.f14171l.add(dependencyNode5);
                }
                i11++;
            }
            m(this.f14173b.f14120e.f14179h);
            m(this.f14173b.f14120e.f14180i);
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        ConstraintWidget constraintWidget = this.f14173b;
        if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.a) {
            int i10 = ((androidx.constraintlayout.solver.widgets.a) constraintWidget).f14144g0;
            DependencyNode dependencyNode = this.f14179h;
            if (i10 == 0 || i10 == 1) {
                constraintWidget.f14101P = dependencyNode.f14166g;
            } else {
                constraintWidget.f14102Q = dependencyNode.f14166g;
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f14174c = null;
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
