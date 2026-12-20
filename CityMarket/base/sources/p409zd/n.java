package p409zd;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.collections.C2978n;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p252pe.e;
import p252pe.f;
import p252pe.t;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<g> f38370a;

    /* JADX WARN: Multi-variable type inference failed */
    public n(@NotNull List<? extends g> delegates) {
        Intrinsics.checkNotNullParameter(delegates, "delegates");
        this.f38370a = delegates;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(@NotNull g... delegates) {
        this((List<? extends g>) C2978n.H(delegates));
        Intrinsics.checkNotNullParameter(delegates, "delegates");
    }

    @Override // p409zd.g
    public final boolean M0(@NotNull c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Iterator it = CollectionsKt.A(this.f38370a).f31205a.iterator();
        while (it.hasNext()) {
            if (((g) it.next()).M0(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // p409zd.g
    @Nullable
    public final c a(@NotNull c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        e eVarL = t.l(CollectionsKt.A(this.f38370a), new l(fqName));
        Intrinsics.checkNotNullParameter(eVarL, "<this>");
        e.a aVar = new e.a(eVarL);
        return (c) (!aVar.hasNext() ? null : aVar.next());
    }

    @Override // p409zd.g
    public final boolean isEmpty() {
        List<g> list = this.f38370a;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((g) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<c> iterator() {
        return new f.a(t.j(CollectionsKt.A(this.f38370a), m.f38369a));
    }
}
