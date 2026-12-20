package p174kotlin.reflect.jvm.internal.impl.load.java;

import B8.h;
import J5.w5;
import Td.i;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.descriptors.g;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.c;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.C;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.checker.A;
import p174kotlin.reflect.jvm.internal.impl.types.checker.v;
import p174kotlin.reflect.jvm.internal.impl.types.checker.w;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.r0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p378xd.j;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.M;

/* JADX INFO: compiled from: specialBuiltinMembers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class N {
    @Nullable
    public static final String a(@NotNull e callableMemberDescriptor) {
        CallableMemberDescriptor callableMemberDescriptorK;
        Intrinsics.checkNotNullParameter(callableMemberDescriptor, "callableMemberDescriptor");
        CallableMemberDescriptor callableMemberDescriptorB = j.A(callableMemberDescriptor) ? b(callableMemberDescriptor) : null;
        if (callableMemberDescriptorB == null || (callableMemberDescriptorK = Wd.e.k(callableMemberDescriptorB)) == null) {
            return null;
        }
        if (callableMemberDescriptorK instanceof M) {
            C3015k.f31678a.getClass();
            return C3015k.a(callableMemberDescriptorK);
        }
        if (!(callableMemberDescriptorK instanceof g)) {
            return null;
        }
        g functionDescriptor = (g) callableMemberDescriptorK;
        C3009e.f31668m.getClass();
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        SpecialGenericSignatures.f31635a.getClass();
        LinkedHashMap linkedHashMap = SpecialGenericSignatures.f31644j;
        String strB = C.b(functionDescriptor);
        f fVar = strB == null ? null : (f) linkedHashMap.get(strB);
        if (fVar != null) {
            return fVar.c();
        }
        return null;
    }

    @Nullable
    public static final <T extends CallableMemberDescriptor> T b(@NotNull T t10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        SpecialGenericSignatures.f31635a.getClass();
        if (!SpecialGenericSignatures.f31645k.contains(t10.getName())) {
            C3013i.f31672a.getClass();
            if (!C3013i.f31676e.contains(Wd.e.k(t10).getName())) {
                return null;
            }
        }
        if ((t10 instanceof M) || (t10 instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.f)) {
            return (T) Wd.e.b(t10, K.f31632a);
        }
        if (t10 instanceof g) {
            return (T) Wd.e.b(t10, L.f31633a);
        }
        return null;
    }

    @Nullable
    public static final <T extends CallableMemberDescriptor> T c(@NotNull T t10) {
        Intrinsics.checkNotNullParameter(t10, "<this>");
        T t11 = (T) b(t10);
        if (t11 != null) {
            return t11;
        }
        C3012h c3012h = C3012h.f31671m;
        f name = t10.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        c3012h.getClass();
        if (C3012h.b(name)) {
            return (T) Wd.e.b(t10, M.f31634a);
        }
        return null;
    }

    public static final boolean d(@NotNull InterfaceC3364b interfaceC3364b, @NotNull CallableMemberDescriptor specialCallableDescriptor) {
        Intrinsics.checkNotNullParameter(interfaceC3364b, "<this>");
        Intrinsics.checkNotNullParameter(specialCallableDescriptor, "specialCallableDescriptor");
        InterfaceC3369g interfaceC3369gE = specialCallableDescriptor.e();
        Intrinsics.d(interfaceC3369gE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Y supertype = ((InterfaceC3364b) interfaceC3369gE).u();
        Intrinsics.checkNotNullExpressionValue(supertype, "getDefaultType(...)");
        for (InterfaceC3364b interfaceC3364bJ = i.j(interfaceC3364b); interfaceC3364bJ != null; interfaceC3364bJ = i.j(interfaceC3364bJ)) {
            if (!(interfaceC3364bJ instanceof c)) {
                Y subtype = interfaceC3364bJ.u();
                F0 f0I = null;
                if (subtype == null) {
                    w5.a(0);
                    throw null;
                }
                if (supertype == null) {
                    w5.a(1);
                    throw null;
                }
                w typeCheckingProcedureCallbacks = new w();
                Intrinsics.checkNotNullParameter(subtype, "subtype");
                Intrinsics.checkNotNullParameter(supertype, "supertype");
                Intrinsics.checkNotNullParameter(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.add(new v(subtype, null));
                p0 p0VarM0 = supertype.M0();
                while (!arrayDeque.isEmpty()) {
                    v vVar = (v) arrayDeque.poll();
                    P pH = vVar.f32783a;
                    p0 p0VarM1 = pH.M0();
                    if (p0VarM1 == null) {
                        w.a(3);
                        throw null;
                    }
                    if (p0VarM0 == null) {
                        w.a(4);
                        throw null;
                    }
                    if (p0VarM1.equals(p0VarM0)) {
                        boolean zN0 = pH.N0();
                        for (v vVar2 = vVar.f32784b; vVar2 != null; vVar2 = vVar2.f32784b) {
                            P kotlinType = vVar2.f32783a;
                            List<w0> listK0 = kotlinType.K0();
                            if (!(listK0 instanceof Collection) || !listK0.isEmpty()) {
                                Iterator<T> it = listK0.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        r0.a aVar = r0.f32832b;
                                        aVar.getClass();
                                        Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
                                        pH = aVar.a(kotlinType.M0(), kotlinType.K0()).c().h(Variance.INVARIANT, pH);
                                        break;
                                    }
                                    Variance varianceA = ((w0) it.next()).a();
                                    Variance variance = Variance.INVARIANT;
                                    if (varianceA != variance) {
                                        r0.a aVar2 = r0.f32832b;
                                        aVar2.getClass();
                                        Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
                                        P pH2 = h.u(aVar2.a(kotlinType.M0(), kotlinType.K0())).c().h(variance, pH);
                                        Intrinsics.checkNotNullExpressionValue(pH2, "safeSubstitute(...)");
                                        pH = p157je.c.a(pH2).f30807b;
                                        break;
                                    }
                                }
                            } else {
                                r0.a aVar3 = r0.f32832b;
                                aVar3.getClass();
                                Intrinsics.checkNotNullParameter(kotlinType, "kotlinType");
                                pH = aVar3.a(kotlinType.M0(), kotlinType.K0()).c().h(Variance.INVARIANT, pH);
                                break;
                            }
                            zN0 = zN0 || kotlinType.N0();
                        }
                        p0 p0VarM2 = pH.M0();
                        if (p0VarM2 == null) {
                            w.a(3);
                            throw null;
                        }
                        if (p0VarM2.equals(p0VarM0)) {
                            f0I = D0.i(pH, zN0);
                            break;
                        }
                        throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + A.a(p0VarM2) + ", \n\nsupertype: " + A.a(p0VarM0) + " \n" + p0VarM2.equals(p0VarM0));
                    }
                    for (P p10 : p0VarM1.n()) {
                        Intrinsics.c(p10);
                        arrayDeque.add(new v(p10, vVar));
                    }
                }
                if (f0I != null) {
                    return !j.A(interfaceC3364bJ);
                }
            }
        }
        return false;
    }
}
