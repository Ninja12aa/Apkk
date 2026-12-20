package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: DependencyGraph.java */
/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.d f14185a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.constraintlayout.solver.widgets.d f14188d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BasicMeasure.b f14190f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final BasicMeasure.a f14191g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<i> f14192h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14186b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14187c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<WidgetRun> f14189e = new ArrayList<>();

    public d(androidx.constraintlayout.solver.widgets.d dVar) {
        new ArrayList();
        this.f14190f = null;
        this.f14191g = new BasicMeasure.a();
        this.f14192h = new ArrayList<>();
        this.f14185a = dVar;
        this.f14188d = dVar;
    }

    public final void a(DependencyNode dependencyNode, int i10, int i11, ArrayList arrayList, i iVar) {
        WidgetRun widgetRun = dependencyNode.f14163d;
        if (widgetRun.f14174c == null) {
            androidx.constraintlayout.solver.widgets.d dVar = this.f14185a;
            if (widgetRun == dVar.f14118d || widgetRun == dVar.f14120e) {
                return;
            }
            if (iVar == null) {
                iVar = new i(widgetRun, i11);
                arrayList.add(iVar);
            }
            widgetRun.f14174c = iVar;
            iVar.f14197b.add(widgetRun);
            DependencyNode dependencyNode2 = widgetRun.f14179h;
            for (c cVar : dependencyNode2.f14170k) {
                if (cVar instanceof DependencyNode) {
                    a((DependencyNode) cVar, i10, 0, arrayList, iVar);
                }
            }
            DependencyNode dependencyNode3 = widgetRun.f14180i;
            for (c cVar2 : dependencyNode3.f14170k) {
                if (cVar2 instanceof DependencyNode) {
                    a((DependencyNode) cVar2, i10, 1, arrayList, iVar);
                }
            }
            if (i10 == 1 && (widgetRun instanceof j)) {
                for (c cVar3 : ((j) widgetRun).f14198k.f14170k) {
                    if (cVar3 instanceof DependencyNode) {
                        a((DependencyNode) cVar3, i10, 2, arrayList, iVar);
                    }
                }
            }
            Iterator it = dependencyNode2.f14171l.iterator();
            while (it.hasNext()) {
                a((DependencyNode) it.next(), i10, 0, arrayList, iVar);
            }
            Iterator it2 = dependencyNode3.f14171l.iterator();
            while (it2.hasNext()) {
                a((DependencyNode) it2.next(), i10, 1, arrayList, iVar);
            }
            if (i10 == 1 && (widgetRun instanceof j)) {
                Iterator it3 = ((j) widgetRun).f14198k.f14171l.iterator();
                while (it3.hasNext()) {
                    a((DependencyNode) it3.next(), i10, 2, arrayList, iVar);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:129:0x0278 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:131:0x027c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:143:0x02c5  */
    public final void b(androidx.constraintlayout.solver.widgets.d dVar) {
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        int iJ;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        h hVar;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7;
        androidx.constraintlayout.solver.widgets.d dVar2 = dVar;
        Iterator<ConstraintWidget> it = dVar2.f31002e0.iterator();
        while (it.hasNext()) {
            ConstraintWidget next = it.next();
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = next.f14095J;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = dimensionBehaviourArr[0];
            ConstraintWidget.DimensionBehaviour dimensionBehaviour9 = dimensionBehaviourArr[1];
            if (next.f14109X == 8) {
                next.f14112a = true;
            } else {
                float f10 = next.f14130o;
                if (f10 < 1.0f && dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f14125j = 2;
                }
                float f11 = next.f14133r;
                if (f11 < 1.0f && dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    next.f14126k = 2;
                }
                if (next.f14099N > 0.0f) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour10 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviour8 == dimensionBehaviour10 && (dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour9 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f14125j = 3;
                    } else if (dimensionBehaviour9 == dimensionBehaviour10 && (dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT || dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        next.f14126k = 3;
                    } else if (dimensionBehaviour8 == dimensionBehaviour10 && dimensionBehaviour9 == dimensionBehaviour10) {
                        if (next.f14125j == 0) {
                            next.f14125j = 3;
                        }
                        if (next.f14126k == 0) {
                            next.f14126k = 3;
                        }
                    }
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour11 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                ConstraintAnchor constraintAnchor = next.f14086A;
                ConstraintAnchor constraintAnchor2 = next.f14140y;
                if (dimensionBehaviour8 == dimensionBehaviour11 && next.f14125j == 1 && (constraintAnchor2.f14081d == null || constraintAnchor.f14081d == null)) {
                    dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintAnchor constraintAnchor3 = next.f14087B;
                ConstraintAnchor constraintAnchor4 = next.f14141z;
                if (dimensionBehaviour9 == dimensionBehaviour11 && next.f14126k == 1 && (constraintAnchor4.f14081d == null || constraintAnchor3.f14081d == null)) {
                    dimensionBehaviour9 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                }
                ConstraintWidget.DimensionBehaviour dimensionBehaviour12 = dimensionBehaviour9;
                h hVar2 = next.f14118d;
                hVar2.f14175d = dimensionBehaviour8;
                int i10 = next.f14125j;
                hVar2.f14172a = i10;
                j jVar = next.f14120e;
                jVar.f14175d = dimensionBehaviour12;
                int i11 = next.f14126k;
                jVar.f14172a = i11;
                Iterator<ConstraintWidget> it2 = it;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour13 = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
                if ((dimensionBehaviour8 == dimensionBehaviour13 || dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) && (dimensionBehaviour12 == dimensionBehaviour13 || dimensionBehaviour12 == ConstraintWidget.DimensionBehaviour.FIXED || dimensionBehaviour12 == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT)) {
                    int iM = next.m();
                    if (dimensionBehaviour8 == dimensionBehaviour13) {
                        iM = (dVar.m() - constraintAnchor2.f14082e) - constraintAnchor.f14082e;
                        dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.FIXED;
                    }
                    int i12 = iM;
                    int iJ2 = next.j();
                    if (dimensionBehaviour12 == dimensionBehaviour13) {
                        iJ = (dVar.j() - constraintAnchor4.f14082e) - constraintAnchor3.f14082e;
                        dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
                    } else {
                        dimensionBehaviour = dimensionBehaviour12;
                        iJ = iJ2;
                    }
                    f(next, dimensionBehaviour8, i12, dimensionBehaviour, iJ);
                    hVar2.f14176e.d(next.m());
                    jVar.f14176e.d(next.j());
                    next.f14112a = true;
                } else {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = dVar2.f14095J;
                    ConstraintAnchor[] constraintAnchorArr = next.f14092G;
                    if (dimensionBehaviour8 == dimensionBehaviour11 && (dimensionBehaviour12 == (dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour12 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i10 == 3) {
                            if (dimensionBehaviour12 == dimensionBehaviour7) {
                                f(next, dimensionBehaviour7, 0, dimensionBehaviour7, 0);
                            }
                            int iJ3 = next.j();
                            int i13 = (int) ((iJ3 * next.f14099N) + 0.5f);
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour14 = ConstraintWidget.DimensionBehaviour.FIXED;
                            f(next, dimensionBehaviour14, i13, dimensionBehaviour14, iJ3);
                            hVar2.f14176e.d(next.m());
                            jVar.f14176e.d(next.j());
                            next.f14112a = true;
                        } else {
                            hVar = hVar2;
                            if (i10 == 1) {
                                f(next, dimensionBehaviour7, 0, dimensionBehaviour12, 0);
                                hVar.f14176e.f14193m = next.m();
                            } else {
                                dimensionBehaviour2 = dimensionBehaviour12;
                                if (i10 == 2) {
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour15 = dimensionBehaviourArr2[0];
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour16 = ConstraintWidget.DimensionBehaviour.FIXED;
                                    if (dimensionBehaviour15 == dimensionBehaviour16 || dimensionBehaviour15 == dimensionBehaviour13) {
                                        f(next, dimensionBehaviour16, (int) ((f10 * dVar.m()) + 0.5f), dimensionBehaviour2, next.j());
                                        hVar.f14176e.d(next.m());
                                        jVar.f14176e.d(next.j());
                                        next.f14112a = true;
                                    }
                                } else if (constraintAnchorArr[0].f14081d == null || constraintAnchorArr[1].f14081d == null) {
                                    f(next, dimensionBehaviour7, 0, dimensionBehaviour2, 0);
                                    hVar.f14176e.d(next.m());
                                    jVar.f14176e.d(next.j());
                                    next.f14112a = true;
                                }
                            }
                        }
                        it = it2;
                    } else {
                        dimensionBehaviour2 = dimensionBehaviour12;
                        hVar = hVar2;
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour11 && (dimensionBehaviour8 == (dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour8 == ConstraintWidget.DimensionBehaviour.FIXED)) {
                        if (i11 == 3) {
                            if (dimensionBehaviour8 == dimensionBehaviour6) {
                                f(next, dimensionBehaviour6, 0, dimensionBehaviour6, 0);
                            }
                            int iM2 = next.m();
                            float f12 = next.f14099N;
                            if (next.f14100O == -1) {
                                f12 = 1.0f / f12;
                            }
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour17 = ConstraintWidget.DimensionBehaviour.FIXED;
                            f(next, dimensionBehaviour17, iM2, dimensionBehaviour17, (int) ((iM2 * f12) + 0.5f));
                            hVar.f14176e.d(next.m());
                            jVar.f14176e.d(next.j());
                            next.f14112a = true;
                        } else if (i11 == 1) {
                            f(next, dimensionBehaviour8, 0, dimensionBehaviour6, 0);
                            jVar.f14176e.f14193m = next.j();
                        } else if (i11 == 2) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour18 = dimensionBehaviourArr2[1];
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour19 = ConstraintWidget.DimensionBehaviour.FIXED;
                            if (dimensionBehaviour18 == dimensionBehaviour19 || dimensionBehaviour18 == dimensionBehaviour13) {
                                f(next, dimensionBehaviour8, next.m(), dimensionBehaviour19, (int) ((f11 * dVar.j()) + 0.5f));
                                hVar.f14176e.d(next.m());
                                jVar.f14176e.d(next.j());
                                next.f14112a = true;
                            } else if (dimensionBehaviour8 == dimensionBehaviour11) {
                                if (i10 != 1) {
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour20 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                    f(next, dimensionBehaviour20, 0, dimensionBehaviour20, 0);
                                    hVar.f14176e.f14193m = next.m();
                                    jVar.f14176e.f14193m = next.j();
                                } else {
                                    ConstraintWidget.DimensionBehaviour dimensionBehaviour21 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                    f(next, dimensionBehaviour21, 0, dimensionBehaviour21, 0);
                                    hVar.f14176e.f14193m = next.m();
                                    jVar.f14176e.f14193m = next.j();
                                }
                            }
                        } else if (constraintAnchorArr[2].f14081d == null || constraintAnchorArr[3].f14081d == null) {
                            f(next, dimensionBehaviour6, 0, dimensionBehaviour2, 0);
                            hVar.f14176e.d(next.m());
                            jVar.f14176e.d(next.j());
                            next.f14112a = true;
                        } else if (dimensionBehaviour8 == dimensionBehaviour11) {
                            if (i10 != 1) {
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour22 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                f(next, dimensionBehaviour22, 0, dimensionBehaviour22, 0);
                                hVar.f14176e.f14193m = next.m();
                                jVar.f14176e.f14193m = next.j();
                            } else {
                                ConstraintWidget.DimensionBehaviour dimensionBehaviour23 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                f(next, dimensionBehaviour23, 0, dimensionBehaviour23, 0);
                                hVar.f14176e.f14193m = next.m();
                                jVar.f14176e.f14193m = next.j();
                            }
                        }
                    } else if (dimensionBehaviour8 == dimensionBehaviour11 && dimensionBehaviour2 == dimensionBehaviour11) {
                        if (i10 != 1 || i11 == 1) {
                            ConstraintWidget.DimensionBehaviour dimensionBehaviour24 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                            f(next, dimensionBehaviour24, 0, dimensionBehaviour24, 0);
                            hVar.f14176e.f14193m = next.m();
                            jVar.f14176e.f14193m = next.j();
                        } else if (i11 == 2 && i10 == 2 && (((dimensionBehaviour3 = dimensionBehaviourArr2[0]) == (dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED) || dimensionBehaviour3 == dimensionBehaviour4) && ((dimensionBehaviour5 = dimensionBehaviourArr2[1]) == dimensionBehaviour4 || dimensionBehaviour5 == dimensionBehaviour4))) {
                            f(next, dimensionBehaviour4, (int) ((f10 * dVar.m()) + 0.5f), dimensionBehaviour4, (int) ((f11 * dVar.j()) + 0.5f));
                            hVar.f14176e.d(next.m());
                            jVar.f14176e.d(next.j());
                            next.f14112a = true;
                        }
                    }
                }
                dVar2 = dVar;
                it = it2;
            }
        }
    }

    public final void c() {
        ArrayList<WidgetRun> arrayList = this.f14189e;
        arrayList.clear();
        androidx.constraintlayout.solver.widgets.d dVar = this.f14188d;
        dVar.f14118d.f();
        j jVar = dVar.f14120e;
        jVar.f();
        arrayList.add(dVar.f14118d);
        arrayList.add(jVar);
        HashSet hashSet = null;
        for (ConstraintWidget constraintWidget : dVar.f31002e0) {
            if (constraintWidget instanceof androidx.constraintlayout.solver.widgets.f) {
                arrayList.add(new f(constraintWidget));
            } else {
                if (constraintWidget.r()) {
                    if (constraintWidget.f14114b == null) {
                        constraintWidget.f14114b = new b(constraintWidget, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f14114b);
                } else {
                    arrayList.add(constraintWidget.f14118d);
                }
                if (constraintWidget.s()) {
                    if (constraintWidget.f14116c == null) {
                        constraintWidget.f14116c = new b(constraintWidget, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(constraintWidget.f14116c);
                } else {
                    arrayList.add(constraintWidget.f14120e);
                }
                if (constraintWidget instanceof p159k0.a) {
                    arrayList.add(new g(constraintWidget));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator<WidgetRun> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().f();
        }
        for (WidgetRun widgetRun : arrayList) {
            if (widgetRun.f14173b != dVar) {
                widgetRun.d();
            }
        }
        ArrayList<i> arrayList2 = this.f14192h;
        arrayList2.clear();
        androidx.constraintlayout.solver.widgets.d dVar2 = this.f14185a;
        e(dVar2.f14118d, 0, arrayList2);
        e(dVar2.f14120e, 1, arrayList2);
        this.f14186b = false;
    }

    public final int d(androidx.constraintlayout.solver.widgets.d dVar, int i10) {
        ArrayList<i> arrayList;
        int i11;
        int i12;
        long j10;
        float f10;
        long j11;
        ArrayList<i> arrayList2 = this.f14192h;
        int size = arrayList2.size();
        int i13 = 0;
        long jMax = 0;
        while (i13 < size) {
            WidgetRun widgetRun = arrayList2.get(i13).f14196a;
            if (!(widgetRun instanceof b) ? !(i10 != 0 ? (widgetRun instanceof j) : (widgetRun instanceof h)) : ((b) widgetRun).f14177f != i10) {
                DependencyNode dependencyNode = (i10 == 0 ? dVar.f14118d : dVar.f14120e).f14179h;
                DependencyNode dependencyNode2 = (i10 == 0 ? dVar.f14118d : dVar.f14120e).f14180i;
                boolean zContains = widgetRun.f14179h.f14171l.contains(dependencyNode);
                DependencyNode dependencyNode3 = widgetRun.f14180i;
                boolean zContains2 = dependencyNode3.f14171l.contains(dependencyNode2);
                long j12 = widgetRun.j();
                DependencyNode dependencyNode4 = widgetRun.f14179h;
                if (zContains && zContains2) {
                    long jB = i.b(dependencyNode4, 0L);
                    ArrayList<i> arrayList3 = arrayList2;
                    i11 = size;
                    long jA = i.a(dependencyNode3, 0L);
                    long j13 = jB - j12;
                    int i14 = dependencyNode3.f14165f;
                    arrayList = arrayList3;
                    i12 = i13;
                    if (j13 >= (-i14)) {
                        j13 += (long) i14;
                    }
                    long j14 = (-jA) - j12;
                    long j15 = dependencyNode4.f14165f;
                    long j16 = j14 - j15;
                    if (j16 >= j15) {
                        j16 -= j15;
                    }
                    ConstraintWidget constraintWidget = widgetRun.f14173b;
                    if (i10 == 0) {
                        f10 = constraintWidget.f14106U;
                    } else if (i10 == 1) {
                        f10 = constraintWidget.f14107V;
                    } else {
                        constraintWidget.getClass();
                        f10 = -1.0f;
                    }
                    if (f10 > 0.0f) {
                        j11 = (long) ((j13 / (1.0f - f10)) + (j16 / f10));
                    } else {
                        j11 = 0;
                    }
                    float f11 = j11;
                    j10 = (((long) dependencyNode4.f14165f) + ((((long) ((f11 * f10) + 0.5f)) + j12) + ((long) (((1.0f - f10) * f11) + 0.5f)))) - ((long) dependencyNode3.f14165f);
                } else {
                    arrayList = arrayList2;
                    i11 = size;
                    i12 = i13;
                    if (zContains) {
                        j10 = Math.max(i.b(dependencyNode4, dependencyNode4.f14165f), ((long) dependencyNode4.f14165f) + j12);
                    } else if (zContains2) {
                        j10 = Math.max(-i.a(dependencyNode3, dependencyNode3.f14165f), ((long) (-dependencyNode3.f14165f)) + j12);
                    } else {
                        j10 = (widgetRun.j() + ((long) dependencyNode4.f14165f)) - ((long) dependencyNode3.f14165f);
                    }
                }
            } else {
                arrayList = arrayList2;
                i11 = size;
                i12 = i13;
                j10 = 0;
            }
            jMax = Math.max(jMax, j10);
            i13 = i12 + 1;
            size = i11;
            arrayList2 = arrayList;
        }
        return (int) jMax;
    }

    public final void e(WidgetRun widgetRun, int i10, ArrayList<i> arrayList) {
        DependencyNode dependencyNode;
        Iterator it = widgetRun.f14179h.f14170k.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            dependencyNode = widgetRun.f14180i;
            if (!zHasNext) {
                break;
            }
            c cVar = (c) it.next();
            if (cVar instanceof DependencyNode) {
                a((DependencyNode) cVar, i10, 0, arrayList, null);
            } else if (cVar instanceof WidgetRun) {
                a(((WidgetRun) cVar).f14179h, i10, 0, arrayList, null);
            }
        }
        for (c cVar2 : dependencyNode.f14170k) {
            if (cVar2 instanceof DependencyNode) {
                a((DependencyNode) cVar2, i10, 1, arrayList, null);
            } else if (cVar2 instanceof WidgetRun) {
                a(((WidgetRun) cVar2).f14180i, i10, 1, arrayList, null);
            }
        }
        if (i10 == 1) {
            for (c cVar3 : ((j) widgetRun).f14198k.f14170k) {
                if (cVar3 instanceof DependencyNode) {
                    a((DependencyNode) cVar3, i10, 2, arrayList, null);
                }
            }
        }
    }

    public final void f(ConstraintWidget constraintWidget, ConstraintWidget.DimensionBehaviour dimensionBehaviour, int i10, ConstraintWidget.DimensionBehaviour dimensionBehaviour2, int i11) {
        BasicMeasure.a aVar = this.f14191g;
        aVar.f14150a = dimensionBehaviour;
        aVar.f14151b = dimensionBehaviour2;
        aVar.f14152c = i10;
        aVar.f14153d = i11;
        ((ConstraintLayout.c) this.f14190f).a(constraintWidget, aVar);
        constraintWidget.z(aVar.f14154e);
        constraintWidget.w(aVar.f14155f);
        constraintWidget.f14138w = aVar.f14157h;
        int i12 = aVar.f14156g;
        constraintWidget.f14103R = i12;
        constraintWidget.f14138w = i12 > 0;
    }

    public final void g() {
        a aVar;
        for (ConstraintWidget constraintWidget : this.f14185a.f31002e0) {
            if (!constraintWidget.f14112a) {
                ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget.f14095J;
                boolean z10 = false;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                int i10 = constraintWidget.f14125j;
                int i11 = constraintWidget.f14126k;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                boolean z11 = dimensionBehaviour == dimensionBehaviour3 || (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i10 == 1);
                if (dimensionBehaviour2 == dimensionBehaviour3 || (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                h hVar = constraintWidget.f14118d;
                e eVar = hVar.f14176e;
                boolean z12 = eVar.f14169j;
                j jVar = constraintWidget.f14120e;
                e eVar2 = jVar.f14176e;
                boolean z13 = eVar2.f14169j;
                if (z12 && z13) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                    f(constraintWidget, dimensionBehaviour4, eVar.f14166g, dimensionBehaviour4, eVar2.f14166g);
                    constraintWidget.f14112a = true;
                } else if (z12 && z10) {
                    f(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, eVar.f14166g, dimensionBehaviour3, eVar2.f14166g);
                    if (dimensionBehaviour2 == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        jVar.f14176e.f14193m = constraintWidget.j();
                    } else {
                        jVar.f14176e.d(constraintWidget.j());
                        constraintWidget.f14112a = true;
                    }
                } else if (z13 && z11) {
                    f(constraintWidget, dimensionBehaviour3, eVar.f14166g, ConstraintWidget.DimensionBehaviour.FIXED, eVar2.f14166g);
                    if (dimensionBehaviour == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        hVar.f14176e.f14193m = constraintWidget.m();
                    } else {
                        hVar.f14176e.d(constraintWidget.m());
                        constraintWidget.f14112a = true;
                    }
                }
                if (constraintWidget.f14112a && (aVar = jVar.f14199l) != null) {
                    aVar.d(constraintWidget.f14103R);
                }
            }
        }
    }
}
