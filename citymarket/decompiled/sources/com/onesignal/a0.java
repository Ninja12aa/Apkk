package com.onesignal;

import org.json.JSONObject;

/* loaded from: classes3.dex */
class a0 {

    /* renamed from: a, reason: collision with root package name */
    private final JSONObject f24911a;

    public a0() {
        this.f24911a = new JSONObject();
    }

    public boolean a(String str) {
        return this.f24911a.has(str);
    }

    public boolean b(String str) {
        return this.f24911a.optBoolean(str);
    }

    public boolean c(String str, boolean z10) {
        return this.f24911a.optBoolean(str, z10);
    }

    public int d(String str, int i10) {
        return this.f24911a.optInt(str, i10);
    }

    public JSONObject e(String str) {
        return this.f24911a.optJSONObject(str);
    }

    public String f(String str) {
        return this.f24911a.optString(str);
    }

    public String g(String str, String str2) {
        return this.f24911a.optString(str, str2);
    }

    public String toString() {
        return "ImmutableJSONObject{jsonObject=" + this.f24911a + '}';
    }

    public a0(JSONObject jSONObject) {
        this.f24911a = jSONObject;
    }
}
