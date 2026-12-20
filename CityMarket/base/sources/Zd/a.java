package Zd;

import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: AbstractScopeAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements l {
    @Override // Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
        return i().a();
    }

    @Override // Zd.l
    @NotNull
    public Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return i().b(name, location);
    }

    @Override // Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
        return i().c();
    }

    @Override // Zd.o
    @NotNull
    public Collection<InterfaceC3369g> d(@NotNull d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return i().d(kindFilter, nameFilter);
    }

    @Override // Zd.l
    @Nullable
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        return i().e();
    }

    @Override // Zd.o
    @Nullable
    public final InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return i().f(name, location);
    }

    @Override // Zd.l
    @NotNull
    public Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return i().g(name, location);
    }

    @NotNull
    public final l h() {
        if (!(i() instanceof a)) {
            return i();
        }
        l lVarI = i();
        Intrinsics.d(lVarI, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.AbstractScopeAdapter");
        return ((a) lVarI).h();
    }

    @NotNull
    public abstract l i();
}
