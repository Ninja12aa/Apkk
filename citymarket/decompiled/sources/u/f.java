package u;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: d, reason: collision with root package name */
    m f34306d;

    /* renamed from: f, reason: collision with root package name */
    int f34308f;

    /* renamed from: g, reason: collision with root package name */
    public int f34309g;

    /* renamed from: a, reason: collision with root package name */
    public d f34303a = null;

    /* renamed from: b, reason: collision with root package name */
    public boolean f34304b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f34305c = false;

    /* renamed from: e, reason: collision with root package name */
    a f34307e = a.UNKNOWN;

    /* renamed from: h, reason: collision with root package name */
    int f34310h = 1;

    /* renamed from: i, reason: collision with root package name */
    g f34311i = null;

    /* renamed from: j, reason: collision with root package name */
    public boolean f34312j = false;

    /* renamed from: k, reason: collision with root package name */
    List f34313k = new ArrayList();

    /* renamed from: l, reason: collision with root package name */
    List f34314l = new ArrayList();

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

    public f(m mVar) {
        this.f34306d = mVar;
    }

    @Override // u.d
    public void a(d dVar) {
        Iterator it = this.f34314l.iterator();
        while (it.hasNext()) {
            if (!((f) it.next()).f34312j) {
                return;
            }
        }
        this.f34305c = true;
        d dVar2 = this.f34303a;
        if (dVar2 != null) {
            dVar2.a(this);
        }
        if (this.f34304b) {
            this.f34306d.a(this);
            return;
        }
        f fVar = null;
        int i10 = 0;
        for (f fVar2 : this.f34314l) {
            if (!(fVar2 instanceof g)) {
                i10++;
                fVar = fVar2;
            }
        }
        if (fVar != null && i10 == 1 && fVar.f34312j) {
            g gVar = this.f34311i;
            if (gVar != null) {
                if (!gVar.f34312j) {
                    return;
                } else {
                    this.f34308f = this.f34310h * gVar.f34309g;
                }
            }
            d(fVar.f34309g + this.f34308f);
        }
        d dVar3 = this.f34303a;
        if (dVar3 != null) {
            dVar3.a(this);
        }
    }

    public void b(d dVar) {
        this.f34313k.add(dVar);
        if (this.f34312j) {
            dVar.a(dVar);
        }
    }

    public void c() {
        this.f34314l.clear();
        this.f34313k.clear();
        this.f34312j = false;
        this.f34309g = 0;
        this.f34305c = false;
        this.f34304b = false;
    }

    public void d(int i10) {
        if (this.f34312j) {
            return;
        }
        this.f34312j = true;
        this.f34309g = i10;
        for (d dVar : this.f34313k) {
            dVar.a(dVar);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f34306d.f34339b.p());
        sb2.append(":");
        sb2.append(this.f34307e);
        sb2.append("(");
        sb2.append(this.f34312j ? Integer.valueOf(this.f34309g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f34314l.size());
        sb2.append(":d=");
        sb2.append(this.f34313k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
