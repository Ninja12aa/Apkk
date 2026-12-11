package kotlin.jvm.internal;

import X2.R2;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class e implements Y4.c, d {

    /* renamed from: T, reason: collision with root package name */
    public static final Map f10552T;

    /* renamed from: S, reason: collision with root package name */
    public final Class f10553S;

    static {
        List f6 = G4.l.f(R4.a.class, R4.l.class, R4.p.class, R4.q.class, R4.r.class, R4.s.class, R4.t.class, R4.u.class, R4.v.class, R4.w.class, R4.b.class, R4.c.class, R4.d.class, R4.e.class, R4.f.class, R4.g.class, R4.h.class, R4.i.class, R4.j.class, R4.k.class, R4.m.class, R4.n.class, R4.o.class);
        ArrayList arrayList = new ArrayList(G4.m.i(f6, 10));
        int i5 = 0;
        for (Object obj : f6) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                G4.l.h();
                throw null;
            }
            arrayList.add(new F4.h((Class) obj, Integer.valueOf(i5)));
            i5 = i6;
        }
        f10552T = G4.v.g(arrayList);
    }

    public e(Class jClass) {
        l.f(jClass, "jClass");
        this.f10553S = jClass;
    }

    @Override // kotlin.jvm.internal.d
    public final Class a() {
        return this.f10553S;
    }

    public final String b() {
        String j;
        Class jClass = this.f10553S;
        l.f(jClass, "jClass");
        String str = null;
        if (jClass.isAnonymousClass()) {
            return null;
        }
        if (!jClass.isLocalClass()) {
            if (!jClass.isArray()) {
                String j6 = l.j(jClass.getName());
                return j6 == null ? jClass.getSimpleName() : j6;
            }
            Class<?> componentType = jClass.getComponentType();
            if (componentType.isPrimitive() && (j = l.j(componentType.getName())) != null) {
                str = j.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = jClass.getSimpleName();
        Method enclosingMethod = jClass.getEnclosingMethod();
        if (enclosingMethod != null) {
            return a5.o.p(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return a5.o.p(simpleName, enclosingConstructor.getName() + '$');
        }
        int f6 = a5.o.f(simpleName, '$', 0, 6);
        if (f6 == -1) {
            return simpleName;
        }
        String substring = simpleName.substring(f6 + 1, simpleName.length());
        l.e(substring, "substring(...)");
        return substring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof e) && R2.a(this).equals(R2.a((Y4.c) obj));
    }

    public final int hashCode() {
        return R2.a(this).hashCode();
    }

    public final String toString() {
        return this.f10553S.toString() + " (Kotlin reflection is not available)";
    }
}
