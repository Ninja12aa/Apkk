package q5;

import Y2.AbstractC0411f0;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class o implements o5.d, b {

    /* renamed from: a, reason: collision with root package name */
    public final o5.d f11583a;

    /* renamed from: b, reason: collision with root package name */
    public final String f11584b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f11585c;

    public o(o5.d original) {
        kotlin.jvm.internal.l.f(original, "original");
        this.f11583a = original;
        this.f11584b = original.b() + '?';
        this.f11585c = k.a(original);
    }

    @Override // o5.d
    public final int a(String name) {
        kotlin.jvm.internal.l.f(name, "name");
        return this.f11583a.a(name);
    }

    @Override // o5.d
    public final String b() {
        return this.f11584b;
    }

    @Override // o5.d
    public final AbstractC0411f0 c() {
        return this.f11583a.c();
    }

    @Override // o5.d
    public final int d() {
        return this.f11583a.d();
    }

    @Override // o5.d
    public final String e(int i5) {
        return this.f11583a.e(i5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o) {
            return kotlin.jvm.internal.l.a(this.f11583a, ((o) obj).f11583a);
        }
        return false;
    }

    @Override // q5.b
    public final Set f() {
        return this.f11585c;
    }

    @Override // o5.d
    public final boolean g() {
        return true;
    }

    @Override // o5.d
    public final List getAnnotations() {
        return this.f11583a.getAnnotations();
    }

    @Override // o5.d
    public final List h(int i5) {
        return this.f11583a.h(i5);
    }

    public final int hashCode() {
        return this.f11583a.hashCode() * 31;
    }

    @Override // o5.d
    public final o5.d i(int i5) {
        return this.f11583a.i(i5);
    }

    @Override // o5.d
    public final boolean isInline() {
        return this.f11583a.isInline();
    }

    @Override // o5.d
    public final boolean j(int i5) {
        return this.f11583a.j(i5);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11583a);
        sb.append('?');
        return sb.toString();
    }
}
