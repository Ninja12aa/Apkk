package Zd;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3369g;

/* JADX INFO: compiled from: MemberScopeImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m implements l {
    @Override // Zd.l
    @NotNull
    public Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
        Collection<InterfaceC3369g> collectionD = d(d.f10393o, p220ne.j.f33741a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionD) {
            if (obj instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.g) {
                p174kotlin.reflect.jvm.internal.impl.name.f name = ((p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Zd.l
    @NotNull
    public Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return EmptyList.f31207a;
    }

    @Override // Zd.l
    @NotNull
    public Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
        Collection<InterfaceC3369g> collectionD = d(d.f10394p, p220ne.j.f33741a);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : collectionD) {
            if (obj instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.g) {
                p174kotlin.reflect.jvm.internal.impl.name.f name = ((p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj).getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                linkedHashSet.add(name);
            }
        }
        return linkedHashSet;
    }

    @Override // Zd.o
    @NotNull
    public Collection<InterfaceC3369g> d(@NotNull d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return EmptyList.f31207a;
    }

    @Override // Zd.l
    @Nullable
    public Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        return null;
    }

    @Override // Zd.o
    @Nullable
    public InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }

    @Override // Zd.l
    @NotNull
    public Collection<? extends p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return EmptyList.f31207a;
    }
}
