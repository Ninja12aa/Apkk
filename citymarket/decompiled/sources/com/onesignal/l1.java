package com.onesignal;

import com.google.firebase.messaging.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class l1 {

    /* renamed from: a, reason: collision with root package name */
    private k1 f25352a;

    /* renamed from: b, reason: collision with root package name */
    private k1 f25353b;

    public l1(k1 k1Var, k1 k1Var2) {
        this.f25352a = k1Var;
        this.f25353b = k1Var2;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.MessagePayloadKeys.FROM, this.f25352a.g());
            jSONObject.put("to", this.f25353b.g());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return a().toString();
    }
}
