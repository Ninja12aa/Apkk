package F9;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.I;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo", f = "OperationRepo.kt", l = {420, 422, 431}, m = "waitForNewOperationAndExecutionInterval")
public final class j extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f2173a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public I f2174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public I f2175c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f2176d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f2177e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2178f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(b bVar, p045cd.b<? super j> bVar2) {
        super(bVar2);
        this.f2177e = bVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f2176d = obj;
        this.f2178f |= Integer.MIN_VALUE;
        int i10 = b.f2109q;
        return this.f2177e.m(this);
    }
}
