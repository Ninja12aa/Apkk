package p174kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p125he.e;
import p125he.g;
import p141ie.d;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.jvm.internal.impl.types.checker.b;
import p174kotlin.reflect.jvm.internal.impl.types.checker.t;
import p378xd.j;
import p394yd.InterfaceC3367e;
import p394yd.InterfaceC3369g;
import p394yd.Y;

/* JADX INFO: compiled from: StarProjectionImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h0 {
    public static final P a(ArrayList arrayList, List list, j jVar) {
        P pJ = TypeSubstitutor.e(new C3049g0(arrayList)).j(Variance.OUT_VARIANCE, (P) CollectionsKt.I(list));
        if (pJ != null) {
            return pJ;
        }
        Y yN = jVar.n();
        Intrinsics.checkNotNullExpressionValue(yN, "getDefaultBound(...)");
        return yN;
    }

    public static final e b(t tVar, e receiver, HashSet hashSet) {
        e eVarB;
        e eVarT0;
        p0 p0VarR = tVar.r(receiver);
        if (!hashSet.add(p0VarR)) {
            return null;
        }
        Y receiver2 = b.a.s(p0VarR);
        if (receiver2 != null) {
            Intrinsics.checkNotNullParameter(receiver2, "$receiver");
            if (!(receiver2 instanceof Y)) {
                StringBuilder sb2 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
                sb2.append(receiver2);
                sb2.append(", ");
                throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver2.getClass(), sb2).toString());
            }
            e eVarF = d.f(receiver2);
            eVarB = b(tVar, eVarF, hashSet);
            if (eVarB == null) {
                return null;
            }
            boolean z10 = b.a.D(tVar.r(eVarF)) || ((eVarF instanceof g) && b.a.J((g) eVarF));
            if ((eVarB instanceof g) && b.a.J((g) eVarB) && b.a.I(receiver) && z10) {
                eVarT0 = tVar.t0(eVarF);
            } else if (!b.a.I(eVarB) && b.a.G(receiver)) {
                eVarT0 = tVar.t0(eVarB);
            }
            return eVarT0;
        }
        if (!b.a.D(p0VarR)) {
            return receiver;
        }
        Intrinsics.checkNotNullParameter(receiver, "$receiver");
        if (!(receiver instanceof P)) {
            StringBuilder sb3 = new StringBuilder("ClassicTypeSystemContext couldn't handle: ");
            sb3.append(receiver);
            sb3.append(", ");
            throw new IllegalArgumentException(androidx.camera.camera2.pipe.internal.j.p(J.f31221a, receiver.getClass(), sb3).toString());
        }
        Y yI = Td.j.i((P) receiver);
        if (yI == null || (eVarB = b(tVar, yI, hashSet)) == null) {
            return null;
        }
        if (b.a.I(receiver)) {
            if (b.a.I(eVarB)) {
                return receiver;
            }
            return ((eVarB instanceof g) && b.a.J((g) eVarB)) ? receiver : tVar.t0(eVarB);
        }
        return eVarB;
    }

    @NotNull
    public static final P c(@NotNull Y y10) {
        Intrinsics.checkNotNullParameter(y10, "<this>");
        InterfaceC3369g interfaceC3369gE = y10.e();
        Intrinsics.checkNotNullExpressionValue(interfaceC3369gE, "getContainingDeclaration(...)");
        if (interfaceC3369gE instanceof InterfaceC3367e) {
            List<Y> parameters = ((InterfaceC3367e) interfaceC3369gE).k().getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            List<Y> list = parameters;
            ArrayList arrayList = new ArrayList(q.m(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                p0 p0VarK = ((Y) it.next()).k();
                Intrinsics.checkNotNullExpressionValue(p0VarK, "getTypeConstructor(...)");
                arrayList.add(p0VarK);
            }
            List<P> upperBounds = y10.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            return a(arrayList, upperBounds, Wd.e.e(y10));
        }
        if (!(interfaceC3369gE instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e)) {
            throw new IllegalArgumentException("Unsupported descriptor type to build star projection type based on type parameters of it");
        }
        List<Y> typeParameters = ((p174kotlin.reflect.jvm.internal.impl.descriptors.e) interfaceC3369gE).getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        List<Y> list2 = typeParameters;
        ArrayList arrayList2 = new ArrayList(q.m(list2, 10));
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            p0 p0VarK2 = ((Y) it2.next()).k();
            Intrinsics.checkNotNullExpressionValue(p0VarK2, "getTypeConstructor(...)");
            arrayList2.add(p0VarK2);
        }
        List<P> upperBounds2 = y10.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
        return a(arrayList2, upperBounds2, Wd.e.e(y10));
    }
}
