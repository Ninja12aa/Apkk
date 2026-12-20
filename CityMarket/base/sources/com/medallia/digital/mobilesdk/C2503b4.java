package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.b4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2503b4 implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24587a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C2630y0.l f24588b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<C2544i3> f24589c;

    public C2503b4(JSONObject jSONObject) {
        try {
            if (jSONObject.has("value") && !jSONObject.isNull("value")) {
                this.f24587a = jSONObject.getString("value");
            }
            if (jSONObject.has(S0.f24292a) && !jSONObject.isNull(S0.f24292a)) {
                this.f24588b = C2630y0.l.a(jSONObject.getString(S0.f24292a));
            }
            if (!jSONObject.has("conversions") || jSONObject.isNull("conversions")) {
                return;
            }
            this.f24589c = ModelFactory.getInstance().getRuleConversionContract(jSONObject.getJSONArray("conversions"));
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public ArrayList<C2544i3> a() {
        return this.f24589c;
    }

    public C2630y0.l b() {
        return this.f24588b;
    }

    public String c() {
        return this.f24587a;
    }

    @Override // com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            StringBuilder sb2 = new StringBuilder("{\"value\":");
            sb2.append(C2606t1.c(this.f24587a));
            sb2.append(",\"type\":");
            C2630y0.l lVar = this.f24588b;
            sb2.append(C2606t1.c(lVar != null ? lVar.toString() : null));
            sb2.append(",\"conversions\":");
            sb2.append(ModelFactory.getInstance().getRuleConversionsAsJsonString(this.f24589c));
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
