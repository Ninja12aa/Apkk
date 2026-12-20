package com.onesignal;

import com.google.firebase.messaging.Constants;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class d3 {

    /* renamed from: a, reason: collision with root package name */
    private OSSubscriptionState f25034a;

    /* renamed from: b, reason: collision with root package name */
    private OSSubscriptionState f25035b;

    public d3(OSSubscriptionState oSSubscriptionState, OSSubscriptionState oSSubscriptionState2) {
        this.f25034a = oSSubscriptionState;
        this.f25035b = oSSubscriptionState2;
    }

    public OSSubscriptionState a() {
        return this.f25034a;
    }

    public OSSubscriptionState b() {
        return this.f25035b;
    }

    public JSONObject c() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.MessagePayloadKeys.FROM, this.f25034a.k());
            jSONObject.put("to", this.f25035b.k());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return c().toString();
    }
}
