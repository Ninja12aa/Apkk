package q5;

import G4.s;
import Y2.AbstractC0411f0;
import java.util.List;

/* loaded from: classes.dex */
public final class n implements o5.d {

    /* renamed from: a, reason: collision with root package name */
    public final String f11581a;

    /* renamed from: b, reason: collision with root package name */
    public final o5.c f11582b;

    public n(String str, o5.c kind) {
        kotlin.jvm.internal.l.f(kind, "kind");
        this.f11581a = str;
        this.f11582b = kind;
    }

    @Override // o5.d
    public final int a(String name) {
        kotlin.jvm.internal.l.f(name, "name");
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // o5.d
    public final String b() {
        return this.f11581a;
    }

    @Override // o5.d
    public final AbstractC0411f0 c() {
        return this.f11582b;
    }

    @Override // o5.d
    public final int d() {
        return 0;
    }

    @Override // o5.d
    public final String e(int i5) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (kotlin.jvm.internal.l.a(this.f11581a, nVar.f11581a)) {
            if (kotlin.jvm.internal.l.a(this.f11582b, nVar.f11582b)) {
                return true;
            }
        }
        return false;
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
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final int hashCode() {
        return (this.f11582b.hashCode() * 31) + this.f11581a.hashCode();
    }

    @Override // o5.d
    public final o5.d i(int i5) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    @Override // o5.d
    public final boolean isInline() {
        return false;
    }

    @Override // o5.d
    public final boolean j(int i5) {
        throw new IllegalStateException("Primitive descriptor does not have elements");
    }

    public final String toString() {
        return "PrimitiveDescriptor(" + this.f11581a + ')';
    }
}
