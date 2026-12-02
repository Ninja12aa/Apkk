package U1;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;
import q2.C1567k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f4302a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static z f4303b;

    public static final C1567k a(JSONObject jSONObject) {
        String optString;
        JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = jSONArray.length();
        for (int i6 = 0; i6 < length; i6++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i6);
            String optString2 = optJSONObject.optString("permission");
            G5.i.e("permission", optString2);
            if (optString2.length() != 0 && !optString2.equals("installed") && (optString = optJSONObject.optString("status")) != null) {
                int hashCode = optString.hashCode();
                if (hashCode != -1309235419) {
                    if (hashCode != 280295099) {
                        if (hashCode == 568196142 && optString.equals("declined")) {
                            arrayList2.add(optString2);
                        }
                    } else if (optString.equals("granted")) {
                        arrayList.add(optString2);
                    }
                } else if (optString.equals("expired")) {
                    arrayList3.add(optString2);
                }
            }
        }
        C1567k c1567k = new C1567k(14);
        c1567k.f12438L = arrayList;
        c1567k.f12439M = arrayList2;
        c1567k.f12440Q = arrayList3;
        return c1567k;
    }

    public static final Bundle b(String str) {
        ScheduledExecutorService scheduledExecutorService = z.f4421d;
        Bundle bundle = new Bundle();
        bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
        bundle.putString("0_auth_logger_id", str);
        bundle.putString("3_method", "");
        bundle.putString("2_result", "");
        bundle.putString("5_error_message", "");
        bundle.putString("4_error_code", "");
        bundle.putString("6_extras", "");
        return bundle;
    }

    public synchronized z c(Context context) {
        if (context == null) {
            try {
                context = t1.s.a();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (f4303b == null) {
            f4303b = new z(context, t1.s.b());
        }
        return f4303b;
    }
}
