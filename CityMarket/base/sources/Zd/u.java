package Zd;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.SynchronizedLazyImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p174kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import p174kotlin.reflect.jvm.internal.impl.types.z0;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;
import p394yd.V;

/* JADX INFO: compiled from: SubstitutingScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u implements l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final l f10424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final TypeSubstitutor f10425c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public HashMap f10426d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f10427e;

    public u(@NotNull l workerScope, @NotNull TypeSubstitutor givenSubstitutor) {
        Intrinsics.checkNotNullParameter(workerScope, "workerScope");
        Intrinsics.checkNotNullParameter(givenSubstitutor, "givenSubstitutor");
        this.f10424b = workerScope;
        kotlin.m.b(new s(givenSubstitutor));
        z0 z0VarG = givenSubstitutor.g();
        Intrinsics.checkNotNullExpressionValue(z0VarG, "getSubstitution(...)");
        this.f10425c = B8.h.u(z0VarG).c();
        this.f10427e = kotlin.m.b(new t(this));
    }

    @Override // Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
        return this.f10424b.a();
    }

    @Override // Zd.l
    @NotNull
    public final Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return h(this.f10424b.b(name, location));
    }

    @Override // Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
        return this.f10424b.c();
    }

    @Override // Zd.o
    @NotNull
    public final Collection<InterfaceC3369g> d(@NotNull d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection) this.f10427e.getValue();
    }

    @Override // Zd.l
    @Nullable
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        return this.f10424b.e();
    }

    @Override // Zd.o
    @Nullable
    public final InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3366d interfaceC3366dF = this.f10424b.f(name, location);
        if (interfaceC3366dF != null) {
            return (InterfaceC3366d) i(interfaceC3366dF);
        }
        return null;
    }

    @Override // Zd.l
    @NotNull
    public final Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return h(this.f10424b.g(name, location));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <D extends InterfaceC3369g> Collection<D> h(Collection<? extends D> collection) {
        if (this.f10425c.f32733a.f() || collection.isEmpty()) {
            return collection;
        }
        int size = collection.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet(size >= 3 ? (size / 3) + size + 1 : 3);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(i((InterfaceC3369g) it.next()));
        }
        return linkedHashSet;
    }

    public final <D extends InterfaceC3369g> D i(D d10) {
        TypeSubstitutor typeSubstitutor = this.f10425c;
        if (typeSubstitutor.f32733a.f()) {
            return d10;
        }
        if (this.f10426d == null) {
            this.f10426d = new HashMap();
        }
        HashMap map = this.f10426d;
        Intrinsics.c(map);
        Object objB = map.get(d10);
        if (objB == null) {
            if (!(d10 instanceof V)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d10).toString());
            }
            objB = ((V) d10).b(typeSubstitutor);
            if (objB == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d10 + " substitution fails");
            }
            map.put(d10, objB);
        }
        return (D) objB;
    }
}
