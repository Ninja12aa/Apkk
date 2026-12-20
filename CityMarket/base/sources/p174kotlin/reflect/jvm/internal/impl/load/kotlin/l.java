package p174kotlin.reflect.jvm.internal.impl.load.kotlin;

import Bd.J;
import Wd.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p141ie.d;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.load.java.F;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.name.h;
import p174kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.types.O;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.checker.t;
import p174kotlin.reflect.jvm.internal.impl.types.h0;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.text.n;
import p378xd.i;
import p378xd.j;
import p378xd.p;
import p378xd.q;
import p394yd.C;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.X;
import p409zd.g;

/* JADX INFO: compiled from: descriptorBasedTypeSignatureMapping.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l {
    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @NotNull
    public static final String a(@NotNull InterfaceC3364b klass, @NotNull G<?> typeMappingConfiguration) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        typeMappingConfiguration.b(klass);
        InterfaceC3369g interfaceC3369gE = klass.e();
        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
        f name = klass.getName();
        if (name != null) {
            h hVar = h.f32403a;
            if (name.f32400b) {
                name = h.f32406d;
            }
        } else {
            name = h.f32406d;
        }
        String strD = name.d();
        Intrinsics.checkNotNullExpressionValue(strD, "getIdentifier(...)");
        if (interfaceC3369gE instanceof C) {
            c cVarD = ((C) interfaceC3369gE).d();
            if (cVarD.f32390a.c()) {
                return strD;
            }
            return n.n(cVarD.f32390a.f32394a, '.', '/') + '/' + strD;
        }
        InterfaceC3364b interfaceC3364b = interfaceC3369gE instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369gE : null;
        if (interfaceC3364b == null) {
            throw new IllegalArgumentException("Unexpected container: " + interfaceC3369gE + " for " + klass);
        }
        typeMappingConfiguration.a(interfaceC3364b);
        return a(interfaceC3364b, typeMappingConfiguration) + '$' + strD;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0103  */
    /* JADX WARN: Code duplicated, block: B:149:0x0434  */
    /* JADX WARN: Code duplicated, block: B:151:0x044c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0193  */
    @NotNull
    public static final Object b(@NotNull P type, @NotNull u typeFactory, @NotNull I mode, @NotNull H typeMappingConfiguration, @NotNull p203md.n writeGenericType) {
        b bVarE;
        t tVarA;
        t.d possiblyPrimitiveType;
        boolean z10;
        Object possiblyPrimitiveType2;
        JvmPrimitiveType jvmPrimitiveType;
        InterfaceC3364b interfaceC3364b;
        t.c cVarB;
        I i10;
        Object objB;
        int i11;
        Object cVar;
        JvmPrimitiveType jvmPrimitiveType2;
        Intrinsics.checkNotNullParameter(type, "kotlinType");
        Intrinsics.checkNotNullParameter(typeFactory, "factory");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(typeMappingConfiguration, "typeMappingConfiguration");
        Intrinsics.checkNotNullParameter(writeGenericType, "writeGenericType");
        typeMappingConfiguration.getClass();
        Intrinsics.checkNotNullParameter(type, "kotlinType");
        if (i.i(type)) {
            J j10 = q.f37519a;
            Intrinsics.checkNotNullParameter(type, "suspendFunType");
            i.i(type);
            j jVarE = d.e(type);
            g annotations = type.getAnnotations();
            P pF = i.f(type);
            List<P> listD = i.d(type);
            List<w0> listG = i.g(type);
            ArrayList arrayList = new ArrayList(p174kotlin.collections.q.m(listG, 10));
            Iterator<T> it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(((w0) it.next()).getType());
            }
            o0.f32825b.getClass();
            o0 o0Var = o0.f32826c;
            p0 p0VarK = q.f37519a.k();
            Intrinsics.checkNotNullExpressionValue(p0VarK, "getTypeConstructor(...)");
            Intrinsics.checkNotNullParameter(type, "<this>");
            i.h(type);
            P type2 = ((w0) CollectionsKt.P(type.K0())).getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            ArrayList arrayListW = CollectionsKt.W(T.e(o0Var, p0VarK, C2979o.c(d.a(type2)), false, null), arrayList);
            Y yP = d.e(type).p();
            Intrinsics.checkNotNullExpressionValue(yP, "getNullableAnyType(...)");
            return b(i.b(jVarE, annotations, pF, listD, arrayListW, yP, false).Q0(type.N0()), typeFactory, mode, typeMappingConfiguration, writeGenericType);
        }
        t tVar = t.f32781a;
        Intrinsics.checkNotNullParameter(tVar, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(typeFactory, "typeFactory");
        Intrinsics.checkNotNullParameter(mode, "mode");
        p0 receiver = tVar.r(type);
        if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.z(receiver)) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            if (!(receiver instanceof p0)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver);
                sb2.append(", ");
                throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(p174kotlin.jvm.internal.J.f31221a, receiver.getClass(), sb2).toString());
            }
            InterfaceC3366d interfaceC3366dQ = receiver.q();
            Intrinsics.d(interfaceC3366dQ, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            PrimitiveType primitiveType = j.u((InterfaceC3364b) interfaceC3366dQ);
            if (primitiveType != null) {
                typeFactory.getClass();
                Intrinsics.checkNotNullParameter(primitiveType, "primitiveType");
                switch (u.a.f31831a[primitiveType.ordinal()]) {
                    case 1:
                        t.f31818a.getClass();
                        possiblyPrimitiveType = t.f31819b;
                        break;
                    case 2:
                        t.f31818a.getClass();
                        possiblyPrimitiveType = t.f31820c;
                        break;
                    case 3:
                        t.f31818a.getClass();
                        possiblyPrimitiveType = t.f31821d;
                        break;
                    case 4:
                        t.f31818a.getClass();
                        possiblyPrimitiveType = t.f31822e;
                        break;
                    case 5:
                        t.f31818a.getClass();
                        possiblyPrimitiveType = t.f31823f;
                        break;
                    case 6:
                        t.f31818a.getClass();
                        possiblyPrimitiveType = t.f31824g;
                        break;
                    case 7:
                        t.f31818a.getClass();
                        possiblyPrimitiveType = t.f31825h;
                        break;
                    case 8:
                        t.f31818a.getClass();
                        possiblyPrimitiveType = t.f31826i;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
                if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.I(type)) {
                    z10 = true;
                } else {
                    Intrinsics.checkNotNullParameter(tVar, "<this>");
                    Intrinsics.checkNotNullParameter(type, "type");
                    c ENHANCED_NULLABILITY_ANNOTATION = F.f31607p;
                    Intrinsics.checkNotNullExpressionValue(ENHANCED_NULLABILITY_ANNOTATION, "ENHANCED_NULLABILITY_ANNOTATION");
                    if (kotlin.reflect.jvm.internal.impl.types.checker.b.a.v(type, ENHANCED_NULLABILITY_ANNOTATION)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
                Intrinsics.checkNotNullParameter(typeFactory, "<this>");
                Intrinsics.checkNotNullParameter(possiblyPrimitiveType, "possiblyPrimitiveType");
                Object cVar2 = possiblyPrimitiveType;
                if (z10) {
                    Intrinsics.checkNotNullParameter(possiblyPrimitiveType, "possiblyPrimitiveType");
                    if (possiblyPrimitiveType != null && (jvmPrimitiveType = possiblyPrimitiveType.f31829j) != null) {
                        cVar2 = possiblyPrimitiveType;
                        cVar2 = possiblyPrimitiveType;
                        String internalName = Xd.c.c(jvmPrimitiveType.getWrapperFqName()).e();
                        Intrinsics.checkNotNullExpressionValue(internalName, "getInternalName(...)");
                        Intrinsics.checkNotNullParameter(internalName, "internalName");
                        cVar2 = new t.c(internalName);
                    }
                }
                cVar2 = possiblyPrimitiveType;
                cVar2 = possiblyPrimitiveType;
                cVar2 = possiblyPrimitiveType;
                possiblyPrimitiveType2 = cVar2;
            } else {
                Intrinsics.checkNotNullParameter(receiver, "$receiver");
                if (!(receiver instanceof p0)) {
                    StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                    sb3.append(receiver);
                    sb3.append(", ");
                    throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(p174kotlin.jvm.internal.J.f31221a, receiver.getClass(), sb3).toString());
                }
                InterfaceC3366d interfaceC3366dQ2 = receiver.q();
                Intrinsics.d(interfaceC3366dQ2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                PrimitiveType primitiveTypeS = j.s((InterfaceC3364b) interfaceC3366dQ2);
                if (primitiveTypeS != null) {
                    String str = "[" + JvmPrimitiveType.get(primitiveTypeS).getDesc();
                    typeFactory.getClass();
                    tVarA = u.a(str);
                } else {
                    Intrinsics.checkNotNullParameter(receiver, "$receiver");
                    if (!(receiver instanceof p0)) {
                        StringBuilder sb4 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                        sb4.append(receiver);
                        sb4.append(", ");
                        throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(p174kotlin.jvm.internal.J.f31221a, receiver.getClass(), sb4).toString());
                    }
                    InterfaceC3366d interfaceC3366dQ3 = receiver.q();
                    if (interfaceC3366dQ3 != null && j.J(interfaceC3366dQ3)) {
                        Intrinsics.checkNotNullParameter(receiver, "$receiver");
                        if (!(receiver instanceof p0)) {
                            StringBuilder sb5 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                            sb5.append(receiver);
                            sb5.append(", ");
                            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(p174kotlin.jvm.internal.J.f31221a, receiver.getClass(), sb5).toString());
                        }
                        InterfaceC3366d interfaceC3366dQ4 = receiver.q();
                        Intrinsics.d(interfaceC3366dQ4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        p174kotlin.reflect.jvm.internal.impl.name.d dVarH = e.h((InterfaceC3364b) interfaceC3366dQ4);
                        if (dVarH != null) {
                            p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a.getClass();
                            bVarE = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.e(dVarH);
                        } else {
                            bVarE = null;
                        }
                        if (bVarE == null) {
                            possiblyPrimitiveType2 = null;
                        } else {
                            if (!mode.f31727g) {
                                p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31518a.getClass();
                                List<kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a> list = p174kotlin.reflect.jvm.internal.impl.builtins.jvm.c.f31532o;
                                if (!(list instanceof Collection) || !list.isEmpty()) {
                                    Iterator<T> it2 = list.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (Intrinsics.a(((kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a) it2.next()).f31533a, bVarE)) {
                                                possiblyPrimitiveType2 = null;
                                            }
                                        }
                                    }
                                }
                            }
                            String strF = Xd.c.f(bVarE);
                            Intrinsics.checkNotNullExpressionValue(strF, "internalNameByClassId(...)");
                            possiblyPrimitiveType2 = typeFactory.b(strF);
                        }
                    } else {
                        possiblyPrimitiveType2 = null;
                    }
                }
            }
        } else {
            possiblyPrimitiveType2 = null;
        }
        if (possiblyPrimitiveType2 != null) {
            possiblyPrimitiveType2 = tVarA;
            boolean z11 = mode.f31721a;
            Intrinsics.checkNotNullParameter(typeFactory, "<this>");
            Intrinsics.checkNotNullParameter(possiblyPrimitiveType2, "possiblyPrimitiveType");
            if (z11) {
                typeFactory.getClass();
                Intrinsics.checkNotNullParameter(possiblyPrimitiveType2, "possiblyPrimitiveType");
                if ((possiblyPrimitiveType2 instanceof t.d) && (jvmPrimitiveType2 = ((t.d) possiblyPrimitiveType2).f31829j) != null) {
                    cVar = possiblyPrimitiveType2;
                    cVar = possiblyPrimitiveType2;
                    cVar = possiblyPrimitiveType2;
                    String internalName2 = Xd.c.c(jvmPrimitiveType2.getWrapperFqName()).e();
                    Intrinsics.checkNotNullExpressionValue(internalName2, "getInternalName(...)");
                    Intrinsics.checkNotNullParameter(internalName2, "internalName");
                    cVar = new t.c(internalName2);
                }
            }
            cVar = possiblyPrimitiveType2;
            cVar = possiblyPrimitiveType2;
            cVar = possiblyPrimitiveType2;
            cVar = possiblyPrimitiveType2;
            cVar = possiblyPrimitiveType2;
            cVar = possiblyPrimitiveType2;
            writeGenericType.a(type, cVar, mode);
            return cVar;
        }
        possiblyPrimitiveType2 = tVarA;
        p0 p0VarM0 = type.M0();
        if (p0VarM0 instanceof O) {
            O o10 = (O) p0VarM0;
            P p10 = o10.f32707a;
            if (p10 != null) {
                return b(d.l(p10), typeFactory, mode, typeMappingConfiguration, writeGenericType);
            }
            LinkedHashSet<P> types = o10.f32708b;
            Intrinsics.checkNotNullParameter(types, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + CollectionsKt.N(types, null, null, null, 0, null, 63));
        }
        InterfaceC3366d interfaceC3366dQ5 = p0VarM0.q();
        if (interfaceC3366dQ5 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + type);
        }
        if (p093fe.i.f(interfaceC3366dQ5)) {
            t.c cVarB2 = typeFactory.b("error/NonExistentClass");
            InterfaceC3364b descriptor = (InterfaceC3364b) interfaceC3366dQ5;
            Intrinsics.checkNotNullParameter(type, "kotlinType");
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return cVarB2;
        }
        boolean z12 = interfaceC3366dQ5 instanceof InterfaceC3364b;
        if (z12 && j.z(type)) {
            if (type.K0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            w0 w0Var = type.K0().get(0);
            P type3 = w0Var.getType();
            Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
            if (w0Var.a() == Variance.IN_VARIANCE) {
                objB = typeFactory.b("java/lang/Object");
            } else {
                Variance effectiveVariance = w0Var.a();
                Intrinsics.checkNotNullExpressionValue(effectiveVariance, "getProjectionKind(...)");
                mode.getClass();
                Intrinsics.checkNotNullParameter(effectiveVariance, "effectiveVariance");
                if (mode.f31723c || ((i11 = I.b.f31731a[effectiveVariance.ordinal()]) == 1 ? (i10 = mode.f31728h) == null : !(i11 == 2 ? (i10 = mode.f31729i) != null : (i10 = mode.f31726f) != null))) {
                    i10 = mode;
                }
                objB = b(type3, typeFactory, i10, typeMappingConfiguration, writeGenericType);
            }
            StringBuilder sb6 = new StringBuilder("[");
            typeFactory.getClass();
            sb6.append(u.c((t) objB));
            return u.a(sb6.toString());
        }
        if (!z12) {
            if (interfaceC3366dQ5 instanceof p394yd.Y) {
                P pF2 = d.f((p394yd.Y) interfaceC3366dQ5);
                if (type.N0()) {
                    pF2 = d.j(pF2);
                }
                return b(pF2, typeFactory, mode, typeMappingConfiguration, p220ne.j.f33742b);
            }
            if ((interfaceC3366dQ5 instanceof X) && mode.f31730j) {
                return b(((X) interfaceC3366dQ5).W(), typeFactory, mode, typeMappingConfiguration, writeGenericType);
            }
            throw new UnsupportedOperationException("Unknown type " + type);
        }
        if (Td.j.b(interfaceC3366dQ5) && !mode.f31722b) {
            t tVar2 = t.f32781a;
            Intrinsics.checkNotNullParameter(tVar2, "<this>");
            Intrinsics.checkNotNullParameter(type, "inlineClassType");
            P p11 = (P) h0.b(tVar2, type, new HashSet());
            if (p11 != null) {
                return b(p11, typeFactory, new I(mode.f31721a, true, mode.f31723c, mode.f31724d, mode.f31725e, mode.f31726f, mode.f31727g, mode.f31728h, mode.f31729i, false, 512, null), typeMappingConfiguration, writeGenericType);
            }
        }
        if (mode.f31723c) {
            f fVar = j.f37423e;
            if (j.b((InterfaceC3364b) interfaceC3366dQ5, p.a.f37479R)) {
                typeFactory.getClass();
                Intrinsics.checkNotNullParameter("java/lang/Class", "internalName");
                cVarB = new t.c("java/lang/Class");
            } else {
                interfaceC3364b = (InterfaceC3364b) interfaceC3366dQ5;
                InterfaceC3364b classDescriptor = interfaceC3364b.G0();
                Intrinsics.checkNotNullExpressionValue(classDescriptor, "getOriginal(...)");
                Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
                if (interfaceC3364b.f() == ClassKind.ENUM_ENTRY) {
                    InterfaceC3369g interfaceC3369gE = interfaceC3364b.e();
                    Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC3364b = (InterfaceC3364b) interfaceC3369gE;
                }
                InterfaceC3364b interfaceC3364bG0 = interfaceC3364b.G0();
                Intrinsics.checkNotNullExpressionValue(interfaceC3364bG0, "getOriginal(...)");
                cVarB = typeFactory.b(a(interfaceC3364bG0, typeMappingConfiguration));
            }
        } else {
            interfaceC3364b = (InterfaceC3364b) interfaceC3366dQ5;
            InterfaceC3364b classDescriptor2 = interfaceC3364b.G0();
            Intrinsics.checkNotNullExpressionValue(classDescriptor2, "getOriginal(...)");
            Intrinsics.checkNotNullParameter(classDescriptor2, "classDescriptor");
            if (interfaceC3364b.f() == ClassKind.ENUM_ENTRY) {
                InterfaceC3369g interfaceC3369gE2 = interfaceC3364b.e();
                Intrinsics.d(interfaceC3369gE2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                interfaceC3364b = (InterfaceC3364b) interfaceC3369gE2;
            }
            InterfaceC3364b interfaceC3364bG1 = interfaceC3364b.G0();
            Intrinsics.checkNotNullExpressionValue(interfaceC3364bG1, "getOriginal(...)");
            cVarB = typeFactory.b(a(interfaceC3364bG1, typeMappingConfiguration));
        }
        writeGenericType.a(type, cVarB, mode);
        return cVarB;
    }
}
