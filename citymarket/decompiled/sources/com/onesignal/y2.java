package com.onesignal;

import com.google.firebase.messaging.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class y2 {

    /* renamed from: a, reason: collision with root package name */
    private x2 f25719a;

    /* renamed from: b, reason: collision with root package name */
    private x2 f25720b;

    public y2(x2 x2Var, x2 x2Var2) {
        this.f25719a = x2Var;
        this.f25720b = x2Var2;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.MessagePayloadKeys.FROM, this.f25719a.g());
            jSONObject.put("to", this.f25720b.g());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return a().toString();
    }
}
