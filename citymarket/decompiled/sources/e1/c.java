package e1;

import h1.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class c implements d1.a {

    /* renamed from: a, reason: collision with root package name */
    private final List f26548a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private Object f26549b;

    /* renamed from: c, reason: collision with root package name */
    private f1.d f26550c;

    /* renamed from: d, reason: collision with root package name */
    private a f26551d;

    public interface a {
        void a(List list);

        void b(List list);
    }

    c(f1.d dVar) {
        this.f26550c = dVar;
    }

    private void h(a aVar, Object obj) {
        if (this.f26548a.isEmpty() || aVar == null) {
            return;
        }
        if (obj == null || c(obj)) {
            aVar.b(this.f26548a);
        } else {
            aVar.a(this.f26548a);
        }
    }

    @Override // d1.a
    public void a(Object obj) {
        this.f26549b = obj;
        h(this.f26551d, obj);
    }

    abstract boolean b(p pVar);

    abstract boolean c(Object obj);

    public boolean d(String str) {
        Object obj = this.f26549b;
        return obj != null && c(obj) && this.f26548a.contains(str);
    }

    public void e(Iterable iterable) {
        this.f26548a.clear();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            p pVar = (p) it.next();
            if (b(pVar)) {
                this.f26548a.add(pVar.f28359a);
            }
        }
        if (this.f26548a.isEmpty()) {
            this.f26550c.c(this);
        } else {
            this.f26550c.a(this);
        }
        h(this.f26551d, this.f26549b);
    }

    public void f() {
        if (this.f26548a.isEmpty()) {
            return;
        }
        this.f26548a.clear();
        this.f26550c.c(this);
    }

    public void g(a aVar) {
        if (this.f26551d != aVar) {
            this.f26551d = aVar;
            h(aVar, this.f26549b);
        }
    }
}
