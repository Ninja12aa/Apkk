package g5;

import a1.C0355g;
import a7.C0363a;
import j5.AbstractC0876n;
import j5.C0869g;
import j5.InterfaceC0872j;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import r2.AbstractC1195i;

/* renamed from: g5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0759b implements Iterable {

    /* renamed from: b, reason: collision with root package name */
    public static final C0759b f12169b = new C0759b(new C0869g(null));

    /* renamed from: a, reason: collision with root package name */
    public final C0869g f12170a;

    public C0759b(C0869g c0869g) {
        this.f12170a = c0869g;
    }

    public static o5.s w(C0764g c0764g, C0869g c0869g, o5.s sVar) {
        o5.c cVar;
        Object obj = c0869g.f13393a;
        if (obj != null) {
            return sVar.f(c0764g, (o5.s) obj);
        }
        Iterator it = c0869g.f13394b.iterator();
        o5.s sVar2 = null;
        while (true) {
            boolean hasNext = it.hasNext();
            cVar = o5.c.f14662d;
            if (!hasNext) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            C0869g c0869g2 = (C0869g) entry.getValue();
            o5.c cVar2 = (o5.c) entry.getKey();
            if (cVar2.equals(cVar)) {
                AbstractC0876n.b("Priority writes must always be leaf nodes", c0869g2.f13393a != null);
                sVar2 = (o5.s) c0869g2.f13393a;
            } else {
                sVar = w(c0764g.v(cVar2), c0869g2, sVar);
            }
        }
        return (sVar.m(c0764g).isEmpty() || sVar2 == null) ? sVar : sVar.f(c0764g.v(cVar), sVar2);
    }

    public static C0759b y(AbstractMap abstractMap) {
        C0869g c0869g = C0869g.f13392d;
        for (Map.Entry entry : abstractMap.entrySet()) {
            c0869g = c0869g.C((C0764g) entry.getKey(), new C0869g((o5.s) entry.getValue()));
        }
        return new C0759b(c0869g);
    }

    public static C0759b z(Map map) {
        C0869g c0869g = C0869g.f13392d;
        for (Map.Entry entry : map.entrySet()) {
            c0869g = c0869g.C(new C0764g((String) entry.getKey()), new C0869g(AbstractC1195i.a(entry.getValue(), o5.k.f14683e)));
        }
        return new C0759b(c0869g);
    }

    public final o5.s A(C0764g c0764g) {
        C0355g c0355g = InterfaceC0872j.f13399o;
        C0869g c0869g = this.f12170a;
        C0764g k2 = c0869g.k(c0764g, c0355g);
        if (k2 != null) {
            return ((o5.s) c0869g.w(k2)).m(C0764g.B(k2, c0764g));
        }
        return null;
    }

    public final HashMap B() {
        HashMap hashMap = new HashMap();
        P6.c cVar = new P6.c(hashMap);
        C0869g c0869g = this.f12170a;
        c0869g.getClass();
        c0869g.v(C0764g.f12192d, cVar, null);
        return hashMap;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != C0759b.class) {
            return false;
        }
        return ((C0759b) obj).B().equals(B());
    }

    public final int hashCode() {
        return B().hashCode();
    }

    public final C0759b i(C0764g c0764g, o5.s sVar) {
        if (c0764g.isEmpty()) {
            return new C0759b(new C0869g(sVar));
        }
        C0355g c0355g = InterfaceC0872j.f13399o;
        C0869g c0869g = this.f12170a;
        C0764g k2 = c0869g.k(c0764g, c0355g);
        if (k2 == null) {
            return new C0759b(c0869g.C(c0764g, new C0869g(sVar)));
        }
        C0764g B8 = C0764g.B(k2, c0764g);
        o5.s sVar2 = (o5.s) c0869g.w(k2);
        o5.c y8 = B8.y();
        return (y8 != null && y8.equals(o5.c.f14662d) && sVar2.m(B8.A()).isEmpty()) ? this : new C0759b(c0869g.B(k2, sVar2.f(B8, sVar)));
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f12170a.iterator();
    }

    public final C0759b k(C0764g c0764g, C0759b c0759b) {
        C0869g c0869g = c0759b.f12170a;
        C0363a c0363a = new C0363a(c0764g, 9);
        c0869g.getClass();
        return (C0759b) c0869g.v(C0764g.f12192d, c0363a, this);
    }

    public final String toString() {
        return "CompoundWrite{" + B().toString() + "}";
    }

    public final o5.s v(o5.s sVar) {
        return w(C0764g.f12192d, this.f12170a, sVar);
    }

    public final C0759b x(C0764g c0764g) {
        if (c0764g.isEmpty()) {
            return this;
        }
        o5.s A8 = A(c0764g);
        return A8 != null ? new C0759b(new C0869g(A8)) : new C0759b(this.f12170a.D(c0764g));
    }
}
