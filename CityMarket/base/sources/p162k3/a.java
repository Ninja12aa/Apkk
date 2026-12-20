package p162k3;

import C2.c;
import C2.d;
import O.RunnableC0950a;
import W2.b;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.l;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CoreCompletionHandlerMiddleware.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0012J\u001c\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\u0010\u001b\u001a\u00060\u001cj\u0002`\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0012J\u0010\u0010\"\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0012J\u0010\u0010#\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018H\u0012R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0092\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0016\u0010\n\u001a\u0004\u0018\u00010\u0001X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006$"}, d2 = {"Lcom/emarsys/core/worker/CoreCompletionHandlerMiddleware;", "Lcom/emarsys/core/CoreCompletionHandler;", "worker", "Lcom/emarsys/core/worker/Worker;", "requestRepository", "Lcom/emarsys/core/database/repository/Repository;", "Lcom/emarsys/core/request/model/RequestModel;", "Lcom/emarsys/core/database/repository/SqlSpecification;", "concurrentHandlerHolder", "Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "coreCompletionHandler", "<init>", "(Lcom/emarsys/core/worker/Worker;Lcom/emarsys/core/database/repository/Repository;Lcom/emarsys/core/handler/ConcurrentHandlerHolder;Lcom/emarsys/core/CoreCompletionHandler;)V", "getConcurrentHandlerHolder", "()Lcom/emarsys/core/handler/ConcurrentHandlerHolder;", "setConcurrentHandlerHolder", "(Lcom/emarsys/core/handler/ConcurrentHandlerHolder;)V", "getCoreCompletionHandler", "()Lcom/emarsys/core/CoreCompletionHandler;", "onSuccess", "", "id", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "onError", "removeRequestModel", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "isNonRetriableError", "", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, "", "handleSuccess", "handleError", "core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class a implements p224o2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public final e f31029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final c<b, d> f31030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final J2.a f31031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public final p224o2.a f31032d;

    public a(@Nullable e eVar, @NotNull c<b, d> requestRepository, @NotNull J2.a concurrentHandlerHolder, @Nullable p224o2.a aVar) {
        Intrinsics.checkNotNullParameter(requestRepository, "requestRepository");
        Intrinsics.checkNotNullParameter(concurrentHandlerHolder, "concurrentHandlerHolder");
        this.f31029a = eVar;
        this.f31030b = requestRepository;
        this.f31031c = concurrentHandlerHolder;
        this.f31032d = aVar;
    }

    @Override // p224o2.a
    public final void a(@NotNull String id2, @NotNull Exception cause) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.f31031c.a(new RunnableC0950a(13, this, id2, cause));
    }

    @Override // p224o2.a
    public final void b(@NotNull String id2, @NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        this.f31031c.a(new RunnableC2457z(5, this, responseModel));
    }

    public final void c(Z2.c cVar) {
        b bVar = cVar.f10169g;
        Intrinsics.checkNotNullParameter(bVar, "<this>");
        String[] strArr = bVar instanceof W2.a ? ((W2.a) bVar).f8810h : new String[]{bVar.f8817f};
        int length = strArr.length % 50 == 0 ? strArr.length / 50 : (strArr.length / 50) + 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            this.f31030b.b(new X2.a((String[]) l.i(i10 * 50, Math.min(strArr.length, i11 * 50), strArr)));
            i10 = i11;
        }
    }

    @Override // p224o2.a
    public final void d(@NotNull String id2, @NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        this.f31031c.a(new p079f.l(3, this, responseModel));
    }
}
