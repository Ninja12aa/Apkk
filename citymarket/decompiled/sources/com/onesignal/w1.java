package com.onesignal;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class w1 {

    /* renamed from: a, reason: collision with root package name */
    public static final w1 f25634a = new w1();

    private w1() {
    }

    public static final String a(JSONObject jSONObject) {
        JSONObject optJSONObject;
        aa.k.f(jSONObject, "payload");
        try {
            JSONObject b10 = j0.b(jSONObject);
            aa.k.e(b10, "NotificationBundleProces…CustomJSONObject(payload)");
            if (b10.has("a") && (optJSONObject = b10.optJSONObject("a")) != null && optJSONObject.has("os_in_app_message_preview_id")) {
                return optJSONObject.optString("os_in_app_message_preview_id");
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static final boolean b(Activity activity, JSONObject jSONObject) {
        aa.k.f(activity, "activity");
        aa.k.f(jSONObject, "jsonData");
        String a10 = a(jSONObject);
        if (a10 == null) {
            return false;
        }
        w3.h1(activity, new JSONArray().put(jSONObject));
        w3.e0().G(a10);
        return true;
    }

    public static final boolean c(Context context, Bundle bundle) {
        JSONObject a10 = j0.a(bundle);
        aa.k.e(a10, "NotificationBundleProces…undleAsJSONObject(bundle)");
        String a11 = a(a10);
        if (a11 == null) {
            return false;
        }
        if (w3.Q0()) {
            w3.e0().G(a11);
            return true;
        }
        if (!f25634a.d()) {
            return true;
        }
        u.m(new k2(context, a10));
        return true;
    }

    private final boolean d() {
        return true;
    }
}
