package Id;

import Jd.F;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.InitializedLazyImpl;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p394yd.I;

/* JADX INFO: compiled from: LazyJavaPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f3234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.a<p174kotlin.reflect.jvm.internal.impl.name.c, F> f3235b;

    public j(@NotNull d components) {
        Intrinsics.checkNotNullParameter(components, "components");
        k kVar = new k(components, p.a.f3247a, new InitializedLazyImpl(null));
        this.f3234a = kVar;
        this.f3235b = kVar.f3236a.f3202a.d();
    }

    @Override // p394yd.D
    @NotNull
    public final List<F> a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return p174kotlin.collections.p.h(d(fqName));
    }

    @Override // p394yd.I
    public final void b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        p220ne.a.a(packageFragments, d(fqName));
    }

    @Override // p394yd.I
    public final boolean c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f3234a.f3236a.f3203b.b(fqName);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final F d(p174kotlin.reflect.jvm.internal.impl.name.c cVar) throws Throwable {
        i iVar = new i(this, this.f3234a.f3236a.f3203b.b(cVar));
        LockBasedStorageManager.b bVar = (LockBasedStorageManager.b) this.f3235b;
        bVar.getClass();
        V vInvoke = bVar.invoke(new LockBasedStorageManager.e(cVar, iVar));
        if (vInvoke != 0) {
            return (F) vInvoke;
        }
        LockBasedStorageManager.b.b(3);
        throw null;
    }

    @Override // p394yd.D
    public final Collection r(p174kotlin.reflect.jvm.internal.impl.name.c fqName, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        List<p174kotlin.reflect.jvm.internal.impl.name.c> listInvoke = d(fqName).f3905l.invoke();
        if (listInvoke == null) {
            listInvoke = EmptyList.f31207a;
        }
        return listInvoke;
    }

    @NotNull
    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f3234a.f3236a.f3216o;
    }
}
