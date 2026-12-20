package Bd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Bd.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CompositePackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0546n implements p394yd.I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<p394yd.D> f778a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f779b;

    /* JADX WARN: Multi-variable type inference failed */
    public C0546n(@NotNull List<? extends p394yd.D> providers, @NotNull String debugName) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        this.f778a = providers;
        this.f779b = debugName;
        providers.size();
        CollectionsKt.l0(providers).size();
    }

    @Override // p394yd.D
    @NotNull
    public final List<p394yd.C> a(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        Iterator<p394yd.D> it = this.f778a.iterator();
        while (it.hasNext()) {
            p394yd.H.a(it.next(), fqName, arrayList);
        }
        return CollectionsKt.i0(arrayList);
    }

    @Override // p394yd.I
    public final void b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        Iterator<p394yd.D> it = this.f778a.iterator();
        while (it.hasNext()) {
            p394yd.H.a(it.next(), fqName, packageFragments);
        }
    }

    @Override // p394yd.I
    public final boolean c(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        List<p394yd.D> list = this.f778a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!p394yd.H.b((p394yd.D) it.next(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p394yd.D
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.name.c> r(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqName, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        HashSet hashSet = new HashSet();
        Iterator<p394yd.D> it = this.f778a.iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().r(fqName, nameFilter));
        }
        return hashSet;
    }

    @NotNull
    public final String toString() {
        return this.f779b;
    }
}
