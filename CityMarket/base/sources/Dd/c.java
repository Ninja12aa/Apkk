package Dd;

import Ed.C0610f;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.internal.ArrayIterator;
import p174kotlin.jvm.internal.C2981c;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.x;
import p174kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import p378xd.p;

/* JADX INFO: compiled from: ReflectKotlinClass.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f1301a = new c();

    private c() {
    }

    public static p174kotlin.reflect.jvm.internal.impl.resolve.constants.f a(Class cls) {
        int i10 = 0;
        while (cls.isArray()) {
            i10++;
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            p174kotlin.reflect.jvm.internal.impl.name.b bVarA = C0610f.a(cls);
            p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c cVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a;
            p174kotlin.reflect.jvm.internal.impl.name.c fqName = bVarA.a();
            cVar.getClass();
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            p174kotlin.reflect.jvm.internal.impl.name.b bVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31526i.get(fqName.f32390a);
            if (bVar != null) {
                bVarA = bVar;
            }
            return new p174kotlin.reflect.jvm.internal.impl.resolve.constants.f(bVarA, i10);
        }
        if (cls.equals(Void.TYPE)) {
            kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
            p174kotlin.reflect.jvm.internal.impl.name.c cVarG = p.a.f37496e.g();
            aVar.getClass();
            return new p174kotlin.reflect.jvm.internal.impl.resolve.constants.f(kotlin.reflect.jvm.internal.impl.name.b.a.b(cVarG), i10);
        }
        PrimitiveType primitiveType = JvmPrimitiveType.get(cls.getName()).getPrimitiveType();
        Intrinsics.checkNotNullExpressionValue(primitiveType, "getPrimitiveType(...)");
        if (i10 > 0) {
            kotlin.reflect.jvm.internal.impl.name.b.a aVar2 = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
            p174kotlin.reflect.jvm.internal.impl.name.c arrayTypeFqName = primitiveType.getArrayTypeFqName();
            aVar2.getClass();
            return new p174kotlin.reflect.jvm.internal.impl.resolve.constants.f(kotlin.reflect.jvm.internal.impl.name.b.a.b(arrayTypeFqName), i10 - 1);
        }
        kotlin.reflect.jvm.internal.impl.name.b.a aVar3 = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
        p174kotlin.reflect.jvm.internal.impl.name.c typeFqName = primitiveType.getTypeFqName();
        aVar3.getClass();
        return new p174kotlin.reflect.jvm.internal.impl.resolve.constants.f(kotlin.reflect.jvm.internal.impl.name.b.a.b(typeFqName), i10);
    }

    public static void b(@NotNull Class klass, @NotNull x.c visitor) throws InvocationTargetException {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        ArrayIterator arrayIteratorA = C2981c.a(klass.getDeclaredAnnotations());
        while (arrayIteratorA.hasNext()) {
            Annotation annotation = (Annotation) arrayIteratorA.next();
            Intrinsics.c(annotation);
            c(visitor, annotation);
        }
        visitor.a();
    }

    public static void c(x.c cVar, Annotation annotation) throws InvocationTargetException {
        Class clsB = p188ld.a.b(p188ld.a.a(annotation));
        x.a aVarB = cVar.b(C0610f.a(clsB), new b(annotation));
        if (aVarB != null) {
            f1301a.getClass();
            d(aVarB, annotation, clsB);
        }
    }

    public static void d(x.a aVar, Annotation annotation, Class cls) throws InvocationTargetException {
        ArrayIterator arrayIteratorA = C2981c.a(cls.getDeclaredMethods());
        while (arrayIteratorA.hasNext()) {
            Method method = (Method) arrayIteratorA.next();
            try {
                Object objInvoke = method.invoke(annotation, null);
                Intrinsics.c(objInvoke);
                p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(method.getName());
                Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
                Class<?> enclosingClass = objInvoke.getClass();
                if (enclosingClass.equals(Class.class)) {
                    aVar.b(fVarJ, a((Class) objInvoke));
                } else if (h.f1308a.contains(enclosingClass)) {
                    aVar.c(fVarJ, objInvoke);
                } else {
                    List<p174kotlin.reflect.c<? extends Object>> list = C0610f.f1773a;
                    Intrinsics.checkNotNullParameter(enclosingClass, "<this>");
                    if (Enum.class.isAssignableFrom(enclosingClass)) {
                        if (!enclosingClass.isEnum()) {
                            enclosingClass = enclosingClass.getEnclosingClass();
                        }
                        Intrinsics.c(enclosingClass);
                        p174kotlin.reflect.jvm.internal.impl.name.b bVarA = C0610f.a(enclosingClass);
                        p174kotlin.reflect.jvm.internal.impl.name.f fVarJ2 = p174kotlin.reflect.jvm.internal.impl.name.f.j(((Enum) objInvoke).name());
                        Intrinsics.checkNotNullExpressionValue(fVarJ2, "identifier(...)");
                        aVar.e(fVarJ, bVarA, fVarJ2);
                    } else if (Annotation.class.isAssignableFrom(enclosingClass)) {
                        Class<?>[] interfaces = enclosingClass.getInterfaces();
                        Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
                        Class cls2 = (Class) C2978n.E(interfaces);
                        Intrinsics.c(cls2);
                        x.a aVarD = aVar.d(C0610f.a(cls2), fVarJ);
                        if (aVarD != null) {
                            d(aVarD, (Annotation) objInvoke, cls2);
                        }
                    } else {
                        if (!enclosingClass.isArray()) {
                            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + objInvoke);
                        }
                        x.b bVarF = aVar.f(fVarJ);
                        if (bVarF != null) {
                            Class<?> componentType = enclosingClass.getComponentType();
                            int i10 = 0;
                            if (componentType.isEnum()) {
                                p174kotlin.reflect.jvm.internal.impl.name.b bVarA2 = C0610f.a(componentType);
                                Object[] objArr = (Object[]) objInvoke;
                                int length = objArr.length;
                                while (i10 < length) {
                                    Object obj = objArr[i10];
                                    Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
                                    p174kotlin.reflect.jvm.internal.impl.name.f fVarJ3 = p174kotlin.reflect.jvm.internal.impl.name.f.j(((Enum) obj).name());
                                    Intrinsics.checkNotNullExpressionValue(fVarJ3, "identifier(...)");
                                    bVarF.c(bVarA2, fVarJ3);
                                    i10++;
                                }
                            } else if (componentType.equals(Class.class)) {
                                Object[] objArr2 = (Object[]) objInvoke;
                                int length2 = objArr2.length;
                                while (i10 < length2) {
                                    Object obj2 = objArr2[i10];
                                    Intrinsics.d(obj2, "null cannot be cast to non-null type java.lang.Class<*>");
                                    bVarF.e(a((Class) obj2));
                                    i10++;
                                }
                            } else if (Annotation.class.isAssignableFrom(componentType)) {
                                Object[] objArr3 = (Object[]) objInvoke;
                                int length3 = objArr3.length;
                                while (i10 < length3) {
                                    Object obj3 = objArr3[i10];
                                    x.a aVarD2 = bVarF.d(C0610f.a(componentType));
                                    if (aVarD2 != null) {
                                        Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Annotation");
                                        d(aVarD2, (Annotation) obj3, componentType);
                                    }
                                    i10++;
                                }
                            } else {
                                Object[] objArr4 = (Object[]) objInvoke;
                                int length4 = objArr4.length;
                                while (i10 < length4) {
                                    bVarF.b(objArr4[i10]);
                                    i10++;
                                }
                            }
                            bVarF.a();
                        }
                    }
                }
            } catch (IllegalAccessException unused) {
            }
        }
        aVar.a();
    }
}
