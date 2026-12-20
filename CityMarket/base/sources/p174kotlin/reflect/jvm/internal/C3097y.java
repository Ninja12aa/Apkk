package p174kotlin.reflect.jvm.internal;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import p045cd.b;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C3097y implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC3099z f32920a;

    public C3097y(AbstractC3099z abstractC3099z) {
        this.f32920a = abstractC3099z;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Type[] lowerBounds;
        AbstractC3099z abstractC3099z = this.f32920a;
        Type type = null;
        if (abstractC3099z.isSuspend()) {
            Object objQ = CollectionsKt.Q(abstractC3099z.t().a());
            ParameterizedType parameterizedType = objQ instanceof ParameterizedType ? (ParameterizedType) objQ : null;
            if (Intrinsics.a(parameterizedType != null ? parameterizedType.getRawType() : null, b.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                Object objE = C2978n.E(actualTypeArguments);
                WildcardType wildcardType = objE instanceof WildcardType ? (WildcardType) objE : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    type = (Type) C2978n.u(lowerBounds);
                }
            }
        }
        return type == null ? abstractC3099z.t().getF31411b() : type;
    }
}
