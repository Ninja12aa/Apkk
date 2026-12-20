package p347vd;

import Td.j;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.C2979o;
import p174kotlin.collections.q;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.W0;
import p174kotlin.reflect.jvm.internal.calls.a;
import p174kotlin.reflect.jvm.internal.f1;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.c;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.B0;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p394yd.C3386y;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.M;
import p394yd.d0;
import p394yd.f0;
import p394yd.g0;

/* JADX INFO: compiled from: ValueClassAwareCaller.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class i {
    @Nullable
    public static final Object a(@Nullable Object obj, @NotNull CallableMemberDescriptor descriptor) {
        P pC;
        Class<?> clsG;
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return (((descriptor instanceof M) && j.e((g0) descriptor)) || (pC = c(descriptor)) == null || (clsG = g(pC)) == null) ? obj : d(clsG, descriptor).invoke(obj, null);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    /* JADX WARN: Code duplicated, block: B:23:0x006c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0087  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:39:? A[LOOP:0: B:21:0x0066->B:39:?, LOOP_END, SYNTHETIC] */
    @NotNull
    public static final a b(@NotNull a aVar, @NotNull e descriptor, boolean z10) {
        List<f0> list;
        Iterator<T> it;
        P type;
        P returnType;
        P pC;
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        if (!j.a(descriptor)) {
            List<p394yd.P> listR0 = descriptor.r0();
            Intrinsics.checkNotNullExpressionValue(listR0, "getContextReceiverParameters(...)");
            List<p394yd.P> list2 = listR0;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                List<f0> listH = descriptor.h();
                Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                list = listH;
                if (!(list instanceof Collection)) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        type = ((f0) it.next()).getType();
                        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                        if (j.g(type)) {
                        }
                    }
                    returnType = descriptor.getReturnType();
                    if (returnType != null) {
                    }
                }
                it = list.iterator();
                while (it.hasNext()) {
                    type = ((f0) it.next()).getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    if (j.g(type)) {
                    }
                }
                returnType = descriptor.getReturnType();
                if (returnType != null) {
                }
            }
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                P type2 = ((p394yd.P) it2.next()).getType();
                Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                if (j.g(type2)) {
                }
            }
            List<f0> listH2 = descriptor.h();
            Intrinsics.checkNotNullExpressionValue(listH2, "getValueParameters(...)");
            list = listH2;
            if (!(list instanceof Collection) && list.isEmpty()) {
                returnType = descriptor.getReturnType();
                return returnType != null ? aVar : aVar;
            }
            it = list.iterator();
            while (it.hasNext()) {
                type = ((f0) it.next()).getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                if (j.g(type)) {
                }
            }
            returnType = descriptor.getReturnType();
            if ((returnType != null || !j.c(returnType)) && ((pC = c(descriptor)) == null || !j.g(pC))) {
                return aVar;
            }
        }
        return new p174kotlin.reflect.jvm.internal.calls.e(descriptor, aVar, z10);
    }

    public static final P c(CallableMemberDescriptor callableMemberDescriptor) {
        p394yd.P pL0 = callableMemberDescriptor.l0();
        p394yd.P pF0 = callableMemberDescriptor.f0();
        if (pL0 != null) {
            return pL0.getType();
        }
        if (pF0 != null) {
            if (callableMemberDescriptor instanceof c) {
                return pF0.getType();
            }
            InterfaceC3369g interfaceC3369gE = callableMemberDescriptor.e();
            InterfaceC3364b interfaceC3364b = interfaceC3369gE instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3369gE : null;
            if (interfaceC3364b != null) {
                return interfaceC3364b.u();
            }
        }
        return null;
    }

    @NotNull
    public static final Method d(@NotNull Class<?> cls, @NotNull CallableMemberDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        try {
            Method declaredMethod = cls.getDeclaredMethod("unbox-impl", null);
            Intrinsics.c(declaredMethod);
            return declaredMethod;
        } catch (NoSuchMethodException unused) {
            throw new W0("No unbox method found in inline class: " + cls + " (calling " + descriptor + ')');
        }
    }

    @Nullable
    public static final ArrayList e(@NotNull Y type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ArrayList arrayListF = f(B0.a(type));
        if (arrayListF == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(q.m(arrayListF, 10));
        Iterator it = arrayListF.iterator();
        while (it.hasNext()) {
            arrayList.add("unbox-impl-" + ((String) it.next()));
        }
        InterfaceC3366d interfaceC3366dQ = type.M0().q();
        Intrinsics.d(interfaceC3366dQ, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Class<?> clsK = f1.k((InterfaceC3364b) interfaceC3366dQ);
        Intrinsics.c(clsK);
        ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(clsK.getDeclaredMethod((String) it2.next(), null));
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static final ArrayList f(Y y10) {
        ?? C10;
        ArrayList arrayList = null;
        if (j.h(y10)) {
            InterfaceC3366d interfaceC3366dQ = y10.M0().q();
            Intrinsics.d(interfaceC3366dQ, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            int i10 = Wd.e.f9182a;
            d0<Y> d0VarZ0 = ((InterfaceC3364b) interfaceC3366dQ).z0();
            C3386y c3386y = d0VarZ0 instanceof C3386y ? (C3386y) d0VarZ0 : null;
            Intrinsics.c(c3386y);
            Iterable<Pair> iterable = c3386y.f38064a;
            arrayList = new ArrayList();
            for (Pair pair : iterable) {
                f fVar = (f) pair.f31174a;
                ArrayList arrayListF = f((Y) pair.f31175b);
                if (arrayListF != null) {
                    C10 = new ArrayList(q.m(arrayListF, 10));
                    Iterator it = arrayListF.iterator();
                    while (it.hasNext()) {
                        C10.add(fVar.d() + '-' + ((String) it.next()));
                    }
                } else {
                    C10 = C2979o.c(fVar.d());
                }
                u.q((Iterable) C10, arrayList);
            }
        }
        return arrayList;
    }

    public static final Class<?> g(P p10) {
        Class<?> clsH = h(p10.M0().q());
        if (clsH == null) {
            return null;
        }
        if (!D0.g(p10)) {
            return clsH;
        }
        Y yI = j.i(p10);
        if (yI == null || D0.g(yI) || p378xd.j.H(yI)) {
            return null;
        }
        return clsH;
    }

    @Nullable
    public static final Class<?> h(@Nullable InterfaceC3369g interfaceC3369g) {
        if (!(interfaceC3369g instanceof InterfaceC3364b) || !j.b(interfaceC3369g)) {
            return null;
        }
        InterfaceC3364b interfaceC3364b = (InterfaceC3364b) interfaceC3369g;
        Class<?> clsK = f1.k(interfaceC3364b);
        if (clsK != null) {
            return clsK;
        }
        throw new W0("Class object for the class " + interfaceC3364b.getName() + " cannot be found (classId=" + Wd.e.f((InterfaceC3366d) interfaceC3369g) + ')');
    }
}
