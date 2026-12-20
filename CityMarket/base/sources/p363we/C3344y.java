package p363we;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;

/* JADX INFO: renamed from: we.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Reduce.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt", f = "Reduce.kt", l = {179}, m = "first", v = 1)
public final class C3344y<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f37115a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C3342w f37116b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f37117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37118d;

    public C3344y(b<? super C3344y> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f37117c = obj;
        this.f37118d |= Integer.MIN_VALUE;
        return C3327g.d(null, this);
    }
}
