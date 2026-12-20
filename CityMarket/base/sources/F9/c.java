package F9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo", f = "OperationRepo.kt", l = {597}, m = "delayForPostCreate")
public final class c extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f2143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f2145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f2146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2147e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b bVar, p045cd.b<? super c> bVar2) {
        super(bVar2);
        this.f2146d = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2145c = obj;
        this.f2147e |= Integer.MIN_VALUE;
        return this.f2146d.g(0L, this);
    }
}
