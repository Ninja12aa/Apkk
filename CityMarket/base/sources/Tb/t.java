package Tb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor", f = "SubscriptionOperationExecutor.kt", l = {268, 271, 273}, m = "updateSubscription")
public final class t extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f8169a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Sb.r f8170b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Sb.r f8171c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8172d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f8173e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8174f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(p pVar, p045cd.b<? super t> bVar) {
        super(bVar);
        this.f8173e = pVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f8172d = obj;
        this.f8174f |= Integer.MIN_VALUE;
        int i10 = p.f8137k;
        return this.f8173e.g(null, null, this);
    }
}
