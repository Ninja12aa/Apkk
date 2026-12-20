package com.onesignal;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public class v1 {

    /* renamed from: a, reason: collision with root package name */
    private String f25622a;

    /* renamed from: b, reason: collision with root package name */
    private String f25623b;

    public v1(JSONObject jSONObject) {
        aa.k.f(jSONObject, "jsonObject");
        this.f25622a = jSONObject.optString("pageId", null);
        this.f25623b = jSONObject.optString("pageIndex", null);
    }

    public final String a() {
        return this.f25622a;
    }
}
