package Ed;

import Md.InterfaceC0894a;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.h0;
import p394yd.i0;

/* JADX INFO: compiled from: ReflectJavaMember.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class C extends y implements Md.d, Md.r, Md.p {
    @Override // Md.r
    public final boolean I() {
        return Modifier.isStatic(J().getModifiers());
    }

    @NotNull
    public abstract Member J();

    /* JADX WARN: Code duplicated, block: B:45:0x0100  */
    @NotNull
    public final ArrayList K(@NotNull Type[] parameterTypes, @NotNull Annotation[][] parameterAnnotations, boolean z10) throws IllegalAccessException, InvocationTargetException {
        Method method;
        ArrayList arrayList;
        String str;
        boolean z11;
        C0607c.a aVar;
        Intrinsics.checkNotNullParameter(parameterTypes, "parameterTypes");
        Intrinsics.checkNotNullParameter(parameterAnnotations, "parameterAnnotations");
        ArrayList arrayList2 = new ArrayList(parameterTypes.length);
        C0607c c0607c = C0607c.f1767a;
        Member member = J();
        c0607c.getClass();
        Intrinsics.checkNotNullParameter(member, "member");
        C0607c.a aVar2 = C0607c.f1768b;
        if (aVar2 == null) {
            synchronized (c0607c) {
                aVar2 = C0607c.f1768b;
                if (aVar2 == null) {
                    Intrinsics.checkNotNullParameter(member, "member");
                    Class<?> cls = member.getClass();
                    try {
                        aVar = new C0607c.a(cls.getMethod("getParameters", null), C0610f.d(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
                    } catch (NoSuchMethodException unused) {
                        aVar = new C0607c.a(null, null);
                    }
                    C0607c.f1768b = aVar;
                    aVar2 = aVar;
                }
            }
        }
        Method method2 = aVar2.f1769a;
        if (method2 == null || (method = aVar2.f1770b) == null) {
            arrayList = null;
        } else {
            Object objInvoke = method2.invoke(member, null);
            Intrinsics.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) objInvoke;
            arrayList = new ArrayList(objArr.length);
            for (Object obj : objArr) {
                Object objInvoke2 = method.invoke(obj, null);
                Intrinsics.d(objInvoke2, "null cannot be cast to non-null type kotlin.String");
                arrayList.add((String) objInvoke2);
            }
        }
        int size = arrayList != null ? arrayList.size() - parameterTypes.length : 0;
        int length = parameterTypes.length;
        for (int i10 = 0; i10 < length; i10++) {
            H.a aVar3 = H.f1749a;
            Type type = parameterTypes[i10];
            aVar3.getClass();
            H hA = H.a.a(type);
            if (arrayList != null) {
                str = (String) CollectionsKt.K(i10 + size, arrayList);
                if (str == null) {
                    throw new IllegalStateException(("No parameter with index " + i10 + '+' + size + " (name=" + getName() + " type=" + hA + ") in " + this).toString());
                }
            } else {
                str = null;
            }
            if (z10) {
                Intrinsics.checkNotNullParameter(parameterTypes, "<this>");
                z11 = true;
                if (i10 != parameterTypes.length - 1) {
                    z11 = false;
                }
            } else {
                z11 = false;
            }
            arrayList2.add(new J(hA, parameterAnnotations[i10], str, z11));
        }
        return arrayList2;
    }

    @Override // Md.d
    public final InterfaceC0894a a(p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Member memberJ = J();
        Intrinsics.d(memberJ, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberJ).getDeclaredAnnotations();
        if (declaredAnnotations != null) {
            return C0614j.a(declaredAnnotations, fqName);
        }
        return null;
    }

    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof C) && Intrinsics.a(J(), ((C) obj).J());
    }

    @Override // Md.p
    public final u g() {
        Class<?> declaringClass = J().getDeclaringClass();
        Intrinsics.checkNotNullExpressionValue(declaringClass, "getDeclaringClass(...)");
        return new u(declaringClass);
    }

    @Override // Md.d
    public final Collection getAnnotations() {
        Member memberJ = J();
        Intrinsics.d(memberJ, "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement");
        Annotation[] declaredAnnotations = ((AnnotatedElement) memberJ).getDeclaredAnnotations();
        return declaredAnnotations != null ? C0614j.b(declaredAnnotations) : EmptyList.f31207a;
    }

    @Override // Md.s
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.f getName() {
        String name = J().getName();
        return name != null ? p174kotlin.reflect.jvm.internal.impl.name.f.j(name) : p174kotlin.reflect.jvm.internal.impl.name.h.f32404b;
    }

    @Override // Md.r
    @NotNull
    public final i0 getVisibility() {
        int modifiers = J().getModifiers();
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
        return J().hashCode();
    }

    @Override // Md.r
    public final boolean isAbstract() {
        return Modifier.isAbstract(J().getModifiers());
    }

    @Override // Md.r
    public final boolean isFinal() {
        return Modifier.isFinal(J().getModifiers());
    }

    @NotNull
    public final String toString() {
        return getClass().getName() + ": " + J();
    }
}
