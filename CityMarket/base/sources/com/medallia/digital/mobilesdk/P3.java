package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class P3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Q3 f24166a;

    public P3(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("themeData") || jSONObject.isNull("themeData")) {
                return;
            }
            this.f24166a = new Q3(jSONObject.getJSONObject("themeData"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public Q3 a() {
        return this.f24166a;
    }

    public String b() {
        try {
            String strC = "null";
            StringBuilder sb2 = new StringBuilder("{\"themeData\":");
            Q3 q10 = this.f24166a;
            if (q10 != null) {
                strC = q10.c();
            }
            sb2.append(strC);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
