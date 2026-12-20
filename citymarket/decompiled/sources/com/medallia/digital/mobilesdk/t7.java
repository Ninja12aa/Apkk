package com.medallia.digital.mobilesdk;

import com.genexus.android.core.externalobjects.DesignSystemAPI;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class t7 {

    /* renamed from: a, reason: collision with root package name */
    private u5 f24443a;

    /* renamed from: b, reason: collision with root package name */
    private u5 f24444b;

    public t7(u5 u5Var, u5 u5Var2) {
        this.f24443a = u5Var;
        this.f24444b = u5Var2;
    }

    public u5 a() {
        return this.f24444b;
    }

    public u5 b() {
        return this.f24443a;
    }

    protected String c() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"light\":");
            u5 u5Var = this.f24443a;
            String str = com.google.maps.android.BuildConfig.TRAVIS;
            sb2.append(u5Var == null ? com.google.maps.android.BuildConfig.TRAVIS : u5Var.b());
            sb2.append(",\"dark\":");
            u5 u5Var2 = this.f24444b;
            if (u5Var2 != null) {
                str = u5Var2.b();
            }
            sb2.append(str);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public t7(JSONObject jSONObject) {
        try {
            if (jSONObject.has(DesignSystemAPI.OPTION_COLOR_VALUE_LIGHT) && !jSONObject.isNull(DesignSystemAPI.OPTION_COLOR_VALUE_LIGHT)) {
                this.f24443a = new u5(jSONObject.getJSONObject(DesignSystemAPI.OPTION_COLOR_VALUE_LIGHT));
            }
            if (!jSONObject.has(DesignSystemAPI.OPTION_COLOR_VALUE_DARK) || jSONObject.isNull(DesignSystemAPI.OPTION_COLOR_VALUE_DARK)) {
                return;
            }
            this.f24444b = new u5(jSONObject.getJSONObject(DesignSystemAPI.OPTION_COLOR_VALUE_DARK));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
