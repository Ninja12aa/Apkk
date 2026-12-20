package Nd;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;
import p174kotlin.collections.EmptyIterator;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: Nd.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: typeEnhancement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0930f implements p409zd.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p174kotlin.reflect.jvm.internal.impl.name.c f5192a;

    public C0930f(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c fqNameToMatch) {
        Intrinsics.checkNotNullParameter(fqNameToMatch, "fqNameToMatch");
        this.f5192a = fqNameToMatch;
    }

    @Override // p409zd.g
    public final boolean M0(@NotNull p174kotlin.reflect.jvm.internal.impl.name.c cVar) {
        return zd.g.b.b(this, cVar);
    }

    @Override // p409zd.g
    public final p409zd.c a(p174kotlin.reflect.jvm.internal.impl.name.c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        if (Intrinsics.a(fqName, this.f5192a)) {
            return C0929e.f5187a;
        }
        return null;
    }

    @Override // p409zd.g
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<p409zd.c> iterator() {
        EmptyList.f31207a.getClass();
        return EmptyIterator.f31206a;
    }
}
