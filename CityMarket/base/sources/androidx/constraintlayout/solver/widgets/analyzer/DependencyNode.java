package androidx.constraintlayout.solver.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class DependencyNode implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WidgetRun f14163d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f14165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14166g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WidgetRun f14160a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14161b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f14162c = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Type f14164e = Type.UNKNOWN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14167h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f14168i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f14169j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f14170k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f14171l = new ArrayList();

    public enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f14163d = widgetRun;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.c
    public final void a(c cVar) {
        ArrayList<DependencyNode> arrayList = this.f14171l;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f14169j) {
                return;
            }
        }
        this.f14162c = true;
        WidgetRun widgetRun = this.f14160a;
        if (widgetRun != null) {
            widgetRun.a(this);
        }
        if (this.f14161b) {
            this.f14163d.a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i10 = 0;
        for (DependencyNode dependencyNode2 : arrayList) {
            if (!(dependencyNode2 instanceof e)) {
                i10++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i10 == 1 && dependencyNode.f14169j) {
            e eVar = this.f14168i;
            if (eVar != null) {
                if (!eVar.f14169j) {
                    return;
                } else {
                    this.f14165f = this.f14167h * eVar.f14166g;
                }
            }
            d(dependencyNode.f14166g + this.f14165f);
        }
        WidgetRun widgetRun2 = this.f14160a;
        if (widgetRun2 != null) {
            widgetRun2.a(this);
        }
    }

    public final void b(WidgetRun widgetRun) {
        this.f14170k.add(widgetRun);
        if (this.f14169j) {
            widgetRun.a(widgetRun);
        }
    }

    public final void c() {
        this.f14171l.clear();
        this.f14170k.clear();
        this.f14169j = false;
        this.f14166g = 0;
        this.f14162c = false;
        this.f14161b = false;
    }

    public void d(int i10) {
        if (this.f14169j) {
            return;
        }
        this.f14169j = true;
        this.f14166g = i10;
        for (c cVar : this.f14170k) {
            cVar.a(cVar);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f14163d.f14173b.f14110Y);
        sb2.append(":");
        sb2.append(this.f14164e);
        sb2.append("(");
        sb2.append(this.f14169j ? Integer.valueOf(this.f14166g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f14171l.size());
        sb2.append(":d=");
        sb2.append(this.f14170k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
