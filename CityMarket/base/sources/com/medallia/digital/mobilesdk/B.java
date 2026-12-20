package com.medallia.digital.mobilesdk;

import com.huawei.hms.framework.common.ContainerUtils;
import io.flutter.plugins.firebase.analytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class B extends A {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f23175i = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f23176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f23177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ValueType f23178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Lifetime f23179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private GroupType f23180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f23181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f23182g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private JSONObject f23183h;

    public B() {
    }

    public B(Object obj, GroupType groupType, Lifetime lifetime, ValueType valueType, String str) {
        try {
            this.f23181f = C2638z3.b().a(C2638z3.a.SESSION_ID, "");
            this.f23182g = System.currentTimeMillis();
            this.f23176a = str;
            this.f23177b = obj != null ? obj.toString() : null;
            this.f23178c = valueType;
            this.f23179d = lifetime;
            this.f23180e = groupType;
            k();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public B(Object obj, GroupType groupType, Lifetime lifetime, ValueType valueType, String str, long j10, String str2) {
        try {
            this.f23181f = str2;
            this.f23182g = j10;
            this.f23176a = str;
            this.f23177b = obj != null ? obj.toString() : null;
            this.f23178c = valueType;
            this.f23179d = lifetime;
            this.f23180e = groupType;
            k();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public B(JSONObject jSONObject, GroupType groupType, Lifetime lifetime, String str) {
        try {
            this.f23181f = C2638z3.b().a(C2638z3.a.SESSION_ID, "");
            this.f23182g = System.currentTimeMillis();
            this.f23176a = str;
            ValueType valueType = null;
            String string = jSONObject != null ? jSONObject.toString() : null;
            this.f23177b = string;
            if (string != null) {
                valueType = ValueType.TypeString;
            }
            this.f23178c = valueType;
            this.f23179d = lifetime;
            this.f23180e = groupType;
            k();
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    private String a(Object obj) {
        return "[" + obj + "]";
    }

    private void k() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.f23183h = jSONObject;
        jSONObject.put("sessionId", C2606t1.a((Object) this.f23181f));
        this.f23183h.put("value", C2606t1.a(this.f23177b));
        this.f23183h.put(Constants.NAME, C2606t1.a((Object) this.f23176a));
        this.f23183h.put("valueType", C2606t1.a(this.f23178c));
        this.f23183h.put("lifetime", C2606t1.a(this.f23179d));
        this.f23183h.put("groupType", C2606t1.a(this.f23180e));
        this.f23183h.put(io.flutter.plugins.firebase.crashlytics.Constants.TIMESTAMP, C2606t1.a(Long.valueOf(this.f23182g)));
    }

    public String a() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a(Long.valueOf(h())));
        sb2.append(a(g()));
        sb2.append(a(getName()));
        sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
        return p246p8.a.h(a(i()), "\n", sb2);
    }

    public String b() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a(C2527f4.b(h())));
        sb2.append(a(Long.valueOf(h())));
        sb2.append(a(g().substring(0, 6) + ".."));
        sb2.append(a(getName()));
        sb2.append(ContainerUtils.KEY_VALUE_DELIMITER);
        return p246p8.a.h(a(i()), "\n", sb2);
    }

    public String c() {
        return null;
    }

    public JSONObject d() {
        return this.f23183h;
    }

    public GroupType e() {
        return this.f23180e;
    }

    public Lifetime f() {
        return this.f23179d;
    }

    public String g() {
        return this.f23181f;
    }

    @Override // com.medallia.digital.mobilesdk.A
    public A.a getDataTableObjectType() {
        return A.a.UserJourneyData;
    }

    public String getName() {
        return this.f23176a;
    }

    public long h() {
        return this.f23182g;
    }

    public Object i() {
        return this.f23177b;
    }

    public ValueType j() {
        return this.f23178c;
    }

    public void l() {
        Object obj;
        String strA = C2638z3.b().a(C2638z3.a.SESSION_ID, "");
        this.f23181f = strA;
        JSONObject jSONObject = this.f23183h;
        if (jSONObject != null) {
            if (strA != null) {
                obj = strA;
            } else {
                try {
                    obj = JSONObject.NULL;
                } catch (JSONException e10) {
                    J1.c(e10.getMessage());
                    return;
                }
            }
            jSONObject.put("sessionId", obj);
        }
    }

    public String toString() {
        return "[" + C2527f4.a(this.f23182g) + "]" + this.f23183h.toString();
    }
}
