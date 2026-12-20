package Kb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SubscriptionBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.user.internal.backend.impl.SubscriptionBackendService", f = "SubscriptionBackendService.kt", l = {62}, m = "updateSubscription")
public final class j extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4382a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f4383b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4384c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, p045cd.b<? super j> bVar) {
        super(bVar);
        this.f4383b = kVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f4382a = obj;
        this.f4384c |= Integer.MIN_VALUE;
        return this.f4383b.b(null, null, null, null, this);
    }
}
