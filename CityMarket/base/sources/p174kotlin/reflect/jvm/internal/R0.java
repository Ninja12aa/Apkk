package p174kotlin.reflect.jvm.internal;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.List;
import kotlin.l;
import p174kotlin.collections.C2978n;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;

/* JADX INFO: loaded from: classes3.dex */
public class R0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final S0 f31350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f31352c;

    public R0(S0 s10, int i10, l lVar) {
        this.f31350a = s10;
        this.f31351b = i10;
        this.f31352c = lVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Type type;
        j<Object>[] jVarArr = S0.f31355e;
        S0 s10 = this.f31350a;
        Type typeH = s10.h();
        if (typeH instanceof Class) {
            Class cls = (Class) typeH;
            Class<?> componentType = cls.isArray() ? cls.getComponentType() : Object.class;
            Intrinsics.c(componentType);
            return componentType;
        }
        boolean z10 = typeH instanceof GenericArrayType;
        int i10 = this.f31351b;
        if (z10) {
            if (i10 == 0) {
                Type genericComponentType = ((GenericArrayType) typeH).getGenericComponentType();
                Intrinsics.c(genericComponentType);
                return genericComponentType;
            }
            throw new W0("Array type has been queried for a non-0th argument: " + s10);
        }
        if (!(typeH instanceof ParameterizedType)) {
            throw new W0("Non-generic type has been queried for arguments: " + s10);
        }
        Type type2 = (Type) ((List) this.f31352c.getValue()).get(i10);
        if (!(type2 instanceof WildcardType)) {
            return type2;
        }
        WildcardType wildcardType = (WildcardType) type2;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        Intrinsics.checkNotNullExpressionValue(lowerBounds, "getLowerBounds(...)");
        Type type3 = (Type) C2978n.v(lowerBounds);
        if (type3 == null) {
            Type[] upperBounds = wildcardType.getUpperBounds();
            Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
            type = (Type) C2978n.u(upperBounds);
        } else {
            type = type3;
        }
        Intrinsics.c(type);
        return type;
    }
}
