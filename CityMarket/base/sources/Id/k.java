package Id;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.B;

/* JADX INFO: compiled from: context.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final d f3236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p f3237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final kotlin.l<B> f3238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Kd.c f3239d;

    public k(@NotNull d components, @NotNull p typeParameterResolver, @NotNull kotlin.l<B> delegateForDefaultTypeQualifiers) {
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        Intrinsics.checkNotNullParameter(delegateForDefaultTypeQualifiers, "delegateForDefaultTypeQualifiers");
        this.f3236a = components;
        this.f3237b = typeParameterResolver;
        this.f3238c = delegateForDefaultTypeQualifiers;
        this.f3239d = new Kd.c(this, typeParameterResolver);
    }
}
