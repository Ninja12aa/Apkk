package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.c4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2509c4 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24639b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C2516e f24640c;

    public C2509c4(String str, String str2, C2516e c2516e) {
        this.f24638a = str;
        this.f24639b = str2;
        this.f24640c = c2516e;
    }

    public C2509c4(JSONObject jSONObject) {
        try {
            if (jSONObject.has("headline") && !jSONObject.isNull("headline")) {
                this.f24638a = jSONObject.getString("headline");
            }
            if (jSONObject.has("header") && !jSONObject.isNull("header")) {
                this.f24639b = jSONObject.getString("header");
            }
            if (!jSONObject.has("action") || jSONObject.isNull("action")) {
                return;
            }
            this.f24640c = new C2516e(jSONObject.getJSONObject("action"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        C2516e c2516e = this.f24640c;
        if (c2516e == null || c2516e.a() == null) {
            return null;
        }
        return this.f24640c.a();
    }

    public String b() {
        return this.f24639b;
    }

    public String c() {
        return this.f24638a;
    }

    public String d() {
        try {
            String strC = "null";
            StringBuilder sb2 = new StringBuilder("{\"headline\":");
            sb2.append(C2606t1.c(this.f24638a));
            sb2.append(",\"header\":");
            sb2.append(C2606t1.c(this.f24639b));
            sb2.append(",\"action\":");
            C2516e c2516e = this.f24640c;
            if (c2516e != null) {
                strC = c2516e.c();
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
