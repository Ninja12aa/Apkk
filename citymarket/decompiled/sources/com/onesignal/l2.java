package com.onesignal;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class l2 {

    /* renamed from: a, reason: collision with root package name */
    private JSONArray f25354a;

    /* renamed from: b, reason: collision with root package name */
    private JSONObject f25355b;

    public l2(JSONArray jSONArray, JSONObject jSONObject) {
        this.f25354a = jSONArray;
        this.f25355b = jSONObject;
    }

    public final JSONArray a() {
        return this.f25354a;
    }

    public final JSONObject b() {
        return this.f25355b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l2)) {
            return false;
        }
        l2 l2Var = (l2) obj;
        return aa.k.a(this.f25354a, l2Var.f25354a) && aa.k.a(this.f25355b, l2Var.f25355b);
    }

    public int hashCode() {
        JSONArray jSONArray = this.f25354a;
        int hashCode = (jSONArray != null ? jSONArray.hashCode() : 0) * 31;
        JSONObject jSONObject = this.f25355b;
        return hashCode + (jSONObject != null ? jSONObject.hashCode() : 0);
    }

    public String toString() {
        return "OSNotificationIntentExtras(dataArray=" + this.f25354a + ", jsonData=" + this.f25355b + ")";
    }
}
