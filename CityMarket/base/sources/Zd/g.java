package Zd;

import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.B;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.J;
import p174kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;
import p394yd.M;

/* JADX INFO: compiled from: GivenFunctionsMemberScope.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class g extends m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p174kotlin.reflect.j<Object>[] f10404d = {J.f31221a.f(new B(g.class, "allDescriptors", "getAllDescriptors()Ljava/util/List;", 0))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3364b f10405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.storage.i f10406c;

    public g(@NotNull p174kotlin.reflect.jvm.internal.impl.storage.n storageManager, @NotNull InterfaceC3364b containingClass) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.f10405b = containingClass;
        this.f10406c = storageManager.e(new e(this));
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Collection b(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull NoLookupLocation location) {
        Collection collection;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List list = (List) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f10406c, f10404d[0]);
        if (list.isEmpty()) {
            collection = EmptyList.f31207a;
        } else {
            p220ne.k kVar = new p220ne.k();
            for (Object obj : list) {
                if ((obj instanceof M) && Intrinsics.a(((M) obj).getName(), name)) {
                    kVar.add(obj);
                }
            }
            collection = kVar;
        }
        return collection;
    }

    @Override // Zd.m, Zd.o
    @NotNull
    public final Collection<InterfaceC3369g> d(@NotNull d kindFilter, @NotNull Function1<? super p174kotlin.reflect.jvm.internal.impl.name.f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        if (!kindFilter.a(d.f10391m.f10398b)) {
            return EmptyList.f31207a;
        }
        return (List) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f10406c, f10404d[0]);
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> g(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Collection<p174kotlin.reflect.jvm.internal.impl.descriptors.g> collection;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List list = (List) p174kotlin.reflect.jvm.internal.impl.storage.m.a(this.f10406c, f10404d[0]);
        if (list.isEmpty()) {
            collection = EmptyList.f31207a;
        } else {
            p220ne.k kVar = new p220ne.k();
            for (Object obj : list) {
                if ((obj instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.g) && Intrinsics.a(((p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj).getName(), name)) {
                    kVar.add(obj);
                }
            }
            collection = kVar;
        }
        return collection;
    }

    @NotNull
    public abstract List<p174kotlin.reflect.jvm.internal.impl.descriptors.e> h();
}
