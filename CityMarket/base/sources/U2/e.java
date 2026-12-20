package U2;

import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RestClient.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\b\u0016\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0018\u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\t\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J&\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000bH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/emarsys/core/request/RestClient;", "", "connectionProvider", "Lcom/emarsys/core/connection/ConnectionProvider;", "timestampProvider", "Lcom/emarsys/core/provider/timestamp/TimestampProvider;", "responseHandlersProcessor", "Lcom/emarsys/core/response/ResponseHandlersProcessor;", "requestModelMappers", "", "Lcom/emarsys/core/Mapper;", "Lcom/emarsys/core/request/model/RequestModel;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Lcom/emarsys/core/connection/ConnectionProvider;Lcom/emarsys/core/provider/timestamp/TimestampProvider;Lcom/emarsys/core/response/ResponseHandlersProcessor;Ljava/util/List;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "execute", "", "model", "completionHandler", "Lcom/emarsys/core/CoreCompletionHandler;", "onPostExecute", "requestId", "", "result", "Lcom/emarsys/core/api/result/Try;", "Lcom/emarsys/core/response/ResponseModel;", "mapRequestModel", "requestModel", "isStatusCodeOK", "", "responseCode", "", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p352w2.a f8298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Q2.a f8299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Z2.b f8300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final List<p224o2.c<W2.b, W2.b>> f8301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final J2.a f8302e;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull p352w2.a connectionProvider, @NotNull Q2.a timestampProvider, @NotNull Z2.b responseHandlersProcessor, @NotNull List<? extends p224o2.c<W2.b, W2.b>> requestModelMappers, @NotNull J2.a concurrentHandlerHolder) {
        Intrinsics.checkNotNullParameter(connectionProvider, "connectionProvider");
        Intrinsics.checkNotNullParameter(timestampProvider, "timestampProvider");
        Intrinsics.checkNotNullParameter(responseHandlersProcessor, "responseHandlersProcessor");
        Intrinsics.checkNotNullParameter(requestModelMappers, "requestModelMappers");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f8298a = connectionProvider;
        this.f8299b = timestampProvider;
        this.f8300c = responseHandlersProcessor;
        this.f8301d = requestModelMappers;
        this.f8302e = concurrentHandlerHolder;
    }

    public final void a(@NotNull W2.b model, @NotNull p224o2.a completionHandler) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
        Iterator<p224o2.c<W2.b, W2.b>> it = this.f8301d.iterator();
        W2.b bVarA = model;
        while (it.hasNext()) {
            bVarA = it.next().a(bVarA);
        }
        Cc.e runnable = new Cc.e(new c(bVarA, this.f8298a, this.f8299b), this, model, completionHandler, 1);
        J2.a aVar = this.f8302e;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        aVar.f3392b.a(runnable);
    }
}
