package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class a1 implements Serializable {

    /* renamed from: f, reason: collision with root package name */
    private static final int f22968f = 31;

    /* renamed from: a, reason: collision with root package name */
    private String f22969a;

    /* renamed from: b, reason: collision with root package name */
    private String f22970b;

    /* renamed from: c, reason: collision with root package name */
    private String f22971c;

    /* renamed from: d, reason: collision with root package name */
    private String f22972d;

    /* renamed from: e, reason: collision with root package name */
    private String f22973e;

    a1(JSONObject jSONObject) {
        try {
            if (jSONObject.has("invitationTitle") && !jSONObject.isNull("invitationTitle")) {
                this.f22969a = jSONObject.getString("invitationTitle");
            }
            if (jSONObject.has("invitationDescription") && !jSONObject.isNull("invitationDescription")) {
                this.f22970b = jSONObject.getString("invitationDescription");
            }
            if (jSONObject.has("provideButtonText") && !jSONObject.isNull("provideButtonText")) {
                this.f22971c = jSONObject.getString("provideButtonText");
            }
            if (jSONObject.has("declineButtonText") && !jSONObject.isNull("declineButtonText")) {
                this.f22972d = jSONObject.getString("declineButtonText");
            }
            if (!jSONObject.has("laterButtonText") || jSONObject.isNull("laterButtonText")) {
                return;
            }
            this.f22973e = jSONObject.getString("laterButtonText");
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    protected String a() {
        return this.f22972d;
    }

    protected String b() {
        return this.f22970b;
    }

    protected String c() {
        return this.f22969a;
    }

    protected String d() {
        return this.f22973e;
    }

    protected String e() {
        return this.f22971c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a1 a1Var = (a1) obj;
        String str = this.f22969a;
        if (str == null ? a1Var.f22969a != null : !str.equals(a1Var.f22969a)) {
            return false;
        }
        String str2 = this.f22970b;
        if (str2 == null ? a1Var.f22970b != null : !str2.equals(a1Var.f22970b)) {
            return false;
        }
        String str3 = this.f22971c;
        if (str3 == null ? a1Var.f22971c != null : !str3.equals(a1Var.f22971c)) {
            return false;
        }
        String str4 = this.f22972d;
        if (str4 == null ? a1Var.f22972d != null : !str4.equals(a1Var.f22972d)) {
            return false;
        }
        String str5 = this.f22973e;
        String str6 = a1Var.f22973e;
        return str5 == null ? str6 == null : str5.equals(str6);
    }

    public String f() {
        try {
            return "{\"invitationTitle\":" + j3.d(this.f22969a) + ",\"invitationDescription\":" + j3.d(this.f22970b) + ",\"provideButtonText\":" + j3.c(this.f22971c) + ",\"declineButtonText\":" + j3.c(this.f22972d) + ",\"laterButtonText\":" + j3.c(this.f22973e) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public int hashCode() {
        String str = this.f22969a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f22970b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f22971c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f22972d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f22973e;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
