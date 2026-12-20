package p174kotlin.reflect.jvm.internal.impl.types.checker;

import p125he.e;
import p125he.f;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.Variance;
import p174kotlin.reflect.jvm.internal.impl.types.Y;

/* JADX INFO: compiled from: ClassicTypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends TypeCheckerState.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f32752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeSubstitutor f32753b;

    public c(b bVar, TypeSubstitutor typeSubstitutor) {
        this.f32752a = bVar;
        this.f32753b = typeSubstitutor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeCheckerState.b
    public final f a(TypeCheckerState state, e type) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(type, "type");
        b bVar = this.f32752a;
        Y yD0 = bVar.d0(type);
        P pH = this.f32753b.h(Variance.INVARIANT, yD0);
        Intrinsics.checkNotNullExpressionValue(pH, "safeSubstitute(...)");
        Y yS = bVar.S(pH);
        Intrinsics.c(yS);
        return yS;
    }
}
