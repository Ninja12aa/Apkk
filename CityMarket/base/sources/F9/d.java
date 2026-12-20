package F9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo", f = "OperationRepo.kt", l = {208}, m = "enqueueAndAwaitResult")
public final class d extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E9.e f2148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f2151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2152e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(b bVar, p045cd.b<? super d> bVar2) {
        super(bVar2);
        this.f2151d = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2150c = obj;
        this.f2152e |= Integer.MIN_VALUE;
        return this.f2151d.a(null, false, this);
    }
}
