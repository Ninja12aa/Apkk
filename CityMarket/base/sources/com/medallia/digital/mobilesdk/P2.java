package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class P2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private O2 f24165a;

    public P2(O2 o10) {
        this.f24165a = o10;
    }

    public P2(JSONObject jSONObject) {
        try {
            if (!jSONObject.has("palette") || jSONObject.isNull("palette")) {
                return;
            }
            this.f24165a = new O2(jSONObject.getJSONObject("palette"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public O2 a() {
        return this.f24165a;
    }

    public String b() {
        try {
            String strD = "null";
            StringBuilder sb2 = new StringBuilder("{\"palette\":");
            O2 o10 = this.f24165a;
            if (o10 != null) {
                strD = o10.d();
            }
            sb2.append(strD);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
