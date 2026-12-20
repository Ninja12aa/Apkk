package p157je;

import Ud.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p141ie.d;
import p174kotlin.Pair;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.A;
import p174kotlin.reflect.jvm.internal.impl.types.B0;
import p174kotlin.reflect.jvm.internal.impl.types.D0;
import p174kotlin.reflect.jvm.internal.impl.types.J;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p174kotlin.reflect.jvm.internal.impl.types.checker.e;
import p174kotlin.reflect.jvm.internal.impl.types.checker.p;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.w0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p378xd.j;

/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: compiled from: CapturedTypeApproximation.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f30809a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.IN_VARIANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.OUT_VARIANCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f30809a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final p157je.a<P> a(@NotNull P type) {
        e eVar;
        Object objB;
        Variance varianceB;
        e eVar2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (J.a(type)) {
            p157je.a<P> aVarA = a(J.b(type));
            p157je.a<P> aVarA2 = a(J.d(type));
            return new p157je.a<>(A.c(T.b(J.b(aVarA.f30806a), J.d(aVarA2.f30806a)), type), A.c(T.b(J.b(aVarA.f30807b), J.d(aVarA2.f30807b)), type));
        }
        p0 p0VarM0 = type.M0();
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (type.M0() instanceof b) {
            Intrinsics.d(p0VarM0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            w0 w0VarU = ((b) p0VarM0).u();
            P type2 = w0VarU.getType();
            Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
            P pJ = D0.j(type2, type.N0());
            Intrinsics.checkNotNullExpressionValue(pJ, "makeNullableIfNeeded(...)");
            int i10 = a.f30809a[w0VarU.a().ordinal()];
            if (i10 == 2) {
                return new p157je.a<>(pJ, d.e(type).p());
            }
            if (i10 != 3) {
                throw new AssertionError("Only nontrivial projections should have been captured, not: " + w0VarU);
            }
            Y yO = d.e(type).o();
            Intrinsics.checkNotNullExpressionValue(yO, "getNothingType(...)");
            P pJ2 = D0.j(yO, type.N0());
            Intrinsics.checkNotNullExpressionValue(pJ2, "makeNullableIfNeeded(...)");
            return new p157je.a<>(pJ2, pJ);
        }
        if (type.K0().isEmpty() || type.K0().size() != p0VarM0.getParameters().size()) {
            return new p157je.a<>(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<w0> listK0 = type.K0();
        List<p394yd.Y> parameters = p0VarM0.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        Iterator it = CollectionsKt.n0(listK0, parameters).iterator();
        while (true) {
            boolean z10 = true;
            if (!it.hasNext()) {
                if (!arrayList.isEmpty()) {
                    Iterator it2 = arrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            z10 = false;
                            break;
                        }
                        eVar = (e) it2.next();
                        eVar.getClass();
                    } while (e.f32754a.d(eVar.f30811b, eVar.f30812c));
                } else {
                    z10 = false;
                    break;
                }
                if (z10) {
                    objB = d.e(type).o();
                    Intrinsics.checkNotNullExpressionValue(objB, "getNothingType(...)");
                } else {
                    objB = b(type, arrayList);
                }
                return new p157je.a<>(objB, b(type, arrayList2));
            }
            Pair pair = (Pair) it.next();
            w0 w0Var = (w0) pair.f31174a;
            p394yd.Y y10 = (p394yd.Y) pair.f31175b;
            Intrinsics.c(y10);
            Variance varianceO = y10.o();
            if (varianceO == null) {
                TypeSubstitutor.a(35);
                throw null;
            }
            if (w0Var == null) {
                TypeSubstitutor.a(36);
                throw null;
            }
            TypeSubstitutor typeSubstitutor = TypeSubstitutor.f32732b;
            if (w0Var.c()) {
                varianceB = Variance.OUT_VARIANCE;
                if (varianceB == null) {
                    TypeSubstitutor.a(37);
                    throw null;
                }
            } else {
                varianceB = TypeSubstitutor.b(varianceO, w0Var.a());
            }
            int i11 = a.f30809a[varianceB.ordinal()];
            if (i11 == 1) {
                P type3 = w0Var.getType();
                Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                P type4 = w0Var.getType();
                Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
                eVar2 = new e(y10, type3, type4);
            } else if (i11 == 2) {
                P type5 = w0Var.getType();
                Intrinsics.checkNotNullExpressionValue(type5, "getType(...)");
                Y yP = Wd.e.e(y10).p();
                Intrinsics.checkNotNullExpressionValue(yP, "getNullableAnyType(...)");
                eVar2 = new e(y10, type5, yP);
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Y yO2 = Wd.e.e(y10).o();
                Intrinsics.checkNotNullExpressionValue(yO2, "getNothingType(...)");
                P type6 = w0Var.getType();
                Intrinsics.checkNotNullExpressionValue(type6, "getType(...)");
                eVar2 = new e(y10, yO2, type6);
            }
            if (w0Var.c()) {
                arrayList.add(eVar2);
                arrayList2.add(eVar2);
            } else {
                p157je.a<P> aVarA3 = a(eVar2.f30811b);
                P p10 = aVarA3.f30806a;
                P p11 = aVarA3.f30807b;
                p157je.a<P> aVarA4 = a(eVar2.f30812c);
                P p12 = aVarA4.f30806a;
                P p13 = aVarA4.f30807b;
                p394yd.Y y11 = eVar2.f30810a;
                p157je.a aVar = new p157je.a(new e(y11, p11, p12), new e(y11, p10, p13));
                e eVar3 = (e) aVar.f30806a;
                e eVar4 = (e) aVar.f30807b;
                arrayList.add(eVar3);
                arrayList2.add(eVar4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0091  */
    public static final P b(P p10, ArrayList arrayList) {
        y0 y0Var;
        p10.K0().size();
        arrayList.size();
        ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            eVar.getClass();
            p pVar = e.f32754a;
            P p11 = eVar.f30811b;
            P p12 = eVar.f30812c;
            pVar.d(p11, p12);
            if (Intrinsics.a(p11, p12)) {
                y0Var = new y0(p11);
            } else {
                p394yd.Y y10 = eVar.f30810a;
                Variance varianceO = y10.o();
                Variance variance = Variance.IN_VARIANCE;
                if (varianceO == variance) {
                    y0Var = new y0(p11);
                } else if (j.F(p11) && y10.o() != variance) {
                    Variance variance2 = Variance.OUT_VARIANCE;
                    if (variance2 == y10.o()) {
                        variance2 = Variance.INVARIANT;
                    }
                    y0Var = new y0(variance2, p12);
                } else {
                    if (p12 == null) {
                        j.a(140);
                        throw null;
                    }
                    if (j.y(p12) && p12.N0()) {
                        if (variance == y10.o()) {
                            variance = Variance.INVARIANT;
                        }
                        y0Var = new y0(variance, p11);
                    } else {
                        Variance variance3 = Variance.OUT_VARIANCE;
                        if (variance3 == y10.o()) {
                            variance3 = Variance.INVARIANT;
                        }
                        y0Var = new y0(variance3, p12);
                    }
                }
            }
            arrayList2.add(y0Var);
        }
        return B0.c(p10, arrayList2, null, 6);
    }
}
