package com.medallia.digital.mobilesdk;

import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2523f0 implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24699b;

    public C2523f0(JSONObject jSONObject) {
        try {
            if (jSONObject.has(Constants.NAME) && !jSONObject.isNull(Constants.NAME)) {
                this.f24698a = jSONObject.getString(Constants.NAME);
            }
            if (!jSONObject.has(S0.f24292a) || jSONObject.isNull(S0.f24292a)) {
                return;
            }
            this.f24699b = jSONObject.getString(S0.f24292a);
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f24698a;
    }

    public boolean a(CustomParameter customParameter) {
        String strB = b();
        strB.getClass();
        switch (strB) {
            case "Number":
                return customParameter.a() == CustomParameter.CustomParameterType.TypeInteger || customParameter.a() == CustomParameter.CustomParameterType.TypeLong || customParameter.a() == CustomParameter.CustomParameterType.TypeFloat || customParameter.a() == CustomParameter.CustomParameterType.TypeDouble;
            case "Text":
                return customParameter.a() == CustomParameter.CustomParameterType.TypeString;
            case "Boolean":
                return customParameter.a() == CustomParameter.CustomParameterType.TypeBoolean;
            default:
                return false;
        }
    }

    public String b() {
        return this.f24699b;
    }

    @Override // com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            return "{\"name\":\"" + this.f24698a + "\",\"type\":\"" + this.f24699b + "\"}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
