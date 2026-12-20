package com.onesignal;

import com.onesignal.j4;
import com.onesignal.w3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class v2 {
    v2() {
    }

    void a(String str, String str2, Integer num, String str3, j4.g gVar) {
        try {
            JSONObject put = new JSONObject().put("app_id", str).put("player_id", str2);
            if (num != null) {
                put.put("device_type", num);
            }
            j4.l("notifications/" + str3 + "/report_received", put, gVar);
        } catch (JSONException e10) {
            w3.b(w3.w.ERROR, "Generating direct receive receipt:JSON Failed.", e10);
        }
    }
}
