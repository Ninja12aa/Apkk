package p046ce;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptySet;
import p174kotlin.collections.p;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import p174kotlin.reflect.jvm.internal.impl.storage.h;
import p174kotlin.reflect.jvm.internal.impl.storage.n;
import p220ne.a;
import p394yd.C;
import p394yd.I;
import p394yd.InterfaceC3385x;

/* JADX INFO: renamed from: ce.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractDeserializedPackageFragmentProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1504c implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final n f16779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final z f16780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final InterfaceC3385x f16781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C1514m f16782d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final h<c, C> f16783e;

    public AbstractC1504c(@NotNull n storageManager, @NotNull z finder, @NotNull InterfaceC3385x moduleDescriptor) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        this.f16779a = storageManager;
        this.f16780b = finder;
        this.f16781c = moduleDescriptor;
        this.f16783e = storageManager.i(new C1503b(this));
    }

    @Override // p394yd.D
    @NotNull
    public final List<C> a(@NotNull c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return p.h(this.f16783e.invoke(fqName));
    }

    @Override // p394yd.I
    public final void b(@NotNull c fqName, @NotNull ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        a.a(packageFragments, this.f16783e.invoke(fqName));
    }

    @Override // p394yd.I
    public final boolean c(@NotNull c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        h<c, C> hVar = this.f16783e;
        return (((LockBasedStorageManager.j) hVar).e(fqName) ? (C) hVar.invoke(fqName) : d(fqName)) == null;
    }

    @Nullable
    public abstract p062de.c d(@NotNull c cVar);

    @Override // p394yd.D
    @NotNull
    public final Collection<c> r(@NotNull c fqName, @NotNull Function1<? super f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return EmptySet.f31178a;
    }
}
