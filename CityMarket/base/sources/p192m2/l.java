package p192m2;

import J2.a;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1494q;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p352w2.b;

/* JADX INFO: compiled from: RemoteConfigForegroundRefresher.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/emarsys/config/RemoteConfigForegroundRefresher;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "configInternal", "Lcom/emarsys/config/DefaultConfigInternal;", "connectionWatchDog", "Lcom/emarsys/core/connection/ConnectionWatchDog;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Lcom/emarsys/config/DefaultConfigInternal;Lcom/emarsys/core/connection/ConnectionWatchDog;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "onStart", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class l implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final j f33217a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f33218b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f33219c;

    public l(@NotNull j configInternal, @NotNull b connectionWatchDog, @NotNull a concurrentHandlerHolder) {
        Intrinsics.checkNotNullParameter(configInternal, "configInternal");
        Intrinsics.checkNotNullParameter(connectionWatchDog, "connectionWatchDog");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f33217a = configInternal;
        this.f33218b = connectionWatchDog;
        this.f33219c = concurrentHandlerHolder;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(@NotNull InterfaceC1494q owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (this.f33217a.f33200t || !this.f33218b.a()) {
            return;
        }
        this.f33219c.f3391a.a(new p163k4.b(this, 2));
    }
}
