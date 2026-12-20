package F9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo", f = "OperationRepo.kt", l = {316, 331, 334, 336}, m = "processQueueForever")
public final class i extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f2169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f2170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f2171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2172d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(b bVar, p045cd.b<? super i> bVar2) {
        super(bVar2);
        this.f2171c = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2170b = obj;
        this.f2172d |= Integer.MIN_VALUE;
        return b.f(this.f2171c, this);
    }
}
