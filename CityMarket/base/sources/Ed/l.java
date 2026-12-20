package Ed;

import Md.InterfaceC0894a;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaArrayType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class l extends H implements Md.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Type f1782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final H f1783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final EmptyList f1784d;

    public l(@NotNull Type reflectType) {
        H hA;
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f1782b = reflectType;
        boolean z10 = reflectType instanceof GenericArrayType;
        H.a aVar = H.f1749a;
        if (!z10) {
            if (reflectType instanceof Class) {
                Class cls = (Class) reflectType;
                if (cls.isArray()) {
                    Class<?> componentType = cls.getComponentType();
                    Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
                    aVar.getClass();
                    hA = H.a.a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + reflectType.getClass() + "): " + reflectType);
        }
        Type genericComponentType = ((GenericArrayType) reflectType).getGenericComponentType();
        Intrinsics.checkNotNullExpressionValue(genericComponentType, "getGenericComponentType(...)");
        aVar.getClass();
        hA = H.a.a(genericComponentType);
        this.f1783c = hA;
        this.f1784d = EmptyList.f31207a;
    }

    @Override // Md.f
    public final H E() {
        return this.f1783c;
    }

    @Override // Ed.H
    @NotNull
    public final Type J() {
        return this.f1782b;
    }

    @Override // Md.d
    @NotNull
    public final Collection<InterfaceC0894a> getAnnotations() {
        return this.f1784d;
    }
}
