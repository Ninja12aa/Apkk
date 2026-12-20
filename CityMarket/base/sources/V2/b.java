package V2;

import C2.c;
import C2.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoreCompletionHandlerMiddlewareProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000bH\u0016R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/emarsys/core/request/factory/CoreCompletionHandlerMiddlewareProvider;", "Lcom/emarsys/core/request/factory/CompletionHandlerProxyProvider;", "requestRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/request/model/RequestModel;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "<init>", "(Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "provideProxy", "Lcom/emarsys/core/CoreCompletionHandler;", "worker", "Lcom/emarsys/core/worker/Worker;", "completionHandler", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c<W2.b, d> f8491a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final J2.a f8492b;

    public b(@NotNull c<W2.b, d> requestRepository, @NotNull J2.a concurrentHandlerHolder) {
        Intrinsics.checkNotNullParameter(requestRepository, "requestRepository");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f8491a = requestRepository;
        this.f8492b = concurrentHandlerHolder;
    }

    @Override // V2.a
    @NotNull
    public final p224o2.a a(@Nullable p162k3.b bVar, @Nullable p224o2.a aVar) {
        return new p162k3.a(bVar, this.f8491a, this.f8492b, aVar);
    }
}
