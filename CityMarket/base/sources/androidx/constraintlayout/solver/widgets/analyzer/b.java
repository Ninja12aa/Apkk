package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: ChainRun.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends WidgetRun {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList<WidgetRun> f14183k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14184l;

    public b(ConstraintWidget constraintWidget, int i10) {
        ConstraintWidget constraintWidget2;
        super(constraintWidget);
        this.f14183k = new ArrayList<>();
        this.f14177f = i10;
        ConstraintWidget constraintWidget3 = this.f14173b;
        ConstraintWidget constraintWidgetL = constraintWidget3.l(i10);
        while (true) {
            ConstraintWidget constraintWidget4 = constraintWidgetL;
            constraintWidget2 = constraintWidget3;
            constraintWidget3 = constraintWidget4;
            if (constraintWidget3 == null) {
                break;
            } else {
                constraintWidgetL = constraintWidget3.l(this.f14177f);
            }
        }
        this.f14173b = constraintWidget2;
        int i11 = this.f14177f;
        WidgetRun widgetRun = i11 == 0 ? constraintWidget2.f14118d : i11 == 1 ? constraintWidget2.f14120e : null;
        ArrayList<WidgetRun> arrayList = this.f14183k;
        arrayList.add(widgetRun);
        ConstraintWidget constraintWidgetK = constraintWidget2.k(this.f14177f);
        while (constraintWidgetK != null) {
            int i12 = this.f14177f;
            arrayList.add(i12 == 0 ? constraintWidgetK.f14118d : i12 == 1 ? constraintWidgetK.f14120e : null);
            constraintWidgetK = constraintWidgetK.k(this.f14177f);
        }
        for (WidgetRun widgetRun2 : arrayList) {
            int i13 = this.f14177f;
            if (i13 == 0) {
                widgetRun2.f14173b.f14114b = this;
            } else if (i13 == 1) {
                widgetRun2.f14173b.f14116c = this;
            }
        }
        if (this.f14177f == 0 && ((androidx.constraintlayout.solver.widgets.d) this.f14173b.f14096K).f14221i0 && arrayList.size() > 1) {
            this.f14173b = arrayList.get(arrayList.size() - 1).f14173b;
        }
        this.f14184l = this.f14177f == 0 ? this.f14173b.f14111Z : this.f14173b.f14113a0;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x01c4 A[PHI: r2 r25
      0x01c4: PHI (r2v71 int) = (r2v67 int), (r2v76 int) binds: [B:120:0x01c2, B:111:0x01a2] A[DONT_GENERATE, DONT_INLINE]
      0x01c4: PHI (r25v1 float) = (r25v0 float), (r25v3 float) binds: [B:120:0x01c2, B:111:0x01a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:304:0x00e8 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00da  */
    /* JADX WARN: Code duplicated, block: B:67:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x0156  */
    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun, androidx.constraintlayout.solver.widgets.analyzer.c
    public final void a(c cVar) {
        int i10;
        int i11;
        ArrayList<WidgetRun> arrayList;
        int i12;
        int i13;
        int i14;
        int i15;
        float f10;
        int i16;
        boolean z10;
        ArrayList<WidgetRun> arrayList2;
        int i17;
        int i18;
        int i19;
        int i20;
        float f11;
        int iMax;
        int i21;
        int i22;
        float f12;
        DependencyNode dependencyNode = this.f14179h;
        if (dependencyNode.f14169j) {
            DependencyNode dependencyNode2 = this.f14180i;
            if (dependencyNode2.f14169j) {
                ConstraintWidget constraintWidget = this.f14173b.f14096K;
                boolean z11 = (constraintWidget == null || !(constraintWidget instanceof androidx.constraintlayout.solver.widgets.d)) ? false : ((androidx.constraintlayout.solver.widgets.d) constraintWidget).f14221i0;
                int i23 = dependencyNode2.f14166g - dependencyNode.f14166g;
                ArrayList<WidgetRun> arrayList3 = this.f14183k;
                int size = arrayList3.size();
                int i24 = 0;
                while (true) {
                    i10 = -1;
                    i11 = 8;
                    if (i24 >= size) {
                        i24 = -1;
                        break;
                    } else if (arrayList3.get(i24).f14173b.f14109X != 8) {
                        break;
                    } else {
                        i24++;
                    }
                }
                int i25 = size - 1;
                for (int i26 = i25; i26 >= 0; i26--) {
                    if (arrayList3.get(i26).f14173b.f14109X != 8) {
                        i10 = i26;
                        break;
                    }
                }
                int i27 = 0;
                while (true) {
                    if (i27 >= 2) {
                        arrayList = arrayList3;
                        i12 = i24;
                        i13 = 0;
                        i14 = 0;
                        i15 = 0;
                        f10 = 0.0f;
                        break;
                    }
                    int i28 = 0;
                    i15 = 0;
                    int i29 = 0;
                    int i30 = 0;
                    f10 = 0.0f;
                    while (i28 < size) {
                        WidgetRun widgetRun = arrayList3.get(i28);
                        ConstraintWidget constraintWidget2 = widgetRun.f14173b;
                        ArrayList<WidgetRun> arrayList4 = arrayList3;
                        if (constraintWidget2.f14109X == i11) {
                            i21 = i24;
                        } else {
                            i30++;
                            if (i28 > 0 && i28 >= i24) {
                                i15 += widgetRun.f14179h.f14165f;
                            }
                            e eVar = widgetRun.f14176e;
                            int i31 = eVar.f14166g;
                            i21 = i24;
                            boolean z12 = widgetRun.f14175d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                            if (z12) {
                                int i32 = this.f14177f;
                                if (i32 == 0 && !constraintWidget2.f14118d.f14176e.f14169j) {
                                    return;
                                }
                                if (i32 == 1 && !constraintWidget2.f14120e.f14176e.f14169j) {
                                    return;
                                }
                            } else {
                                if (widgetRun.f14172a == 1 && i27 == 0) {
                                    i22 = eVar.f14193m;
                                    i29++;
                                } else {
                                    if (eVar.f14169j) {
                                        i22 = i31;
                                    }
                                    if (z12) {
                                        i15 += i22;
                                    } else {
                                        i29++;
                                        f12 = constraintWidget2.f14115b0[this.f14177f];
                                        if (f12 >= 0.0f) {
                                            f10 += f12;
                                        }
                                    }
                                    if (i28 >= i25 && i28 < i10) {
                                        i15 += -widgetRun.f14180i.f14165f;
                                    }
                                }
                                z12 = true;
                                if (z12) {
                                    i29++;
                                    f12 = constraintWidget2.f14115b0[this.f14177f];
                                    if (f12 >= 0.0f) {
                                        f10 += f12;
                                    }
                                } else {
                                    i15 += i22;
                                }
                                if (i28 >= i25) {
                                }
                            }
                            i22 = i31;
                            if (z12) {
                                i29++;
                                f12 = constraintWidget2.f14115b0[this.f14177f];
                                if (f12 >= 0.0f) {
                                    f10 += f12;
                                }
                            } else {
                                i15 += i22;
                            }
                            if (i28 >= i25) {
                            }
                        }
                        i28++;
                        arrayList3 = arrayList4;
                        i24 = i21;
                        i11 = 8;
                    }
                    arrayList = arrayList3;
                    i12 = i24;
                    if (i15 < i23 || i29 == 0) {
                        i13 = i29;
                        i14 = i30;
                        break;
                    } else {
                        i27++;
                        arrayList3 = arrayList;
                        i24 = i12;
                        i11 = 8;
                    }
                }
                int i33 = dependencyNode.f14166g;
                if (z11) {
                    i33 = dependencyNode2.f14166g;
                }
                if (i15 > i23) {
                    i33 = z11 ? i33 + ((int) (((i15 - i23) / 2.0f) + 0.5f)) : i33 - ((int) (((i15 - i23) / 2.0f) + 0.5f));
                }
                if (i13 > 0) {
                    float f13 = i23 - i15;
                    int i34 = (int) ((f13 / i13) + 0.5f);
                    int i35 = 0;
                    int i36 = 0;
                    while (i35 < size) {
                        ArrayList<WidgetRun> arrayList5 = arrayList;
                        WidgetRun widgetRun2 = arrayList5.get(i35);
                        int i37 = i34;
                        ConstraintWidget constraintWidget3 = widgetRun2.f14173b;
                        int i38 = i15;
                        int i39 = i33;
                        if (constraintWidget3.f14109X != 8 && widgetRun2.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                            e eVar2 = widgetRun2.f14176e;
                            if (eVar2.f14169j) {
                                z11 = z11;
                                f11 = f13;
                            } else {
                                int i40 = f10 > 0.0f ? (int) (((constraintWidget3.f14115b0[this.f14177f] * f13) / f10) + 0.5f) : i37;
                                if (this.f14177f == 0) {
                                    int i41 = constraintWidget3.f14129n;
                                    f11 = f13;
                                    iMax = Math.max(constraintWidget3.f14128m, widgetRun2.f14172a == 1 ? Math.min(i40, eVar2.f14193m) : i40);
                                    if (i41 > 0) {
                                        iMax = Math.min(i41, iMax);
                                    }
                                    if (iMax != i40) {
                                        i36++;
                                        i40 = iMax;
                                    }
                                } else {
                                    f11 = f13;
                                    int i42 = constraintWidget3.f14132q;
                                    iMax = Math.max(constraintWidget3.f14131p, widgetRun2.f14172a == 1 ? Math.min(i40, eVar2.f14193m) : i40);
                                    if (i42 > 0) {
                                        iMax = Math.min(i42, iMax);
                                    }
                                    if (iMax != i40) {
                                        i36++;
                                        i40 = iMax;
                                    }
                                }
                                eVar2.d(i40);
                            }
                        } else {
                            z11 = z11;
                            f11 = f13;
                        }
                        i35++;
                        i34 = i37;
                        i15 = i38;
                        i33 = i39;
                        z11 = z11;
                        f13 = f11;
                        arrayList = arrayList5;
                    }
                    i16 = i33;
                    z10 = z11;
                    arrayList2 = arrayList;
                    int i43 = i15;
                    if (i36 > 0) {
                        i13 -= i36;
                        int i44 = 0;
                        i15 = 0;
                        while (i44 < size) {
                            WidgetRun widgetRun3 = arrayList2.get(i44);
                            if (widgetRun3.f14173b.f14109X == 8) {
                                i20 = i12;
                            } else {
                                i20 = i12;
                                if (i44 > 0 && i44 >= i20) {
                                    i15 += widgetRun3.f14179h.f14165f;
                                }
                                i15 += widgetRun3.f14176e.f14166g;
                                if (i44 < i25 && i44 < i10) {
                                    i15 += -widgetRun3.f14180i.f14165f;
                                }
                            }
                            i44++;
                            i12 = i20;
                        }
                        i17 = i12;
                    } else {
                        i17 = i12;
                        i15 = i43;
                    }
                    i19 = 2;
                    if (this.f14184l == 2 && i36 == 0) {
                        i18 = 0;
                        this.f14184l = 0;
                    } else {
                        i18 = 0;
                    }
                } else {
                    i16 = i33;
                    z10 = z11;
                    arrayList2 = arrayList;
                    i17 = i12;
                    i18 = 0;
                    i19 = 2;
                }
                if (i15 > i23) {
                    this.f14184l = i19;
                }
                if (i14 > 0 && i13 == 0 && i17 == i10) {
                    this.f14184l = i19;
                }
                int i45 = this.f14184l;
                if (i45 == 1) {
                    int i46 = i14 > 1 ? (i23 - i15) / (i14 - 1) : i14 == 1 ? (i23 - i15) / 2 : i18;
                    if (i13 > 0) {
                        i46 = i18;
                    }
                    int i47 = i16;
                    for (int i48 = i18; i48 < size; i48++) {
                        WidgetRun widgetRun4 = arrayList2.get(z10 ? size - (i48 + 1) : i48);
                        int i49 = widgetRun4.f14173b.f14109X;
                        DependencyNode dependencyNode3 = widgetRun4.f14180i;
                        DependencyNode dependencyNode4 = widgetRun4.f14179h;
                        if (i49 == 8) {
                            dependencyNode4.d(i47);
                            dependencyNode3.d(i47);
                        } else {
                            if (i48 > 0) {
                                i47 = z10 ? i47 - i46 : i47 + i46;
                            }
                            if (i48 > 0 && i48 >= i17) {
                                i47 = z10 ? i47 - dependencyNode4.f14165f : i47 + dependencyNode4.f14165f;
                            }
                            if (z10) {
                                dependencyNode3.d(i47);
                            } else {
                                dependencyNode4.d(i47);
                            }
                            e eVar3 = widgetRun4.f14176e;
                            int i50 = eVar3.f14166g;
                            if (widgetRun4.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.f14172a == 1) {
                                i50 = eVar3.f14193m;
                            }
                            i47 = z10 ? i47 - i50 : i47 + i50;
                            if (z10) {
                                dependencyNode4.d(i47);
                            } else {
                                dependencyNode3.d(i47);
                            }
                            widgetRun4.f14178g = true;
                            if (i48 < i25 && i48 < i10) {
                                i47 = z10 ? i47 - (-dependencyNode3.f14165f) : i47 + (-dependencyNode3.f14165f);
                            }
                        }
                    }
                    return;
                }
                if (i45 == 0) {
                    int i51 = (i23 - i15) / (i14 + 1);
                    if (i13 > 0) {
                        i51 = i18;
                    }
                    int i52 = i16;
                    for (int i53 = i18; i53 < size; i53++) {
                        WidgetRun widgetRun5 = arrayList2.get(z10 ? size - (i53 + 1) : i53);
                        int i54 = widgetRun5.f14173b.f14109X;
                        DependencyNode dependencyNode5 = widgetRun5.f14180i;
                        DependencyNode dependencyNode6 = widgetRun5.f14179h;
                        if (i54 == 8) {
                            dependencyNode6.d(i52);
                            dependencyNode5.d(i52);
                        } else {
                            int i55 = z10 ? i52 - i51 : i52 + i51;
                            if (i53 > 0 && i53 >= i17) {
                                i55 = z10 ? i55 - dependencyNode6.f14165f : i55 + dependencyNode6.f14165f;
                            }
                            if (z10) {
                                dependencyNode5.d(i55);
                            } else {
                                dependencyNode6.d(i55);
                            }
                            e eVar4 = widgetRun5.f14176e;
                            int iMin = eVar4.f14166g;
                            if (widgetRun5.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.f14172a == 1) {
                                iMin = Math.min(iMin, eVar4.f14193m);
                            }
                            i52 = z10 ? i55 - iMin : i55 + iMin;
                            if (z10) {
                                dependencyNode6.d(i52);
                            } else {
                                dependencyNode5.d(i52);
                            }
                            if (i53 < i25 && i53 < i10) {
                                i52 = z10 ? i52 - (-dependencyNode5.f14165f) : i52 + (-dependencyNode5.f14165f);
                            }
                        }
                    }
                    return;
                }
                if (i45 == 2) {
                    float f14 = this.f14177f == 0 ? this.f14173b.f14106U : this.f14173b.f14107V;
                    if (z10) {
                        f14 = 1.0f - f14;
                    }
                    int i56 = (int) (((i23 - i15) * f14) + 0.5f);
                    if (i56 < 0 || i13 > 0) {
                        i56 = i18;
                    }
                    int i57 = z10 ? i16 - i56 : i16 + i56;
                    for (int i58 = i18; i58 < size; i58++) {
                        WidgetRun widgetRun6 = arrayList2.get(z10 ? size - (i58 + 1) : i58);
                        int i59 = widgetRun6.f14173b.f14109X;
                        DependencyNode dependencyNode7 = widgetRun6.f14180i;
                        DependencyNode dependencyNode8 = widgetRun6.f14179h;
                        if (i59 == 8) {
                            dependencyNode8.d(i57);
                            dependencyNode7.d(i57);
                        } else {
                            if (i58 > 0 && i58 >= i17) {
                                i57 = z10 ? i57 - dependencyNode8.f14165f : i57 + dependencyNode8.f14165f;
                            }
                            if (z10) {
                                dependencyNode7.d(i57);
                            } else {
                                dependencyNode8.d(i57);
                            }
                            e eVar5 = widgetRun6.f14176e;
                            int i60 = eVar5.f14166g;
                            if (widgetRun6.f14175d == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.f14172a == 1) {
                                i60 = eVar5.f14193m;
                            }
                            i57 = z10 ? i57 - i60 : i57 + i60;
                            if (z10) {
                                dependencyNode8.d(i57);
                            } else {
                                dependencyNode7.d(i57);
                            }
                            if (i58 < i25 && i58 < i10) {
                                i57 = z10 ? i57 - (-dependencyNode7.f14165f) : i57 + (-dependencyNode7.f14165f);
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void d() {
        ArrayList<WidgetRun> arrayList = this.f14183k;
        Iterator<WidgetRun> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = arrayList.get(0).f14173b;
        ConstraintWidget constraintWidget2 = arrayList.get(size - 1).f14173b;
        int i10 = this.f14177f;
        DependencyNode dependencyNode = this.f14180i;
        DependencyNode dependencyNode2 = this.f14179h;
        if (i10 == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.f14140y;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.f14086A;
            DependencyNode dependencyNodeI = WidgetRun.i(constraintAnchor, 0);
            int iC = constraintAnchor.c();
            ConstraintWidget constraintWidgetM = m();
            if (constraintWidgetM != null) {
                iC = constraintWidgetM.f14140y.c();
            }
            if (dependencyNodeI != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeI, iC);
            }
            DependencyNode dependencyNodeI2 = WidgetRun.i(constraintAnchor2, 0);
            int iC2 = constraintAnchor2.c();
            ConstraintWidget constraintWidgetN = n();
            if (constraintWidgetN != null) {
                iC2 = constraintWidgetN.f14086A.c();
            }
            if (dependencyNodeI2 != null) {
                WidgetRun.b(dependencyNode, dependencyNodeI2, -iC2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.f14141z;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.f14087B;
            DependencyNode dependencyNodeI3 = WidgetRun.i(constraintAnchor3, 1);
            int iC3 = constraintAnchor3.c();
            ConstraintWidget constraintWidgetM2 = m();
            if (constraintWidgetM2 != null) {
                iC3 = constraintWidgetM2.f14141z.c();
            }
            if (dependencyNodeI3 != null) {
                WidgetRun.b(dependencyNode2, dependencyNodeI3, iC3);
            }
            DependencyNode dependencyNodeI4 = WidgetRun.i(constraintAnchor4, 1);
            int iC4 = constraintAnchor4.c();
            ConstraintWidget constraintWidgetN2 = n();
            if (constraintWidgetN2 != null) {
                iC4 = constraintWidgetN2.f14087B.c();
            }
            if (dependencyNodeI4 != null) {
                WidgetRun.b(dependencyNode, dependencyNodeI4, -iC4);
            }
        }
        dependencyNode2.f14160a = this;
        dependencyNode.f14160a = this;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void e() {
        int i10 = 0;
        while (true) {
            ArrayList<WidgetRun> arrayList = this.f14183k;
            if (i10 >= arrayList.size()) {
                return;
            }
            arrayList.get(i10).e();
            i10++;
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final void f() {
        this.f14174c = null;
        Iterator<WidgetRun> it = this.f14183k.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final long j() {
        ArrayList<WidgetRun> arrayList = this.f14183k;
        int size = arrayList.size();
        long j10 = 0;
        for (int i10 = 0; i10 < size; i10++) {
            WidgetRun widgetRun = arrayList.get(i10);
            j10 = ((long) widgetRun.f14180i.f14165f) + widgetRun.j() + j10 + ((long) widgetRun.f14179h.f14165f);
        }
        return j10;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.WidgetRun
    public final boolean k() {
        ArrayList<WidgetRun> arrayList = this.f14183k;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!arrayList.get(i10).k()) {
                return false;
            }
        }
        return true;
    }

    public final ConstraintWidget m() {
        int i10 = 0;
        while (true) {
            ArrayList<WidgetRun> arrayList = this.f14183k;
            if (i10 >= arrayList.size()) {
                return null;
            }
            ConstraintWidget constraintWidget = arrayList.get(i10).f14173b;
            if (constraintWidget.f14109X != 8) {
                return constraintWidget;
            }
            i10++;
        }
    }

    public final ConstraintWidget n() {
        ArrayList<WidgetRun> arrayList = this.f14183k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ConstraintWidget constraintWidget = arrayList.get(size).f14173b;
            if (constraintWidget.f14109X != 8) {
                return constraintWidget;
            }
        }
        return null;
    }

    public final String toString() {
        String strConcat = "ChainRun ".concat(this.f14177f == 0 ? "horizontal : " : "vertical : ");
        for (WidgetRun widgetRun : this.f14183k) {
            strConcat = androidx.camera.camera2.pipe.internal.j.l(androidx.camera.camera2.pipe.internal.j.l(strConcat, "<") + widgetRun, "> ");
        }
        return strConcat;
    }
}
