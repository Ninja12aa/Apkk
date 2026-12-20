package com.onesignal;

import com.google.firebase.messaging.Constants;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class u2 {

    /* renamed from: a, reason: collision with root package name */
    private t2 f25616a;

    /* renamed from: b, reason: collision with root package name */
    private t2 f25617b;

    public u2(t2 t2Var, t2 t2Var2) {
        this.f25616a = t2Var;
        this.f25617b = t2Var2;
    }

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.MessagePayloadKeys.FROM, this.f25616a.f());
            jSONObject.put("to", this.f25617b.f());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return a().toString();
    }
}
