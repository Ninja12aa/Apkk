package p174kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import Bd.Y;
import Jd.d0;
import Td.i;
import Zd.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.descriptors.e;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p378xd.j;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.T;
import p394yd.f0;

/* JADX INFO: compiled from: util.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final ArrayList a(@NotNull List newValueParameterTypes, @NotNull Collection oldValueParameters, @NotNull e newOwner) {
        Intrinsics.checkNotNullParameter(newValueParameterTypes, "newValueParameterTypes");
        Intrinsics.checkNotNullParameter(oldValueParameters, "oldValueParameters");
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        newValueParameterTypes.size();
        oldValueParameters.size();
        ArrayList arrayListN0 = CollectionsKt.n0(newValueParameterTypes, oldValueParameters);
        ArrayList arrayList = new ArrayList(q.m(arrayListN0, 10));
        for (Iterator it = arrayListN0.iterator(); it.hasNext(); it = it) {
            Pair pair = (Pair) it.next();
            P p10 = (P) pair.f31174a;
            f0 f0Var = (f0) pair.f31175b;
            int i10 = f0Var.i();
            p409zd.g annotations = f0Var.getAnnotations();
            f name = f0Var.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            boolean zU0 = f0Var.u0();
            boolean zC0 = f0Var.c0();
            boolean Z10 = f0Var.Z();
            P pF = f0Var.k0() != null ? Wd.e.j(newOwner).p().f(p10) : null;
            T tJ = f0Var.j();
            Intrinsics.checkNotNullExpressionValue(tJ, "getSource(...)");
            arrayList.add(new Y(newOwner, null, i10, annotations, name, p10, zU0, zC0, Z10, pF, tJ));
        }
        return arrayList;
    }

    @Nullable
    public static final d0 b(@NotNull InterfaceC3364b interfaceC3364b) {
        InterfaceC3364b interfaceC3364b2;
        Intrinsics.checkNotNullParameter(interfaceC3364b, "<this>");
        int i10 = Wd.e.f9182a;
        Intrinsics.checkNotNullParameter(interfaceC3364b, "<this>");
        Iterator<P> it = interfaceC3364b.u().M0().n().iterator();
        while (true) {
            if (!it.hasNext()) {
                interfaceC3364b2 = null;
                break;
            }
            P next = it.next();
            if (!j.y(next)) {
                InterfaceC3366d interfaceC3366dQ = next.M0().q();
                int i11 = i.f8218a;
                if (i.n(interfaceC3366dQ, ClassKind.CLASS) || i.n(interfaceC3366dQ, ClassKind.ENUM_CLASS)) {
                    Intrinsics.d(interfaceC3366dQ, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    interfaceC3364b2 = (InterfaceC3364b) interfaceC3366dQ;
                    break;
                }
            }
        }
        if (interfaceC3364b2 == null) {
            return null;
        }
        l lVarS = interfaceC3364b2.S();
        d0 d0Var = lVarS instanceof d0 ? (d0) lVarS : null;
        return d0Var == null ? b(interfaceC3364b2) : d0Var;
    }
}
