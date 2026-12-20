package p274r4;

import F2.c;
import com.emarsys.core.storage.i;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.n;

/* JADX INFO: compiled from: ClientInfoResponseHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/ClientInfoResponseHandler;", "Lcom/emarsys/core/response/AbstractResponseHandler;", "deviceInfo", "Lcom/emarsys/core/device/DeviceInfo;", "deviceInfoPayloadStorage", "Lcom/emarsys/core/storage/Storage;", "", "<init>", "(Lcom/emarsys/core/device/DeviceInfo;Lcom/emarsys/core/storage/Storage;)V", "shouldHandleResponse", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "handleResponse", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a extends Z2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final c f35448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final i<String> f35449b;

    public a(@NotNull c deviceInfo, @NotNull i<String> deviceInfoPayloadStorage) {
        Intrinsics.checkNotNullParameter(deviceInfo, "deviceInfo");
        Intrinsics.checkNotNullParameter(deviceInfoPayloadStorage, "deviceInfoPayloadStorage");
        this.f35448a = deviceInfo;
        this.f35449b = deviceInfoPayloadStorage;
    }

    @Override // Z2.a
    public final void a(@NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        this.f35449b.set(this.f35448a.b());
    }

    @Override // Z2.a
    public final boolean b(@NotNull Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        String string = responseModel.f10169g.f8818g.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return n.q(string, "https://me-client.eservice.emarsys.net", false) && n.i(string, "/client", false);
    }
}
