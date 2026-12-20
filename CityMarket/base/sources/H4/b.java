package H4;

import U2.e;
import com.emarsys.core.storage.i;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p274r4.g;

/* JADX INFO: compiled from: CoreCompletionHandlerRefreshTokenProxyProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/emarsys/request/CoreCompletionHandlerRefreshTokenProxyProvider;", "Lcom/emarsys/core/request/factory/CompletionHandlerProxyProvider;", "coreCompletionHandlerMiddlewareProvider", "Lcom/emarsys/core/request/factory/CoreCompletionHandlerMiddlewareProvider;", "restClient", "Lcom/emarsys/core/request/RestClient;", "contactTokenStorage", "Lcom/emarsys/core/storage/Storage;", "", "refreshTokenStorage", "pushTokenStorage", "defaultHandler", "Lcom/emarsys/core/CoreCompletionHandler;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "tokenResponseHandler", "Lcom/emarsys/mobileengage/responsehandler/MobileEngageTokenResponseHandler;", "requestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "predictMultiIdRequestModelFactory", "Lcom/emarsys/predict/request/PredictMultiIdRequestModelFactory;", "<init>", "(Lcom/emarsys/core/request/factory/CoreCompletionHandlerMiddlewareProvider;Lcom/emarsys/core/request/RestClient;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/CoreCompletionHandler;Lcom/emarsys/mobileengage/util/RequestModelHelper;Lcom/emarsys/mobileengage/responsehandler/MobileEngageTokenResponseHandler;Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;Lcom/emarsys/predict/request/PredictMultiIdRequestModelFactory;)V", "provideProxy", "Lcom/emarsys/request/CoreCompletionHandlerRefreshTokenProxy;", "worker", "Lcom/emarsys/core/worker/Worker;", "completionHandler", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b implements V2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final V2.b f2797a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f2798b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final i<String> f2799c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final i<String> f2800d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final i<String> f2801e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p224o2.a f2802f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p338v4.a f2803g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final g f2804h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final p242p4.a f2805i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final C4.b f2806j;

    public b(@NotNull V2.b coreCompletionHandlerMiddlewareProvider, @NotNull e restClient, @NotNull i<String> contactTokenStorage, @NotNull i<String> refreshTokenStorage, @NotNull i<String> pushTokenStorage, @NotNull p224o2.a defaultHandler, @NotNull p338v4.a requestModelHelper, @NotNull g tokenResponseHandler, @NotNull p242p4.a requestModelFactory, @NotNull C4.b predictMultiIdRequestModelFactory) {
        Intrinsics.checkNotNullParameter(coreCompletionHandlerMiddlewareProvider, "coreCompletionHandlerMiddlewareProvider");
        Intrinsics.checkNotNullParameter(restClient, "restClient");
        Intrinsics.checkNotNullParameter(contactTokenStorage, "contactTokenStorage");
        Intrinsics.checkNotNullParameter(refreshTokenStorage, "refreshTokenStorage");
        Intrinsics.checkNotNullParameter(pushTokenStorage, "pushTokenStorage");
        Intrinsics.checkNotNullParameter(defaultHandler, "defaultHandler");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        Intrinsics.checkNotNullParameter(tokenResponseHandler, "tokenResponseHandler");
        Intrinsics.checkNotNullParameter(requestModelFactory, "requestModelFactory");
        Intrinsics.checkNotNullParameter(predictMultiIdRequestModelFactory, "predictMultiIdRequestModelFactory");
        this.f2797a = coreCompletionHandlerMiddlewareProvider;
        this.f2798b = restClient;
        this.f2799c = contactTokenStorage;
        this.f2800d = refreshTokenStorage;
        this.f2801e = pushTokenStorage;
        this.f2802f = defaultHandler;
        this.f2803g = requestModelHelper;
        this.f2804h = tokenResponseHandler;
        this.f2805i = requestModelFactory;
        this.f2806j = predictMultiIdRequestModelFactory;
    }

    @Override // V2.a
    public final p224o2.a a(p162k3.b bVar, p224o2.a aVar) {
        if (aVar == null) {
            aVar = this.f2802f;
        }
        if (bVar != null) {
            aVar = this.f2797a.a(bVar, aVar);
        }
        return new a(aVar, this.f2798b, this.f2799c, this.f2800d, this.f2801e, this.f2804h, this.f2803g, this.f2805i, this.f2806j);
    }
}
