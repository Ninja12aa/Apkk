package Zd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3366d;
import p394yd.InterfaceC3367e;
import p394yd.InterfaceC3369g;
import p394yd.X;

/* JADX INFO: compiled from: InnerClassesScopeWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final l f10407b;

    public h(@NotNull l workerScope) {
        Intrinsics.checkNotNullParameter(workerScope, "workerScope");
        this.f10407b = workerScope;
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> a() {
        return this.f10407b.a();
    }

    @Override // Zd.m, Zd.l
    @NotNull
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> c() {
        return this.f10407b.c();
    }

    @Override // Zd.m, Zd.o
    public final Collection d(d kindFilter, Function1 nameFilter) {
        Collection collection;
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        d.f10381c.getClass();
        int i10 = d.f10389k & kindFilter.f10398b;
        d dVar = i10 == 0 ? null : new d(i10, kindFilter.f10397a);
        if (dVar == null) {
            collection = EmptyList.f31207a;
        } else {
            Collection<InterfaceC3369g> collectionD = this.f10407b.d(dVar, nameFilter);
            ArrayList arrayList = new ArrayList();
            for (Object obj : collectionD) {
                if (obj instanceof InterfaceC3367e) {
                    arrayList.add(obj);
                }
            }
            collection = arrayList;
        }
        return collection;
    }

    @Override // Zd.m, Zd.l
    @Nullable
    public final Set<p174kotlin.reflect.jvm.internal.impl.name.f> e() {
        return this.f10407b.e();
    }

    @Override // Zd.m, Zd.o
    @Nullable
    public final InterfaceC3366d f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.f name, @NotNull Gd.b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        InterfaceC3366d interfaceC3366dF = this.f10407b.f(name, location);
        if (interfaceC3366dF == null) {
            return null;
        }
        InterfaceC3364b interfaceC3364b = interfaceC3366dF instanceof InterfaceC3364b ? (InterfaceC3364b) interfaceC3366dF : null;
        if (interfaceC3364b != null) {
            return interfaceC3364b;
        }
        if (interfaceC3366dF instanceof X) {
            return (X) interfaceC3366dF;
        }
        return null;
    }

    @NotNull
    public final String toString() {
        return "Classes from " + this.f10407b;
    }
}
