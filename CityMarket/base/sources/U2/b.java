package U2;

import A3.f;
import O.RunnableC0950a;
import android.os.Handler;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RequestManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\tH\u0016J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u0012H\u0016J \u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020!H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00070\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0092\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/emarsys/core/request/RequestManager;", "", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "requestRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/request/model/RequestModel;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "shardRepository", "Lcom/emarsys/core/shard/ShardModel;", "worker", "Lcom/emarsys/core/worker/Worker;", "restClient", "Lcom/emarsys/core/request/RestClient;", "callbackRegistry", "Lcom/emarsys/core/Registry;", "Lcom/emarsys/core/api/result/CompletionListener;", "defaultCoreCompletionHandler", "Lcom/emarsys/core/CoreCompletionHandler;", "completionHandlerProxyProvider", "Lcom/emarsys/core/request/factory/CompletionHandlerProxyProvider;", "delegatorCompletionHandlerProvider", "Lcom/emarsys/core/worker/DelegatorCompletionHandlerProvider;", "<init>", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/worker/Worker;Lcom/emarsys/core/request/RestClient;Lcom/emarsys/core/Registry;Lcom/emarsys/core/CoreCompletionHandler;Lcom/emarsys/core/request/factory/CompletionHandlerProxyProvider;Lcom/emarsys/core/worker/DelegatorCompletionHandlerProvider;)V", "submit", "", "model", "callback", "submitNow", "requestModel", "completionHandler", "handler", "Landroid/os/Handler;", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final J2.a f8281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C2.c<W2.b, C2.d> f8282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final C2.c<p019b3.a, C2.d> f8283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p162k3.e f8284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final e f8285e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p224o2.d<W2.b, p304t2.a> f8286f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p224o2.a f8287g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final V2.a f8288h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p162k3.d f8289i;

    public b(@NotNull J2.a concurrentHandlerHolder, @NotNull C2.c<W2.b, C2.d> requestRepository, @NotNull C2.c<p019b3.a, C2.d> shardRepository, @NotNull p162k3.e worker, @NotNull e restClient, @NotNull p224o2.d<W2.b, p304t2.a> callbackRegistry, @NotNull p224o2.a defaultCoreCompletionHandler, @NotNull V2.a completionHandlerProxyProvider, @NotNull p162k3.d delegatorCompletionHandlerProvider) {
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        Intrinsics.checkNotNullParameter(requestRepository, "requestRepository");
        Intrinsics.checkNotNullParameter(shardRepository, "shardRepository");
        Intrinsics.checkNotNullParameter(worker, "worker");
        Intrinsics.checkNotNullParameter(restClient, "restClient");
        Intrinsics.checkNotNullParameter(callbackRegistry, "callbackRegistry");
        Intrinsics.checkNotNullParameter(defaultCoreCompletionHandler, "defaultCoreCompletionHandler");
        Intrinsics.checkNotNullParameter(completionHandlerProxyProvider, "completionHandlerProxyProvider");
        Intrinsics.checkNotNullParameter(delegatorCompletionHandlerProvider, "delegatorCompletionHandlerProvider");
        this.f8281a = concurrentHandlerHolder;
        this.f8282b = requestRepository;
        this.f8283c = shardRepository;
        this.f8284d = worker;
        this.f8285e = restClient;
        this.f8286f = callbackRegistry;
        this.f8287g = defaultCoreCompletionHandler;
        this.f8288h = completionHandlerProxyProvider;
        this.f8289i = delegatorCompletionHandlerProvider;
    }

    public final void a(@NotNull W2.b model, @Nullable p304t2.a aVar) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.f8281a.a(new RunnableC0950a(4, this, model, aVar));
    }

    public final void b(@NotNull p019b3.a model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.f8281a.a(new f(11, this, model));
    }

    public final void c(@NotNull W2.b requestModel, @NotNull p224o2.a completionHandler) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
        d(requestModel, completionHandler, this.f8281a.f3391a.f3395a);
    }

    public final void d(@NotNull W2.b requestModel, @NotNull p224o2.a completionHandler, @NotNull Handler handler) {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f8289i.getClass();
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
        this.f8285e.a(requestModel, this.f8288h.a(null, new p162k3.c(handler, completionHandler)));
    }
}
