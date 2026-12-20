package p363we;

import B8.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;

/* JADX INFO: renamed from: we.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Emitters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", l = {210}, m = "invokeSafely$FlowKt__EmittersKt", v = 1)
public final class C3331k<T> extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f37046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37048c;

    public C3331k(b<? super C3331k> bVar) {
        super(bVar);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f37047b = obj;
        this.f37048c |= Integer.MIN_VALUE;
        return h.l(null, null, null, this);
    }
}
