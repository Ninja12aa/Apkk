package p141ie;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.IndexedValue;
import p174kotlin.collections.IndexingIterator;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.types.A;
import p174kotlin.reflect.jvm.internal.impl.types.B0;
import p174kotlin.reflect.jvm.internal.impl.types.C3047f0;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.F0;
import p174kotlin.reflect.jvm.internal.impl.types.G;
import p174kotlin.reflect.jvm.internal.impl.types.J;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.checker.e;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p378xd.j;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3367e;
import p394yd.Y;
import p409zd.g;

/* JADX INFO: compiled from: TypeUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    @NotNull
    public static final y0 a(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        return new y0(p10);
    }

    public static final boolean b(P p10, p0 p0Var, Set<? extends Y> set) {
        boolean zB;
        if (Intrinsics.a(p10.M0(), p0Var)) {
            return true;
        }
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        InterfaceC3367e interfaceC3367e = interfaceC3366dQ instanceof InterfaceC3367e ? (InterfaceC3367e) interfaceC3366dQ : null;
        List<Y> listV = interfaceC3367e != null ? interfaceC3367e.v() : null;
        Iterable iterableM0 = CollectionsKt.m0(p10.K0());
        if (!(iterableM0 instanceof Collection) || !((Collection) iterableM0).isEmpty()) {
            Iterator it = iterableM0.iterator();
            do {
                IndexingIterator indexingIterator = (IndexingIterator) it;
                if (indexingIterator.f31180a.hasNext()) {
                    IndexedValue indexedValue = (IndexedValue) indexingIterator.next();
                    int i10 = indexedValue.f31182a;
                    w0 w0Var = (w0) indexedValue.f31183b;
                    Y y10 = listV != null ? (Y) CollectionsKt.K(i10, listV) : null;
                    if ((y10 == null || set == null || !set.contains(y10)) && !w0Var.c()) {
                        P type = w0Var.getType();
                        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                        zB = b(type, p0Var, set);
                    } else {
                        zB = false;
                    }
                }
            } while (!zB);
            return true;
        }
        return false;
    }

    @NotNull
    public static final y0 c(@NotNull P type, @NotNull Variance projectionKind, @Nullable Y y10) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(projectionKind, "projectionKind");
        if ((y10 != null ? y10.o() : null) == projectionKind) {
            projectionKind = Variance.INVARIANT;
        }
        return new y0(projectionKind, type);
    }

    public static final void d(P p10, p174kotlin.reflect.jvm.internal.impl.types.Y y10, LinkedHashSet linkedHashSet, Set set) {
        InterfaceC3366d interfaceC3366dQ = p10.M0().q();
        if (interfaceC3366dQ instanceof Y) {
            if (!Intrinsics.a(p10.M0(), y10.M0())) {
                linkedHashSet.add(interfaceC3366dQ);
                return;
            }
            for (P p11 : ((Y) interfaceC3366dQ).getUpperBounds()) {
                Intrinsics.c(p11);
                d(p11, y10, linkedHashSet, set);
            }
            return;
        }
        InterfaceC3366d interfaceC3366dQ2 = p10.M0().q();
        InterfaceC3367e interfaceC3367e = interfaceC3366dQ2 instanceof InterfaceC3367e ? (InterfaceC3367e) interfaceC3366dQ2 : null;
        List<Y> listV = interfaceC3367e != null ? interfaceC3367e.v() : null;
        int i10 = 0;
        for (w0 w0Var : p10.K0()) {
            int i11 = i10 + 1;
            Y y11 = listV != null ? (Y) CollectionsKt.K(i10, listV) : null;
            if ((y11 == null || set == null || !set.contains(y11)) && !w0Var.c() && !CollectionsKt.B(linkedHashSet, w0Var.getType().M0().q()) && !Intrinsics.a(w0Var.getType().M0(), y10.M0())) {
                P type = w0Var.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                d(type, y10, linkedHashSet, set);
            }
            i10 = i11;
        }
    }

    @NotNull
    public static final j e(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        j jVarP = p10.M0().p();
        Intrinsics.checkNotNullExpressionValue(jVarP, "getBuiltIns(...)");
        return jVarP;
    }

    @NotNull
    public static final P f(@NotNull Y y10) {
        Object obj;
        Intrinsics.checkNotNullParameter(y10, "<this>");
        List<P> upperBounds = y10.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        upperBounds.isEmpty();
        List<P> upperBounds2 = y10.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds2, "getUpperBounds(...)");
        Iterator<T> it = upperBounds2.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            InterfaceC3366d interfaceC3366dQ = ((P) next).M0().q();
            InterfaceC3364b interfaceC3364b = interfaceC3366dQ instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dQ : null;
            if (interfaceC3364b != null && interfaceC3364b.f() != ClassKind.INTERFACE && interfaceC3364b.f() != ClassKind.ANNOTATION_CLASS) {
                obj = next;
                break;
            }
        }
        P p10 = (P) obj;
        if (p10 != null) {
            return p10;
        }
        List<P> upperBounds3 = y10.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds3, "getUpperBounds(...)");
        Object objI = CollectionsKt.I(upperBounds3);
        Intrinsics.checkNotNullExpressionValue(objI, "first(...)");
        return (P) objI;
    }

    public static final boolean g(@NotNull Y typeParameter, @Nullable p0 p0Var, @Nullable Set<? extends Y> set) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        List<P> upperBounds = typeParameter.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        List<P> list = upperBounds;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (P p10 : list) {
            Intrinsics.c(p10);
            if (b(p10, typeParameter.u().M0(), set) && (p0Var == null || Intrinsics.a(p10.M0(), p0Var))) {
                return true;
            }
        }
        return false;
    }

    public static /* synthetic */ boolean h(Y y10, p0 p0Var, int i10) {
        if ((i10 & 2) != 0) {
            p0Var = null;
        }
        return g(y10, p0Var, null);
    }

    public static final boolean i(@NotNull P p10, @NotNull P superType) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return e.f32754a.d(p10, superType);
    }

    @NotNull
    public static final F0 j(@NotNull P p10) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        if (p10 == null) {
            D0.a(1);
            throw null;
        }
        F0 f0I = D0.i(p10, true);
        Intrinsics.checkNotNullExpressionValue(f0I, "makeNullable(...)");
        return f0I;
    }

    @NotNull
    public static final P k(@NotNull P p10, @NotNull g newAnnotations) {
        Intrinsics.checkNotNullParameter(p10, "<this>");
        Intrinsics.checkNotNullParameter(newAnnotations, "newAnnotations");
        return (p10.getAnnotations().isEmpty() && newAnnotations.isEmpty()) ? p10 : p10.P0().S0(J.c(p10.L0(), newAnnotations));
    }

    @NotNull
    public static final F0 l(@NotNull P p10) {
        p174kotlin.reflect.jvm.internal.impl.types.Y y10;
        F0 f0D;
        Intrinsics.checkNotNullParameter(p10, "<this>");
        F0 f0P0 = p10.P0();
        if (f0P0 instanceof G) {
            G g10 = (G) f0P0;
            p174kotlin.reflect.jvm.internal.impl.types.Y yD = g10.f32697b;
            if (!yD.M0().getParameters().isEmpty() && yD.M0().q() != null) {
                List<Y> parameters = yD.M0().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                List<Y> list = parameters;
                ArrayList arrayList = new ArrayList(q.m(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C3047f0((Y) it.next()));
                }
                yD = B0.d(yD, arrayList, null, 2);
            }
            p174kotlin.reflect.jvm.internal.impl.types.Y yD2 = g10.f32698c;
            if (!yD2.M0().getParameters().isEmpty() && yD2.M0().q() != null) {
                List<Y> parameters2 = yD2.M0().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                List<Y> list2 = parameters2;
                ArrayList arrayList2 = new ArrayList(q.m(list2, 10));
                Iterator<T> it2 = list2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new C3047f0((Y) it2.next()));
                }
                yD2 = B0.d(yD2, arrayList2, null, 2);
            }
            f0D = T.b(yD, yD2);
        } else {
            if (!(f0P0 instanceof p174kotlin.reflect.jvm.internal.impl.types.Y)) {
                throw new NoWhenBranchMatchedException();
            }
            y10 = (p174kotlin.reflect.jvm.internal.impl.types.Y) f0P0;
            if (!y10.M0().getParameters().isEmpty() && y10.M0().q() != null) {
                f0D = y10;
                f0D = y10;
                List<Y> parameters3 = y10.M0().getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters3, "getParameters(...)");
                List<Y> list3 = parameters3;
                ArrayList arrayList3 = new ArrayList(q.m(list3, 10));
                Iterator<T> it3 = list3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(new C3047f0((Y) it3.next()));
                }
                f0D = B0.d(y10, arrayList3, null, 2);
            }
        }
        f0D = y10;
        f0D = y10;
        f0D = y10;
        return A.c(f0D, f0P0);
    }
}
