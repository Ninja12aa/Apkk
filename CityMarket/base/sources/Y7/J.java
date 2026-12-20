package Y7;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SessionFirelogPublisher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@p077ed.e(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", f = "SessionFirelogPublisher.kt", l = {98, 104}, m = "shouldLogSession", v = 1)
public final class J extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f9942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f9943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9944c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(I i10, p045cd.b<? super J> bVar) {
        super(bVar);
        this.f9943b = i10;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f9942a = obj;
        this.f9944c |= Integer.MIN_VALUE;
        return I.b(this.f9943b, this);
    }
}
