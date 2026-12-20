package H4;

import U2.e;
import Z2.c;
import com.emarsys.core.storage.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p274r4.g;

/* JADX INFO: compiled from: CoreCompletionHandlerRefreshTokenProxy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u0018\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0015H\u0016J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0015H\u0002J\u0010\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0015H\u0002J\u0010\u0010 \u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0015H\u0002J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u0015H\u0002J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0015H\u0002J\u0018\u0010#\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0015H\u0002J\u0018\u0010$\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0015H\u0002J\u001c\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00072\n\u0010%\u001a\u00060&j\u0002`'H\u0016J\b\u0010(\u001a\u00020\u0019H\u0002J\u0013\u0010)\u001a\u00020\u001e2\b\u0010*\u001a\u0004\u0018\u00010+H\u0096\u0002J\b\u0010,\u001a\u00020\u0017H\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/emarsys/request/CoreCompletionHandlerRefreshTokenProxy;", "Lcom/emarsys/core/CoreCompletionHandler;", "coreCompletionHandler", "restClient", "Lcom/emarsys/core/request/RestClient;", "contactTokenStorage", "Lcom/emarsys/core/storage/Storage;", "", "refreshTokenStorage", "pushTokenStorage", "tokenResponseHandler", "Lcom/emarsys/mobileengage/responsehandler/MobileEngageTokenResponseHandler;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "requestModelFactory", "Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;", "predictMultiIdRequestModelFactory", "Lcom/emarsys/predict/request/PredictMultiIdRequestModelFactory;", "<init>", "(Lcom/emarsys/core/CoreCompletionHandler;Lcom/emarsys/core/request/RestClient;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/mobileengage/responsehandler/MobileEngageTokenResponseHandler;Lcom/emarsys/mobileengage/util/RequestModelHelper;Lcom/emarsys/mobileengage/request/MobileEngageRequestModelFactory;Lcom/emarsys/predict/request/PredictMultiIdRequestModelFactory;)V", "originalResponseModel", "Lcom/emarsys/core/response/ResponseModel;", "retryCount", "", "onSuccess", "", "id", "responseModel", "onError", "isPredictOnlyPredictRequestUnauthorized", "", "isPredictOrMobileEngageRequestUnauthorized", "isPredictRequestUnauthorized", "isMobileEngageRequestUnauthorized", "refreshMobileEngageContactToken", "refreshPredictContactToken", "callCompletionHandlerOnError", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "reset", "equals", "other", "", "hashCode", "emarsys_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a implements p224o2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p224o2.a f2786a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final e f2787b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final i<String> f2788c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final i<String> f2789d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final i<String> f2790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final g f2791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final p338v4.a f2792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p242p4.a f2793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public final C4.b f2794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    public c f2795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f2796k;

    public a(@NotNull p224o2.a coreCompletionHandler, @NotNull e restClient, @NotNull i<String> contactTokenStorage, @NotNull i<String> refreshTokenStorage, @NotNull i<String> pushTokenStorage, @NotNull g tokenResponseHandler, @NotNull p338v4.a requestModelHelper, @NotNull p242p4.a requestModelFactory, @NotNull C4.b predictMultiIdRequestModelFactory) {
        Intrinsics.checkNotNullParameter(coreCompletionHandler, "coreCompletionHandler");
        Intrinsics.checkNotNullParameter(restClient, "restClient");
        Intrinsics.checkNotNullParameter(contactTokenStorage, "contactTokenStorage");
        Intrinsics.checkNotNullParameter(refreshTokenStorage, "refreshTokenStorage");
        Intrinsics.checkNotNullParameter(pushTokenStorage, "pushTokenStorage");
        Intrinsics.checkNotNullParameter(tokenResponseHandler, "tokenResponseHandler");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        Intrinsics.checkNotNullParameter(requestModelFactory, "requestModelFactory");
        Intrinsics.checkNotNullParameter(predictMultiIdRequestModelFactory, "predictMultiIdRequestModelFactory");
        this.f2786a = coreCompletionHandler;
        this.f2787b = restClient;
        this.f2788c = contactTokenStorage;
        this.f2789d = refreshTokenStorage;
        this.f2790e = pushTokenStorage;
        this.f2791f = tokenResponseHandler;
        this.f2792g = requestModelHelper;
        this.f2793h = requestModelFactory;
        this.f2794i = predictMultiIdRequestModelFactory;
    }

    @Override // p224o2.a
    public final void a(@NotNull String id2, @NotNull Exception cause) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(cause, "cause");
        this.f2796k = 0;
        this.f2795j = null;
        this.f2786a.a(id2, cause);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0065, code lost:
    
        if (r4.d(r3) != false) goto L18;
     */
    @Override // p224o2.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(@org.jetbrains.annotations.NotNull java.lang.String r17, @org.jetbrains.annotations.NotNull Z2.c r18) {
        /*
            Method dump skipped, instruction units count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H4.a.b(java.lang.String, Z2.c):void");
    }

    @Override // p224o2.a
    public final void d(@NotNull String id2, @NotNull c responseModel) throws InterruptedException {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        int i10 = this.f2796k;
        p224o2.a aVar = this.f2786a;
        if (i10 >= 3) {
            c cVar = this.f2795j;
            this.f2796k = 0;
            this.f2795j = null;
            Intrinsics.c(cVar);
            aVar.b(id2, c.a(cVar));
            return;
        }
        W2.b bVar = responseModel.f10169g;
        p338v4.a aVar2 = this.f2792g;
        if (!aVar2.c(bVar) && !aVar2.f(responseModel.f10169g)) {
            this.f2796k = 0;
            this.f2795j = null;
            aVar.d(id2, responseModel);
            return;
        }
        g gVar = this.f2791f;
        gVar.getClass();
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        if (gVar.b(responseModel)) {
            gVar.a(responseModel);
        }
        Thread.sleep(500L);
        this.f2796k++;
        c cVar2 = this.f2795j;
        Intrinsics.c(cVar2);
        this.f2787b.a(cVar2.f10169g, this);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!a.class.equals(other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.d(other, "null cannot be cast to non-null type com.emarsys.request.CoreCompletionHandlerRefreshTokenProxy");
        a aVar = (a) other;
        if (Intrinsics.a(this.f2786a, aVar.f2786a) && Intrinsics.a(this.f2787b, aVar.f2787b) && Intrinsics.a(this.f2788c, aVar.f2788c)) {
            return Intrinsics.a(this.f2790e, aVar.f2790e);
        }
        return false;
    }

    public final int hashCode() {
        return this.f2790e.hashCode() + ((this.f2788c.hashCode() + ((this.f2787b.hashCode() + (this.f2786a.hashCode() * 31)) * 31)) * 31);
    }
}
