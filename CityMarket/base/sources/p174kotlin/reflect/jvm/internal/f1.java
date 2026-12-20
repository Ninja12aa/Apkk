package p174kotlin.reflect.jvm.internal;

import Dd.e;
import Dd.j;
import Dd.k;
import Ed.C0610f;
import Ed.C0611g;
import Ed.y;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p046ce.C1514m;
import p046ce.C1516o;
import p046ce.J;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.I;
import p174kotlin.collections.l;
import p174kotlin.collections.q;
import p174kotlin.collections.u;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.E;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.L;
import p174kotlin.jvm.internal.o;
import p174kotlin.reflect.b;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.x;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.z;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$TypeParameter;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.protobuf.h;
import p174kotlin.reflect.n;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3385x;
import p394yd.P;
import p394yd.T;
import p409zd.g;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final c f31453a = new c("kotlin.jvm.JvmStatic");

    /* JADX INFO: compiled from: util.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31454a;

        static {
            int[] iArr = new int[PrimitiveType.values().length];
            try {
                iArr[PrimitiveType.BOOLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PrimitiveType.CHAR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PrimitiveType.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PrimitiveType.SHORT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PrimitiveType.INT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PrimitiveType.FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PrimitiveType.LONG.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PrimitiveType.DOUBLE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f31454a = iArr;
        }
    }

    @Nullable
    public static final AbstractC3099z a(@Nullable b bVar) {
        AbstractC3099z abstractC3099z = bVar instanceof AbstractC3099z ? (AbstractC3099z) bVar : null;
        if (abstractC3099z != null) {
            return abstractC3099z;
        }
        C3002h0 c3002h0B = b(bVar);
        return c3002h0B != null ? c3002h0B : c(bVar);
    }

    @Nullable
    public static final C3002h0 b(@Nullable Object obj) {
        C3002h0 c3002h0 = obj instanceof C3002h0 ? (C3002h0) obj : null;
        if (c3002h0 != null) {
            return c3002h0;
        }
        o oVar = obj instanceof o ? (o) obj : null;
        b bVarCompute = oVar != null ? oVar.compute() : null;
        if (bVarCompute instanceof C3002h0) {
            return (C3002h0) bVarCompute;
        }
        return null;
    }

    @Nullable
    public static final I0<?> c(@Nullable Object obj) {
        I0<?> i10 = obj instanceof I0 ? (I0) obj : null;
        if (i10 != null) {
            return i10;
        }
        E e10 = obj instanceof E ? (E) obj : null;
        b bVarCompute = e10 != null ? e10.compute() : null;
        if (bVarCompute instanceof I0) {
            return (I0) bVarCompute;
        }
        return null;
    }

    @NotNull
    public static final ArrayList d(@NotNull p409zd.a aVar) throws IllegalAccessException, InvocationTargetException {
        List listC;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        g annotations = aVar.getAnnotations();
        ArrayList<Annotation> arrayList = new ArrayList();
        Iterator<p409zd.c> it = annotations.iterator();
        while (true) {
            Annotation annotationJ = null;
            if (!it.hasNext()) {
                break;
            }
            p409zd.c next = it.next();
            T tJ = next.j();
            if (tJ instanceof Dd.b) {
                annotationJ = ((Dd.b) tJ).f1300b;
            } else if (tJ instanceof k.a) {
                y yVar = ((k.a) tJ).f1314b;
                C0611g c0611g = yVar instanceof C0611g ? (C0611g) yVar : null;
                if (c0611g != null) {
                    annotationJ = c0611g.f1777a;
                }
            } else {
                annotationJ = j(next);
            }
            if (annotationJ != null) {
                arrayList.add(annotationJ);
            }
        }
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (p188ld.a.b(p188ld.a.a((Annotation) it2.next())).getSimpleName().equals("Container")) {
                ArrayList arrayList2 = new ArrayList();
                for (Annotation annotation : arrayList) {
                    Class clsB = p188ld.a.b(p188ld.a.a(annotation));
                    if (!clsB.getSimpleName().equals("Container") || clsB.getAnnotation(L.class) == null) {
                        listC = C2979o.c(annotation);
                    } else {
                        Object objInvoke = clsB.getDeclaredMethod("value", null).invoke(annotation, null);
                        Intrinsics.d(objInvoke, "null cannot be cast to non-null type kotlin.Array<out kotlin.Annotation>");
                        listC = l.b((Annotation[]) objInvoke);
                    }
                    u.q(listC, arrayList2);
                }
                return arrayList2;
            }
        }
        return arrayList;
    }

    @Nullable
    public static final Object e(@NotNull Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isPrimitive()) {
                if (Intrinsics.a(cls, Boolean.TYPE)) {
                    return Boolean.FALSE;
                }
                if (Intrinsics.a(cls, Character.TYPE)) {
                    return (char) 0;
                }
                if (Intrinsics.a(cls, Byte.TYPE)) {
                    return (byte) 0;
                }
                if (Intrinsics.a(cls, Short.TYPE)) {
                    return (short) 0;
                }
                if (Intrinsics.a(cls, Integer.TYPE)) {
                    return 0;
                }
                if (Intrinsics.a(cls, Float.TYPE)) {
                    return Float.valueOf(0.0f);
                }
                if (Intrinsics.a(cls, Long.TYPE)) {
                    return 0L;
                }
                if (Intrinsics.a(cls, Double.TYPE)) {
                    return Double.valueOf(0.0d);
                }
                if (Intrinsics.a(cls, Void.TYPE)) {
                    throw new IllegalStateException("Parameter with void type is illegal");
                }
                throw new UnsupportedOperationException("Unknown primitive: " + type);
            }
        }
        return null;
    }

    @NotNull
    public static final p174kotlin.reflect.jvm.internal.impl.descriptors.a f(@NotNull Class moduleAnchor, @NotNull h.d proto, @NotNull Qd.c nameResolver, @NotNull Qd.g typeTable, @NotNull Qd.a metadataVersion, @NotNull Function2 createDescriptor) {
        List<ProtoBuf$TypeParameter> list;
        Intrinsics.checkNotNullParameter(moduleAnchor, "moduleAnchor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(createDescriptor, "createDescriptor");
        j jVarA = X0.a(moduleAnchor);
        if (proto instanceof d) {
            list = ((d) proto).f32130i;
        } else {
            if (!(proto instanceof p174kotlin.reflect.jvm.internal.impl.metadata.g)) {
                throw new IllegalStateException(("Unsupported message: " + proto).toString());
            }
            list = ((p174kotlin.reflect.jvm.internal.impl.metadata.g) proto).f32198i;
        }
        List<ProtoBuf$TypeParameter> list2 = list;
        C1514m c1514m = jVarA.f1311a;
        InterfaceC3385x interfaceC3385x = c1514m.f16803b;
        Qd.h.f6409b.getClass();
        Qd.h hVar = Qd.h.f6410c;
        Intrinsics.c(list2);
        return (p174kotlin.reflect.jvm.internal.impl.descriptors.a) createDescriptor.invoke(new J(new C1516o(c1514m, nameResolver, interfaceC3385x, typeTable, hVar, metadataVersion, null, null, list2)), proto);
    }

    @Nullable
    public static final P g(@NotNull CallableMemberDescriptor callableMemberDescriptor) {
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "<this>");
        if (callableMemberDescriptor.f0() == null) {
            return null;
        }
        InterfaceC3369g interfaceC3369gE = callableMemberDescriptor.e();
        Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        return ((InterfaceC3364b) interfaceC3369gE).J0();
    }

    public static final boolean h(@NotNull n nVar) {
        p174kotlin.reflect.jvm.internal.impl.types.P p10;
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        S0 s10 = nVar instanceof S0 ? (S0) nVar : null;
        return (s10 == null || (p10 = s10.f31356a) == null || !Td.j.h(p10)) ? false : true;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class<?> i(ClassLoader classLoader, p174kotlin.reflect.jvm.internal.impl.name.b bVar, int i10) {
        p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c cVar = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a;
        p174kotlin.reflect.jvm.internal.impl.name.d dVar = bVar.a().f32390a;
        cVar.getClass();
        p174kotlin.reflect.jvm.internal.impl.name.b bVarE = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.e(dVar);
        if (bVarE != null) {
            bVar = bVarE;
        }
        String str = bVar.f32385a.f32390a.f32394a;
        String str2 = bVar.f32386b.f32390a.f32394a;
        if (Intrinsics.a(str, "kotlin")) {
            switch (str2.hashCode()) {
                case -901856463:
                    if (str2.equals("BooleanArray")) {
                        return boolean[].class;
                    }
                    break;
                case -763279523:
                    if (str2.equals("ShortArray")) {
                        return short[].class;
                    }
                    break;
                case -755911549:
                    if (str2.equals("CharArray")) {
                        return char[].class;
                    }
                    break;
                case -74930671:
                    if (str2.equals("ByteArray")) {
                        return byte[].class;
                    }
                    break;
                case 22374632:
                    if (str2.equals("DoubleArray")) {
                        return double[].class;
                    }
                    break;
                case 63537721:
                    if (str2.equals("Array")) {
                        return Object[].class;
                    }
                    break;
                case 601811914:
                    if (str2.equals("IntArray")) {
                        return int[].class;
                    }
                    break;
                case 948852093:
                    if (str2.equals("FloatArray")) {
                        return float[].class;
                    }
                    break;
                case 2104330525:
                    if (str2.equals("LongArray")) {
                        return long[].class;
                    }
                    break;
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (i10 > 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append("[");
            }
            sb2.append("L");
        }
        if (str.length() > 0) {
            sb2.append(str.concat("."));
        }
        sb2.append(p174kotlin.text.n.n(str2, '.', '$'));
        if (i10 > 0) {
            sb2.append(";");
        }
        return e.a(classLoader, sb2.toString());
    }

    public static final Annotation j(p409zd.c cVar) {
        InterfaceC3364b interfaceC3364bD = Wd.e.d(cVar);
        Class<?> clsK = interfaceC3364bD != null ? k(interfaceC3364bD) : null;
        if (clsK == null) {
            clsK = null;
        }
        if (clsK == null) {
            return null;
        }
        Set<Map.Entry<f, p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?>>> setEntrySet = cVar.a().entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            f fVar = (f) entry.getKey();
            p174kotlin.reflect.jvm.internal.impl.resolve.constants.g gVar = (p174kotlin.reflect.jvm.internal.impl.resolve.constants.g) entry.getValue();
            ClassLoader classLoader = clsK.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
            Object objL = l(gVar, classLoader);
            Pair pair = objL != null ? new Pair(fVar.c(), objL) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapN = I.n(arrayList);
        Set setKeySet = mapN.keySet();
        ArrayList arrayList2 = new ArrayList(q.m(setKeySet, 10));
        Iterator it2 = setKeySet.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it2.next(), null));
        }
        return (Annotation) p347vd.e.a(clsK, mapN, arrayList2);
    }

    @Nullable
    public static final Class<?> k(@NotNull InterfaceC3364b interfaceC3364b) {
        Intrinsics.checkNotNullParameter(interfaceC3364b, "<this>");
        T tJ = interfaceC3364b.j();
        Intrinsics.checkNotNullExpressionValue(tJ, "getSource(...)");
        if (tJ instanceof z) {
            x xVar = ((z) tJ).f31834b;
            Intrinsics.d(xVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.components.ReflectKotlinClass");
            return ((Dd.f) xVar).f1304a;
        }
        if (tJ instanceof k.a) {
            y yVar = ((k.a) tJ).f1314b;
            Intrinsics.d(yVar, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.runtime.structure.ReflectJavaClass");
            return ((Ed.u) yVar).f1793a;
        }
        p174kotlin.reflect.jvm.internal.impl.name.b bVarF = Wd.e.f(interfaceC3364b);
        if (bVarF == null) {
            return null;
        }
        return i(C0610f.d(interfaceC3364b.getClass()), bVarF, 0);
    }

    /* JADX WARN: Incorrect type for immutable var: ssa=boolean[], code=short[], for r7v17, types: [boolean[]] */
    /* JADX WARN: Incorrect type for immutable var: ssa=byte[], code=short[], for r7v19, types: [byte[]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v54, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v15, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v21, types: [int[]] */
    /* JADX WARN: Type inference failed for: r7v22, types: [float[]] */
    /* JADX WARN: Type inference failed for: r7v23, types: [long[]] */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [double[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(p174kotlin.reflect.jvm.internal.impl.resolve.constants.g<?> r6, java.lang.ClassLoader r7) {
        /*
            Method dump skipped, instruction units count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p174kotlin.reflect.jvm.internal.f1.l(kotlin.reflect.jvm.internal.impl.resolve.constants.g, java.lang.ClassLoader):java.lang.Object");
    }
}
