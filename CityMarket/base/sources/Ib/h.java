package Ib;

import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PushSubscription.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LIb/h;", "LIb/j;", "Lbc/b;", "LYb/d;", "model", "<init>", "(LYb/d;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class h extends j implements p028bc.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p104g9.b<p028bc.c> f3174b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public p028bc.g f3175c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull Yb.d model) {
        super(model);
        Intrinsics.checkNotNullParameter(model, "model");
        this.f3174b = new p104g9.b<>();
        this.f3175c = new p028bc.g(getId(), this.f3176a.getAddress(), f());
    }

    @Override // p028bc.b
    @NotNull
    public final String a() {
        return this.f3176a.getAddress();
    }

    @Override // p028bc.b
    public final void b() {
        this.f3176a.remoteDisableClearedByUser = true;
        if (this.f3176a.getRemoteDisabledReason() != 0) {
            Yb.d dVar = this.f3176a;
            dVar.getClass();
            p136i9.g.X(dVar, "remoteDisabledReason", 0, null, 12);
        }
        p136i9.g.V(this.f3176a, "optedIn", true, null, true, 4);
    }

    @Override // p028bc.b
    public final void c(@NotNull p028bc.c observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f3174b.t(observer);
    }

    @Override // p028bc.b
    public final void d(@NotNull p028bc.c observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f3174b.q(observer);
    }

    @Override // p028bc.b
    public final void e() {
        this.f3176a.l0(false);
    }

    @Override // p028bc.b
    public final boolean f() {
        Yb.d dVar = this.f3176a;
        return dVar.getOptedIn() && dVar.getStatus() != SubscriptionStatus.NO_PERMISSION && dVar.getRemoteDisabledReason() == 0;
    }
}
