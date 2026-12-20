package p409zd;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;

/* JADX INFO: compiled from: AnnotationsImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<c> f38362a;

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull List<? extends c> annotations) {
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        this.f38362a = annotations;
    }

    @Override // p409zd.g
    public final boolean M0(@NotNull c cVar) {
        return g.b.b(this, cVar);
    }

    @Override // p409zd.g
    @Nullable
    public final c a(@NotNull c cVar) {
        return g.b.a(this, cVar);
    }

    @Override // p409zd.g
    public final boolean isEmpty() {
        return this.f38362a.isEmpty();
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<c> iterator() {
        return this.f38362a.iterator();
    }

    @NotNull
    public final String toString() {
        return this.f38362a.toString();
    }
}
