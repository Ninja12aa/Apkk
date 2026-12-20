package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class z4 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    private String f24823a;

    /* renamed from: b, reason: collision with root package name */
    private String f24824b;

    /* renamed from: c, reason: collision with root package name */
    private String f24825c;

    /* renamed from: d, reason: collision with root package name */
    private String f24826d;

    /* renamed from: e, reason: collision with root package name */
    private String f24827e;

    /* renamed from: f, reason: collision with root package name */
    private String f24828f;

    /* renamed from: g, reason: collision with root package name */
    private ArrayList<String> f24829g;

    /* renamed from: h, reason: collision with root package name */
    private ArrayList<String> f24830h;

    z4(String str, String str2, String str3, String str4, String str5, String str6, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        this.f24823a = str;
        this.f24824b = str2;
        this.f24825c = str3;
        this.f24826d = str4;
        this.f24827e = str5;
        this.f24828f = str6;
        this.f24829g = arrayList;
        this.f24830h = arrayList2;
    }

    public String a() {
        return this.f24825c;
    }

    public String b() {
        return this.f24823a;
    }

    public String c() {
        return this.f24826d;
    }

    public String d() {
        return this.f24824b;
    }

    public ArrayList<String> e() {
        return this.f24829g;
    }

    public String f() {
        return this.f24828f;
    }

    public ArrayList<String> g() {
        return this.f24830h;
    }

    public String h() {
        return this.f24827e;
    }

    String i() {
        try {
            return "{\"channelId\":" + j3.c(this.f24823a) + ",\"domain\":" + j3.c(this.f24824b) + ",\"apiKey\":" + j3.c(this.f24825c) + ",\"channelUrlsPrefix\":" + j3.c(this.f24826d) + ",\"uploadUrlSuffix\":" + j3.c(this.f24827e) + ",\"presignedUrlSuffix\":" + j3.c(this.f24828f) + ",\"namedFilters\":" + ModelFactory.getInstance().getStringArrayAsJsonString(this.f24829g) + ",\"unSupportedVideoFormats\":" + ModelFactory.getInstance().getStringArrayAsJsonString(this.f24830h) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    z4(JSONObject jSONObject) {
        try {
            if (jSONObject.has("channelId") && !jSONObject.isNull("channelId")) {
                this.f24823a = jSONObject.getString("channelId");
            }
            if (jSONObject.has("domain") && !jSONObject.isNull("domain")) {
                this.f24824b = jSONObject.getString("domain");
            }
            if (jSONObject.has("apiKey") && !jSONObject.isNull("apiKey")) {
                this.f24825c = jSONObject.getString("apiKey");
            }
            if (jSONObject.has("channelUrlsPrefix") && !jSONObject.isNull("channelUrlsPrefix")) {
                this.f24826d = jSONObject.getString("channelUrlsPrefix");
            }
            if (jSONObject.has("uploadUrlSuffix") && !jSONObject.isNull("uploadUrlSuffix")) {
                this.f24827e = jSONObject.getString("uploadUrlSuffix");
            }
            if (jSONObject.has("presignedUrlSuffix") && !jSONObject.isNull("presignedUrlSuffix")) {
                this.f24828f = jSONObject.getString("presignedUrlSuffix");
            }
            if (jSONObject.has("namedFilters") && !jSONObject.isNull("namedFilters")) {
                this.f24829g = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("namedFilters"));
            }
            if (!jSONObject.has("unSupportedVideoFormats") || jSONObject.isNull("unSupportedVideoFormats")) {
                return;
            }
            this.f24830h = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("unSupportedVideoFormats"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
