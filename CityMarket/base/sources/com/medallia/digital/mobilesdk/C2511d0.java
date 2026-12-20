package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class C2511d0 implements Serializable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f24649f = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24650a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24651b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24653d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24654e;

    public C2511d0(JSONObject jSONObject) {
        try {
            if (jSONObject.has("invitationTitle") && !jSONObject.isNull("invitationTitle")) {
                this.f24650a = jSONObject.getString("invitationTitle");
            }
            if (jSONObject.has("invitationDescription") && !jSONObject.isNull("invitationDescription")) {
                this.f24651b = jSONObject.getString("invitationDescription");
            }
            if (jSONObject.has("provideButtonText") && !jSONObject.isNull("provideButtonText")) {
                this.f24652c = jSONObject.getString("provideButtonText");
            }
            if (jSONObject.has("declineButtonText") && !jSONObject.isNull("declineButtonText")) {
                this.f24653d = jSONObject.getString("declineButtonText");
            }
            if (!jSONObject.has("laterButtonText") || jSONObject.isNull("laterButtonText")) {
                return;
            }
            this.f24654e = jSONObject.getString("laterButtonText");
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f24653d;
    }

    public String b() {
        return this.f24651b;
    }

    public String c() {
        return this.f24650a;
    }

    public String d() {
        return this.f24654e;
    }

    public String e() {
        return this.f24652c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C2511d0 c2511d0 = (C2511d0) obj;
        String str = this.f24650a;
        if (str == null ? c2511d0.f24650a != null : !str.equals(c2511d0.f24650a)) {
            return false;
        }
        String str2 = this.f24651b;
        if (str2 == null ? c2511d0.f24651b != null : !str2.equals(c2511d0.f24651b)) {
            return false;
        }
        String str3 = this.f24652c;
        if (str3 == null ? c2511d0.f24652c != null : !str3.equals(c2511d0.f24652c)) {
            return false;
        }
        String str4 = this.f24653d;
        if (str4 == null ? c2511d0.f24653d != null : !str4.equals(c2511d0.f24653d)) {
            return false;
        }
        String str5 = this.f24654e;
        String str6 = c2511d0.f24654e;
        return str5 == null ? str6 == null : str5.equals(str6);
    }

    public String f() {
        try {
            return "{\"invitationTitle\":" + C2606t1.d(this.f24650a) + ",\"invitationDescription\":" + C2606t1.d(this.f24651b) + ",\"provideButtonText\":" + C2606t1.c(this.f24652c) + ",\"declineButtonText\":" + C2606t1.c(this.f24653d) + ",\"laterButtonText\":" + C2606t1.c(this.f24654e) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }

    public int hashCode() {
        String str = this.f24650a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24651b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f24652c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f24653d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f24654e;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }
}
