package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class j {

    /* renamed from: a, reason: collision with root package name */
    private boolean f23684a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f23685b;

    /* renamed from: c, reason: collision with root package name */
    private g f23686c;

    /* renamed from: d, reason: collision with root package name */
    private Integer f23687d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f23688e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f23689f;

    /* renamed from: g, reason: collision with root package name */
    private Integer f23690g;

    j(JSONObject jSONObject) {
        try {
            if (jSONObject.has("analyticsV2Enabled") && !jSONObject.isNull("analyticsV2Enabled")) {
                this.f23684a = jSONObject.getBoolean("analyticsV2Enabled");
            }
            if (jSONObject.has("sendUserJourneyEnabled") && !jSONObject.isNull("sendUserJourneyEnabled")) {
                this.f23685b = jSONObject.getBoolean("sendUserJourneyEnabled");
            }
            if (jSONObject.has("analyticsEndpointConfigurationContract") && !jSONObject.isNull("analyticsEndpointConfigurationContract")) {
                this.f23686c = new g(jSONObject.getJSONObject("analyticsEndpointConfigurationContract"));
            }
            if (jSONObject.has("maxRecordsToSubmit") && !jSONObject.isNull("maxRecordsToSubmit")) {
                this.f23687d = Integer.valueOf(jSONObject.getInt("maxRecordsToSubmit"));
            }
            if (jSONObject.has("maxRecursiveSubmits") && !jSONObject.isNull("maxRecursiveSubmits")) {
                this.f23688e = Integer.valueOf(jSONObject.getInt("maxRecursiveSubmits"));
            }
            if (jSONObject.has("isSamplingEnabled") && !jSONObject.isNull("isSamplingEnabled")) {
                this.f23689f = jSONObject.getBoolean("isSamplingEnabled");
            }
            if (!jSONObject.has("samplePercent") || jSONObject.isNull("samplePercent")) {
                return;
            }
            this.f23690g = Integer.valueOf(jSONObject.getInt("samplePercent"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    g a() {
        return this.f23686c;
    }

    Integer b() {
        return this.f23687d;
    }

    Integer c() {
        return this.f23688e;
    }

    int d() {
        return this.f23690g.intValue();
    }

    boolean e() {
        return this.f23684a;
    }

    boolean f() {
        return this.f23689f;
    }

    boolean g() {
        return this.f23685b;
    }

    String h() {
        try {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("{\"analyticsV2Enabled\":");
            sb2.append(this.f23684a);
            sb2.append(",\"sendUserJourneyEnabled\":");
            sb2.append(this.f23685b);
            sb2.append(",\"analyticsEndpointConfigurationContract\":");
            g gVar = this.f23686c;
            sb2.append(gVar == null ? com.google.maps.android.BuildConfig.TRAVIS : gVar.d());
            sb2.append(",\"maxRecordsToSubmit\":");
            sb2.append(this.f23687d);
            sb2.append(",\"maxRecursiveSubmits\":");
            sb2.append(this.f23688e);
            sb2.append(",\"isSamplingEnabled\":");
            sb2.append(this.f23689f);
            sb2.append(",\"samplePercent\":");
            sb2.append(this.f23690g);
            sb2.append("}");
            return sb2.toString();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    j(boolean z10, boolean z11) {
        this.f23684a = z10;
        this.f23685b = z11;
    }
}
