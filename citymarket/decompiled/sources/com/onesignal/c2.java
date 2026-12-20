package com.onesignal;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c2 {

    /* renamed from: a, reason: collision with root package name */
    private JSONObject f25027a;

    /* renamed from: b, reason: collision with root package name */
    private JSONArray f25028b;

    c2(JSONObject jSONObject) {
        this.f25027a = jSONObject.has("adds") ? jSONObject.getJSONObject("adds") : null;
        this.f25028b = jSONObject.has("removes") ? jSONObject.getJSONArray("removes") : null;
    }

    public JSONObject a() {
        return this.f25027a;
    }

    public JSONArray b() {
        return this.f25028b;
    }

    public String toString() {
        return "OSInAppMessageTag{adds=" + this.f25027a + ", removes=" + this.f25028b + '}';
    }
}
