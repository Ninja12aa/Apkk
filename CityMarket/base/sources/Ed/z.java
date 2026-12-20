package Ed;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z extends AbstractC0612h implements Md.m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Enum<?> f1798c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(@Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Enum<?> value) {
        super(fVar, null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f1798c = value;
    }

    @Override // Md.m
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.name.b b() {
        Class<?> enclosingClass = this.f1798c.getClass();
        if (!enclosingClass.isEnum()) {
            enclosingClass = enclosingClass.getEnclosingClass();
        }
        Intrinsics.c(enclosingClass);
        return C0610f.a(enclosingClass);
    }

    @Override // Md.m
    @Nullable
    public final p174kotlin.reflect.jvm.internal.impl.name.f d() {
        return p174kotlin.reflect.jvm.internal.impl.name.f.j(this.f1798c.name());
    }
}
