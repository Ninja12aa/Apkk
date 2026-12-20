package com.onesignal;

import android.app.Activity;
import android.content.Intent;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
abstract class c1 {
    private static JSONObject a(Intent intent) {
        if (!j2.e(intent)) {
            return null;
        }
        JSONObject a10 = j0.a(intent.getExtras());
        d(a10);
        return a10;
    }

    static void b(Activity activity, Intent intent) {
        JSONObject a10;
        w3.O0(activity.getApplicationContext());
        if (intent == null || (a10 = a(intent)) == null) {
            return;
        }
        c(activity, a10);
    }

    private static void c(Activity activity, JSONObject jSONObject) {
        if (w1.b(activity, jSONObject)) {
            return;
        }
        w3.H0(activity, new JSONArray().put(jSONObject), j2.b(jSONObject));
    }

    private static void d(JSONObject jSONObject) {
        try {
            String str = (String) j0.b(jSONObject).remove("actionId");
            if (str == null) {
                return;
            }
            jSONObject.put("actionId", str);
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }
}
