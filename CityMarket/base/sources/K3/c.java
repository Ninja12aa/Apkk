package K3;

import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p256q2.f;

/* JADX INFO: compiled from: InlineInAppView.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001c\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\t\u001a\u00060\nj\u0002`\u000bH\u0016¨\u0006\f"}, d2 = {"com/emarsys/inapp/ui/InlineInAppView$fetchInlineInAppMessage$1", "Lcom/emarsys/core/CoreCompletionHandler;", "onSuccess", "", "id", "", "responseModel", "Lcom/emarsys/core/response/ResponseModel;", "onError", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "emarsys-sdk_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c implements p224o2.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f4157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2<String, String, Unit> f4158b;

    /* JADX WARN: Multi-variable type inference failed */
    public c(d dVar, Function2<? super String, ? super String, Unit> function2) {
        this.f4157a = dVar;
        this.f4158b = function2;
    }

    @Override // p224o2.a
    public final void a(String id2, Exception cause) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(cause, "cause");
        p304t2.a f4164e = this.f4157a.getF4164e();
        if (f4164e != null) {
            f4164e.a(cause);
        }
    }

    @Override // p224o2.a
    public final void b(String id2, Z2.c responseModel) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        p304t2.a f4164e = this.f4157a.getF4164e();
        if (f4164e != null) {
            f4164e.a(new f(responseModel.f10163a, responseModel.f10164b, responseModel.f10167e));
        }
    }

    @Override // p224o2.a
    public final void d(String id2, Z2.c responseModel) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(responseModel, "responseModel");
        int i10 = d.f4159l;
        d dVar = this.f4157a;
        dVar.getClass();
        JSONObject jSONObjectB = responseModel.b();
        JSONArray jSONArrayOptJSONArray = jSONObjectB != null ? jSONObjectB.optJSONArray("inlineMessages") : null;
        if (jSONArrayOptJSONArray == null) {
            jSONObject = null;
            break;
        }
        int length = jSONArrayOptJSONArray.length();
        int i11 = 0;
        while (true) {
            if (i11 >= length) {
                jSONObject = null;
                break;
            }
            String strOptString = jSONArrayOptJSONArray.getJSONObject(i11).optString("viewId");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            Locale locale = Locale.ENGLISH;
            String strI = p246p8.a.i(locale, "ENGLISH", strOptString, locale, "toLowerCase(...)");
            String str = dVar.f4161b;
            if (Intrinsics.a(strI, str != null ? p246p8.a.i(locale, "ENGLISH", str, locale, "toLowerCase(...)") : null)) {
                jSONObject = jSONArrayOptJSONArray.getJSONObject(i11);
                break;
            }
            i11++;
        }
        String strOptString2 = jSONObject != null ? jSONObject.optString("html") : null;
        String strOptString3 = jSONObject != null ? jSONObject.optString("campaignId") : null;
        if (strOptString2 != null && strOptString2.length() != 0 && strOptString3 != null && strOptString3.length() != 0) {
            this.f4158b.invoke(strOptString2, strOptString3);
            return;
        }
        p304t2.a f4164e = dVar.getF4164e();
        if (f4164e != null) {
            f4164e.a(new IllegalArgumentException("Inline In-App HTML content must not be empty, please check your viewId!"));
        }
    }
}
