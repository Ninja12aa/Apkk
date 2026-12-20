package p274r4;

import Z2.a;
import Z2.c;
import com.emarsys.core.storage.i;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MobileEngageTokenResponseHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0092\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0005X\u0092\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0092\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/emarsys/mobileengage/responsehandler/MobileEngageTokenResponseHandler;", "Lcom/emarsys/core/response/AbstractResponseHandler;", "tokenKey", "", "tokenStorage", "Lcom/emarsys/core/storage/Storage;", "requestModelHelper", "Lcom/emarsys/mobileengage/util/RequestModelHelper;", "<init>", "(Ljava/lang/String;Lcom/emarsys/core/storage/Storage;Lcom/emarsys/mobileengage/util/RequestModelHelper;)V", "shouldHandleResponse", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "handleResponse", "", "hasCorrectBody", "body", "Lorg/json/JSONObject;", "mobile-engage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class g extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final i<String> f35462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p338v4.a f35463c;

    public g(@NotNull String tokenKey, @NotNull i<String> tokenStorage, @NotNull p338v4.a requestModelHelper) {
        Intrinsics.checkNotNullParameter(tokenKey, "tokenKey");
        Intrinsics.checkNotNullParameter(tokenStorage, "tokenStorage");
        Intrinsics.checkNotNullParameter(requestModelHelper, "requestModelHelper");
        this.f35461a = tokenKey;
        this.f35462b = tokenStorage;
        this.f35463c = requestModelHelper;
    }

    @Override // Z2.a
    public final void a(@NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        JSONObject jSONObjectB = responseModel.b();
        try {
            i<String> iVar = this.f35462b;
            Intrinsics.c(jSONObjectB);
            iVar.set(jSONObjectB.getString(this.f35461a));
        } catch (JSONException unused) {
        }
    }

    @Override // Z2.a
    public final boolean b(@NotNull c responseModel) {
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        JSONObject jSONObjectB = responseModel.b();
        return this.f35463c.d(responseModel.f10169g) && jSONObjectB != null && jSONObjectB.has(this.f35461a);
    }
}
