package p363we;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;

/* JADX INFO: compiled from: Reduce.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "firstOrNull", v = 1)
public final class B<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f36920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public A f36921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f36922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f36923d;

    public B(b<? super B> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f36922c = obj;
        this.f36923d |= Integer.MIN_VALUE;
        return C3327g.f(null, this);
    }
}
