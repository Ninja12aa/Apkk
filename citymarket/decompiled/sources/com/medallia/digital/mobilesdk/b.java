package com.medallia.digital.mobilesdk;

import com.google.firebase.messaging.Constants;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class b extends h3 {

    /* renamed from: b, reason: collision with root package name */
    private String f23038b;

    /* renamed from: c, reason: collision with root package name */
    private long f23039c;

    /* renamed from: d, reason: collision with root package name */
    private long f23040d;

    /* renamed from: e, reason: collision with root package name */
    private long f23041e;

    protected b(String str) {
        super(str);
        try {
            JSONObject jSONObject = new JSONObject(i3.c(str));
            if (jSONObject.has("getConfigUrl") && !jSONObject.isNull("getConfigUrl")) {
                this.f23038b = jSONObject.getString("getConfigUrl");
            }
            if (jSONObject.has("createTime") && !jSONObject.isNull("createTime")) {
                this.f23040d = jSONObject.getLong("createTime");
            }
            if (jSONObject.has(Constants.FirelogAnalytics.PARAM_TTL) && !jSONObject.isNull(Constants.FirelogAnalytics.PARAM_TTL)) {
                this.f23041e = jSONObject.getLong(Constants.FirelogAnalytics.PARAM_TTL);
            }
            if (!jSONObject.has("propertyId") || jSONObject.isNull("propertyId")) {
                return;
            }
            this.f23039c = jSONObject.getLong("propertyId");
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected void a(long j10) {
        this.f23039c = j10;
    }

    protected long b() {
        return this.f23040d;
    }

    protected String c() {
        return this.f23038b;
    }

    protected long d() {
        return this.f23039c;
    }

    protected long e() {
        return this.f23041e;
    }

    protected b(String str, String str2, long j10, long j11, long j12) {
        super(str);
        this.f23038b = str2;
        this.f23039c = j10;
        this.f23040d = j11;
        this.f23041e = j12;
    }
}
