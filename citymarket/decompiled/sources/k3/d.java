package k3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class d implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private final v f30050a;

    /* renamed from: c, reason: collision with root package name */
    private String f30052c;

    /* renamed from: d, reason: collision with root package name */
    private String f30053d;

    /* renamed from: f, reason: collision with root package name */
    private String f30055f;

    /* renamed from: b, reason: collision with root package name */
    private final List f30051b = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    protected String f30054e = null;

    d(v vVar, t3.b bVar) {
        this.f30050a = vVar;
        a(bVar);
    }

    private void a(t3.b bVar) {
        if (bVar != null) {
            this.f30052c = bVar.l("@controlName");
            this.f30053d = bVar.l("@controlType");
            this.f30054e = bVar.l("@class");
            this.f30055f = bVar.l("@caption");
            Iterator it = bVar.e("action").iterator();
            while (it.hasNext()) {
                f a10 = e.a(this, (t3.b) it.next());
                if (a10 != null) {
                    this.f30051b.add(a10);
                }
            }
        }
    }

    public Iterable b() {
        ArrayList arrayList = new ArrayList();
        for (f fVar : e()) {
            if (fVar.R0() == 1) {
                arrayList.add((b) fVar);
            }
        }
        return arrayList;
    }

    public String c() {
        return this.f30055f;
    }

    public String d() {
        return this.f30053d;
    }

    public List e() {
        return this.f30051b;
    }

    public v f() {
        return this.f30050a;
    }

    public p3.j g() {
        return u3.g0.f34475t.i(this.f30054e);
    }

    public String getName() {
        return this.f30052c;
    }
}
