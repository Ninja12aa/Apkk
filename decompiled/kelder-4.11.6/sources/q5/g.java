package q5;

import G4.s;
import Y2.AbstractC0411f0;
import java.util.List;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public final class g implements o5.d {

    /* renamed from: a, reason: collision with root package name */
    public final o5.d f11559a;

    /* renamed from: b, reason: collision with root package name */
    public final o5.d f11560b;

    public g(o5.d keyDesc, o5.d valueDesc) {
        kotlin.jvm.internal.l.f(keyDesc, "keyDesc");
        kotlin.jvm.internal.l.f(valueDesc, "valueDesc");
        this.f11559a = keyDesc;
        this.f11560b = valueDesc;
    }

    @Override // o5.d
    public final int a(String name) {
        kotlin.jvm.internal.l.f(name, "name");
        Integer q2 = a5.o.q(name);
        if (q2 != null) {
            return q2.intValue();
        }
        throw new IllegalArgumentException(name.concat(" is not a valid map index"));
    }

    @Override // o5.d
    public final String b() {
        return "kotlin.collections.LinkedHashMap";
    }

    @Override // o5.d
    public final AbstractC0411f0 c() {
        return o5.f.f11451d;
    }

    @Override // o5.d
    public final int d() {
        return 2;
    }

    @Override // o5.d
    public final String e(int i5) {
        return String.valueOf(i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        gVar.getClass();
        return kotlin.jvm.internal.l.a(this.f11559a, gVar.f11559a) && kotlin.jvm.internal.l.a(this.f11560b, gVar.f11560b);
    }

    @Override // o5.d
    public final boolean g() {
        return false;
    }

    @Override // o5.d
    public final List getAnnotations() {
        return s.f1729S;
    }

    @Override // o5.d
    public final List h(int i5) {
        if (i5 >= 0) {
            return s.f1729S;
        }
        throw new IllegalArgumentException(AbstractC1781v.c(i5, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    public final int hashCode() {
        return this.f11560b.hashCode() + ((this.f11559a.hashCode() + 710441009) * 31);
    }

    @Override // o5.d
    public final o5.d i(int i5) {
        if (i5 < 0) {
            throw new IllegalArgumentException(AbstractC1781v.c(i5, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
        }
        int i6 = i5 % 2;
        if (i6 == 0) {
            return this.f11559a;
        }
        if (i6 == 1) {
            return this.f11560b;
        }
        throw new IllegalStateException("Unreached");
    }

    @Override // o5.d
    public final boolean isInline() {
        return false;
    }

    @Override // o5.d
    public final boolean j(int i5) {
        if (i5 >= 0) {
            return false;
        }
        throw new IllegalArgumentException(AbstractC1781v.c(i5, "Illegal index ", ", kotlin.collections.LinkedHashMap expects only non-negative indices").toString());
    }

    public final String toString() {
        return "kotlin.collections.LinkedHashMap(" + this.f11559a + ", " + this.f11560b + ')';
    }
}
