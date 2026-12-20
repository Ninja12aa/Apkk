package p274r4;

import Z2.a;
import Z2.c;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p020b4.i;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: InAppMessageResponseHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/InAppMessageResponseHandler;", "Lcom/emarsys/core/response/AbstractResponseHandler;", "overlayInAppPresenter", "Lcom/emarsys/mobileengage/iam/OverlayInAppPresenter;", "<init>", "(Lcom/emarsys/mobileengage/iam/OverlayInAppPresenter;)V", "shouldHandleResponse", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "handleResponse", "", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final i f35458a;

    public e(@NotNull i overlayInAppPresenter) {
        Intrinsics.checkNotNullParameter(overlayInAppPresenter, "overlayInAppPresenter");
        this.f35458a = overlayInAppPresenter;
    }

    @Override // Z2.a
    public final void a(@NotNull c responseModel) throws InterruptedException {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        JSONObject jSONObjectB = responseModel.b();
        try {
            Intrinsics.c(jSONObjectB);
            JSONObject jSONObject = jSONObjectB.getJSONObject("message");
            String string = jSONObject.getString("html");
            String string2 = jSONObject.getString("campaignId");
            String str = responseModel.f10169g.f8817f;
            i iVar = this.f35458a;
            Intrinsics.c(string2);
            long j10 = responseModel.f10168f;
            Intrinsics.c(string);
            iVar.a(j10, string2, null, null, str, string);
        } catch (JSONException unused) {
        }
    }

    @Override // Z2.a
    public final boolean b(@NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        JSONObject jSONObjectB = responseModel.b();
        if (!(jSONObjectB != null)) {
            return false;
        }
        try {
            Intrinsics.c(jSONObjectB);
            return jSONObjectB.getJSONObject("message").has("html");
        } catch (JSONException unused) {
            return false;
        }
    }
}
