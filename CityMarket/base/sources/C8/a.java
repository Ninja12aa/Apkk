package C8;

import B8.h;
import D8.d;
import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.network.grs.GrsApp;
import com.medallia.digital.mobilesdk.W0;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static d f1004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f1005b = new Object();

    public static d a(Context context) {
        synchronized (f1005b) {
            try {
                d dVar = f1004a;
                if (dVar != null) {
                    return dVar;
                }
                String strA = h.a(context, GrsApp.getInstance().getBrand(W0.f24417c) + "grs_sdk_server_config.json");
                ArrayList arrayList = null;
                if (TextUtils.isEmpty(strA)) {
                    return null;
                }
                try {
                    JSONObject jSONObject = new JSONObject(strA).getJSONObject("grs_server");
                    JSONArray jSONArray = jSONObject.getJSONArray("grs_base_url");
                    if (jSONArray != null && jSONArray.length() > 0) {
                        arrayList = new ArrayList();
                        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                            arrayList.add(jSONArray.get(i10).toString());
                        }
                    }
                    d dVar2 = new d();
                    f1004a = dVar2;
                    dVar2.f1182a = arrayList;
                    f1004a.f1183b = jSONObject.getString("grs_query_endpoint_2.0");
                    f1004a.f1184c = jSONObject.getInt("grs_query_timeout");
                } catch (JSONException e10) {
                    Logger.w("a", "getGrsServerBean catch JSONException: %s", StringUtils.anonymizeMessage(e10.getMessage()));
                }
                return f1004a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
