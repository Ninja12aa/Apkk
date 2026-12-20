package be;

import java.lang.annotation.Annotation;

/* loaded from: classes3.dex */
class l1 {

    /* renamed from: a, reason: collision with root package name */
    private final Class f5553a;

    /* renamed from: b, reason: collision with root package name */
    private final Class f5554b;

    /* renamed from: c, reason: collision with root package name */
    private final Class f5555c;

    /* renamed from: d, reason: collision with root package name */
    private final String f5556d;

    public l1(t tVar, Annotation annotation) {
        this.f5554b = tVar.getDeclaringClass();
        this.f5553a = annotation.annotationType();
        this.f5556d = tVar.getName();
        this.f5555c = tVar.getType();
    }

    private boolean a(l1 l1Var) {
        if (l1Var == this) {
            return true;
        }
        if (l1Var.f5553a == this.f5553a && l1Var.f5554b == this.f5554b && l1Var.f5555c == this.f5555c) {
            return l1Var.f5556d.equals(this.f5556d);
        }
        return false;
    }

    public boolean equals(Object obj) {
        if (obj instanceof l1) {
            return a((l1) obj);
        }
        return false;
    }

    public int hashCode() {
        return this.f5556d.hashCode() ^ this.f5554b.hashCode();
    }

    public String toString() {
        return String.format("key '%s' for %s", this.f5556d, this.f5554b);
    }
}
