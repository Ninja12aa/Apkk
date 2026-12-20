package Ed;

import Md.InterfaceC0894a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.N;
import p174kotlin.sequences.Sequence;
import p174kotlin.text.StringsKt;
import p394yd.h0;
import p394yd.i0;

/* JADX INFO: compiled from: ReflectJavaClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u extends y implements Md.d, Md.r, Md.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f1793a;

    public u(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f1793a = klass;
    }

    @Override // Md.g
    public final boolean B() {
        return this.f1793a.isInterface();
    }

    @Override // Md.g
    public final Collection D() {
        Class<?>[] declaredClasses = this.f1793a.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
        return p252pe.t.m(p252pe.t.l(p252pe.t.i(C2978n.l(declaredClasses), m.f1785a), n.f1786a));
    }

    @Override // Md.g
    public final Collection G() {
        Method[] declaredMethods = this.f1793a.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        return p252pe.t.m(p252pe.t.k(p252pe.t.h(C2978n.l(declaredMethods), new o(this)), t.f1792a));
    }

    @Override // Md.g
    @NotNull
    public final Sequence<Md.j> H() throws IllegalAccessException, InvocationTargetException {
        C0606b.f1761a.getClass();
        Class<?> clazz = this.f1793a;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Class[] clsArr = null;
        Method method = C0606b.a().f1764b;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            Intrinsics.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
            clsArr = (Class[]) objInvoke;
        }
        if (clsArr == null) {
            return p252pe.d.f34517a;
        }
        ArrayList arrayList = new ArrayList(clsArr.length);
        for (Class cls : clsArr) {
            arrayList.add(new w(cls));
        }
        return CollectionsKt.A(arrayList);
    }

    @Override // Md.r
    public final boolean I() {
        return Modifier.isStatic(this.f1793a.getModifiers());
    }

    @Override // Md.d
    public final InterfaceC0894a a(p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Class<?> cls = this.f1793a;
        if (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) {
            return null;
        }
        return C0614j.a(declaredAnnotations, fqName);
    }

    @Override // Md.g
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c d() {
        return C0610f.a(this.f1793a).a();
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof u) {
            if (Intrinsics.a(this.f1793a, ((u) obj).f1793a)) {
                return true;
            }
        }
        return false;
    }

    @Override // Md.d
    public final Collection getAnnotations() {
        Annotation[] declaredAnnotations;
        Class<?> cls = this.f1793a;
        return (cls == null || (declaredAnnotations = cls.getDeclaredAnnotations()) == null) ? EmptyList.f31207a : C0614j.b(declaredAnnotations);
    }

    @Override // Md.s
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.f getName() {
        Class<?> cls = this.f1793a;
        if (!cls.isAnonymousClass()) {
            return p174kotlin.reflect.jvm.internal.impl.name.f.j(cls.getSimpleName());
        }
        String missingDelimiterValue = cls.getName();
        Intrinsics.checkNotNullExpressionValue(missingDelimiterValue, "getName(...)");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "<this>");
        Intrinsics.checkNotNullParameter(".", "delimiter");
        Intrinsics.checkNotNullParameter(missingDelimiterValue, "missingDelimiterValue");
        int iH = StringsKt.H(0, 6, missingDelimiterValue, ".");
        if (iH != -1) {
            missingDelimiterValue = missingDelimiterValue.substring(1 + iH, missingDelimiterValue.length());
            Intrinsics.checkNotNullExpressionValue(missingDelimiterValue, "substring(...)");
        }
        return p174kotlin.reflect.jvm.internal.impl.name.f.j(missingDelimiterValue);
    }

    @Override // Md.y
    @NotNull
    public final ArrayList getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f1793a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new I(typeVariable));
        }
        return arrayList;
    }

    @Override // Md.r
    @NotNull
    public final i0 getVisibility() {
        int modifiers = this.f1793a.getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return h0.h.f38037c;
        }
        if (Modifier.isPrivate(modifiers)) {
            return h0.e.f38034c;
        }
        if (Modifier.isProtected(modifiers)) {
            return Modifier.isStatic(modifiers) ? Cd.c.f1082c : Cd.b.f1081c;
        }
        return Cd.a.f1080c;
    }

    public final int hashCode() {
        return this.f1793a.hashCode();
    }

    @Override // Md.r
    public final boolean isAbstract() {
        return Modifier.isAbstract(this.f1793a.getModifiers());
    }

    @Override // Md.r
    public final boolean isFinal() {
        return Modifier.isFinal(this.f1793a.getModifiers());
    }

    @Override // Md.g
    public final Collection m() {
        Constructor<?>[] declaredConstructors = this.f1793a.getDeclaredConstructors();
        Intrinsics.checkNotNullExpressionValue(declaredConstructors, "getDeclaredConstructors(...)");
        return p252pe.t.m(p252pe.t.k(p252pe.t.i(C2978n.l(declaredConstructors), p.f1788a), q.f1789a));
    }

    @Override // Md.g
    @NotNull
    public final Collection<Md.j> n() {
        Class<?> cls = this.f1793a;
        if (Intrinsics.a(cls, Object.class)) {
            return EmptyList.f31207a;
        }
        N n10 = new N(2);
        Type genericSuperclass = cls.getGenericSuperclass();
        n10.a(genericSuperclass != null ? genericSuperclass : Object.class);
        n10.b(cls.getGenericInterfaces());
        ArrayList<Object> arrayList = n10.f31224a;
        List listG = p174kotlin.collections.p.g(arrayList.toArray(new Type[arrayList.size()]));
        ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(listG, 10));
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            arrayList2.add(new w((Type) it.next()));
        }
        return arrayList2;
    }

    @Override // Md.g
    @NotNull
    public final ArrayList o() {
        C0606b.f1761a.getClass();
        Class<?> clazz = this.f1793a;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Method method = C0606b.a().f1766d;
        Object[] objArr = method != null ? (Object[]) method.invoke(clazz, null) : null;
        if (objArr == null) {
            objArr = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(new G(obj));
        }
        return arrayList;
    }

    @Override // Md.g
    public final boolean p() {
        return this.f1793a.isAnnotation();
    }

    @Override // Md.g
    public final u q() {
        Class<?> declaringClass = this.f1793a.getDeclaringClass();
        if (declaringClass != null) {
            return new u(declaringClass);
        }
        return null;
    }

    @Override // Md.g
    public final boolean r() throws IllegalAccessException, InvocationTargetException {
        C0606b.f1761a.getClass();
        Class<?> clazz = this.f1793a;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Boolean bool = null;
        Method method = C0606b.a().f1765c;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            Intrinsics.d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @NotNull
    public final String toString() {
        return u.class.getName() + ": " + this.f1793a;
    }

    @Override // Md.g
    public final boolean v() {
        return this.f1793a.isEnum();
    }

    @Override // Md.g
    public final Collection x() {
        Field[] declaredFields = this.f1793a.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        return p252pe.t.m(p252pe.t.k(p252pe.t.i(C2978n.l(declaredFields), r.f1790a), s.f1791a));
    }

    @Override // Md.g
    public final boolean y() throws IllegalAccessException, InvocationTargetException {
        C0606b.f1761a.getClass();
        Class<?> clazz = this.f1793a;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Boolean bool = null;
        Method method = C0606b.a().f1763a;
        if (method != null) {
            Object objInvoke = method.invoke(clazz, null);
            Intrinsics.d(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
            bool = (Boolean) objInvoke;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
