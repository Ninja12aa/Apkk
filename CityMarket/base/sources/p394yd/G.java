package p394yd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p252pe.t;

/* JADX INFO: compiled from: PackageFragmentProviderImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class G implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Collection<C> f38007a;

    /* JADX WARN: Multi-variable type inference failed */
    public G(@NotNull Collection<? extends C> packageFragments) {
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        this.f38007a = packageFragments;
    }

    @Override // p394yd.D
    @NotNull
    public final List<C> a(@NotNull c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Collection<C> collection = this.f38007a;
        ArrayList arrayList = new ArrayList();
        for (Object obj : collection) {
            if (Intrinsics.a(((C) obj).d(), fqName)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p394yd.I
    public final void b(@NotNull c fqName, @NotNull ArrayList packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        for (Object obj : this.f38007a) {
            if (Intrinsics.a(((C) obj).d(), fqName)) {
                packageFragments.add(obj);
            }
        }
    }

    @Override // p394yd.I
    public final boolean c(@NotNull c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Collection<C> collection = this.f38007a;
        if ((collection instanceof Collection) && collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (Intrinsics.a(((C) it.next()).d(), fqName)) {
                return false;
            }
        }
        return true;
    }

    @Override // p394yd.D
    @NotNull
    public final Collection<c> r(@NotNull c fqName, @NotNull Function1<? super f, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return t.m(t.h(t.k(CollectionsKt.A(this.f38007a), E.f38005a), new F(fqName)));
    }
}
