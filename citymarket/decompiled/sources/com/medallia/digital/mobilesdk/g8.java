package com.medallia.digital.mobilesdk;

import com.medallia.digital.mobilesdk.s1;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class g8 implements x0 {

    /* renamed from: a, reason: collision with root package name */
    private String f23494a;

    /* renamed from: b, reason: collision with root package name */
    private s1.k f23495b;

    /* renamed from: c, reason: collision with root package name */
    private ArrayList<o6> f23496c;

    protected g8(JSONObject jSONObject) {
        try {
            if (jSONObject.has("value") && !jSONObject.isNull("value")) {
                this.f23494a = jSONObject.getString("value");
            }
            if (jSONObject.has("type") && !jSONObject.isNull("type")) {
                this.f23495b = s1.k.a(jSONObject.getString("type"));
            }
            if (!jSONObject.has("conversions") || jSONObject.isNull("conversions")) {
                return;
            }
            this.f23496c = ModelFactory.getInstance().getRuleConversionContract(jSONObject.getJSONArray("conversions"));
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected ArrayList<o6> a() {
        return this.f23496c;
    }

    protected s1.k b() {
        return this.f23495b;
    }

    protected String c() {
        return this.f23494a;
    }

    @Override // com.medallia.digital.mobilesdk.x0
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"value\":");
            sb2.append(j3.c(this.f23494a));
            sb2.append(",\"type\":");
            s1.k kVar = this.f23495b;
            sb2.append(j3.c(kVar != null ? kVar.toString() : null));
            sb2.append(",\"conversions\":");
            sb2.append(ModelFactory.getInstance().getRuleConversionsAsJsonString(this.f23496c));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }
}
