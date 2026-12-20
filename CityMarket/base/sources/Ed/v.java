package Ed;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReflectJavaAnnotationArguments.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class v extends AbstractC0612h implements Md.h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Class<?> f1794c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(@Nullable p174kotlin.reflect.jvm.internal.impl.name.f fVar, @NotNull Class<?> klass) {
        super(fVar, null);
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f1794c = klass;
    }

    @Override // Md.h
    @NotNull
    public final H c() {
        H.f1749a.getClass();
        return H.a.a(this.f1794c);
    }
}
