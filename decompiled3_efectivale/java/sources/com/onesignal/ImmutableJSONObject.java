package com.onesignal;

import org.json.JSONObject;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class ImmutableJSONObject {
    private final JSONObject jsonObject;

    public ImmutableJSONObject() {
        this.jsonObject = new JSONObject();
    }

    public long getLong(String str) {
        return this.jsonObject.getLong(str);
    }

    public boolean has(String str) {
        return this.jsonObject.has(str);
    }

    public Object opt(String str) {
        return this.jsonObject.opt(str);
    }

    public boolean optBoolean(String str) {
        return this.jsonObject.optBoolean(str);
    }

    public int optInt(String str) {
        return this.jsonObject.optInt(str);
    }

    public JSONObject optJSONObject(String str) {
        return this.jsonObject.optJSONObject(str);
    }

    public long optLong(String str) {
        return this.jsonObject.optLong(str);
    }

    public String optString(String str) {
        return this.jsonObject.optString(str);
    }

    public String toString() {
        return "ImmutableJSONObject{jsonObject=" + this.jsonObject + '}';
    }

    public boolean optBoolean(String str, boolean z6) {
        return this.jsonObject.optBoolean(str, z6);
    }

    public int optInt(String str, int i6) {
        return this.jsonObject.optInt(str, i6);
    }

    public String optString(String str, String str2) {
        return this.jsonObject.optString(str, str2);
    }

    public ImmutableJSONObject(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
    }
}
