package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: compiled from: VerticalWidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public class j extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final DependencyNode f14198k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.constraintlayout.solver.widgets.analyzer.a f14199l;

    /* JADX INFO: compiled from: VerticalWidgetRun.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14200a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f14200a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14200a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14200a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public j(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.f14198k = dependencyNode;
        this.f14199l = null;
        this.f14179h.f14164e = DependencyNode.Type.TOP;
        this.f14180i.f14164e = DependencyNode.Type.BOTTOM;
        dependencyNode.f14164e = DependencyNode.Type.BASELINE;
        this.f14177f = 1;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.c
    public final void a(c cVar) {
        float f10;
        float f11;
        float f12;
        int i10;
        if (a.f14200a[this.f14181j.ordinal()] == 3) {
            ConstraintWidget constraintWidget = this.f14173b;
            l(constraintWidget.f14141z, constraintWidget.f14087B, 1);
            return;
        }
        e eVar = this.f14176e;
        if (eVar.f14162c && !eVar.f14169j && this.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f14173b;
            int i11 = constraintWidget2.f14126k;
            if (i11 == 2) {
                ConstraintWidget constraintWidget3 = constraintWidget2.f14096K;
                if (constraintWidget3 != null) {
                    e eVar2 = constraintWidget3.f14120e.f14176e;
                    if (eVar2.f14169j) {
                        eVar.d((int) ((eVar2.f14166g * constraintWidget2.f14133r) + 0.5f));
                    }
                }
            } else if (i11 == 3) {
                e eVar3 = constraintWidget2.f14118d.f14176e;
                if (eVar3.f14169j) {
                    int i12 = constraintWidget2.f14100O;
                    if (i12 != -1) {
                        if (i12 == 0) {
                            f12 = eVar3.f14166g * constraintWidget2.f14099N;
                            i10 = (int) (f12 + 0.5f);
                        } else if (i12 != 1) {
                            i10 = 0;
                        } else {
                            f10 = eVar3.f14166g;
                            f11 = constraintWidget2.f14099N;
                        }
                        eVar.d(i10);
                    } else {
                        f10 = eVar3.f14166g;
                        f11 = constraintWidget2.f14099N;
                    }
                    f12 = f10 / f11;
                    i10 = (int) (f12 + 0.5f);
                    eVar.d(i10);
                }
            }
        }
        DependencyNode dependencyNode = this.f14179h;
        if (dependencyNode.f14162c) {
            DependencyNode dependencyNode2 = this.f14180i;
            if (dependencyNode2.f14162c) {
                if (dependencyNode.f14169j && dependencyNode2.f14169j && eVar.f14169j) {
                    return;
                }
                if (!eVar.f14169j && this.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    ConstraintWidget constraintWidget4 = this.f14173b;
                    if (constraintWidget4.f14125j == 0 && !constraintWidget4.s()) {
                        DependencyNode dependencyNode3 = (DependencyNode) dependencyNode.f14171l.get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) dependencyNode2.f14171l.get(0);
                        int i13 = dependencyNode3.f14166g + dependencyNode.f14165f;
                        int i14 = dependencyNode4.f14166g + dependencyNode2.f14165f;
                        dependencyNode.d(i13);
                        dependencyNode2.d(i14);
                        eVar.d(i14 - i13);
                        return;
                    }
                }
                if (!eVar.f14169j && this.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f14172a == 1 && dependencyNode.f14171l.size() > 0 && dependencyNode2.f14171l.size() > 0) {
                    DependencyNode dependencyNode5 = (DependencyNode) dependencyNode.f14171l.get(0);
                    int i15 = (((DependencyNode) dependencyNode2.f14171l.get(0)).f14166g + dependencyNode2.f14165f) - (dependencyNode5.f14166g + dependencyNode.f14165f);
                    int i16 = eVar.f14193m;
                    if (i15 < i16) {
                        eVar.d(i15);
                    } else {
                        eVar.d(i16);
                    }
                }
                if (eVar.f14169j && dependencyNode.f14171l.size() > 0 && dependencyNode2.f14171l.size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) dependencyNode.f14171l.get(0);
                    DependencyNode dependencyNode7 = (DependencyNode) dependencyNode2.f14171l.get(0);
                    int i17 = dependencyNode6.f14166g;
                    int i18 = dependencyNode.f14165f + i17;
                    int i19 = dependencyNode7.f14166g;
                    int i20 = dependencyNode2.f14165f + i19;
                    float f13 = this.f14173b.f14107V;
                    if (dependencyNode6 == dependencyNode7) {
                        f13 = 0.5f;
                    } else {
                        i17 = i18;
                        i19 = i20;
                    }
                    dependencyNode.d((int) ((((i19 - i17) - eVar.f14166g) * f13) + i17 + 0.5f));
                    dependencyNode2.d(dependencyNode.f14166g + eVar.f14166g);
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        ConstraintWidget constraintWidget3;
        ConstraintWidget constraintWidget4;
        ConstraintWidget constraintWidget5 = this.f14173b;
        boolean z10 = constraintWidget5.f14112a;
        e eVar = this.f14176e;
        if (z10) {
            eVar.d(constraintWidget5.j());
        }
        boolean z11 = eVar.f14169j;
        DependencyNode dependencyNode = this.f14180i;
        DependencyNode dependencyNode2 = this.f14179h;
        if (!z11) {
            ConstraintWidget constraintWidget6 = this.f14173b;
            this.f14175d = constraintWidget6.f14095J[1];
            if (constraintWidget6.f14138w) {
                this.f14199l = new androidx.constraintlayout.solver.widgets.analyzer.a(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f14175d;
            if (dimensionBehaviour != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidget4 = this.f14173b.f14096K) != null && constraintWidget4.f14095J[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
                    int iJ = (constraintWidget4.j() - this.f14173b.f14141z.c()) - this.f14173b.f14087B.c();
                    j jVar = constraintWidget4.f14120e;
                    WidgetRun.b(dependencyNode2, jVar.f14179h, this.f14173b.f14141z.c());
                    WidgetRun.b(dependencyNode, jVar.f14180i, -this.f14173b.f14087B.c());
                    eVar.d(iJ);
                    return;
                }
                if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.FIXED) {
                    eVar.d(this.f14173b.j());
                }
            }
        } else if (this.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_PARENT && (constraintWidget2 = (constraintWidget = this.f14173b).f14096K) != null && constraintWidget2.f14095J[1] == ConstraintWidget.DimensionBehaviour.FIXED) {
            j jVar2 = constraintWidget2.f14120e;
            WidgetRun.b(dependencyNode2, jVar2.f14179h, constraintWidget.f14141z.c());
            WidgetRun.b(dependencyNode, jVar2.f14180i, -this.f14173b.f14087B.c());
            return;
        }
        boolean z12 = eVar.f14169j;
        DependencyNode dependencyNode3 = this.f14198k;
        if (z12) {
            ConstraintWidget constraintWidget7 = this.f14173b;
            if (constraintWidget7.f14112a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget7.f14092G;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f14081d;
                if (constraintAnchor2 != null && constraintAnchorArr[3].f14081d != null) {
                    if (constraintWidget7.s()) {
                        dependencyNode2.f14165f = this.f14173b.f14092G[2].c();
                        dependencyNode.f14165f = -this.f14173b.f14092G[3].c();
                    } else {
                        DependencyNode dependencyNodeH = WidgetRun.h(this.f14173b.f14092G[2]);
                        if (dependencyNodeH != null) {
                            WidgetRun.b(dependencyNode2, dependencyNodeH, this.f14173b.f14092G[2].c());
                        }
                        DependencyNode dependencyNodeH2 = WidgetRun.h(this.f14173b.f14092G[3]);
                        if (dependencyNodeH2 != null) {
                            WidgetRun.b(dependencyNode, dependencyNodeH2, -this.f14173b.f14092G[3].c());
                        }
                        dependencyNode2.f14161b = true;
                        dependencyNode.f14161b = true;
                    }
                    ConstraintWidget constraintWidget8 = this.f14173b;
                    if (constraintWidget8.f14138w) {
                        WidgetRun.b(dependencyNode3, dependencyNode2, constraintWidget8.f14103R);
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeH3 = WidgetRun.h(constraintAnchor);
                    if (dependencyNodeH3 != null) {
                        WidgetRun.b(dependencyNode2, dependencyNodeH3, this.f14173b.f14092G[2].c());
                        WidgetRun.b(dependencyNode, dependencyNode2, eVar.f14166g);
                        ConstraintWidget constraintWidget9 = this.f14173b;
                        if (constraintWidget9.f14138w) {
                            WidgetRun.b(dependencyNode3, dependencyNode2, constraintWidget9.f14103R);
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.f14081d != null) {
                    DependencyNode dependencyNodeH4 = WidgetRun.h(constraintAnchor3);
                    if (dependencyNodeH4 != null) {
                        WidgetRun.b(dependencyNode, dependencyNodeH4, -this.f14173b.f14092G[3].c());
                        WidgetRun.b(dependencyNode2, dependencyNode, -eVar.f14166g);
                    }
                    ConstraintWidget constraintWidget10 = this.f14173b;
                    if (constraintWidget10.f14138w) {
                        WidgetRun.b(dependencyNode3, dependencyNode2, constraintWidget10.f14103R);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.f14081d != null) {
                    DependencyNode dependencyNodeH5 = WidgetRun.h(constraintAnchor4);
                    if (dependencyNodeH5 != null) {
                        WidgetRun.b(dependencyNode3, dependencyNodeH5, 0);
                        WidgetRun.b(dependencyNode2, dependencyNode3, -this.f14173b.f14103R);
                        WidgetRun.b(dependencyNode, dependencyNode2, eVar.f14166g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget7 instanceof p159k0.a) || constraintWidget7.f14096K == null || constraintWidget7.h(ConstraintAnchor.Type.CENTER).f14081d != null) {
                    return;
                }
                ConstraintWidget constraintWidget11 = this.f14173b;
                WidgetRun.b(dependencyNode2, constraintWidget11.f14096K.f14120e.f14179h, constraintWidget11.o());
                WidgetRun.b(dependencyNode, dependencyNode2, eVar.f14166g);
                ConstraintWidget constraintWidget12 = this.f14173b;
                if (constraintWidget12.f14138w) {
                    WidgetRun.b(dependencyNode3, dependencyNode2, constraintWidget12.f14103R);
                    return;
                }
                return;
            }
        }
        if (z12 || this.f14175d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            eVar.b(this);
        } else {
            ConstraintWidget constraintWidget13 = this.f14173b;
            int i10 = constraintWidget13.f14126k;
            if (i10 == 2) {
                ConstraintWidget constraintWidget14 = constraintWidget13.f14096K;
                if (constraintWidget14 != null) {
                    e eVar2 = constraintWidget14.f14120e.f14176e;
                    eVar.f14171l.add(eVar2);
                    eVar2.f14170k.add(eVar);
                    eVar.f14161b = true;
                    eVar.f14170k.add(dependencyNode2);
                    eVar.f14170k.add(dependencyNode);
                }
            } else if (i10 == 3 && !constraintWidget13.s()) {
                ConstraintWidget constraintWidget15 = this.f14173b;
                if (constraintWidget15.f14125j != 3) {
                    e eVar3 = constraintWidget15.f14118d.f14176e;
                    eVar.f14171l.add(eVar3);
                    eVar3.f14170k.add(eVar);
                    eVar.f14161b = true;
                    eVar.f14170k.add(dependencyNode2);
                    eVar.f14170k.add(dependencyNode);
                }
            }
        }
        ConstraintWidget constraintWidget16 = this.f14173b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget16.f14092G;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.f14081d;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].f14081d != null) {
            if (constraintWidget16.s()) {
                dependencyNode2.f14165f = this.f14173b.f14092G[2].c();
                dependencyNode.f14165f = -this.f14173b.f14092G[3].c();
            } else {
                DependencyNode dependencyNodeH6 = WidgetRun.h(this.f14173b.f14092G[2]);
                DependencyNode dependencyNodeH7 = WidgetRun.h(this.f14173b.f14092G[3]);
                dependencyNodeH6.b(this);
                dependencyNodeH7.b(this);
                this.f14181j = WidgetRun.RunType.CENTER;
            }
            if (this.f14173b.f14138w) {
                c(dependencyNode3, dependencyNode2, 1, this.f14199l);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode dependencyNodeH8 = WidgetRun.h(constraintAnchor5);
            if (dependencyNodeH8 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeH8, this.f14173b.f14092G[2].c());
                c(dependencyNode, dependencyNode2, 1, eVar);
                if (this.f14173b.f14138w) {
                    c(dependencyNode3, dependencyNode2, 1, this.f14199l);
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = this.f14175d;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                if (dimensionBehaviour2 == dimensionBehaviour3) {
                    ConstraintWidget constraintWidget17 = this.f14173b;
                    if (constraintWidget17.f14099N > 0.0f) {
                        h hVar = constraintWidget17.f14118d;
                        if (hVar.f14175d == dimensionBehaviour3) {
                            hVar.f14176e.f14170k.add(eVar);
                            eVar.f14171l.add(this.f14173b.f14118d.f14176e);
                            eVar.f14160a = this;
                        }
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.f14081d != null) {
                DependencyNode dependencyNodeH9 = WidgetRun.h(constraintAnchor7);
                if (dependencyNodeH9 != null) {
                    WidgetRun.b(dependencyNode, dependencyNodeH9, -this.f14173b.f14092G[3].c());
                    c(dependencyNode2, dependencyNode, -1, eVar);
                    if (this.f14173b.f14138w) {
                        c(dependencyNode3, dependencyNode2, 1, this.f14199l);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.f14081d != null) {
                    DependencyNode dependencyNodeH10 = WidgetRun.h(constraintAnchor8);
                    if (dependencyNodeH10 != null) {
                        WidgetRun.b(dependencyNode3, dependencyNodeH10, 0);
                        c(dependencyNode2, dependencyNode3, -1, this.f14199l);
                        c(dependencyNode, dependencyNode2, 1, eVar);
                    }
                } else if (!(constraintWidget16 instanceof p159k0.a) && (constraintWidget3 = constraintWidget16.f14096K) != null) {
                    WidgetRun.b(dependencyNode2, constraintWidget3.f14120e.f14179h, constraintWidget16.o());
                    c(dependencyNode, dependencyNode2, 1, eVar);
                    if (this.f14173b.f14138w) {
                        c(dependencyNode3, dependencyNode2, 1, this.f14199l);
                    }
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.f14175d;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour4 == dimensionBehaviour5) {
                        ConstraintWidget constraintWidget18 = this.f14173b;
                        if (constraintWidget18.f14099N > 0.0f) {
                            h hVar2 = constraintWidget18.f14118d;
                            if (hVar2.f14175d == dimensionBehaviour5) {
                                hVar2.f14176e.f14170k.add(eVar);
                                eVar.f14171l.add(this.f14173b.f14118d.f14176e);
                                eVar.f14160a = this;
                            }
                        }
                    }
                }
            }
        }
        if (eVar.f14171l.size() == 0) {
            eVar.f14162c = true;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        DependencyNode dependencyNode = this.f14179h;
        if (dependencyNode.f14169j) {
            this.f14173b.f14102Q = dependencyNode.f14166g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f14174c = null;
        this.f14179h.c();
        this.f14180i.c();
        this.f14198k.c();
        this.f14176e.c();
        this.f14178g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return this.f14175d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f14173b.f14126k == 0;
    }

    public final void m() {
        this.f14178g = false;
        DependencyNode dependencyNode = this.f14179h;
        dependencyNode.c();
        dependencyNode.f14169j = false;
        DependencyNode dependencyNode2 = this.f14180i;
        dependencyNode2.c();
        dependencyNode2.f14169j = false;
        DependencyNode dependencyNode3 = this.f14198k;
        dependencyNode3.c();
        dependencyNode3.f14169j = false;
        this.f14176e.f14169j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.f14173b.f14110Y;
    }
}
