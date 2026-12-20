package com.onesignal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class u1 {

    /* renamed from: a, reason: collision with root package name */
    private String f25613a;

    /* renamed from: b, reason: collision with root package name */
    private float f25614b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f25615c;

    u1(JSONObject jSONObject) {
        this.f25613a = jSONObject.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
        this.f25614b = jSONObject.has("weight") ? (float) jSONObject.getDouble("weight") : 0.0f;
        this.f25615c = jSONObject.has("unique") && jSONObject.getBoolean("unique");
    }

    public String a() {
        return this.f25613a;
    }

    public float b() {
        return this.f25614b;
    }

    public boolean c() {
        return this.f25615c;
    }

    public String toString() {
        return "OSInAppMessageOutcome{name='" + this.f25613a + "', weight=" + this.f25614b + ", unique=" + this.f25615c + '}';
    }
}
