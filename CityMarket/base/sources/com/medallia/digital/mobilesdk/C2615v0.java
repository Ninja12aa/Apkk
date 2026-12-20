package com.medallia.digital.mobilesdk;

import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2615v0 extends AbstractC2634z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25378e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private HashMap<String, String> f25379f;

    public C2615v0(JSONObject jSONObject) {
        super(jSONObject);
        try {
            if (jSONObject.has("submitEventsEndpoint") && !jSONObject.isNull("submitEventsEndpoint")) {
                this.f25378e = jSONObject.getString("submitEventsEndpoint");
            }
            if (!jSONObject.has("headers") || jSONObject.isNull("headers")) {
                return;
            }
            this.f25379f = ModelFactory.getInstance().getStringMap(jSONObject.getJSONObject("headers"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2634z
    public /* bridge */ /* synthetic */ Integer a() {
        return super.a();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2634z
    public /* bridge */ /* synthetic */ Integer b() {
        return super.b();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2634z
    public /* bridge */ /* synthetic */ Integer c() {
        return super.c();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2634z
    public /* bridge */ /* synthetic */ boolean d() {
        return super.d();
    }

    @Override // com.medallia.digital.mobilesdk.AbstractC2634z
    public String e() {
        try {
            return "{\"maxRecordsToSubmit\":" + a() + ",\"maxRecursiveSubmits\":" + b() + ",\"isSamplingEnabled\":" + d() + ",\"samplePercent\":" + c() + ",\"submitEventsEndpoint\":" + C2606t1.c(g()) + ",\"headers\":" + ModelFactory.getInstance().getStringMapAsJsonString(this.f25379f) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    public HashMap<String, String> f() {
        return this.f25379f;
    }

    public String g() {
        return this.f25378e;
    }
}
