package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes.dex */
public abstract class WidgetRun implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f14172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ConstraintWidget f14173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i f14174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConstraintWidget.DimensionBehaviour f14175d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f14176e = new e(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14177f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f14178g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DependencyNode f14179h = new DependencyNode(this);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DependencyNode f14180i = new DependencyNode(this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RunType f14181j = RunType.NONE;

    public enum RunType {
        NONE,
        START,
        END,
        CENTER
    }

    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14182a;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f14182a = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14182a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14182a[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14182a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14182a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public WidgetRun(ConstraintWidget constraintWidget) {
        this.f14173b = constraintWidget;
    }

    public static void b(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10) {
        dependencyNode.f14171l.add(dependencyNode2);
        dependencyNode.f14165f = i10;
        dependencyNode2.f14170k.add(dependencyNode);
    }

    public static DependencyNode h(ConstraintAnchor constraintAnchor) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f14081d;
        if (constraintAnchor2 == null) {
            return null;
        }
        int i10 = a.f14182a[constraintAnchor2.f14080c.ordinal()];
        ConstraintWidget constraintWidget = constraintAnchor2.f14079b;
        if (i10 == 1) {
            return constraintWidget.f14118d.f14179h;
        }
        if (i10 == 2) {
            return constraintWidget.f14118d.f14180i;
        }
        if (i10 == 3) {
            return constraintWidget.f14120e.f14179h;
        }
        if (i10 == 4) {
            return constraintWidget.f14120e.f14198k;
        }
        if (i10 != 5) {
            return null;
        }
        return constraintWidget.f14120e.f14180i;
    }

    public static DependencyNode i(ConstraintAnchor constraintAnchor, int i10) {
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f14081d;
        if (constraintAnchor2 == null) {
            return null;
        }
        ConstraintWidget constraintWidget = constraintAnchor2.f14079b;
        WidgetRun widgetRun = i10 == 0 ? constraintWidget.f14118d : constraintWidget.f14120e;
        int i11 = a.f14182a[constraintAnchor2.f14080c.ordinal()];
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 5) {
                        return null;
                    }
                }
            }
            return widgetRun.f14180i;
        }
        return widgetRun.f14179h;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.c
    public void a(c cVar) {
    }

    public final void c(DependencyNode dependencyNode, DependencyNode dependencyNode2, int i10, e eVar) {
        dependencyNode.f14171l.add(dependencyNode2);
        dependencyNode.f14171l.add(this.f14176e);
        dependencyNode.f14167h = i10;
        dependencyNode.f14168i = eVar;
        dependencyNode2.f14170k.add(dependencyNode);
        eVar.f14170k.add(dependencyNode);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i10, int i11) {
        int iMax;
        if (i11 == 0) {
            ConstraintWidget constraintWidget = this.f14173b;
            int i12 = constraintWidget.f14129n;
            iMax = Math.max(constraintWidget.f14128m, i10);
            if (i12 > 0) {
                iMax = Math.min(i12, i10);
            }
            if (iMax == i10) {
                return i10;
            }
        } else {
            ConstraintWidget constraintWidget2 = this.f14173b;
            int i13 = constraintWidget2.f14132q;
            iMax = Math.max(constraintWidget2.f14131p, i10);
            if (i13 > 0) {
                iMax = Math.min(i13, i10);
            }
            if (iMax == i10) {
                return i10;
            }
        }
        return iMax;
    }

    public long j() {
        e eVar = this.f14176e;
        if (eVar.f14169j) {
            return eVar.f14166g;
        }
        return 0L;
    }

    public abstract boolean k();

    public final void l(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i10) {
        DependencyNode dependencyNodeH = h(constraintAnchor);
        DependencyNode dependencyNodeH2 = h(constraintAnchor2);
        if (dependencyNodeH.f14169j && dependencyNodeH2.f14169j) {
            int iC = constraintAnchor.c() + dependencyNodeH.f14166g;
            int iC2 = dependencyNodeH2.f14166g - constraintAnchor2.c();
            int i11 = iC2 - iC;
            e eVar = this.f14176e;
            if (!eVar.f14169j) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f14175d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    int i12 = this.f14172a;
                    if (i12 == 0) {
                        eVar.d(g(i11, i10));
                    } else if (i12 == 1) {
                        eVar.d(Math.min(g(eVar.f14193m, i10), i11));
                    } else if (i12 == 2) {
                        ConstraintWidget constraintWidget = this.f14173b;
                        ConstraintWidget constraintWidget2 = constraintWidget.f14096K;
                        if (constraintWidget2 != null) {
                            e eVar2 = (i10 == 0 ? constraintWidget2.f14118d : constraintWidget2.f14120e).f14176e;
                            if (eVar2.f14169j) {
                                eVar.d(g((int) ((eVar2.f14166g * (i10 == 0 ? constraintWidget.f14130o : constraintWidget.f14133r)) + 0.5f), i10));
                            }
                        }
                    } else if (i12 == 3) {
                        ConstraintWidget constraintWidget3 = this.f14173b;
                        WidgetRun widgetRun = constraintWidget3.f14118d;
                        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = widgetRun.f14175d;
                        j jVar = constraintWidget3.f14120e;
                        if (dimensionBehaviour3 != dimensionBehaviour2 || widgetRun.f14172a != 3 || jVar.f14175d != dimensionBehaviour2 || jVar.f14172a != 3) {
                            if (i10 == 0) {
                                widgetRun = jVar;
                            }
                            e eVar3 = widgetRun.f14176e;
                            if (eVar3.f14169j) {
                                float f10 = constraintWidget3.f14099N;
                                eVar.d(i10 == 1 ? (int) ((eVar3.f14166g / f10) + 0.5f) : (int) ((f10 * eVar3.f14166g) + 0.5f));
                            }
                        }
                    }
                }
            }
            if (eVar.f14169j) {
                int i13 = eVar.f14166g;
                DependencyNode dependencyNode = this.f14180i;
                DependencyNode dependencyNode2 = this.f14179h;
                if (i13 == i11) {
                    dependencyNode2.d(iC);
                    dependencyNode.d(iC2);
                    return;
                }
                ConstraintWidget constraintWidget4 = this.f14173b;
                float f11 = i10 == 0 ? constraintWidget4.f14106U : constraintWidget4.f14107V;
                if (dependencyNodeH == dependencyNodeH2) {
                    iC = dependencyNodeH.f14166g;
                    iC2 = dependencyNodeH2.f14166g;
                    f11 = 0.5f;
                }
                dependencyNode2.d((int) ((((iC2 - iC) - i13) * f11) + iC + 0.5f));
                dependencyNode.d(dependencyNode2.f14166g + eVar.f14166g);
            }
        }
    }
}
