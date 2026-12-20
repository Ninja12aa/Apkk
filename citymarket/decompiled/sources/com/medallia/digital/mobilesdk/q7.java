package com.medallia.digital.mobilesdk;

import com.google.android.gms.common.internal.ImagesContract;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class q7 implements Serializable {

    /* renamed from: t, reason: collision with root package name */
    private static final int f24208t = 31;

    /* renamed from: a, reason: collision with root package name */
    private String f24209a;

    /* renamed from: b, reason: collision with root package name */
    private String f24210b;

    /* renamed from: c, reason: collision with root package name */
    private String f24211c;

    /* renamed from: d, reason: collision with root package name */
    private String f24212d;

    /* renamed from: e, reason: collision with root package name */
    private String f24213e;

    /* renamed from: f, reason: collision with root package name */
    private String f24214f;

    /* renamed from: g, reason: collision with root package name */
    private String f24215g;

    /* renamed from: h, reason: collision with root package name */
    private String f24216h;

    /* renamed from: i, reason: collision with root package name */
    private String f24217i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f24218j;

    /* renamed from: k, reason: collision with root package name */
    private String f24219k;

    /* renamed from: l, reason: collision with root package name */
    private String f24220l;

    /* renamed from: m, reason: collision with root package name */
    private String f24221m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f24222n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f24223o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f24224p;

    /* renamed from: q, reason: collision with root package name */
    private long f24225q;

    /* renamed from: r, reason: collision with root package name */
    private String f24226r;

    /* renamed from: s, reason: collision with root package name */
    private String f24227s;

    protected q7() {
    }

    public q7(String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z10, String str8, String str9, String str10, boolean z11, boolean z12, boolean z13, long j10, String str11, String str12, String str13) {
        this.f24209a = str;
        this.f24210b = str2;
        this.f24211c = str3;
        this.f24212d = str4;
        this.f24213e = str5;
        this.f24215g = str6;
        this.f24217i = str7;
        this.f24218j = z10;
        this.f24219k = str8;
        this.f24220l = str9;
        this.f24221m = str10;
        this.f24222n = z11;
        this.f24223o = z12;
        this.f24224p = z13;
        this.f24225q = j10;
        this.f24226r = str11;
        this.f24227s = str12;
        this.f24214f = str13;
    }

    protected String a() {
        return this.f24211c;
    }

    protected String b() {
        return this.f24221m;
    }

    protected String c() {
        return this.f24219k;
    }

    protected String d() {
        return this.f24220l;
    }

    protected String e() {
        return this.f24212d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q7 q7Var = (q7) obj;
        String str = this.f24209a;
        if (str == null ? q7Var.f24209a != null : !str.equals(q7Var.f24209a)) {
            return false;
        }
        String str2 = this.f24210b;
        if (str2 == null ? q7Var.f24210b != null : !str2.equals(q7Var.f24210b)) {
            return false;
        }
        String str3 = this.f24211c;
        if (str3 == null ? q7Var.f24211c != null : !str3.equals(q7Var.f24211c)) {
            return false;
        }
        String str4 = this.f24212d;
        if (str4 == null ? q7Var.f24212d != null : !str4.equals(q7Var.f24212d)) {
            return false;
        }
        String str5 = this.f24213e;
        if (str5 == null ? q7Var.f24213e != null : !str5.equals(q7Var.f24213e)) {
            return false;
        }
        String str6 = this.f24215g;
        if (str6 == null ? q7Var.f24215g != null : !str6.equals(q7Var.f24215g)) {
            return false;
        }
        String str7 = this.f24216h;
        if (str7 == null ? q7Var.f24216h != null : !str7.equals(q7Var.f24216h)) {
            return false;
        }
        String str8 = this.f24217i;
        if (str8 == null ? q7Var.f24217i != null : !str8.equals(q7Var.f24217i)) {
            return false;
        }
        if (this.f24218j != q7Var.f24218j) {
            return false;
        }
        String str9 = this.f24219k;
        if (str9 == null ? q7Var.f24219k != null : !str9.equals(q7Var.f24219k)) {
            return false;
        }
        String str10 = this.f24220l;
        if (str10 == null ? q7Var.f24220l != null : !str10.equals(q7Var.f24220l)) {
            return false;
        }
        String str11 = this.f24221m;
        if (str11 == null ? q7Var.f24221m != null : !str11.equals(q7Var.f24221m)) {
            return false;
        }
        if (this.f24222n != q7Var.f24222n || this.f24223o != q7Var.f24223o || this.f24224p != q7Var.f24224p || this.f24225q != q7Var.f24225q) {
            return false;
        }
        String str12 = this.f24226r;
        if (str12 == null ? q7Var.f24226r != null : !str12.equals(q7Var.f24226r)) {
            return false;
        }
        String str13 = this.f24214f;
        if (str13 == null ? q7Var.f24214f != null : !str13.equals(q7Var.f24214f)) {
            return false;
        }
        String str14 = this.f24227s;
        String str15 = q7Var.f24227s;
        if (str14 != null) {
            if (!str14.equals(str15)) {
                return true;
            }
        } else if (str15 != null) {
            return true;
        }
        return false;
    }

    protected String f() {
        return this.f24216h;
    }

    protected String g() {
        return this.f24213e;
    }

    protected String h() {
        return this.f24227s;
    }

    public int hashCode() {
        String str = this.f24209a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24210b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f24211c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f24212d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f24213e;
        int hashCode5 = (hashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.f24215g;
        int hashCode6 = (hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.f24216h;
        int hashCode7 = (hashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.f24217i;
        int hashCode8 = (((hashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + Boolean.valueOf(this.f24218j).hashCode()) * 31;
        String str9 = this.f24219k;
        int hashCode9 = (hashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.f24220l;
        int hashCode10 = (hashCode9 + (str10 != null ? str10.hashCode() : 0)) * 31;
        String str11 = this.f24221m;
        int hashCode11 = (((((((((hashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + Boolean.valueOf(this.f24222n).hashCode()) * 31) + Boolean.valueOf(this.f24223o).hashCode()) * 31) + Boolean.valueOf(this.f24224p).hashCode()) * 31) + Long.valueOf(this.f24225q).hashCode()) * 31;
        String str12 = this.f24226r;
        int hashCode12 = (hashCode11 + (str12 != null ? str12.hashCode() : 0)) * 31;
        String str13 = this.f24227s;
        int hashCode13 = (hashCode12 + (str13 != null ? str13.hashCode() : 0)) * 31;
        String str14 = this.f24214f;
        return hashCode13 + (str14 != null ? str14.hashCode() : 0);
    }

    protected String i() {
        return this.f24215g;
    }

    protected String j() {
        return this.f24217i;
    }

    protected long k() {
        return this.f24225q;
    }

    protected String l() {
        return this.f24210b;
    }

    public String m() {
        return this.f24214f;
    }

    protected String n() {
        return this.f24209a;
    }

    protected String o() {
        return this.f24226r;
    }

    protected boolean p() {
        return this.f24222n;
    }

    protected boolean q() {
        return this.f24218j;
    }

    protected boolean r() {
        return this.f24224p;
    }

    protected boolean s() {
        return this.f24223o;
    }

    protected String t() {
        try {
            return "{\"showThankYouPrompt\":" + this.f24224p + ",\"promptDuration\":" + this.f24225q + ",\"isStickyPrompt\":" + this.f24223o + ",\"isImageDisplay\":" + this.f24218j + ",\"selectedTheme\":" + j3.c(this.f24214f) + ",\"mobileThankYouPromptImageDataContract\":{\"url\":" + j3.c(this.f24215g) + "},\"mobileThankYouPromptDarkImageDataContract\":{\"url\":" + j3.c(this.f24216h) + "},\"mobileThankYouPromptGeneralSettingsSectionContract\":{\"textContent\":" + j3.c(j3.a(this.f24209a)) + ",\"bodyContent\":" + j3.c(j3.a(this.f24210b)) + ",\"promptContentFontColor\":" + j3.c(this.f24212d) + ",\"promptContentFontType\":" + j3.c(this.f24213e) + ",\"backgroundColor\":" + j3.c(this.f24211c) + "},\"mobileThankYouPromptButtonSectionContract\":{\"buttonDisplayed\":" + this.f24222n + ",\"buttonText\":" + j3.c(this.f24219k) + ",\"buttonTextColor\":" + j3.c(this.f24220l) + ",\"buttonColor\":" + j3.c(this.f24221m) + "},\"mobileThankYouAccessibilitySectionContract\":{\"imageAltText\":" + j3.c(this.f24227s) + ",\"closeButtonAltText\":" + j3.c(this.f24226r) + "}}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public q7(JSONObject jSONObject) {
        String str;
        try {
            if (jSONObject.has("showThankYouPrompt") && !jSONObject.isNull("showThankYouPrompt")) {
                this.f24224p = jSONObject.getBoolean("showThankYouPrompt");
            }
            if (!jSONObject.has("promptDuration") || jSONObject.isNull("promptDuration")) {
                str = "promptContentFontColor";
            } else {
                str = "promptContentFontColor";
                this.f24225q = jSONObject.getLong("promptDuration");
            }
            if (jSONObject.has("isStickyPrompt") && !jSONObject.isNull("isStickyPrompt")) {
                this.f24223o = jSONObject.getBoolean("isStickyPrompt");
            }
            if (jSONObject.has("isImageDisplay") && !jSONObject.isNull("isImageDisplay")) {
                this.f24218j = jSONObject.getBoolean("isImageDisplay");
            }
            if (jSONObject.has("selectedTheme") && !jSONObject.isNull("selectedTheme")) {
                this.f24214f = jSONObject.getString("selectedTheme");
            }
            if (jSONObject.has("mobileThankYouPromptImageDataContract") && !jSONObject.isNull("mobileThankYouPromptImageDataContract")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("mobileThankYouPromptImageDataContract");
                if (jSONObject2.has(ImagesContract.URL) && !jSONObject2.isNull(ImagesContract.URL)) {
                    this.f24215g = jSONObject2.getString(ImagesContract.URL);
                }
            }
            if (jSONObject.has("mobileThankYouPromptDarkImageDataContract") && !jSONObject.isNull("mobileThankYouPromptDarkImageDataContract")) {
                JSONObject jSONObject3 = jSONObject.getJSONObject("mobileThankYouPromptDarkImageDataContract");
                if (jSONObject3.has(ImagesContract.URL) && !jSONObject3.isNull(ImagesContract.URL)) {
                    this.f24216h = jSONObject3.getString(ImagesContract.URL);
                }
            }
            if (jSONObject.has("mobileThankYouPromptGeneralSettingsSectionContract") && !jSONObject.isNull("mobileThankYouPromptGeneralSettingsSectionContract")) {
                JSONObject jSONObject4 = jSONObject.getJSONObject("mobileThankYouPromptGeneralSettingsSectionContract");
                if (jSONObject4.has("textContent") && !jSONObject4.isNull("textContent")) {
                    this.f24209a = jSONObject4.getString("textContent");
                }
                if (jSONObject4.has("bodyContent") && !jSONObject4.isNull("bodyContent")) {
                    this.f24210b = jSONObject4.getString("bodyContent");
                }
                if (jSONObject4.has(str) && !jSONObject4.isNull(str)) {
                    this.f24212d = jSONObject4.getString(str);
                }
                if (jSONObject4.has("promptContentFontType") && !jSONObject4.isNull("promptContentFontType")) {
                    this.f24213e = jSONObject4.getString("promptContentFontType");
                }
                if (jSONObject4.has("backgroundColor") && !jSONObject4.isNull("backgroundColor")) {
                    this.f24211c = jSONObject4.getString("backgroundColor");
                }
            }
            if (jSONObject.has("mobileThankYouPromptButtonSectionContract") && !jSONObject.isNull("mobileThankYouPromptButtonSectionContract")) {
                JSONObject jSONObject5 = jSONObject.getJSONObject("mobileThankYouPromptButtonSectionContract");
                if (jSONObject5.has("buttonDisplayed") && !jSONObject5.isNull("buttonDisplayed")) {
                    this.f24222n = jSONObject5.getBoolean("buttonDisplayed");
                }
                if (jSONObject5.has("buttonText") && !jSONObject5.isNull("buttonText")) {
                    this.f24219k = jSONObject5.getString("buttonText");
                }
                if (jSONObject5.has("buttonTextColor") && !jSONObject5.isNull("buttonTextColor")) {
                    this.f24220l = jSONObject5.getString("buttonTextColor");
                }
                if (jSONObject5.has("buttonColor") && !jSONObject5.isNull("buttonColor")) {
                    this.f24221m = jSONObject5.getString("buttonColor");
                }
            }
            if (!jSONObject.has("mobileThankYouAccessibilitySectionContract") || jSONObject.isNull("mobileThankYouAccessibilitySectionContract")) {
                return;
            }
            JSONObject jSONObject6 = jSONObject.getJSONObject("mobileThankYouAccessibilitySectionContract");
            if (jSONObject6.has("imageAltText") && !jSONObject6.isNull("imageAltText")) {
                this.f24227s = jSONObject6.getString("imageAltText");
            }
            if (!jSONObject6.has("closeButtonAltText") || jSONObject6.isNull("closeButtonAltText")) {
                return;
            }
            this.f24226r = jSONObject6.getString("closeButtonAltText");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
