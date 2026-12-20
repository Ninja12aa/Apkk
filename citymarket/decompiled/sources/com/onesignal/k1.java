package com.onesignal;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public class k1 implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private q2 f25295a = new q2("changed", false);

    /* renamed from: b, reason: collision with root package name */
    private String f25296b;

    /* renamed from: c, reason: collision with root package name */
    private String f25297c;

    k1(boolean z10) {
        String D;
        if (z10) {
            String str = h4.f25168a;
            this.f25296b = h4.f(str, "PREFS_ONESIGNAL_EMAIL_ID_LAST", null);
            D = h4.f(str, "PREFS_ONESIGNAL_EMAIL_ADDRESS_LAST", null);
        } else {
            this.f25296b = w3.a0();
            D = m4.b().D();
        }
        this.f25297c = D;
    }

    public String a() {
        return this.f25297c;
    }

    public String b() {
        return this.f25296b;
    }

    public q2 c() {
        return this.f25295a;
    }

    protected Object clone() {
        try {
            return super.clone();
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean d() {
        return (this.f25296b == null || this.f25297c == null) ? false : true;
    }

    void e() {
        String str = h4.f25168a;
        h4.m(str, "PREFS_ONESIGNAL_EMAIL_ID_LAST", this.f25296b);
        h4.m(str, "PREFS_ONESIGNAL_EMAIL_ADDRESS_LAST", this.f25297c);
    }

    void f(String str) {
        boolean z10 = true;
        String str2 = this.f25296b;
        if (str != null ? str.equals(str2) : str2 == null) {
            z10 = false;
        }
        this.f25296b = str;
        if (z10) {
            this.f25295a.c(this);
        }
    }

    public JSONObject g() {
        JSONObject jSONObject = new JSONObject();
        try {
            Object obj = this.f25296b;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            jSONObject.put("emailUserId", obj);
            Object obj2 = this.f25297c;
            if (obj2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONObject.put("emailAddress", obj2);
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
