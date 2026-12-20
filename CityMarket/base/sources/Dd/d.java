package Dd;

import Ed.E;
import Ed.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.load.java.r;
import p174kotlin.text.n;

/* JADX INFO: compiled from: ReflectJavaClassFinder.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ClassLoader f1302a;

    public d(@NotNull ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f1302a = classLoader;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.r
    @Nullable
    public final u a(@NotNull r.a request) {
        Intrinsics.checkNotNullParameter(request, "request");
        p174kotlin.reflect.jvm.internal.impl.name.b bVar = request.f31685a;
        p174kotlin.reflect.jvm.internal.impl.name.c cVar = bVar.f32385a;
        String strN = n.n(bVar.f32386b.f32390a.f32394a, '.', '$');
        if (!cVar.f32390a.c()) {
            strN = cVar.f32390a.f32394a + '.' + strN;
        }
        Class<?> clsA = e.a(this.f1302a, strN);
        if (clsA != null) {
            return new u(clsA);
        }
        return null;
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.r
    @Nullable
    public final E b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return new E(fqName);
    }

    @Override // p174kotlin.reflect.jvm.internal.impl.load.java.r
    @Nullable
    public final void c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
    }
}
