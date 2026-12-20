package Ed;

import Md.InterfaceC0894a;
import java.lang.reflect.Type;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import p174kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: compiled from: ReflectJavaPrimitiveType.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class F extends H implements Md.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Class<?> f1746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final EmptyList f1747c;

    public F(@NotNull Class<?> reflectType) {
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f1746b = reflectType;
        this.f1747c = EmptyList.f31207a;
    }

    @Override // Ed.H
    public final Type J() {
        return this.f1746b;
    }

    @Override // Md.d
    @NotNull
    public final Collection<InterfaceC0894a> getAnnotations() {
        return this.f1747c;
    }

    @Override // Md.u
    @Nullable
    public final PrimitiveType getType() {
        Class cls = Void.TYPE;
        Class<?> cls2 = this.f1746b;
        if (Intrinsics.a(cls2, cls)) {
            return null;
        }
        return JvmPrimitiveType.get(cls2.getName()).getPrimitiveType();
    }
}
