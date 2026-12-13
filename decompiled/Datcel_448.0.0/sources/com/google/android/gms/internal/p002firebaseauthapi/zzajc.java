package com.google.android.gms.internal.p002firebaseauthapi;

import B2.v;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import u7.AbstractC1330t;

/* loaded from: classes.dex */
public final class zzajc {
    public static zzaci zza(Exception exc, String str, String str2) {
        String message = exc.getMessage();
        StringBuilder f9 = AbstractC1330t.f("Failed to parse ", str, " for string [", str2, "] with exception: ");
        f9.append(message);
        Log.e(str, f9.toString());
        return new zzaci(v.l("Failed to parse ", str, " for string [", str2, "]"), exc);
    }

    public static List<String> zza(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null && jSONArray.length() != 0) {
            for (int i9 = 0; i9 < jSONArray.length(); i9++) {
                arrayList.add(jSONArray.getString(i9));
            }
        }
        return arrayList;
    }

    public static void zza(JSONObject jSONObject) {
        jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
    }

    public static void zza(JSONObject jSONObject, String str, String str2) {
        jSONObject.put(str, str2);
        jSONObject.put("recaptchaVersion", "RECAPTCHA_ENTERPRISE");
        jSONObject.put("clientType", "CLIENT_TYPE_ANDROID");
    }
}
