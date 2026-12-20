package C4;

import com.emarsys.core.request.model.RequestMethod;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: PredictMultiIdRequestModelFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J(\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\rH\u0016J\b\u0010\u0011\u001a\u00020\tH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/emarsys/predict/request/PredictMultiIdRequestModelFactory;", "", "predictRequestContext", "Lcom/emarsys/predict/request/PredictRequestContext;", "clientServiceEndpointProvider", "Lcom/emarsys/core/endpoint/ServiceEndpointProvider;", "<init>", "(Lcom/emarsys/predict/request/PredictRequestContext;Lcom/emarsys/core/endpoint/ServiceEndpointProvider;)V", "createSetContactRequestModel", "Lcom/emarsys/core/request/model/RequestModel;", "contactFieldId", "", "contactFieldValue", "", "openIdToken", "createRefreshContactTokenRequestModel", "refreshToken", "createClearContactRequestModel", "validateMerchantId", "", "predict_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final H2.b f966b;

    public b(@NotNull c predictRequestContext, @NotNull H2.b clientServiceEndpointProvider) {
        Intrinsics.checkNotNullParameter(predictRequestContext, "predictRequestContext");
        Intrinsics.checkNotNullParameter(clientServiceEndpointProvider, "clientServiceEndpointProvider");
        this.f965a = predictRequestContext;
        this.f966b = clientServiceEndpointProvider;
    }

    @NotNull
    public final W2.b a() {
        c();
        c cVar = this.f965a;
        W2.b.a aVar = new W2.b.a(cVar.f969c, cVar.f970d);
        aVar.e(this.f966b.a() + "/v3/contact-token");
        aVar.c(RequestMethod.DELETE);
        return aVar.a();
    }

    @NotNull
    public final W2.b b(int i10, @Nullable String str) {
        c();
        c cVar = this.f965a;
        W2.b.a aVar = new W2.b.a(cVar.f969c, cVar.f970d);
        aVar.e(this.f966b.a() + "/v3/contact-token");
        aVar.c(RequestMethod.POST);
        p013ad.d builder = new p013ad.d();
        builder.put("contactFieldId", Integer.valueOf(i10));
        builder.put("contactFieldValue", str);
        Intrinsics.checkNotNullParameter(builder, "builder");
        p013ad.d payload = builder.c();
        Intrinsics.checkNotNullParameter(payload, "payload");
        aVar.f8821c = payload;
        return aVar.a();
    }

    public final void c() {
        String str = this.f965a.f967a;
        if (str == null || StringsKt.G(str)) {
            throw new IllegalArgumentException("Merchant Id must not be null!");
        }
    }
}
