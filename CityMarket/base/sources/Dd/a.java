package Dd;

import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.kotlin.p;

/* JADX INFO: compiled from: PackagePartScopeCache.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p f1297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final g f1298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final ConcurrentHashMap<p174kotlin.reflect.jvm.internal.impl.name.b, Zd.l> f1299c;

    public a(@NotNull p resolver, @NotNull g kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(resolver, "resolver");
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f1297a = resolver;
        this.f1298b = kotlinClassFinder;
        this.f1299c = new ConcurrentHashMap<>();
    }
}
