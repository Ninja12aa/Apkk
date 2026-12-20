package p174kotlin.reflect.jvm.internal;

import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: caches.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C3001h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C3003i f31459a = C2989b.a(C2991c.f31397a);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final C3003i f31460b = C2989b.a(C2993d.f31443a);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final C3003i f31461c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final C3003i f31462d;

    static {
        C2989b.a(C2995e.f31447a);
        f31461c = C2989b.a(C2997f.f31451a);
        f31462d = C2989b.a(C2999g.f31455a);
    }

    @NotNull
    public static final <T> W<T> a(@NotNull Class<T> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Object objA = f31459a.a(jClass);
        Intrinsics.d(objA, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (W) objA;
    }
}
