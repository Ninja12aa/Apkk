package R2;

import android.app.Activity;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import org.apache.tika.utils.StringUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f5825a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static s f5826b;

    public static final p2.b a(JSONObject jSONObject) {
        String optString;
        JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = jSONArray.length();
        for (int i9 = 0; i9 < length; i9++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i9);
            String permission = optJSONObject.optString("permission");
            kotlin.jvm.internal.k.e(permission, "permission");
            if (permission.length() != 0 && !permission.equals("installed") && (optString = optJSONObject.optString("status")) != null) {
                int hashCode = optString.hashCode();
                if (hashCode != -1309235419) {
                    if (hashCode != 280295099) {
                        if (hashCode == 568196142 && optString.equals("declined")) {
                            arrayList2.add(permission);
                        }
                    } else if (optString.equals("granted")) {
                        arrayList.add(permission);
                    }
                } else if (optString.equals("expired")) {
                    arrayList3.add(permission);
                }
            }
        }
        p2.b bVar = new p2.b(16, false);
        bVar.f14912b = arrayList;
        bVar.f14913c = arrayList2;
        bVar.f14914d = arrayList3;
        return bVar;
    }

    public static final Bundle b(String str) {
        ScheduledExecutorService scheduledExecutorService = s.f5814d;
        Bundle bundle = new Bundle();
        bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
        bundle.putString("0_auth_logger_id", str);
        bundle.putString("3_method", StringUtils.EMPTY);
        bundle.putString("2_result", StringUtils.EMPTY);
        bundle.putString("5_error_message", StringUtils.EMPTY);
        bundle.putString("4_error_code", StringUtils.EMPTY);
        bundle.putString("6_extras", StringUtils.EMPTY);
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context] */
    public synchronized s c(Activity activity) {
        s sVar;
        Activity activity2 = activity;
        synchronized (this) {
            if (activity == null) {
                try {
                    activity2 = q2.s.a();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (f5826b == null) {
                f5826b = new s(activity2, q2.s.b());
            }
            sVar = f5826b;
        }
        return sVar;
    }
}
