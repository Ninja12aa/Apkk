package kotlin.jvm.internal;

import I7.w;
import a.AbstractC0345a;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import x7.C1496e;

/* loaded from: classes.dex */
public final class e implements N7.c, d {

    /* renamed from: b, reason: collision with root package name */
    public static final Map f13723b;

    /* renamed from: a, reason: collision with root package name */
    public final Class f13724a;

    static {
        List K8 = y7.h.K(I7.a.class, I7.l.class, I7.p.class, I7.q.class, I7.r.class, I7.s.class, I7.t.class, I7.u.class, I7.v.class, w.class, I7.b.class, I7.c.class, I7.d.class, I7.e.class, I7.f.class, I7.g.class, I7.h.class, I7.i.class, I7.j.class, I7.k.class, I7.m.class, I7.n.class, I7.o.class);
        ArrayList arrayList = new ArrayList(y7.i.L(K8));
        int i9 = 0;
        for (Object obj : K8) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                throw new ArithmeticException("Index overflow has happened.");
            }
            arrayList.add(new C1496e((Class) obj, Integer.valueOf(i9)));
            i9 = i10;
        }
        f13723b = y7.s.I(arrayList);
    }

    public e(Class jClass) {
        k.f(jClass, "jClass");
        this.f13724a = jClass;
    }

    @Override // kotlin.jvm.internal.d
    public final Class a() {
        return this.f13724a;
    }

    public final String b() {
        String g2;
        Class jClass = this.f13724a;
        k.f(jClass, "jClass");
        String str = null;
        if (jClass.isAnonymousClass() || jClass.isLocalClass()) {
            return null;
        }
        if (!jClass.isArray()) {
            String g9 = k.g(jClass.getName());
            return g9 == null ? jClass.getCanonicalName() : g9;
        }
        Class<?> componentType = jClass.getComponentType();
        if (componentType.isPrimitive() && (g2 = k.g(componentType.getName())) != null) {
            str = g2.concat("Array");
        }
        return str == null ? "kotlin.Array" : str;
    }

    public final String c() {
        String j9;
        Class jClass = this.f13724a;
        k.f(jClass, "jClass");
        String str = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            if (!jClass.isArray()) {
                String j10 = k.j(jClass.getName());
                return j10 == null ? jClass.getSimpleName() : j10;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (j9 = k.j(componentType.getName())) != null) {
                str = j9.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return P7.h.P(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return P7.h.P(simpleName, enclosingConstructor.getName() + '$', simpleName);
        }
        int indexOf = simpleName.indexOf(36, 0);
        if (indexOf == -1) {
            return simpleName;
        }
        String substring = simpleName.substring(indexOf + 1, simpleName.length());
        k.e(substring, "substring(...)");
        return substring;
    }

    public final boolean d(Object obj) {
        Class jClass = this.f13724a;
        k.f(jClass, "jClass");
        Map map = f13723b;
        k.d(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(jClass);
        if (num != null) {
            return v.c(num.intValue(), obj);
        }
        if (jClass.isPrimitive()) {
            jClass = AbstractC0345a.i(s.a(jClass));
        }
        return jClass.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && AbstractC0345a.i(this).equals(AbstractC0345a.i((N7.c) obj));
    }

    public final int hashCode() {
        return AbstractC0345a.i(this).hashCode();
    }

    public final String toString() {
        return this.f13724a + " (Kotlin reflection is not available)";
    }
}
