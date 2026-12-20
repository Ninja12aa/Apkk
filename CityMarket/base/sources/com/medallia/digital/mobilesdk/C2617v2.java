package com.medallia.digital.mobilesdk;

import io.flutter.plugins.firebase.crashlytics.Constants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2617v2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f25380c = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25382b;

    public C2617v2(JSONObject jSONObject) {
        try {
            if (jSONObject.has(Constants.KEY) && !jSONObject.isNull(Constants.KEY)) {
                this.f25381a = jSONObject.getString(Constants.KEY);
            }
            if (!jSONObject.has("presignedUrl") || jSONObject.isNull("presignedUrl")) {
                return;
            }
            this.f25382b = jSONObject.getString("presignedUrl");
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f25381a;
    }

    public String b() {
        return this.f25382b;
    }

    public String c() {
        try {
            return "{\"key\":" + C2606t1.c(this.f25381a) + ",\"presignedUrl\":" + C2606t1.c(this.f25382b) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            C2617v2 c2617v2 = (C2617v2) obj;
            String str = this.f25381a;
            if (str == null ? c2617v2.f25381a != null : !str.equals(c2617v2.f25381a)) {
                return false;
            }
            String str2 = this.f25382b;
            if (str2 != null) {
                return !str2.equals(c2617v2.f25382b);
            }
            if (c2617v2.f25382b != null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f25381a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f25382b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
