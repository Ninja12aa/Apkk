package Jd;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2977m;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3367e;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3383v;

/* JADX INFO: renamed from: Jd.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: JvmPackageScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0854f implements Zd.l {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f3978f = {p174kotlin.jvm.internal.J.f31221a.f(new p174kotlin.jvm.internal.B(C0854f.class, "kotlinScopes", "getKotlinScopes()[Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Id.k f3979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final F f3980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final I f3981d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f3982e;

    public C0854f(@NotNull Id.k c10, @NotNull Md.t jPackage, @NotNull F packageFragment) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(jPackage, "jPackage");
        Intrinsics.checkNotNullParameter(packageFragment, "packageFragment");
        this.f3979b = c10;
        this.f3980c = packageFragment;
        this.f3981d = new I(c10, jPackage, packageFragment);
        this.f3982e = c10.f3236a.f3202a.e(new C0853e(this));
    }

    @Override // Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
        Zd.l[] lVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Zd.l lVar : lVarArrH) {
            p174kotlin.collections.u.q(lVar.a(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f3981d.a());
        return linkedHashSet;
    }

    @Override // Zd.l
    @NotNull
    public final Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        i(name, location);
        Zd.l[] lVarArrH = h();
        Collection collectionB = this.f3981d.b(name, location);
        for (Zd.l lVar : lVarArrH) {
            collectionB = p204me.a.a(collectionB, lVar.b(name, location));
        }
        return collectionB == null ? EmptySet.f31178a : collectionB;
    }

    @Override // Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
        Zd.l[] lVarArrH = h();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Zd.l lVar : lVarArrH) {
            p174kotlin.collections.u.q(lVar.c(), linkedHashSet);
        }
        linkedHashSet.addAll(this.f3981d.c());
        return linkedHashSet;
    }

    @Override // Zd.o
    @NotNull
    public final Collection<InterfaceC3369g> d(@NotNull Zd.d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Zd.l[] lVarArrH = h();
        Collection<InterfaceC3369g> collectionD = this.f3981d.d(kindFilter, nameFilter);
        for (Zd.l lVar : lVarArrH) {
            collectionD = p204me.a.a(collectionD, lVar.d(kindFilter, nameFilter));
        }
        return collectionD == null ? EmptySet.f31178a : collectionD;
    }

    @Override // Zd.l
    @Nullable
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        Zd.l[] lVarArrH = h();
        Intrinsics.checkNotNullParameter(lVarArrH, "<this>");
        HashSet hashSetA = Zd.n.a(lVarArrH.length == 0 ? EmptyList.f31207a : new C2977m(lVarArrH));
        if (hashSetA == null) {
            return null;
        }
        hashSetA.addAll(this.f3981d.e());
        return hashSetA;
    }

    @Override // Zd.o
    @Nullable
    public final InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        i(name, location);
        I i10 = this.f3981d;
        i10.getClass();
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3366d interfaceC3366d = null;
        InterfaceC3364b interfaceC3364bV = i10.v(name, null);
        if (interfaceC3364bV != null) {
            return interfaceC3364bV;
        }
        for (Zd.l lVar : h()) {
            InterfaceC3366d interfaceC3366dF = lVar.f(name, location);
            if (interfaceC3366dF != null) {
                if (!(interfaceC3366dF instanceof InterfaceC3367e) || !((InterfaceC3383v) interfaceC3366dF).L()) {
                    return interfaceC3366dF;
                }
                if (interfaceC3366d == null) {
                    interfaceC3366d = interfaceC3366dF;
                }
            }
        }
        return interfaceC3366d;
    }

    @Override // Zd.l
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        i(name, location);
        Zd.l[] lVarArrH = h();
        Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> collectionG = this.f3981d.g(name, location);
        for (Zd.l lVar : lVarArrH) {
            collectionG = p204me.a.a(collectionG, lVar.g(name, location));
        }
        return collectionG == null ? EmptySet.f31178a : collectionG;
    }

    public final Zd.l[] h() {
        return (Zd.l[]) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f3982e, f3978f[0]);
    }

    public final void i(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        Fd.a.b(this.f3979b.f3236a.f3215n, location, this.f3980c, name);
    }

    @NotNull
    public final String toString() {
        return "scope for " + this.f3980c;
    }
}
