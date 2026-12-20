package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class N3 implements Serializable {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f24069t = 31;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f24072c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24073d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f24074e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f24075f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f24076g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f24077h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f24078i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f24079j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f24080k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f24081l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f24082m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f24083n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f24084o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f24085p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f24086q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f24087r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f24088s;

    public N3() {
    }

    public N3(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, String str9, String str10, boolean z11, boolean z12, boolean z13, long j10, String str11, String str12, String str13) {
        this.f24070a = str;
        this.f24071b = str2;
        this.f24072c = str3;
        this.f24073d = str4;
        this.f24074e = str5;
        this.f24076g = str6;
        this.f24078i = str7;
        this.f24079j = z10;
        this.f24080k = str8;
        this.f24081l = str9;
        this.f24082m = str10;
        this.f24083n = z11;
        this.f24084o = z12;
        this.f24085p = z13;
        this.f24086q = j10;
        this.f24087r = str11;
        this.f24088s = str12;
        this.f24075f = str13;
    }

    public N3(JSONObject jSONObject) {
        try {
            if (jSONObject.has("showThankYouPrompt") && !jSONObject.isNull("showThankYouPrompt")) {
                this.f24085p = jSONObject.getBoolean("showThankYouPrompt");
            }
            if (jSONObject.has("promptDuration") && !jSONObject.isNull("promptDuration")) {
                this.f24086q = jSONObject.getLong("promptDuration");
            }
            if (jSONObject.has("isStickyPrompt") && !jSONObject.isNull("isStickyPrompt")) {
                this.f24084o = jSONObject.getBoolean("isStickyPrompt");
            }
            if (jSONObject.has("isImageDisplay") && !jSONObject.isNull("isImageDisplay")) {
                this.f24079j = jSONObject.getBoolean("isImageDisplay");
            }
            if (jSONObject.has("selectedTheme") && !jSONObject.isNull("selectedTheme")) {
                this.f24075f = jSONObject.getString("selectedTheme");
            }
            if (jSONObject.has("mobileThankYouPromptImageDataContract") && !jSONObject.isNull("mobileThankYouPromptImageDataContract")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("mobileThankYouPromptImageDataContract");
                if (jSONObject2.has("url") && !jSONObject2.isNull("url")) {
                    this.f24076g = jSONObject2.getString("url");
                }
            }
            if (jSONObject.has("mobileThankYouPromptDarkImageDataContract") && !jSONObject.isNull("mobileThankYouPromptDarkImageDataContract")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("mobileThankYouPromptDarkImageDataContract");
                if (jSONObject3.has("url") && !jSONObject3.isNull("url")) {
                    this.f24077h = jSONObject3.getString("url");
                }
            }
            if (jSONObject.has("mobileThankYouPromptGeneralSettingsSectionContract") && !jSONObject.isNull("mobileThankYouPromptGeneralSettingsSectionContract")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("mobileThankYouPromptGeneralSettingsSectionContract");
                if (jSONObject4.has("textContent") && !jSONObject4.isNull("textContent")) {
                    this.f24070a = jSONObject4.getString("textContent");
                }
                if (jSONObject4.has("bodyContent") && !jSONObject4.isNull("bodyContent")) {
                    this.f24071b = jSONObject4.getString("bodyContent");
                }
                if (jSONObject4.has("promptContentFontColor") && !jSONObject4.isNull("promptContentFontColor")) {
                    this.f24073d = jSONObject4.getString("promptContentFontColor");
                }
                if (jSONObject4.has("promptContentFontType") && !jSONObject4.isNull("promptContentFontType")) {
                    this.f24074e = jSONObject4.getString("promptContentFontType");
                }
                if (jSONObject4.has("backgroundColor") && !jSONObject4.isNull("backgroundColor")) {
                    this.f24072c = jSONObject4.getString("backgroundColor");
                }
            }
            if (jSONObject.has("mobileThankYouPromptButtonSectionContract") && !jSONObject.isNull("mobileThankYouPromptButtonSectionContract")) {
                JSONObject jSONObject5 = jSONObject.getJSONObject("mobileThankYouPromptButtonSectionContract");
                if (jSONObject5.has("buttonDisplayed") && !jSONObject5.isNull("buttonDisplayed")) {
                    this.f24083n = jSONObject5.getBoolean("buttonDisplayed");
                }
                if (jSONObject5.has("buttonText") && !jSONObject5.isNull("buttonText")) {
                    this.f24080k = jSONObject5.getString("buttonText");
                }
                if (jSONObject5.has("buttonTextColor") && !jSONObject5.isNull("buttonTextColor")) {
                    this.f24081l = jSONObject5.getString("buttonTextColor");
                }
                if (jSONObject5.has("buttonColor") && !jSONObject5.isNull("buttonColor")) {
                    this.f24082m = jSONObject5.getString("buttonColor");
                }
            }
            if (!jSONObject.has("mobileThankYouAccessibilitySectionContract") || jSONObject.isNull("mobileThankYouAccessibilitySectionContract")) {
                return;
            }
            JSONObject jSONObject6 = jSONObject.getJSONObject("mobileThankYouAccessibilitySectionContract");
            if (jSONObject6.has("imageAltText") && !jSONObject6.isNull("imageAltText")) {
                this.f24088s = jSONObject6.getString("imageAltText");
            }
            if (!jSONObject6.has("closeButtonAltText") || jSONObject6.isNull("closeButtonAltText")) {
                return;
            }
            this.f24087r = jSONObject6.getString("closeButtonAltText");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f24072c;
    }

    public String b() {
        return this.f24082m;
    }

    public String c() {
        return this.f24080k;
    }

    public String d() {
        return this.f24081l;
    }

    public String e() {
        return this.f24073d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            N3 n10 = (N3) obj;
            String str = this.f24070a;
            if (str == null ? n10.f24070a != null : !str.equals(n10.f24070a)) {
                return false;
            }
            String str2 = this.f24071b;
            if (str2 == null ? n10.f24071b != null : !str2.equals(n10.f24071b)) {
                return false;
            }
            String str3 = this.f24072c;
            if (str3 == null ? n10.f24072c != null : !str3.equals(n10.f24072c)) {
                return false;
            }
            String str4 = this.f24073d;
            if (str4 == null ? n10.f24073d != null : !str4.equals(n10.f24073d)) {
                return false;
            }
            String str5 = this.f24074e;
            if (str5 == null ? n10.f24074e != null : !str5.equals(n10.f24074e)) {
                return false;
            }
            String str6 = this.f24076g;
            if (str6 == null ? n10.f24076g != null : !str6.equals(n10.f24076g)) {
                return false;
            }
            String str7 = this.f24077h;
            if (str7 == null ? n10.f24077h != null : !str7.equals(n10.f24077h)) {
                return false;
            }
            String str8 = this.f24078i;
            if (str8 == null ? n10.f24078i != null : !str8.equals(n10.f24078i)) {
                return false;
            }
            if (this.f24079j != n10.f24079j) {
                return false;
            }
            String str9 = this.f24080k;
            if (str9 == null ? n10.f24080k != null : !str9.equals(n10.f24080k)) {
                return false;
            }
            String str10 = this.f24081l;
            if (str10 == null ? n10.f24081l != null : !str10.equals(n10.f24081l)) {
                return false;
            }
            String str11 = this.f24082m;
            if (str11 == null ? n10.f24082m != null : !str11.equals(n10.f24082m)) {
                return false;
            }
            if (this.f24083n != n10.f24083n || this.f24084o != n10.f24084o || this.f24085p != n10.f24085p || this.f24086q != n10.f24086q) {
                return false;
            }
            String str12 = this.f24087r;
            if (str12 == null ? n10.f24087r != null : !str12.equals(n10.f24087r)) {
                return false;
            }
            String str13 = this.f24075f;
            if (str13 == null ? n10.f24075f != null : !str13.equals(n10.f24075f)) {
                return false;
            }
            String str14 = this.f24088s;
            if (str14 != null) {
                return !str14.equals(n10.f24088s);
            }
            if (n10.f24088s != null) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.f24077h;
    }

    public String g() {
        return this.f24074e;
    }

    public String h() {
        return this.f24088s;
    }

    public int hashCode() {
        String str = this.f24070a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24071b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f24072c;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f24073d;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f24074e;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f24076g;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f24077h;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f24078i;
        int iHashCode8 = (Boolean.valueOf(this.f24079j).hashCode() + ((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31)) * 31;
        String str9 = this.f24080k;
        int iHashCode9 = (iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.f24081l;
        int iHashCode10 = (iHashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.f24082m;
        int iHashCode11 = (Long.valueOf(this.f24086q).hashCode() + ((Boolean.valueOf(this.f24085p).hashCode() + ((Boolean.valueOf(this.f24084o).hashCode() + ((Boolean.valueOf(this.f24083n).hashCode() + ((iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str12 = this.f24087r;
        int iHashCode12 = (iHashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.f24088s;
        int iHashCode13 = (iHashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.f24075f;
        return iHashCode13 + (str14 != null ? str14.hashCode() : 0);
    }

    public String i() {
        return this.f24076g;
    }

    public String j() {
        return this.f24078i;
    }

    public long k() {
        return this.f24086q;
    }

    public String l() {
        return this.f24071b;
    }

    public String m() {
        return this.f24075f;
    }

    public String n() {
        return this.f24070a;
    }

    public String o() {
        return this.f24087r;
    }

    public boolean p() {
        return this.f24083n;
    }

    public boolean q() {
        return this.f24079j;
    }

    public boolean r() {
        return this.f24085p;
    }

    public boolean s() {
        return this.f24084o;
    }

    public String t() {
        try {
            return "{\"showThankYouPrompt\":" + this.f24085p + ",\"promptDuration\":" + this.f24086q + ",\"isStickyPrompt\":" + this.f24084o + ",\"isImageDisplay\":" + this.f24079j + ",\"selectedTheme\":" + C2606t1.c(this.f24075f) + ",\"mobileThankYouPromptImageDataContract\":{\"url\":" + C2606t1.c(this.f24076g) + "},\"mobileThankYouPromptDarkImageDataContract\":{\"url\":" + C2606t1.c(this.f24077h) + "},\"mobileThankYouPromptGeneralSettingsSectionContract\":{\"textContent\":" + C2606t1.c(C2606t1.a(this.f24070a)) + ",\"bodyContent\":" + C2606t1.c(C2606t1.a(this.f24071b)) + ",\"promptContentFontColor\":" + C2606t1.c(this.f24073d) + ",\"promptContentFontType\":" + C2606t1.c(this.f24074e) + ",\"backgroundColor\":" + C2606t1.c(this.f24072c) + "},\"mobileThankYouPromptButtonSectionContract\":{\"buttonDisplayed\":" + this.f24083n + ",\"buttonText\":" + C2606t1.c(this.f24080k) + ",\"buttonTextColor\":" + C2606t1.c(this.f24081l) + ",\"buttonColor\":" + C2606t1.c(this.f24082m) + "},\"mobileThankYouAccessibilitySectionContract\":{\"imageAltText\":" + C2606t1.c(this.f24088s) + ",\"closeButtonAltText\":" + C2606t1.c(this.f24087r) + "}}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
