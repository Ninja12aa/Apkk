package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;

/* JADX INFO: compiled from: RunGroup.java */
/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WidgetRun f14196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<WidgetRun> f14197b = new ArrayList<>();

    public i(WidgetRun widgetRun, int i10) {
        this.f14196a = null;
        this.f14196a = widgetRun;
    }

    public static long a(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f14163d;
        if (widgetRun instanceof g) {
            return j10;
        }
        ArrayList arrayList = dependencyNode.f14170k;
        int size = arrayList.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) arrayList.get(i10);
            if (cVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) cVar;
                if (dependencyNode2.f14163d != widgetRun) {
                    jMin = Math.min(jMin, a(dependencyNode2, ((long) dependencyNode2.f14165f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f14180i) {
            return jMin;
        }
        long j11 = widgetRun.j();
        DependencyNode dependencyNode3 = widgetRun.f14179h;
        long j12 = j10 - j11;
        return Math.min(Math.min(jMin, a(dependencyNode3, j12)), j12 - ((long) dependencyNode3.f14165f));
    }

    public static long b(DependencyNode dependencyNode, long j10) {
        WidgetRun widgetRun = dependencyNode.f14163d;
        if (widgetRun instanceof g) {
            return j10;
        }
        ArrayList arrayList = dependencyNode.f14170k;
        int size = arrayList.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            c cVar = (c) arrayList.get(i10);
            if (cVar instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) cVar;
                if (dependencyNode2.f14163d != widgetRun) {
                    jMax = Math.max(jMax, b(dependencyNode2, ((long) dependencyNode2.f14165f) + j10));
                }
            }
        }
        if (dependencyNode != widgetRun.f14179h) {
            return jMax;
        }
        long j11 = widgetRun.j();
        DependencyNode dependencyNode3 = widgetRun.f14180i;
        long j12 = j10 + j11;
        return Math.max(Math.max(jMax, b(dependencyNode3, j12)), j12 - ((long) dependencyNode3.f14165f));
    }
}
