package p162k3;

import C2.c;
import C2.d;
import J2.a;
import U2.e;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import java.util.ArrayList;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DefaultWorker.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020,H\u0016J\b\u0010.\u001a\u00020,H\u0016J\u001a\u0010/\u001a\u00020,2\b\u00100\u001a\u0004\u0018\u0001012\u0006\u00102\u001a\u00020(H\u0016J\n\u00103\u001a\u0004\u0018\u00010\u0005H\u0012J\u0010\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020\u0005H\u0012J\u0010\u00106\u001a\u00020,2\u0006\u00107\u001a\u00020\u0005H\u0012R&\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\r\u001a\u00020\u000eX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u001e\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020(@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*¨\u00068"}, d2 = {"Lcom/emarsys/core/worker/DefaultWorker;", "Lcom/emarsys/core/connection/ConnectionChangeListener;", "Lcom/emarsys/core/worker/Worker;", "requestRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/request/model/RequestModel;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "connectionWatchDog", "Lcom/emarsys/core/connection/ConnectionWatchDog;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "coreCompletionHandler", "Lcom/emarsys/core/CoreCompletionHandler;", "restClient", "Lcom/emarsys/core/request/RestClient;", "proxyProvider", "Lcom/emarsys/core/request/factory/CompletionHandlerProxyProvider;", "<init>", "(Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/connection/ConnectionWatchDog;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/core/CoreCompletionHandler;Lcom/emarsys/core/request/RestClient;Lcom/emarsys/core/request/factory/CompletionHandlerProxyProvider;)V", "getRequestRepository", "()Lcom/emarsys/core/database/repository/Repository;", "setRequestRepository", "(Lcom/emarsys/core/database/repository/Repository;)V", "getConnectionWatchDog", "()Lcom/emarsys/core/connection/ConnectionWatchDog;", "setConnectionWatchDog", "(Lcom/emarsys/core/connection/ConnectionWatchDog;)V", "getConcurrentHandlerHolder", "()Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "getCoreCompletionHandler", "()Lcom/emarsys/core/CoreCompletionHandler;", "setCoreCompletionHandler", "(Lcom/emarsys/core/CoreCompletionHandler;)V", "getRestClient", "()Lcom/emarsys/core/request/RestClient;", "setRestClient", "(Lcom/emarsys/core/request/RestClient;)V", "getProxyProvider", "()Lcom/emarsys/core/request/factory/CompletionHandlerProxyProvider;", "value", "", "isLocked", "()Z", "lock", "", "unlock", "run", "onConnectionChanged", "connectionState", "Lcom/emarsys/core/connection/ConnectionState;", "isConnected", "findFirstNonExpiredModel", "isExpired", "model", "handleExpiration", "expiredModel", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c<W2.b, d> f31033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p352w2.b f31034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final a f31035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p224o2.a f31036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e f31037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final V2.a f31038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f31039g;

    public b(@NotNull c<W2.b, d> requestRepository, @NotNull p352w2.b connectionWatchDog, @NotNull a concurrentHandlerHolder, @NotNull p224o2.a coreCompletionHandler, @NotNull e restClient, @NotNull V2.a proxyProvider) {
        Intrinsics.checkNotNullParameter(requestRepository, "requestRepository");
        Intrinsics.checkNotNullParameter(connectionWatchDog, "connectionWatchDog");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(coreCompletionHandler, "coreCompletionHandler");
        Intrinsics.checkNotNullParameter(restClient, "restClient");
        Intrinsics.checkNotNullParameter(proxyProvider, "proxyProvider");
        this.f31033a = requestRepository;
        this.f31034b = connectionWatchDog;
        this.f31035c = concurrentHandlerHolder;
        this.f31036d = coreCompletionHandler;
        this.f31037e = restClient;
        this.f31038f = proxyProvider;
        connectionWatchDog.getClass();
        Intrinsics.checkNotNullParameter(this, "connectionChangeListener");
        try {
            p051d3.a.f26437a.getClass();
            connectionWatchDog.f36795d = this;
            connectionWatchDog.f36793b.registerNetworkCallback(connectionWatchDog.f36794c, connectionWatchDog, connectionWatchDog.f36792a.f3391a.f3395a);
        } catch (Exception unused) {
        }
    }

    @Override // p162k3.e
    public final void run() {
        W2.b bVar;
        if (this.f31039g || !this.f31034b.a()) {
            return;
        }
        c<W2.b, d> cVar = this.f31033a;
        if (cVar.isEmpty()) {
            return;
        }
        this.f31039g = true;
        while (true) {
            if (!cVar.isEmpty()) {
                ArrayList arrayListC = cVar.c(new X2.c());
                if (!arrayListC.isEmpty()) {
                    bVar = (W2.b) arrayListC.get(0);
                    if (System.currentTimeMillis() - bVar.f8815d <= bVar.f8816e) {
                        break;
                    }
                    cVar.b(new X2.a(new String[]{bVar.f8817f}));
                    this.f31035c.b(new RunnableC2457z(6, this, bVar));
                }
            }
            bVar = null;
            break;
        }
        if (bVar == null) {
            this.f31039g = false;
        } else {
            this.f31037e.a(bVar, this.f31038f.a(this, this.f31036d));
        }
    }

    @Override // p162k3.e
    public final void unlock() {
        this.f31039g = false;
    }
}
