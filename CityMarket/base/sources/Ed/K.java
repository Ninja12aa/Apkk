package Ed;

import Md.InterfaceC0894a;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaWildcardType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class K extends H implements Md.A {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final WildcardType f1755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final EmptyList f1756c;

    public K(@NotNull WildcardType reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f1755b = reflectType;
        this.f1756c = EmptyList.f31207a;
    }

    @Override // Md.A
    public final boolean C() {
        Type[] upperBounds = this.f1755b.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        return !Intrinsics.a(C2978n.v(upperBounds), Object.class);
    }

    @Override // Ed.H
    public final Type J() {
        return this.f1755b;
    }

    @Override // Md.d
    @NotNull
    public final Collection<InterfaceC0894a> getAnnotations() {
        return this.f1756c;
    }

    @Override // Md.A
    public final H l() {
        WildcardType wildcardType = this.f1755b;
        Type[] upperBounds = wildcardType.getUpperBounds();
        Type[] lowerBounds = wildcardType.getLowerBounds();
        if (upperBounds.length > 1 || lowerBounds.length > 1) {
            throw new UnsupportedOperationException("Wildcard types with many bounds are not yet supported: " + wildcardType);
        }
        int length = lowerBounds.length;
        H.a aVar = H.f1749a;
        if (length == 1) {
            Object objE = C2978n.E(lowerBounds);
            Intrinsics.checkNotNullExpressionValue(objE, "single(...)");
            aVar.getClass();
            return H.a.a((Type) objE);
        }
        if (upperBounds.length == 1) {
            Type type = (Type) C2978n.E(upperBounds);
            if (!Intrinsics.a(type, Object.class)) {
                Intrinsics.c(type);
                aVar.getClass();
                return H.a.a(type);
            }
        }
        return null;
    }
}
