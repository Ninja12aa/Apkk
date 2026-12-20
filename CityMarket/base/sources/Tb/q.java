package Tb;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: SubscriptionOperationExecutor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@p077ed.e(c = "com.onesignal.user.internal.operations.impl.executors.SubscriptionOperationExecutor", f = "SubscriptionOperationExecutor.kt", l = {184, 196, 198}, m = "createSubscription")
public final class q extends p077ed.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f8155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Sb.a f8156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f8157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f8158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f8159e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f8160f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(p pVar, p045cd.b<? super q> bVar) {
        super(bVar);
        this.f8159e = pVar;
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f8158d = obj;
        this.f8160f |= Integer.MIN_VALUE;
        int i10 = p.f8137k;
        return this.f8159e.d(null, null, this);
    }
}
