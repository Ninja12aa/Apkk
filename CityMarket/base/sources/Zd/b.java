package Zd;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2977m;
import p174kotlin.collections.EmptyList;
import p174kotlin.collections.EmptySet;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3367e;
import p394yd.InterfaceC3369g;
import p394yd.InterfaceC3383v;

/* JADX INFO: compiled from: ChainedMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f10375d = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f10376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final l[] f10377c;

    /* JADX INFO: compiled from: ChainedMemberScope.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public static l a(@NotNull String debugName, @NotNull Iterable scopes) {
            Intrinsics.checkNotNullParameter(debugName, "debugName");
            Intrinsics.checkNotNullParameter(scopes, "scopes");
            p220ne.k kVar = new p220ne.k();
            Iterator it = scopes.iterator();
            while (it.hasNext()) {
                l lVar = (l) it.next();
                if (lVar != l.b.f10414b) {
                    if (lVar instanceof b) {
                        p174kotlin.collections.u.r(kVar, ((b) lVar).f10377c);
                    } else {
                        kVar.add(lVar);
                    }
                }
            }
            return b(debugName, kVar);
        }

        @NotNull
        public static l b(@NotNull String debugName, @NotNull p220ne.k scopes) {
            Intrinsics.checkNotNullParameter(debugName, "debugName");
            Intrinsics.checkNotNullParameter(scopes, "scopes");
            int i10 = scopes.f33744a;
            if (i10 != 0) {
                return i10 != 1 ? new b(debugName, (l[]) scopes.toArray(new l[0]), null) : (l) scopes.get(0);
            }
            return l.b.f10414b;
        }
    }

    private b(String str, l[] lVarArr) {
        this.f10376b = str;
        this.f10377c = lVarArr;
    }

    public /* synthetic */ b(String str, l[] lVarArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, lVarArr);
    }

    @Override // Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (l lVar : this.f10377c) {
            p174kotlin.collections.u.q(lVar.a(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // Zd.l
    @NotNull
    public final Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        l[] lVarArr = this.f10377c;
        int length = lVarArr.length;
        if (length == 0) {
            return EmptyList.f31207a;
        }
        if (length == 1) {
            return lVarArr[0].b(name, location);
        }
        Collection collectionA = null;
        for (l lVar : lVarArr) {
            collectionA = p204me.a.a(collectionA, lVar.b(name, location));
        }
        return collectionA == null ? EmptySet.f31178a : collectionA;
    }

    @Override // Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (l lVar : this.f10377c) {
            p174kotlin.collections.u.q(lVar.c(), linkedHashSet);
        }
        return linkedHashSet;
    }

    @Override // Zd.o
    @NotNull
    public final Collection<InterfaceC3369g> d(@NotNull d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        l[] lVarArr = this.f10377c;
        int length = lVarArr.length;
        if (length == 0) {
            return EmptyList.f31207a;
        }
        if (length == 1) {
            return lVarArr[0].d(kindFilter, nameFilter);
        }
        Collection<InterfaceC3369g> collectionA = null;
        for (l lVar : lVarArr) {
            collectionA = p204me.a.a(collectionA, lVar.d(kindFilter, nameFilter));
        }
        return collectionA == null ? EmptySet.f31178a : collectionA;
    }

    @Override // Zd.l
    @Nullable
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        l[] lVarArr = this.f10377c;
        Intrinsics.checkNotNullParameter(lVarArr, "<this>");
        return n.a(lVarArr.length == 0 ? EmptyList.f31207a : new C2977m(lVarArr));
    }

    @Override // Zd.o
    @Nullable
    public final InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3366d interfaceC3366d = null;
        for (l lVar : this.f10377c) {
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
        l[] lVarArr = this.f10377c;
        int length = lVarArr.length;
        if (length == 0) {
            return EmptyList.f31207a;
        }
        if (length == 1) {
            return lVarArr[0].g(name, location);
        }
        Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> collectionA = null;
        for (l lVar : lVarArr) {
            collectionA = p204me.a.a(collectionA, lVar.g(name, location));
        }
        return collectionA == null ? EmptySet.f31178a : collectionA;
    }

    @NotNull
    public final String toString() {
        return this.f10376b;
    }
}
