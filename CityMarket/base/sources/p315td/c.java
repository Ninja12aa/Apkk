package p315td;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.KTypeProjection;
import p174kotlin.reflect.KVariance;
import p174kotlin.reflect.jvm.internal.S0;
import p174kotlin.reflect.jvm.internal.W0;
import p174kotlin.reflect.jvm.internal.Y;
import p174kotlin.reflect.jvm.internal.impl.types.C3047f0;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.T;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.o0;
import p174kotlin.reflect.jvm.internal.impl.types.p0;
import p174kotlin.reflect.jvm.internal.impl.types.x0;
import p174kotlin.reflect.jvm.internal.impl.types.y0;
import p394yd.InterfaceC3366d;

/* JADX INFO: compiled from: KClassifiers.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: compiled from: KClassifiers.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36242a;

        static {
            int[] iArr = new int[KVariance.values().length];
            try {
                iArr[KVariance.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KVariance.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KVariance.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f36242a = iArr;
        }
    }

    @NotNull
    public static final S0 a(@NotNull p174kotlin.reflect.c cVar, @NotNull List arguments, boolean z10, @NotNull List annotations) {
        InterfaceC3366d interfaceC3366dA;
        o0 o0Var;
        x0 c3047f0;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Y y10 = cVar instanceof Y ? (Y) cVar : null;
        if (y10 == null || (interfaceC3366dA = y10.a()) == null) {
            throw new W0("Cannot create type for an unsupported classifier: " + cVar + " (" + cVar.getClass() + ')');
        }
        p0 p0VarK = interfaceC3366dA.k();
        Intrinsics.checkNotNullExpressionValue(p0VarK, "getTypeConstructor(...)");
        List<p394yd.Y> parameters = p0VarK.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        if (parameters.size() != arguments.size()) {
            throw new IllegalArgumentException("Class declares " + parameters.size() + " type parameters, but " + arguments.size() + " were provided.");
        }
        if (annotations.isEmpty()) {
            o0.f32825b.getClass();
            o0Var = o0.f32826c;
        } else {
            o0.f32825b.getClass();
            o0Var = o0.f32826c;
        }
        List<p394yd.Y> parameters2 = p0VarK.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
        List list = arguments;
        ArrayList arrayList = new ArrayList(q.m(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                p.l();
                throw null;
            }
            KTypeProjection kTypeProjection = (KTypeProjection) obj;
            S0 s10 = (S0) kTypeProjection.f31270b;
            P p10 = s10 != null ? s10.f31356a : null;
            KVariance kVariance = kTypeProjection.f31269a;
            int i12 = kVariance == null ? -1 : a.f36242a[kVariance.ordinal()];
            if (i12 == -1) {
                p394yd.Y y11 = parameters2.get(i10);
                Intrinsics.checkNotNullExpressionValue(y11, "get(...)");
                c3047f0 = new C3047f0(y11);
            } else if (i12 == 1) {
                Variance variance = Variance.INVARIANT;
                Intrinsics.c(p10);
                c3047f0 = new y0(variance, p10);
            } else if (i12 == 2) {
                Variance variance2 = Variance.IN_VARIANCE;
                Intrinsics.c(p10);
                c3047f0 = new y0(variance2, p10);
            } else {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                Variance variance3 = Variance.OUT_VARIANCE;
                Intrinsics.c(p10);
                c3047f0 = new y0(variance3, p10);
            }
            arrayList.add(c3047f0);
            i10 = i11;
        }
        return new S0(T.e(o0Var, p0VarK, arrayList, z10, null), null, 2, null);
    }
}
