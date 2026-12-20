package A;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: UseTorchAsFlash.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.compat.workaround.UseTorchAsFlashImpl", f = "UseTorchAsFlash.kt", l = {113}, m = "shouldUseTorchAsFlash", v = 1)
public final class O extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f16a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f17b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f18c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(P p10, p045cd.b<? super O> bVar) {
        super(bVar);
        this.f17b = p10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f16a = obj;
        this.f18c |= Integer.MIN_VALUE;
        return this.f17b.a(null, this);
    }
}
