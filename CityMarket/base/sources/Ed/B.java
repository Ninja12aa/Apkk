package Ed;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class B extends AbstractC0612h implements Md.o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Object f1743c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(@Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Object value) {
        super(fVar, null);
        Intrinsics.checkNotNullParameter(value, "value");
        this.f1743c = value;
    }

    @Override // Md.o
    @NotNull
    public final Object getValue() {
        return this.f1743c;
    }
}
