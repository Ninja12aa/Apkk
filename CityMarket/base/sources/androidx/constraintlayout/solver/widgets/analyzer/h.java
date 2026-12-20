package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: compiled from: HorizontalWidgetRun.java */
/* JADX INFO: loaded from: classes.dex */
public class h extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f14194k = new int[2];

    /* JADX INFO: compiled from: HorizontalWidgetRun.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f14195a;

        static {
            int[] iArr = new int[WidgetRun.RunType.values().length];
            f14195a = iArr;
            try {
                iArr[WidgetRun.RunType.START.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14195a[WidgetRun.RunType.END.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14195a[WidgetRun.RunType.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public h(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        this.f14179h.f14164e = DependencyNode.Type.LEFT;
        this.f14180i.f14164e = DependencyNode.Type.RIGHT;
        this.f14177f = 0;
    }

    public static void m(int[] iArr, int i10, int i11, int i12, int i13, float f10, int i14) {
        int i15 = i11 - i10;
        int i16 = i13 - i12;
        if (i14 != -1) {
            if (i14 == 0) {
                iArr[0] = (int) ((i16 * f10) + 0.5f);
                iArr[1] = i16;
                return;
            } else {
                if (i14 != 1) {
                    return;
                }
                iArr[0] = i15;
                iArr[1] = (int) ((i15 * f10) + 0.5f);
                return;
            }
        }
        int i17 = (int) ((i16 * f10) + 0.5f);
        int i18 = (int) ((i15 / f10) + 0.5f);
        if (i17 <= i15) {
            iArr[0] = i17;
            iArr[1] = i16;
        } else if (i18 <= i16) {
            iArr[0] = i15;
            iArr[1] = i18;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x026c  */
    /* JADX WARN: Code duplicated, block: B:120:0x027b  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.c
    public final void a(c cVar) {
        int iG;
        int i10;
        int iG2;
        float f10;
        float f11;
        float f12;
        int i11;
        if (a.f14195a[this.f14181j.ordinal()] == 3) {
            ConstraintWidget constraintWidget = this.f14173b;
            l(constraintWidget.f14140y, constraintWidget.f14086A, 0);
            return;
        }
        e eVar = this.f14176e;
        boolean z10 = eVar.f14169j;
        DependencyNode dependencyNode = this.f14179h;
        DependencyNode dependencyNode2 = this.f14180i;
        if (!z10 && this.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget2 = this.f14173b;
            int i12 = constraintWidget2.f14125j;
            if (i12 == 2) {
                ConstraintWidget constraintWidget3 = constraintWidget2.f14096K;
                if (constraintWidget3 != null) {
                    e eVar2 = constraintWidget3.f14118d.f14176e;
                    if (eVar2.f14169j) {
                        eVar.d((int) ((eVar2.f14166g * constraintWidget2.f14130o) + 0.5f));
                    }
                }
            } else if (i12 == 3) {
                int i13 = constraintWidget2.f14126k;
                if (i13 == 0 || i13 == 3) {
                    j jVar = constraintWidget2.f14120e;
                    DependencyNode dependencyNode3 = jVar.f14179h;
                    DependencyNode dependencyNode4 = jVar.f14180i;
                    boolean z11 = constraintWidget2.f14140y.f14081d != null;
                    boolean z12 = constraintWidget2.f14141z.f14081d != null;
                    boolean z13 = constraintWidget2.f14086A.f14081d != null;
                    boolean z14 = constraintWidget2.f14087B.f14081d != null;
                    int i14 = constraintWidget2.f14100O;
                    if (z11 && z12 && z13 && z14) {
                        float f13 = constraintWidget2.f14099N;
                        boolean z15 = dependencyNode3.f14169j;
                        int[] iArr = f14194k;
                        if (z15 && dependencyNode4.f14169j) {
                            if (dependencyNode.f14162c && dependencyNode2.f14162c) {
                                m(iArr, ((DependencyNode) dependencyNode.f14171l.get(0)).f14166g + dependencyNode.f14165f, ((DependencyNode) dependencyNode2.f14171l.get(0)).f14166g - dependencyNode2.f14165f, dependencyNode3.f14166g + dependencyNode3.f14165f, dependencyNode4.f14166g - dependencyNode4.f14165f, f13, i14);
                                eVar.d(iArr[0]);
                                this.f14173b.f14120e.f14176e.d(iArr[1]);
                                return;
                            }
                            return;
                        }
                        boolean z16 = dependencyNode.f14169j;
                        ArrayList arrayList = dependencyNode3.f14171l;
                        if (z16 && dependencyNode2.f14169j) {
                            if (!dependencyNode3.f14162c || !dependencyNode4.f14162c) {
                                return;
                            }
                            m(iArr, dependencyNode.f14166g + dependencyNode.f14165f, dependencyNode2.f14166g - dependencyNode2.f14165f, ((DependencyNode) arrayList.get(0)).f14166g + dependencyNode3.f14165f, ((DependencyNode) dependencyNode4.f14171l.get(0)).f14166g - dependencyNode4.f14165f, f13, i14);
                            eVar.d(iArr[0]);
                            this.f14173b.f14120e.f14176e.d(iArr[1]);
                        }
                        if (!dependencyNode.f14162c || !dependencyNode2.f14162c || !dependencyNode3.f14162c || !dependencyNode4.f14162c) {
                            return;
                        }
                        m(iArr, ((DependencyNode) dependencyNode.f14171l.get(0)).f14166g + dependencyNode.f14165f, ((DependencyNode) dependencyNode2.f14171l.get(0)).f14166g - dependencyNode2.f14165f, ((DependencyNode) arrayList.get(0)).f14166g + dependencyNode3.f14165f, ((DependencyNode) dependencyNode4.f14171l.get(0)).f14166g - dependencyNode4.f14165f, f13, i14);
                        eVar.d(iArr[0]);
                        this.f14173b.f14120e.f14176e.d(iArr[1]);
                    } else if (z11 && z13) {
                        if (!dependencyNode.f14162c || !dependencyNode2.f14162c) {
                            return;
                        }
                        float f14 = constraintWidget2.f14099N;
                        int i15 = ((DependencyNode) dependencyNode.f14171l.get(0)).f14166g + dependencyNode.f14165f;
                        int i16 = ((DependencyNode) dependencyNode2.f14171l.get(0)).f14166g - dependencyNode2.f14165f;
                        if (i14 == -1 || i14 == 0) {
                            int iG3 = g(i16 - i15, 0);
                            int i17 = (int) ((iG3 * f14) + 0.5f);
                            int iG4 = g(i17, 1);
                            if (i17 != iG4) {
                                iG3 = (int) ((iG4 / f14) + 0.5f);
                            }
                            eVar.d(iG3);
                            this.f14173b.f14120e.f14176e.d(iG4);
                        } else if (i14 == 1) {
                            int iG5 = g(i16 - i15, 0);
                            int i18 = (int) ((iG5 / f14) + 0.5f);
                            int iG6 = g(i18, 1);
                            if (i18 != iG6) {
                                iG5 = (int) ((iG6 * f14) + 0.5f);
                            }
                            eVar.d(iG5);
                            this.f14173b.f14120e.f14176e.d(iG6);
                        }
                    } else if (z12 && z14) {
                        if (!dependencyNode3.f14162c || !dependencyNode4.f14162c) {
                            return;
                        }
                        float f15 = constraintWidget2.f14099N;
                        int i19 = ((DependencyNode) dependencyNode3.f14171l.get(0)).f14166g + dependencyNode3.f14165f;
                        int i20 = ((DependencyNode) dependencyNode4.f14171l.get(0)).f14166g - dependencyNode4.f14165f;
                        if (i14 == -1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            eVar.d(iG2);
                            this.f14173b.f14120e.f14176e.d(iG);
                        } else if (i14 == 0) {
                            int iG7 = g(i20 - i19, 1);
                            int i21 = (int) ((iG7 * f15) + 0.5f);
                            int iG8 = g(i21, 0);
                            if (i21 != iG8) {
                                iG7 = (int) ((iG8 / f15) + 0.5f);
                            }
                            eVar.d(iG8);
                            this.f14173b.f14120e.f14176e.d(iG7);
                        } else if (i14 == 1) {
                            iG = g(i20 - i19, 1);
                            i10 = (int) ((iG / f15) + 0.5f);
                            iG2 = g(i10, 0);
                            if (i10 != iG2) {
                                iG = (int) ((iG2 * f15) + 0.5f);
                            }
                            eVar.d(iG2);
                            this.f14173b.f14120e.f14176e.d(iG);
                        }
                    }
                } else {
                    int i22 = constraintWidget2.f14100O;
                    if (i22 != -1) {
                        if (i22 == 0) {
                            f12 = constraintWidget2.f14120e.f14176e.f14166g / constraintWidget2.f14099N;
                            i11 = (int) (f12 + 0.5f);
                        } else if (i22 != 1) {
                            i11 = 0;
                        } else {
                            f10 = constraintWidget2.f14120e.f14176e.f14166g;
                            f11 = constraintWidget2.f14099N;
                        }
                        eVar.d(i11);
                    } else {
                        f10 = constraintWidget2.f14120e.f14176e.f14166g;
                        f11 = constraintWidget2.f14099N;
                    }
                    f12 = f10 * f11;
                    i11 = (int) (f12 + 0.5f);
                    eVar.d(i11);
                }
            }
        }
        if (dependencyNode.f14162c && dependencyNode2.f14162c) {
            if (dependencyNode.f14169j && dependencyNode2.f14169j && eVar.f14169j) {
                return;
            }
            if (!eVar.f14169j && this.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget constraintWidget4 = this.f14173b;
                if (constraintWidget4.f14125j == 0 && !constraintWidget4.r()) {
                    DependencyNode dependencyNode5 = (DependencyNode) dependencyNode.f14171l.get(0);
                    DependencyNode dependencyNode6 = (DependencyNode) dependencyNode2.f14171l.get(0);
                    int i23 = dependencyNode5.f14166g + dependencyNode.f14165f;
                    int i24 = dependencyNode6.f14166g + dependencyNode2.f14165f;
                    dependencyNode.d(i23);
                    dependencyNode2.d(i24);
                    eVar.d(i24 - i23);
                    return;
                }
            }
            if (!eVar.f14169j && this.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && this.f14172a == 1 && dependencyNode.f14171l.size() > 0 && dependencyNode2.f14171l.size() > 0) {
                int iMin = Math.min((((DependencyNode) dependencyNode2.f14171l.get(0)).f14166g + dependencyNode2.f14165f) - (((DependencyNode) dependencyNode.f14171l.get(0)).f14166g + dependencyNode.f14165f), eVar.f14193m);
                ConstraintWidget constraintWidget5 = this.f14173b;
                int i25 = constraintWidget5.f14129n;
                int iMax = Math.max(constraintWidget5.f14128m, iMin);
                if (i25 > 0) {
                    iMax = Math.min(i25, iMax);
                }
                eVar.d(iMax);
            }
            if (eVar.f14169j) {
                DependencyNode dependencyNode7 = (DependencyNode) dependencyNode.f14171l.get(0);
                DependencyNode dependencyNode8 = (DependencyNode) dependencyNode2.f14171l.get(0);
                int i26 = dependencyNode7.f14166g;
                int i27 = dependencyNode.f14165f + i26;
                int i28 = dependencyNode8.f14166g;
                int i29 = dependencyNode2.f14165f + i28;
                float f16 = this.f14173b.f14106U;
                if (dependencyNode7 == dependencyNode8) {
                    f16 = 0.5f;
                } else {
                    i26 = i27;
                    i28 = i29;
                }
                dependencyNode.d((int) ((((i28 - i26) - eVar.f14166g) * f16) + i26 + 0.5f));
                dependencyNode2.d(dependencyNode.f14166g + eVar.f14166g);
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
            eVar.d(constraintWidget5.m());
        }
        boolean z11 = eVar.f14169j;
        DependencyNode dependencyNode = this.f14180i;
        DependencyNode dependencyNode2 = this.f14179h;
        if (z11) {
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = this.f14175d;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
            if (dimensionBehaviour == dimensionBehaviour2 && (((constraintWidget2 = (constraintWidget = this.f14173b).f14096K) != null && constraintWidget2.f14095J[0] == ConstraintWidget.DimensionBehaviour.FIXED) || constraintWidget2.f14095J[0] == dimensionBehaviour2)) {
                WidgetRun.b(dependencyNode2, constraintWidget2.f14118d.f14179h, constraintWidget.f14140y.c());
                WidgetRun.b(dependencyNode, constraintWidget2.f14118d.f14180i, -this.f14173b.f14086A.c());
                return;
            }
        } else {
            ConstraintWidget constraintWidget6 = this.f14173b;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = constraintWidget6.f14095J[0];
            this.f14175d = dimensionBehaviour3;
            if (dimensionBehaviour3 != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if (dimensionBehaviour3 == dimensionBehaviour4 && (((constraintWidget4 = constraintWidget6.f14096K) != null && constraintWidget4.f14095J[0] == ConstraintWidget.DimensionBehaviour.FIXED) || constraintWidget4.f14095J[0] == dimensionBehaviour4)) {
                    int iM = (constraintWidget4.m() - this.f14173b.f14140y.c()) - this.f14173b.f14086A.c();
                    h hVar = constraintWidget4.f14118d;
                    WidgetRun.b(dependencyNode2, hVar.f14179h, this.f14173b.f14140y.c());
                    WidgetRun.b(dependencyNode, hVar.f14180i, -this.f14173b.f14086A.c());
                    eVar.d(iM);
                    return;
                }
                if (dimensionBehaviour3 == ConstraintWidget.DimensionBehaviour.FIXED) {
                    eVar.d(constraintWidget6.m());
                }
            }
        }
        if (eVar.f14169j) {
            ConstraintWidget constraintWidget7 = this.f14173b;
            if (constraintWidget7.f14112a) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget7.f14092G;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[0];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.f14081d;
                if (constraintAnchor2 != null && constraintAnchorArr[1].f14081d != null) {
                    if (constraintWidget7.r()) {
                        dependencyNode2.f14165f = this.f14173b.f14092G[0].c();
                        dependencyNode.f14165f = -this.f14173b.f14092G[1].c();
                        return;
                    }
                    DependencyNode dependencyNodeH = WidgetRun.h(this.f14173b.f14092G[0]);
                    if (dependencyNodeH != null) {
                        WidgetRun.b(dependencyNode2, dependencyNodeH, this.f14173b.f14092G[0].c());
                    }
                    DependencyNode dependencyNodeH2 = WidgetRun.h(this.f14173b.f14092G[1]);
                    if (dependencyNodeH2 != null) {
                        WidgetRun.b(dependencyNode, dependencyNodeH2, -this.f14173b.f14092G[1].c());
                    }
                    dependencyNode2.f14161b = true;
                    dependencyNode.f14161b = true;
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode dependencyNodeH3 = WidgetRun.h(constraintAnchor);
                    if (dependencyNodeH3 != null) {
                        WidgetRun.b(dependencyNode2, dependencyNodeH3, this.f14173b.f14092G[0].c());
                        WidgetRun.b(dependencyNode, dependencyNode2, eVar.f14166g);
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[1];
                if (constraintAnchor3.f14081d != null) {
                    DependencyNode dependencyNodeH4 = WidgetRun.h(constraintAnchor3);
                    if (dependencyNodeH4 != null) {
                        WidgetRun.b(dependencyNode, dependencyNodeH4, -this.f14173b.f14092G[1].c());
                        WidgetRun.b(dependencyNode2, dependencyNode, -eVar.f14166g);
                        return;
                    }
                    return;
                }
                if ((constraintWidget7 instanceof p159k0.a) || constraintWidget7.f14096K == null || constraintWidget7.h(ConstraintAnchor.Type.CENTER).f14081d != null) {
                    return;
                }
                ConstraintWidget constraintWidget8 = this.f14173b;
                WidgetRun.b(dependencyNode2, constraintWidget8.f14096K.f14118d.f14179h, constraintWidget8.n());
                WidgetRun.b(dependencyNode, dependencyNode2, eVar.f14166g);
                return;
            }
        }
        if (this.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            ConstraintWidget constraintWidget9 = this.f14173b;
            int i10 = constraintWidget9.f14125j;
            if (i10 == 2) {
                ConstraintWidget constraintWidget10 = constraintWidget9.f14096K;
                if (constraintWidget10 != null) {
                    e eVar2 = constraintWidget10.f14120e.f14176e;
                    eVar.f14171l.add(eVar2);
                    eVar2.f14170k.add(eVar);
                    eVar.f14161b = true;
                    eVar.f14170k.add(dependencyNode2);
                    eVar.f14170k.add(dependencyNode);
                }
            } else if (i10 == 3) {
                if (constraintWidget9.f14126k == 3) {
                    dependencyNode2.f14160a = this;
                    dependencyNode.f14160a = this;
                    j jVar = constraintWidget9.f14120e;
                    jVar.f14179h.f14160a = this;
                    jVar.f14180i.f14160a = this;
                    eVar.f14160a = this;
                    if (constraintWidget9.s()) {
                        eVar.f14171l.add(this.f14173b.f14120e.f14176e);
                        this.f14173b.f14120e.f14176e.f14170k.add(eVar);
                        j jVar2 = this.f14173b.f14120e;
                        jVar2.f14176e.f14160a = this;
                        eVar.f14171l.add(jVar2.f14179h);
                        eVar.f14171l.add(this.f14173b.f14120e.f14180i);
                        this.f14173b.f14120e.f14179h.f14170k.add(eVar);
                        this.f14173b.f14120e.f14180i.f14170k.add(eVar);
                    } else if (this.f14173b.r()) {
                        this.f14173b.f14120e.f14176e.f14171l.add(eVar);
                        eVar.f14170k.add(this.f14173b.f14120e.f14176e);
                    } else {
                        this.f14173b.f14120e.f14176e.f14171l.add(eVar);
                    }
                } else {
                    e eVar3 = constraintWidget9.f14120e.f14176e;
                    eVar.f14171l.add(eVar3);
                    eVar3.f14170k.add(eVar);
                    this.f14173b.f14120e.f14179h.f14170k.add(eVar);
                    this.f14173b.f14120e.f14180i.f14170k.add(eVar);
                    eVar.f14161b = true;
                    eVar.f14170k.add(dependencyNode2);
                    eVar.f14170k.add(dependencyNode);
                    dependencyNode2.f14171l.add(eVar);
                    dependencyNode.f14171l.add(eVar);
                }
            }
        }
        ConstraintWidget constraintWidget11 = this.f14173b;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget11.f14092G;
        ConstraintAnchor constraintAnchor4 = constraintAnchorArr2[0];
        ConstraintAnchor constraintAnchor5 = constraintAnchor4.f14081d;
        if (constraintAnchor5 != null && constraintAnchorArr2[1].f14081d != null) {
            if (constraintWidget11.r()) {
                dependencyNode2.f14165f = this.f14173b.f14092G[0].c();
                dependencyNode.f14165f = -this.f14173b.f14092G[1].c();
                return;
            }
            DependencyNode dependencyNodeH5 = WidgetRun.h(this.f14173b.f14092G[0]);
            DependencyNode dependencyNodeH6 = WidgetRun.h(this.f14173b.f14092G[1]);
            dependencyNodeH5.b(this);
            dependencyNodeH6.b(this);
            this.f14181j = WidgetRun.RunType.CENTER;
            return;
        }
        if (constraintAnchor5 != null) {
            DependencyNode dependencyNodeH7 = WidgetRun.h(constraintAnchor4);
            if (dependencyNodeH7 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeH7, this.f14173b.f14092G[0].c());
                c(dependencyNode, dependencyNode2, 1, eVar);
                return;
            }
            return;
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchorArr2[1];
        if (constraintAnchor6.f14081d != null) {
            DependencyNode dependencyNodeH8 = WidgetRun.h(constraintAnchor6);
            if (dependencyNodeH8 != null) {
                WidgetRun.b(dependencyNode, dependencyNodeH8, -this.f14173b.f14092G[1].c());
                c(dependencyNode2, dependencyNode, -1, eVar);
                return;
            }
            return;
        }
        if ((constraintWidget11 instanceof p159k0.a) || (constraintWidget3 = constraintWidget11.f14096K) == null) {
            return;
        }
        WidgetRun.b(dependencyNode2, constraintWidget3.f14118d.f14179h, constraintWidget11.n());
        c(dependencyNode, dependencyNode2, 1, eVar);
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        DependencyNode dependencyNode = this.f14179h;
        if (dependencyNode.f14169j) {
            this.f14173b.f14101P = dependencyNode.f14166g;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f14174c = null;
        this.f14179h.c();
        this.f14180i.c();
        this.f14176e.c();
        this.f14178g = false;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        return this.f14175d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.f14173b.f14125j == 0;
    }

    public final void n() {
        this.f14178g = false;
        DependencyNode dependencyNode = this.f14179h;
        dependencyNode.c();
        dependencyNode.f14169j = false;
        DependencyNode dependencyNode2 = this.f14180i;
        dependencyNode2.c();
        dependencyNode2.f14169j = false;
        this.f14176e.f14169j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.f14173b.f14110Y;
    }
}
