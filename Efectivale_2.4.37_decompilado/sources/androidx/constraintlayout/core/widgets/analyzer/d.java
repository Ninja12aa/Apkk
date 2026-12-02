package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d implements Dependency {

    /* renamed from: d, reason: collision with root package name */
    n f2018d;

    /* renamed from: f, reason: collision with root package name */
    int f2020f;

    /* renamed from: g, reason: collision with root package name */
    public int f2021g;

    /* renamed from: a, reason: collision with root package name */
    public Dependency f2015a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2016b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f2017c = false;

    /* renamed from: e, reason: collision with root package name */
    a f2019e = a.UNKNOWN;

    /* renamed from: h, reason: collision with root package name */
    int f2022h = 1;

    /* renamed from: i, reason: collision with root package name */
    e f2023i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2024j = false;

    /* renamed from: k, reason: collision with root package name */
    List f2025k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    List f2026l = new ArrayList();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    enum a {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public d(n nVar) {
        this.f2018d = nVar;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void a(Dependency dependency) {
        Iterator it = this.f2026l.iterator();
        while (it.hasNext()) {
            if (!((d) it.next()).f2024j) {
                return;
            }
        }
        this.f2017c = true;
        Dependency dependency2 = this.f2015a;
        if (dependency2 != null) {
            dependency2.a(this);
        }
        if (this.f2016b) {
            this.f2018d.a(this);
            return;
        }
        d dVar = null;
        int i6 = 0;
        for (d dVar2 : this.f2026l) {
            if (!(dVar2 instanceof e)) {
                i6++;
                dVar = dVar2;
            }
        }
        if (dVar != null && i6 == 1 && dVar.f2024j) {
            e eVar = this.f2023i;
            if (eVar != null) {
                if (eVar.f2024j) {
                    this.f2020f = this.f2022h * eVar.f2021g;
                } else {
                    return;
                }
            }
            d(dVar.f2021g + this.f2020f);
        }
        Dependency dependency3 = this.f2015a;
        if (dependency3 != null) {
            dependency3.a(this);
        }
    }

    public void b(Dependency dependency) {
        this.f2025k.add(dependency);
        if (this.f2024j) {
            dependency.a(dependency);
        }
    }

    public void c() {
        this.f2026l.clear();
        this.f2025k.clear();
        this.f2024j = false;
        this.f2021g = 0;
        this.f2017c = false;
        this.f2016b = false;
    }

    public void d(int i6) {
        if (!this.f2024j) {
            this.f2024j = true;
            this.f2021g = i6;
            for (Dependency dependency : this.f2025k) {
                dependency.a(dependency);
            }
        }
    }

    public String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2018d.f2069b.t());
        sb.append(":");
        sb.append(this.f2019e);
        sb.append("(");
        if (this.f2024j) {
            obj = Integer.valueOf(this.f2021g);
        } else {
            obj = "unresolved";
        }
        sb.append(obj);
        sb.append(") <t=");
        sb.append(this.f2026l.size());
        sb.append(":d=");
        sb.append(this.f2025k.size());
        sb.append(">");
        return sb.toString();
    }
}
