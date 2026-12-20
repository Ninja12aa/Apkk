package com.medallia.digital.mobilesdk;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.medallia.digital.mobilesdk.a0;
import com.medallia.digital.mobilesdk.c7;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class b0 extends a0 {

    /* renamed from: i, reason: collision with root package name */
    private static final int f23042i = 6;

    /* renamed from: a, reason: collision with root package name */
    private String f23043a;

    /* renamed from: b, reason: collision with root package name */
    private Object f23044b;

    /* renamed from: c, reason: collision with root package name */
    private ValueType f23045c;

    /* renamed from: d, reason: collision with root package name */
    private Lifetime f23046d;

    /* renamed from: e, reason: collision with root package name */
    private GroupType f23047e;

    /* renamed from: f, reason: collision with root package name */
    private String f23048f;

    /* renamed from: g, reason: collision with root package name */
    private long f23049g;

    /* renamed from: h, reason: collision with root package name */
    private JSONObject f23050h;

    protected b0() {
    }

    private void k() {
        JSONObject jSONObject = new JSONObject();
        this.f23050h = jSONObject;
        jSONObject.put("sessionId", j3.a((Object) this.f23048f));
        this.f23050h.put("value", j3.a(this.f23044b));
        this.f23050h.put(AppMeasurementSdk.ConditionalUserProperty.NAME, j3.a((Object) this.f23043a));
        this.f23050h.put("valueType", j3.a(this.f23045c));
        this.f23050h.put("lifetime", j3.a(this.f23046d));
        this.f23050h.put("groupType", j3.a(this.f23047e));
        this.f23050h.put("timestamp", j3.a(Long.valueOf(this.f23049g)));
    }

    protected String a() {
        return a(Long.valueOf(h())) + a(g()) + a(getName()) + "=" + a(i()) + IOUtils.LINE_SEPARATOR_UNIX;
    }

    protected String b() {
        return a(k8.b(h())) + a(Long.valueOf(h())) + a(g().substring(0, 6) + "..") + a(getName()) + "=" + a(i()) + IOUtils.LINE_SEPARATOR_UNIX;
    }

    protected String c() {
        return null;
    }

    protected JSONObject d() {
        return this.f23050h;
    }

    protected GroupType e() {
        return this.f23047e;
    }

    protected Lifetime f() {
        return this.f23046d;
    }

    protected String g() {
        return this.f23048f;
    }

    @Override // com.medallia.digital.mobilesdk.a0
    protected a0.a getDataTableObjectType() {
        return a0.a.UserJourneyData;
    }

    protected String getName() {
        return this.f23043a;
    }

    protected long h() {
        return this.f23049g;
    }

    protected Object i() {
        return this.f23044b;
    }

    protected ValueType j() {
        return this.f23045c;
    }

    protected void l() {
        String a10 = c7.b().a(c7.a.SESSION_ID, "");
        this.f23048f = a10;
        JSONObject jSONObject = this.f23050h;
        if (jSONObject != null) {
            Object obj = a10;
            if (a10 == null) {
                try {
                    obj = JSONObject.NULL;
                } catch (JSONException e10) {
                    z3.c(e10.getMessage());
                    return;
                }
            }
            jSONObject.put("sessionId", obj);
        }
    }

    public String toString() {
        return "[" + k8.a(this.f23049g) + "]" + this.f23050h.toString();
    }

    protected b0(Object obj, GroupType groupType, Lifetime lifetime, ValueType valueType, String str) {
        try {
            this.f23048f = c7.b().a(c7.a.SESSION_ID, "");
            this.f23049g = System.currentTimeMillis();
            this.f23043a = str;
            this.f23044b = obj != null ? obj.toString() : null;
            this.f23045c = valueType;
            this.f23046d = lifetime;
            this.f23047e = groupType;
            k();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    private String a(Object obj) {
        return "[" + obj + "]";
    }

    protected b0(Object obj, GroupType groupType, Lifetime lifetime, ValueType valueType, String str, long j10, String str2) {
        try {
            this.f23048f = str2;
            this.f23049g = j10;
            this.f23043a = str;
            this.f23044b = obj != null ? obj.toString() : null;
            this.f23045c = valueType;
            this.f23046d = lifetime;
            this.f23047e = groupType;
            k();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected b0(JSONObject jSONObject, GroupType groupType, Lifetime lifetime, String str) {
        try {
            this.f23048f = c7.b().a(c7.a.SESSION_ID, "");
            this.f23049g = System.currentTimeMillis();
            this.f23043a = str;
            ValueType valueType = null;
            String jSONObject2 = jSONObject != null ? jSONObject.toString() : null;
            this.f23044b = jSONObject2;
            if (jSONObject2 != null) {
                valueType = ValueType.TypeString;
            }
            this.f23045c = valueType;
            this.f23046d = lifetime;
            this.f23047e = groupType;
            k();
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }
}
