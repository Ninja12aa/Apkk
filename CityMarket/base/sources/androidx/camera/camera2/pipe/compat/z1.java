package androidx.camera.camera2.pipe.compat;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: ConcurrentSessionSequencers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.SessionSequencer", f = "ConcurrentSessionSequencers.kt", l = {98}, m = "awaitSessionLock", v = 1)
public final class z1 extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f13124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SessionSequencer f13125b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13126c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(SessionSequencer sessionSequencer, p045cd.b<? super z1> bVar) {
        super(bVar);
        this.f13125b = sessionSequencer;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f13124a = obj;
        this.f13126c |= Integer.MIN_VALUE;
        return this.f13125b.a(this);
    }
}
