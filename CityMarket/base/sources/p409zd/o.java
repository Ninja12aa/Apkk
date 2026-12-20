package p409zd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: Annotations.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final g f38371a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Function1<c, Boolean> f38373c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(@NotNull g delegate, @NotNull Function1<? super c, Boolean> fqNameFilter) {
        this(delegate, false, fqNameFilter);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public o(@NotNull g delegate, boolean z10, @NotNull Function1<? super c, Boolean> fqNameFilter) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(fqNameFilter, "fqNameFilter");
        this.f38371a = delegate;
        this.f38372b = z10;
        this.f38373c = fqNameFilter;
    }

    @Override // p409zd.g
    public final boolean M0(@NotNull c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (this.f38373c.invoke(fqName).booleanValue()) {
            return this.f38371a.M0(fqName);
        }
        return false;
    }

    @Override // p409zd.g
    @Nullable
    public final c a(@NotNull c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (this.f38373c.invoke(fqName).booleanValue()) {
            return this.f38371a.a(fqName);
        }
        return null;
    }

    @Override // p409zd.g
    public final boolean isEmpty() {
        boolean z10;
        g gVar = this.f38371a;
        if (!(gVar instanceof Collection) || !((Collection) gVar).isEmpty()) {
            Iterator<c> it = gVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z10 = false;
                    break;
                }
                c cVarD = it.next().d();
                if (cVarD != null && this.f38373c.invoke(cVarD).booleanValue()) {
                    z10 = true;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (this.f38372b) {
            return !z10;
        }
        return z10;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<c> iterator() {
        ArrayList arrayList = new ArrayList();
        for (c cVar : this.f38371a) {
            c cVarD = cVar.d();
            if (cVarD != null && this.f38373c.invoke(cVarD).booleanValue()) {
                arrayList.add(cVar);
            }
        }
        return arrayList.iterator();
    }
}
