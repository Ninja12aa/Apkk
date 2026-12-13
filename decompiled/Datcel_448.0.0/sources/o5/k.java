package o5;

import d5.AbstractC0656c;
import d5.C0655b;
import g5.C0764g;
import java.util.Collections;
import java.util.Iterator;
import org.apache.tika.utils.StringUtils;

/* loaded from: classes.dex */
public final class k extends f {

    /* renamed from: e, reason: collision with root package name */
    public static final k f14683e = new k();

    @Override // o5.f, o5.s
    public final c e(c cVar) {
        return null;
    }

    @Override // o5.f
    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return sVar.isEmpty() && equals(sVar.g());
    }

    @Override // o5.f, o5.s
    public final s f(C0764g c0764g, s sVar) {
        return c0764g.isEmpty() ? sVar : l(c0764g.z(), f(c0764g.C(), sVar));
    }

    @Override // o5.f, o5.s
    public final Object getValue() {
        return null;
    }

    @Override // o5.f, o5.s
    public final boolean h(c cVar) {
        return false;
    }

    @Override // o5.f
    public final int hashCode() {
        return 0;
    }

    @Override // o5.f, java.lang.Comparable
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final int compareTo(s sVar) {
        return sVar.isEmpty() ? 0 : -1;
    }

    @Override // o5.f, o5.s
    public final boolean isEmpty() {
        return true;
    }

    @Override // o5.f, java.lang.Iterable
    public final Iterator iterator() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // o5.f, o5.s
    public final s l(c cVar, s sVar) {
        if (!sVar.isEmpty()) {
            c cVar2 = c.f14662d;
            if (!cVar.equals(cVar2)) {
                AbstractC0656c c0655b = new C0655b(f.f14668d);
                boolean equals = cVar.equals(cVar2);
                k kVar = f14683e;
                if (!equals) {
                    if (c0655b.i(cVar)) {
                        c0655b = c0655b.B(cVar);
                    }
                    if (!sVar.isEmpty()) {
                        c0655b = c0655b.A(sVar, cVar);
                    }
                    if (!c0655b.isEmpty()) {
                        return new f(c0655b, kVar);
                    }
                } else if (!c0655b.isEmpty()) {
                    return new f(c0655b, sVar);
                }
                return kVar;
            }
        }
        return this;
    }

    @Override // o5.f, o5.s
    public final String n(int i9) {
        return StringUtils.EMPTY;
    }

    @Override // o5.f, o5.s
    public final int q() {
        return 0;
    }

    @Override // o5.f, o5.s
    public final Object s(boolean z8) {
        return null;
    }

    @Override // o5.f, o5.s
    public final Iterator t() {
        return Collections.EMPTY_LIST.iterator();
    }

    @Override // o5.f
    public final String toString() {
        return "<Empty Node>";
    }

    @Override // o5.f, o5.s
    public final String u() {
        return StringUtils.EMPTY;
    }

    @Override // o5.f, o5.s
    public final s g() {
        return this;
    }

    @Override // o5.f, o5.s
    public final s j(s sVar) {
        return this;
    }

    @Override // o5.f, o5.s
    public final s m(C0764g c0764g) {
        return this;
    }

    @Override // o5.f, o5.s
    public final s r(c cVar) {
        return this;
    }
}
