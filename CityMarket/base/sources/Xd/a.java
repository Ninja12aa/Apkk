package Xd;

import Bd.N;
import Id.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p394yd.InterfaceC3364b;

/* JADX INFO: compiled from: SyntheticJavaPartsProvider.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<d> f9847b;

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull List<? extends d> inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.f9847b = inner;
    }

    @Override // Xd.d
    @NotNull
    public final N a(@NotNull InterfaceC3364b thisDescriptor, @NotNull N propertyDescriptor, @NotNull k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(propertyDescriptor, "propertyDescriptor");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator<T> it = this.f9847b.iterator();
        while (it.hasNext()) {
            propertyDescriptor = ((d) it.next()).a(thisDescriptor, propertyDescriptor, c10);
        }
        return propertyDescriptor;
    }

    @Override // Xd.d
    public final void b(@NotNull InterfaceC3364b thisDescriptor, @NotNull f name, @NotNull ArrayList result, @NotNull k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator<T> it = this.f9847b.iterator();
        while (it.hasNext()) {
            ((d) it.next()).b(thisDescriptor, name, result, c10);
        }
    }

    @Override // Xd.d
    @NotNull
    public final ArrayList c(@NotNull InterfaceC3364b thisDescriptor, @NotNull k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c10, "c");
        List<d> list = this.f9847b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            u.q(((d) it.next()).c(thisDescriptor, c10), arrayList);
        }
        return arrayList;
    }

    @Override // Xd.d
    public final void d(@NotNull InterfaceC3364b thisDescriptor, @NotNull f name, @NotNull p013ad.b result, @NotNull k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator<T> it = this.f9847b.iterator();
        while (it.hasNext()) {
            ((d) it.next()).d(thisDescriptor, name, result, c10);
        }
    }

    @Override // Xd.d
    @NotNull
    public final ArrayList e(@NotNull InterfaceC3364b thisDescriptor, @NotNull k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c10, "c");
        List<d> list = this.f9847b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            u.q(((d) it.next()).e(thisDescriptor, c10), arrayList);
        }
        return arrayList;
    }

    @Override // Xd.d
    public final void f(@NotNull InterfaceC3364b thisDescriptor, @NotNull f name, @NotNull ArrayList result, @NotNull k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator<T> it = this.f9847b.iterator();
        while (it.hasNext()) {
            ((d) it.next()).f(thisDescriptor, name, result, c10);
        }
    }

    @Override // Xd.d
    public final void g(@NotNull InterfaceC3364b thisDescriptor, @NotNull ArrayList result, @NotNull k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(c10, "c");
        Iterator<T> it = this.f9847b.iterator();
        while (it.hasNext()) {
            ((d) it.next()).g(thisDescriptor, result, c10);
        }
    }

    @Override // Xd.d
    @NotNull
    public final ArrayList h(@NotNull InterfaceC3364b thisDescriptor, @NotNull k c10) {
        Intrinsics.checkNotNullParameter(thisDescriptor, "thisDescriptor");
        Intrinsics.checkNotNullParameter(c10, "c");
        List<d> list = this.f9847b;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            u.q(((d) it.next()).h(thisDescriptor, c10), arrayList);
        }
        return arrayList;
    }
}
