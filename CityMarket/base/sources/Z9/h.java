package Z9;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import org.json.JSONException;
import org.json.JSONObject;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: InAppBackendService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LZ9/h;", "Lorg/json/JSONObject;", "com.onesignal.inAppMessages"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h extends JSONObject {
    public h(String str, m mVar, String str2, String str3, String str4, boolean z10) throws JSONException {
        put(HiAnalyticsConstant.BI_KEY_APP_ID, str);
        put("device_type", mVar.f10304b.f().getValue());
        put("player_id", str2);
        put("click_id", str3);
        put("variant_id", str4);
        if (z10) {
            put("first_click", true);
        }
    }
}
