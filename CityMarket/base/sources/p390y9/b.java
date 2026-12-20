package p390y9;

import F9.n;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import java.util.LinkedHashSet;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;

/* JADX INFO: compiled from: ConnectivityMonitor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0007"}, d2 = {"Ly9/b;", "Lx9/a;", "Ln9/e;", "applicationService", "<init>", "(Ln9/e;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements p374x9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f37894a;

    /* JADX INFO: compiled from: ConnectivityMonitor.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ly9/b$a;", "Landroid/net/ConnectivityManager$NetworkCallback;", "", "online", "Lkotlin/Function0;", "", "onOnline", "<init>", "(ZLkotlin/jvm/functions/Function0;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends ConnectivityManager.NetworkCallback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f37895a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final Function0<Unit> f37896b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final LinkedHashSet f37897c;

        public a(boolean z10, @NotNull Function0<Unit> onOnline) {
            Intrinsics.checkNotNullParameter(onOnline, "onOnline");
            this.f37895a = z10;
            this.f37896b = onOnline;
            this.f37897c = new LinkedHashSet();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onAvailable(@NotNull Network network) {
            boolean z10;
            Intrinsics.checkNotNullParameter(network, "network");
            synchronized (this) {
                this.f37897c.add(network);
                z10 = this.f37895a;
                this.f37895a = true;
            }
            if (z10) {
                return;
            }
            this.f37896b.invoke();
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public final void onLost(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            synchronized (this) {
                try {
                    this.f37897c.remove(network);
                    if (this.f37897c.isEmpty()) {
                        this.f37895a = false;
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public b(@NotNull e applicationService) {
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        this.f37894a = applicationService;
    }

    @Override // p374x9.a
    public final void a(@NotNull n.a onOnline) {
        Intrinsics.checkNotNullParameter(onOnline, "onOnline");
        try {
            Object systemService = this.f37894a.f().getSystemService("connectivity");
            ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
            if (connectivityManager == null) {
                return;
            }
            NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).build();
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean z10 = false;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                z10 = true;
            }
            connectivityManager.registerNetworkCallback(networkRequestBuild, new a(z10, onOnline));
        } catch (Throwable th) {
            S9.a.i("ConnectivityMonitor: unable to register network callback", th);
        }
    }
}
