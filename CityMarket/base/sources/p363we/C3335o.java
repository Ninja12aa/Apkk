package p363we;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;

/* JADX INFO: renamed from: we.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", l = {152}, m = "catchImpl", v = 1)
public final class C3335o<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f37072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37074c;

    public C3335o(b<? super C3335o> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f37073b = obj;
        this.f37074c |= Integer.MIN_VALUE;
        return C3327g.b(null, null, this);
    }
}
