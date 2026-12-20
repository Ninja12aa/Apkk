package p174kotlin.reflect.jvm.internal.impl.load.java;

import Bd.Q;
import Kd.g;
import Kd.i;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import p174kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.sequences.Sequence;
import p252pe.f;
import p252pe.n;
import p252pe.p;
import p252pe.t;
import p252pe.v;
import p394yd.InterfaceC3364b;
import p394yd.Y;
import p394yd.f0;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3019o implements ExternalOverridabilityCondition {

    /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.java.o$a */
    /* JADX INFO: compiled from: ErasedOverridabilityCondition.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f31681a;

        static {
            int[] iArr = new int[OverridingUtil.OverrideCompatibilityInfo.Result.values().length];
            try {
                iArr[OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f31681a = iArr;
        }
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    public ExternalOverridabilityCondition.Result a(@NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a superDescriptor, @NotNull p174kotlin.reflect.jvm.internal.impl.descriptors.a subDescriptor, @Nullable InterfaceC3364b interfaceC3364b) {
        Intrinsics.checkNotNullParameter(superDescriptor, "superDescriptor");
        Intrinsics.checkNotNullParameter(subDescriptor, "subDescriptor");
        if (subDescriptor instanceof JavaMethodDescriptor) {
            JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) subDescriptor;
            List<Y> typeParameters = javaMethodDescriptor.getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            if (typeParameters.isEmpty()) {
                OverridingUtil.OverrideCompatibilityInfo overrideCompatibilityInfoK = OverridingUtil.k(superDescriptor, subDescriptor);
                if ((overrideCompatibilityInfoK != null ? overrideCompatibilityInfoK.b() : null) != null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                List<f0> listH = javaMethodDescriptor.h();
                Intrinsics.checkNotNullExpressionValue(listH, "getValueParameters(...)");
                v vVarK = t.k(CollectionsKt.A(listH), C3018n.f31680a);
                P p10 = javaMethodDescriptor.f805g;
                Intrinsics.c(p10);
                Intrinsics.checkNotNullParameter(vVarK, "<this>");
                Sequence[] elements = {vVarK, new n(p10)};
                Intrinsics.checkNotNullParameter(elements, "elements");
                f fVarC = p.c(C2978n.l(elements));
                Q q10 = javaMethodDescriptor.f807i;
                List elements2 = p174kotlin.collections.p.h(q10 != null ? q10.getType() : null);
                Intrinsics.checkNotNullParameter(fVarC, "<this>");
                Intrinsics.checkNotNullParameter(elements2, "elements");
                Sequence[] elements3 = {fVarC, CollectionsKt.A(elements2)};
                Intrinsics.checkNotNullParameter(elements3, "elements");
                f.a aVar = new f.a(p.c(C2978n.l(elements3)));
                while (aVar.hasNext()) {
                    P p11 = (P) aVar.next();
                    if (!p11.K0().isEmpty() && !(p11.P0() instanceof i)) {
                        return ExternalOverridabilityCondition.Result.UNKNOWN;
                    }
                }
                p174kotlin.reflect.jvm.internal.impl.descriptors.a aVarB = superDescriptor.b(new g(null, 1, null).c());
                if (aVarB == null) {
                    return ExternalOverridabilityCondition.Result.UNKNOWN;
                }
                if (aVarB instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.g) {
                    p174kotlin.reflect.jvm.internal.impl.descriptors.g gVar = (p174kotlin.reflect.jvm.internal.impl.descriptors.g) aVarB;
                    List<Y> typeParameters2 = gVar.getTypeParameters();
                    Intrinsics.checkNotNullExpressionValue(typeParameters2, "getTypeParameters(...)");
                    if (!typeParameters2.isEmpty()) {
                        aVarB = gVar.D0().a(EmptyList.f31207a).b();
                        Intrinsics.c(aVarB);
                    }
                }
                OverridingUtil.OverrideCompatibilityInfo.Result resultB = OverridingUtil.f32619f.p(false, aVarB, subDescriptor).b();
                Intrinsics.checkNotNullExpressionValue(resultB, "getResult(...)");
                return a.f31681a[resultB.ordinal()] == 1 ? ExternalOverridabilityCondition.Result.OVERRIDABLE : ExternalOverridabilityCondition.Result.UNKNOWN;
            }
        }
        return ExternalOverridabilityCondition.Result.UNKNOWN;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition
    @NotNull
    public ExternalOverridabilityCondition.Contract b() {
        return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
    }
}
