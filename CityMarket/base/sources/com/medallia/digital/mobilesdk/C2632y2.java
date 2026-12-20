package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2632y2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25505a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25506b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25507c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25508d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f25509e;

    public C2632y2(JSONObject jSONObject) {
        try {
            if (jSONObject.has("componentId") && !jSONObject.isNull("componentId")) {
                this.f25505a = jSONObject.getString("componentId");
            }
            if (jSONObject.has("mediaType") && !jSONObject.isNull("mediaType")) {
                this.f25506b = jSONObject.getString("mediaType");
            }
            if (jSONObject.has("action") && !jSONObject.isNull("action")) {
                this.f25507c = jSONObject.getString("action");
            }
            if (jSONObject.has("ecId") && !jSONObject.isNull("ecId")) {
                this.f25508d = jSONObject.getString("ecId");
            }
            if (!jSONObject.has("maxMediaLength") || jSONObject.isNull("maxMediaLength")) {
                return;
            }
            this.f25509e = jSONObject.getInt("maxMediaLength");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f25507c;
    }

    public String b() {
        return this.f25505a;
    }

    public String c() {
        return this.f25508d;
    }

    public String d() {
        String str = this.f25506b;
        if (str != null) {
            return str.toLowerCase();
        }
        return null;
    }

    public int e() {
        return this.f25509e;
    }
}
