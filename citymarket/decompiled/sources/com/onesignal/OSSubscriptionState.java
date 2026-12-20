package com.onesignal;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class OSSubscriptionState implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    private q2 f24876a = new q2("changed", false);

    /* renamed from: b, reason: collision with root package name */
    private String f24877b;

    /* renamed from: c, reason: collision with root package name */
    private String f24878c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f24879d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f24880e;

    OSSubscriptionState(boolean z10, boolean z11) {
        if (!z10) {
            this.f24880e = !m4.j();
            this.f24877b = w3.C0();
            this.f24878c = m4.e();
            this.f24879d = z11;
            return;
        }
        String str = h4.f25168a;
        this.f24880e = h4.b(str, "ONESIGNAL_SUBSCRIPTION_LAST", true);
        this.f24877b = h4.f(str, "ONESIGNAL_PLAYER_ID_LAST", null);
        this.f24878c = h4.f(str, "ONESIGNAL_PUSH_TOKEN_LAST", null);
        this.f24879d = h4.b(str, "ONESIGNAL_PERMISSION_ACCEPTED_LAST", false);
    }

    private void h(boolean z10) {
        boolean f10 = f();
        this.f24879d = z10;
        if (f10 != f()) {
            this.f24876a.c(this);
        }
    }

    boolean a(OSSubscriptionState oSSubscriptionState) {
        if (this.f24880e == oSSubscriptionState.f24880e) {
            String str = this.f24877b;
            if (str == null) {
                str = "";
            }
            String str2 = oSSubscriptionState.f24877b;
            if (str2 == null) {
                str2 = "";
            }
            if (str.equals(str2)) {
                String str3 = this.f24878c;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = oSSubscriptionState.f24878c;
                if (str3.equals(str4 != null ? str4 : "") && this.f24879d == oSSubscriptionState.f24879d) {
                    return false;
                }
            }
        }
        return true;
    }

    public q2 b() {
        return this.f24876a;
    }

    public String c() {
        return this.f24878c;
    }

    void changed(t2 t2Var) {
        h(t2Var.a());
    }

    protected Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public String d() {
        return this.f24877b;
    }

    public boolean e() {
        return this.f24880e;
    }

    public boolean f() {
        return (this.f24877b == null || this.f24878c == null || this.f24880e || !this.f24879d) ? false : true;
    }

    void g() {
        String str = h4.f25168a;
        h4.j(str, "ONESIGNAL_SUBSCRIPTION_LAST", this.f24880e);
        h4.m(str, "ONESIGNAL_PLAYER_ID_LAST", this.f24877b);
        h4.m(str, "ONESIGNAL_PUSH_TOKEN_LAST", this.f24878c);
        h4.j(str, "ONESIGNAL_PERMISSION_ACCEPTED_LAST", this.f24879d);
    }

    void i(String str) {
        if (str == null) {
            return;
        }
        boolean z10 = !str.equals(this.f24878c);
        this.f24878c = str;
        if (z10) {
            this.f24876a.c(this);
        }
    }

    void j(String str) {
        boolean z10 = true;
        String str2 = this.f24877b;
        if (str != null ? str.equals(str2) : str2 == null) {
            z10 = false;
        }
        this.f24877b = str;
        if (z10) {
            this.f24876a.c(this);
        }
    }

    public JSONObject k() {
        JSONObject jSONObject = new JSONObject();
        try {
            Object obj = this.f24877b;
            if (obj == null) {
                obj = JSONObject.NULL;
            }
            jSONObject.put("userId", obj);
            Object obj2 = this.f24878c;
            if (obj2 == null) {
                obj2 = JSONObject.NULL;
            }
            jSONObject.put("pushToken", obj2);
            jSONObject.put("isPushDisabled", e());
            jSONObject.put("isSubscribed", f());
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return jSONObject;
    }

    public String toString() {
        return k().toString();
    }
}
