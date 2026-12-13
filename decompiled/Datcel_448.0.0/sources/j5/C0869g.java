package j5;

import a1.C0355g;
import d5.AbstractC0656c;
import d5.C0655b;
import g5.C0764g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: j5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0869g implements Iterable {

    /* renamed from: c, reason: collision with root package name */
    public static final C0655b f13391c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0869g f13392d;

    /* renamed from: a, reason: collision with root package name */
    public final Object f13393a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0656c f13394b;

    static {
        C0655b c0655b = new C0655b(d5.o.f11464a);
        f13391c = c0655b;
        f13392d = new C0869g(null, c0655b);
    }

    public C0869g(Object obj, AbstractC0656c abstractC0656c) {
        this.f13393a = obj;
        this.f13394b = abstractC0656c;
    }

    public final Object A(C0764g c0764g, InterfaceC0872j interfaceC0872j) {
        Object obj = this.f13393a;
        if (obj != null && interfaceC0872j.g(obj)) {
            return obj;
        }
        c0764g.getClass();
        d5.l lVar = new d5.l(c0764g);
        C0869g c0869g = this;
        while (lVar.hasNext()) {
            c0869g = (C0869g) c0869g.f13394b.k((o5.c) lVar.next());
            if (c0869g == null) {
                return null;
            }
            Object obj2 = c0869g.f13393a;
            if (obj2 != null && interfaceC0872j.g(obj2)) {
                return obj2;
            }
        }
        return null;
    }

    public final C0869g B(C0764g c0764g, Object obj) {
        boolean isEmpty = c0764g.isEmpty();
        AbstractC0656c abstractC0656c = this.f13394b;
        if (isEmpty) {
            return new C0869g(obj, abstractC0656c);
        }
        o5.c z8 = c0764g.z();
        C0869g c0869g = (C0869g) abstractC0656c.k(z8);
        if (c0869g == null) {
            c0869g = f13392d;
        }
        return new C0869g(this.f13393a, abstractC0656c.A(c0869g.B(c0764g.C(), obj), z8));
    }

    public final C0869g C(C0764g c0764g, C0869g c0869g) {
        if (c0764g.isEmpty()) {
            return c0869g;
        }
        o5.c z8 = c0764g.z();
        AbstractC0656c abstractC0656c = this.f13394b;
        C0869g c0869g2 = (C0869g) abstractC0656c.k(z8);
        if (c0869g2 == null) {
            c0869g2 = f13392d;
        }
        C0869g C8 = c0869g2.C(c0764g.C(), c0869g);
        return new C0869g(this.f13393a, C8.isEmpty() ? abstractC0656c.B(z8) : abstractC0656c.A(C8, z8));
    }

    public final C0869g D(C0764g c0764g) {
        if (c0764g.isEmpty()) {
            return this;
        }
        C0869g c0869g = (C0869g) this.f13394b.k(c0764g.z());
        return c0869g != null ? c0869g.D(c0764g.C()) : f13392d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0869g.class != obj.getClass()) {
            return false;
        }
        C0869g c0869g = (C0869g) obj;
        AbstractC0656c abstractC0656c = c0869g.f13394b;
        AbstractC0656c abstractC0656c2 = this.f13394b;
        if (abstractC0656c2 == null ? abstractC0656c != null : !abstractC0656c2.equals(abstractC0656c)) {
            return false;
        }
        Object obj2 = c0869g.f13393a;
        Object obj3 = this.f13393a;
        return obj3 == null ? obj2 == null : obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f13393a;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        AbstractC0656c abstractC0656c = this.f13394b;
        return hashCode + (abstractC0656c != null ? abstractC0656c.hashCode() : 0);
    }

    public final boolean i() {
        C0355g c0355g = i5.c.f12560b;
        Object obj = this.f13393a;
        if (obj != null && ((Boolean) obj).booleanValue()) {
            return true;
        }
        Iterator it = this.f13394b.iterator();
        while (it.hasNext()) {
            if (((C0869g) ((Map.Entry) it.next()).getValue()).i()) {
                return true;
            }
        }
        return false;
    }

    public final boolean isEmpty() {
        return this.f13393a == null && this.f13394b.isEmpty();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        ArrayList arrayList = new ArrayList();
        v(C0764g.f12192d, new U0.d(arrayList), null);
        return arrayList.iterator();
    }

    public final C0764g k(C0764g c0764g, InterfaceC0872j interfaceC0872j) {
        C0764g k2;
        Object obj = this.f13393a;
        if (obj != null && interfaceC0872j.g(obj)) {
            return C0764g.f12192d;
        }
        if (c0764g.isEmpty()) {
            return null;
        }
        o5.c z8 = c0764g.z();
        C0869g c0869g = (C0869g) this.f13394b.k(z8);
        if (c0869g == null || (k2 = c0869g.k(c0764g.C(), interfaceC0872j)) == null) {
            return null;
        }
        return new C0764g(z8).k(k2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableTree { value=");
        sb.append(this.f13393a);
        sb.append(", children={");
        for (Map.Entry entry : this.f13394b) {
            sb.append(((o5.c) entry.getKey()).f14664a);
            sb.append("=");
            sb.append(entry.getValue());
        }
        sb.append("} }");
        return sb.toString();
    }

    public final Object v(C0764g c0764g, InterfaceC0868f interfaceC0868f, Object obj) {
        for (Map.Entry entry : this.f13394b) {
            obj = ((C0869g) entry.getValue()).v(c0764g.v((o5.c) entry.getKey()), interfaceC0868f, obj);
        }
        Object obj2 = this.f13393a;
        return obj2 != null ? interfaceC0868f.e(c0764g, obj2, obj) : obj;
    }

    public final Object w(C0764g c0764g) {
        if (c0764g.isEmpty()) {
            return this.f13393a;
        }
        C0869g c0869g = (C0869g) this.f13394b.k(c0764g.z());
        if (c0869g != null) {
            return c0869g.w(c0764g.C());
        }
        return null;
    }

    public final C0869g x(o5.c cVar) {
        C0869g c0869g = (C0869g) this.f13394b.k(cVar);
        return c0869g != null ? c0869g : f13392d;
    }

    public final Object y(C0764g c0764g) {
        Object obj = this.f13393a;
        if (obj == null) {
            obj = null;
        }
        c0764g.getClass();
        d5.l lVar = new d5.l(c0764g);
        C0869g c0869g = this;
        while (lVar.hasNext()) {
            c0869g = (C0869g) c0869g.f13394b.k((o5.c) lVar.next());
            if (c0869g == null) {
                break;
            }
            Object obj2 = c0869g.f13393a;
            if (obj2 != null) {
                obj = obj2;
            }
        }
        return obj;
    }

    public final C0869g z(C0764g c0764g) {
        boolean isEmpty = c0764g.isEmpty();
        C0869g c0869g = f13392d;
        AbstractC0656c abstractC0656c = this.f13394b;
        if (!isEmpty) {
            o5.c z8 = c0764g.z();
            C0869g c0869g2 = (C0869g) abstractC0656c.k(z8);
            if (c0869g2 == null) {
                return this;
            }
            C0869g z9 = c0869g2.z(c0764g.C());
            AbstractC0656c B8 = z9.isEmpty() ? abstractC0656c.B(z8) : abstractC0656c.A(z9, z8);
            Object obj = this.f13393a;
            if (obj != null || !B8.isEmpty()) {
                return new C0869g(obj, B8);
            }
        } else if (!abstractC0656c.isEmpty()) {
            return new C0869g(null, abstractC0656c);
        }
        return c0869g;
    }

    public C0869g(Comparable comparable) {
        this(comparable, f13391c);
    }
}
