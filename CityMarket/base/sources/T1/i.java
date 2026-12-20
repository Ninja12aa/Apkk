package T1;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkStateTracker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LT1/i;", "LT1/g;", "LR1/b;", "Landroid/content/Context;", "context", "LX1/a;", "taskExecutor", "<init>", "(Landroid/content/Context;LX1/a;)V", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class i extends g<R1.b> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final ConnectivityManager f7934f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final a f7935g;

    /* JADX INFO: compiled from: NetworkStateTracker.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"T1/i$a", "Landroid/net/ConnectivityManager$NetworkCallback;", "work-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities capabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            androidx.work.l.e().a(j.f7937a, "Network capabilities changed: " + capabilities);
            i iVar = i.this;
            iVar.c(j.a(iVar.f7934f));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            androidx.work.l.e().a(j.f7937a, "Network connection lost");
            i iVar = i.this;
            iVar.c(j.a(iVar.f7934f));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(@NotNull Context context, @NotNull X1.a taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Object systemService = this.f7929b.getSystemService("connectivity");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f7934f = (ConnectivityManager) systemService;
        this.f7935g = new a();
    }

    @Override // T1.g
    public final R1.b a() {
        return j.a(this.f7934f);
    }

    @Override // T1.g
    public final void d() {
        try {
            androidx.work.l.e().a(j.f7937a, "Registering network callback");
            W1.k.a(this.f7934f, this.f7935g);
        } catch (IllegalArgumentException e10) {
            androidx.work.l.e().d(j.f7937a, "Received exception while registering network callback", e10);
        } catch (SecurityException e11) {
            androidx.work.l.e().d(j.f7937a, "Received exception while registering network callback", e11);
        }
    }

    @Override // T1.g
    public final void e() {
        try {
            androidx.work.l.e().a(j.f7937a, "Unregistering network callback");
            W1.i.c(this.f7934f, this.f7935g);
        } catch (IllegalArgumentException e10) {
            androidx.work.l.e().d(j.f7937a, "Received exception while unregistering network callback", e10);
        } catch (SecurityException e11) {
            androidx.work.l.e().d(j.f7937a, "Received exception while unregistering network callback", e11);
        }
    }
}
