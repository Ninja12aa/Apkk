package Tb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor", f = "SubscriptionOperationExecutor.kt", l = {396}, m = "deleteSubscription")
public final class r extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f8161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Sb.c f8162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f8163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f8164d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8165e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(p pVar, p045cd.b<? super r> bVar) {
        super(bVar);
        this.f8164d = pVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f8163c = obj;
        this.f8165e |= Integer.MIN_VALUE;
        int i10 = p.f8137k;
        return this.f8164d.e(null, this);
    }
}
