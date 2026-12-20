package p274r4;

import Z2.a;
import Z2.c;
import com.emarsys.common.feature.InnerFeature;
import com.emarsys.core.storage.i;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceEventStateResponseHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0016\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/DeviceEventStateResponseHandler;", "Lcom/emarsys/core/response/AbstractResponseHandler;", "deviceEventStateStorage", "Lcom/emarsys/core/storage/Storage;", "", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "<init>", "(Lcom/emarsys/core/storage/Storage;Lcom/emarsys/mobileengage/util/RequestModelHelper;)V", "shouldHandleResponse", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "handleResponse", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i<String> f35450a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p338v4.a f35451b;

    public b(@NotNull i<String> deviceEventStateStorage, @NotNull p338v4.a requestModelHelper) {
        Intrinsics.checkNotNullParameter(deviceEventStateStorage, "deviceEventStateStorage");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        this.f35450a = deviceEventStateStorage;
        this.f35451b = requestModelHelper;
    }

    @Override // Z2.a
    public final void a(@NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        try {
            JSONObject jSONObjectB = responseModel.b();
            Intrinsics.c(jSONObjectB);
            String string = jSONObjectB.getJSONObject("deviceEventState").toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.f35450a.set(string);
        } catch (Exception unused) {
        }
    }

    @Override // Z2.a
    public final boolean b(@NotNull c responseModel) {
        int i10;
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        if (!I2.a.c(InnerFeature.EVENT_SERVICE_V4) || 200 > (i10 = responseModel.f10163a) || i10 >= 300) {
            return false;
        }
        p338v4.a aVar = this.f35451b;
        W2.b bVar = responseModel.f10169g;
        if (!aVar.a(bVar) && !aVar.b(bVar)) {
            return false;
        }
        JSONObject jSONObjectB = responseModel.b();
        return jSONObjectB != null ? jSONObjectB.has("deviceEventState") : false;
    }
}
