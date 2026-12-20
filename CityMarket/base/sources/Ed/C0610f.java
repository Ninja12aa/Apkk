package Ed;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Pair;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Ed.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: reflectClassUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0610f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final List<p174kotlin.reflect.c<? extends Object>> f1773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Map<Class<? extends Object>, Class<? extends Object>> f1774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Map<Class<? extends Object>, Class<? extends Object>> f1775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final Map<Class<? extends kotlin.f<?>>, Integer> f1776d;

    static {
        int i10 = 0;
        Class cls = Boolean.TYPE;
        p174kotlin.jvm.internal.K k10 = p174kotlin.jvm.internal.J.f31221a;
        List<p174kotlin.reflect.c<? extends Object>> listG = p174kotlin.collections.p.g(k10.b(cls), k10.b(Byte.TYPE), k10.b(Character.TYPE), k10.b(Double.TYPE), k10.b(Float.TYPE), k10.b(Integer.TYPE), k10.b(Long.TYPE), k10.b(Short.TYPE));
        f1773a = listG;
        List<p174kotlin.reflect.c<? extends Object>> list = listG;
        ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            p174kotlin.reflect.c cVar = (p174kotlin.reflect.c) it.next();
            arrayList.add(new Pair(p188ld.a.c(cVar), p188ld.a.d(cVar)));
        }
        f1774b = p174kotlin.collections.I.n(arrayList);
        List<p174kotlin.reflect.c<? extends Object>> list2 = f1773a;
        ArrayList arrayList2 = new ArrayList(p174kotlin.collections.q.m(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            p174kotlin.reflect.c cVar2 = (p174kotlin.reflect.c) it2.next();
            arrayList2.add(new Pair(p188ld.a.d(cVar2), p188ld.a.c(cVar2)));
        }
        f1775c = p174kotlin.collections.I.n(arrayList2);
        List listG2 = p174kotlin.collections.p.g(Function0.class, Function1.class, Function2.class, p203md.n.class, p203md.o.class, p203md.p.class, p203md.q.class, p203md.r.class, p203md.s.class, p203md.t.class, p203md.a.class, p203md.b.class, p203md.c.class, p203md.d.class, p203md.e.class, p203md.f.class, p203md.g.class, p203md.h.class, p203md.i.class, p203md.j.class, p203md.k.class, p203md.l.class, p203md.m.class);
        ArrayList arrayList3 = new ArrayList(p174kotlin.collections.q.m(listG2, 10));
        for (Object obj : listG2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p174kotlin.collections.p.l();
                throw null;
            }
            arrayList3.add(new Pair((Class) obj, Integer.valueOf(i10)));
            i10 = i11;
        }
        f1776d = p174kotlin.collections.I.n(arrayList3);
    }

    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.name.b a(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (cls.isPrimitive()) {
            throw new IllegalArgumentException("Can't compute ClassId for primitive type: " + cls);
        }
        if (cls.isArray()) {
            throw new IllegalArgumentException("Can't compute ClassId for array type: " + cls);
        }
        if (cls.getEnclosingMethod() == null && cls.getEnclosingConstructor() == null) {
            String simpleName = cls.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (simpleName.length() != 0) {
                Class<?> declaringClass = cls.getDeclaringClass();
                if (declaringClass != null) {
                    p174kotlin.reflect.jvm.internal.impl.name.b bVarA = a(declaringClass);
                    p174kotlin.reflect.jvm.internal.impl.name.f fVarJ = p174kotlin.reflect.jvm.internal.impl.name.f.j(cls.getSimpleName());
                    Intrinsics.checkNotNullExpressionValue(fVarJ, "identifier(...)");
                    return bVarA.d(fVarJ);
                }
                kotlin.reflect.jvm.internal.impl.name.b.a aVar = p174kotlin.reflect.jvm.internal.impl.name.b.f32384d;
                String name = cls.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                p174kotlin.reflect.jvm.internal.impl.name.c cVar = new p174kotlin.reflect.jvm.internal.impl.name.c(name);
                aVar.getClass();
                return kotlin.reflect.jvm.internal.impl.name.b.a.b(cVar);
            }
        }
        String name2 = cls.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        p174kotlin.reflect.jvm.internal.impl.name.c cVar2 = new p174kotlin.reflect.jvm.internal.impl.name.c(name2);
        p174kotlin.reflect.jvm.internal.impl.name.c cVarB = cVar2.b();
        kotlin.reflect.jvm.internal.impl.name.c.a aVar2 = p174kotlin.reflect.jvm.internal.impl.name.c.f32388c;
        p174kotlin.reflect.jvm.internal.impl.name.f fVarF = cVar2.f32390a.f();
        aVar2.getClass();
        return new p174kotlin.reflect.jvm.internal.impl.name.b(cVarB, kotlin.reflect.jvm.internal.impl.name.c.a.a(fVarF), true);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @NotNull
    public static final String b(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        if (!cls.isPrimitive()) {
            if (cls.isArray()) {
                String name = cls.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                return p174kotlin.text.n.n(name, '.', '/');
            }
            StringBuilder sb2 = new StringBuilder("L");
            String name2 = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
            sb2.append(p174kotlin.text.n.n(name2, '.', '/'));
            sb2.append(';');
            return sb2.toString();
        }
        String name3 = cls.getName();
        switch (name3.hashCode()) {
            case -1325958191:
                if (name3.equals("double")) {
                    return "D";
                }
                break;
            case 104431:
                if (name3.equals("int")) {
                    return "I";
                }
                break;
            case 3039496:
                if (name3.equals("byte")) {
                    return "B";
                }
                break;
            case 3052374:
                if (name3.equals("char")) {
                    return "C";
                }
                break;
            case 3327612:
                if (name3.equals("long")) {
                    return "J";
                }
                break;
            case 3625364:
                if (name3.equals("void")) {
                    return "V";
                }
                break;
            case 64711720:
                if (name3.equals("boolean")) {
                    return "Z";
                }
                break;
            case 97526364:
                if (name3.equals("float")) {
                    return "F";
                }
                break;
            case 109413500:
                if (name3.equals("short")) {
                    return "S";
                }
                break;
        }
        throw new IllegalArgumentException("Unsupported primitive type: " + cls);
    }

    @NotNull
    public static final List<Type> c(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (!(type instanceof ParameterizedType)) {
            return EmptyList.f31207a;
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        if (parameterizedType.getOwnerType() != null) {
            return p252pe.t.m(p252pe.t.j(p252pe.p.d(type, C0608d.f1771a), C0609e.f1772a));
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
        return C2978n.H(actualTypeArguments);
    }

    @NotNull
    public static final ClassLoader d(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        ClassLoader classLoader = cls.getClassLoader();
        if (classLoader != null) {
            return classLoader;
        }
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        Intrinsics.checkNotNullExpressionValue(systemClassLoader, "getSystemClassLoader(...)");
        return systemClassLoader;
    }
}
