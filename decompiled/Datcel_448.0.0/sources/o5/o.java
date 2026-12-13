package o5;

import g5.C0764g;
import j5.AbstractC0876n;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public abstract class o implements s {

    /* renamed from: a, reason: collision with root package name */
    public final s f14689a;

    /* renamed from: b, reason: collision with root package name */
    public String f14690b;

    public o(s sVar) {
        this.f14689a = sVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        s sVar = (s) obj;
        if (sVar.isEmpty()) {
            return 1;
        }
        if (sVar instanceof f) {
            return -1;
        }
        AbstractC0876n.b("Node is not leaf node!", sVar.o());
        if ((this instanceof p) && (sVar instanceof j)) {
            return Double.valueOf(((p) this).f14691c).compareTo(((j) sVar).f14682c);
        }
        if ((this instanceof j) && (sVar instanceof p)) {
            return Double.valueOf(((p) sVar).f14691c).compareTo(((j) this).f14682c) * (-1);
        }
        o oVar = (o) sVar;
        int k2 = k();
        int k8 = oVar.k();
        if (B.j.a(k2, k8)) {
            return i(oVar);
        }
        if (k2 == 0 || k8 == 0) {
            throw null;
        }
        return k2 - k8;
    }

    @Override // o5.s
    public final c e(c cVar) {
        return null;
    }

    @Override // o5.s
    public final s f(C0764g c0764g, s sVar) {
        c z8 = c0764g.z();
        if (z8 == null) {
            return sVar;
        }
        boolean isEmpty = sVar.isEmpty();
        c cVar = c.f14662d;
        if (isEmpty && !z8.equals(cVar)) {
            return this;
        }
        boolean equals = c0764g.z().equals(cVar);
        boolean z9 = true;
        if (equals && c0764g.size() != 1) {
            z9 = false;
        }
        AbstractC0876n.c(z9);
        return l(z8, k.f14683e.f(c0764g.C(), sVar));
    }

    @Override // o5.s
    public final s g() {
        return this.f14689a;
    }

    @Override // o5.s
    public final boolean h(c cVar) {
        return false;
    }

    public abstract int i(o oVar);

    @Override // o5.s
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return Collections.EMPTY_LIST.iterator();
    }

    public abstract int k();

    @Override // o5.s
    public final s l(c cVar, s sVar) {
        return cVar.equals(c.f14662d) ? j(sVar) : sVar.isEmpty() ? this : k.f14683e.l(cVar, sVar).j(this.f14689a);
    }

    @Override // o5.s
    public final s m(C0764g c0764g) {
        return c0764g.isEmpty() ? this : c0764g.z().equals(c.f14662d) ? this.f14689a : k.f14683e;
    }

    @Override // o5.s
    public final boolean o() {
        return true;
    }

    @Override // o5.s
    public final int q() {
        return 0;
    }

    @Override // o5.s
    public final s r(c cVar) {
        return cVar.equals(c.f14662d) ? this.f14689a : k.f14683e;
    }

    @Override // o5.s
    public final Object s(boolean z8) {
        if (z8) {
            s sVar = this.f14689a;
            if (!sVar.isEmpty()) {
                HashMap hashMap = new HashMap();
                hashMap.put(".value", getValue());
                hashMap.put(".priority", sVar.getValue());
                return hashMap;
            }
        }
        return getValue();
    }

    @Override // o5.s
    public final Iterator t() {
        return Collections.EMPTY_LIST.iterator();
    }

    public final String toString() {
        String obj = s(true).toString();
        if (obj.length() <= 100) {
            return obj;
        }
        return obj.substring(0, 100) + "...";
    }

    @Override // o5.s
    public final String u() {
        if (this.f14690b == null) {
            this.f14690b = AbstractC0876n.e(n(1));
        }
        return this.f14690b;
    }

    public final String v(int i9) {
        int d4 = B.j.d(i9);
        if (d4 != 0 && d4 != 1) {
            throw new IllegalArgumentException("Unknown hash version: ".concat(h.e.s(i9)));
        }
        s sVar = this.f14689a;
        if (sVar.isEmpty()) {
            return StringUtils.EMPTY;
        }
        return "priority:" + sVar.n(i9) + TikaCoreProperties.NAMESPACE_PREFIX_DELIMITER;
    }
}
