package com.onesignal;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public class x2 implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private q2 f25710a = new q2("changed", false);

    /* renamed from: b, reason: collision with root package name */
    private String f25711b;

    /* renamed from: c, reason: collision with root package name */
    private String f25712c;

    x2(boolean z10) {
        String D;
        if (z10) {
            String str = h4.f25168a;
            this.f25711b = h4.f(str, "PREFS_OS_SMS_ID_LAST", null);
            D = h4.f(str, "PREFS_OS_SMS_NUMBER_LAST", null);
        } else {
            this.f25711b = w3.p0();
            D = m4.f().D();
        }
        this.f25712c = D;
    }

    public q2 a() {
        return this.f25710a;
    }

    public String b() {
        return this.f25712c;
    }

    public String c() {
        return this.f25711b;
    }

    protected Object clone() {
        try {
            return super.clone();
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean d() {
        return (this.f25711b == null || this.f25712c == null) ? false : true;
    }

    void e() {
        String str = h4.f25168a;
        h4.m(str, "PREFS_OS_SMS_ID_LAST", this.f25711b);
        h4.m(str, "PREFS_OS_SMS_NUMBER_LAST", this.f25712c);
    }

    void f(String str) {
        boolean z10 = true;
        String str2 = this.f25711b;
        if (str != null ? str.equals(str2) : str2 == null) {
            z10 = false;
        }
        this.f25711b = str;
        if (z10) {
            this.f25710a.c(this);
        }
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            Object obj = this.f25711b;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            jSONObject.put("smsUserId", obj);
            Object obj2 = this.f25712c;
            if (obj2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONObject.put("smsNumber", obj2);
            jSONObject.put("isSubscribed", d());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return g().toString();
    }
}
