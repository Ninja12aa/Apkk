package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC2634z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f25519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f25520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25521c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Integer f25522d;

    public AbstractC2634z() {
    }

    public AbstractC2634z(JSONObject jSONObject) {
        try {
            if (jSONObject.has("maxRecordsToSubmit") && !jSONObject.isNull("maxRecordsToSubmit")) {
                this.f25519a = Integer.valueOf(jSONObject.getInt("maxRecordsToSubmit"));
            }
            if (jSONObject.has("maxRecursiveSubmits") && !jSONObject.isNull("maxRecursiveSubmits")) {
                this.f25520b = Integer.valueOf(jSONObject.getInt("maxRecursiveSubmits"));
            }
            if (jSONObject.has("isSamplingEnabled") && !jSONObject.isNull("isSamplingEnabled")) {
                this.f25521c = jSONObject.getBoolean("isSamplingEnabled");
            }
            if (!jSONObject.has("samplePercent") || jSONObject.isNull("samplePercent")) {
                return;
            }
            this.f25522d = Integer.valueOf(jSONObject.getInt("samplePercent"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public Integer a() {
        return this.f25519a;
    }

    public Integer b() {
        return this.f25520b;
    }

    public Integer c() {
        return this.f25522d;
    }

    public boolean d() {
        return this.f25521c;
    }

    public String e() {
        try {
            return "{\"maxRecordsToSubmit\":" + a() + ",\"maxRecursiveSubmits\":" + b() + ",\"isSamplingEnabled\":" + d() + ",\"samplePercent\":" + c() + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
