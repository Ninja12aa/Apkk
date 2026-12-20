package com.medallia.digital.mobilesdk;

import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2607t2 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f25313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f25314b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f25315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f25316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f25318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ArrayList<String> f25319g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<String> f25320h;

    public C2607t2(String str, String str2, String str3, String str4, String str5, String str6, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        this.f25313a = str;
        this.f25314b = str2;
        this.f25315c = str3;
        this.f25316d = str4;
        this.f25317e = str5;
        this.f25318f = str6;
        this.f25319g = arrayList;
        this.f25320h = arrayList2;
    }

    public C2607t2(JSONObject jSONObject) {
        try {
            if (jSONObject.has("channelId") && !jSONObject.isNull("channelId")) {
                this.f25313a = jSONObject.getString("channelId");
            }
            if (jSONObject.has("domain") && !jSONObject.isNull("domain")) {
                this.f25314b = jSONObject.getString("domain");
            }
            if (jSONObject.has("apiKey") && !jSONObject.isNull("apiKey")) {
                this.f25315c = jSONObject.getString("apiKey");
            }
            if (jSONObject.has("channelUrlsPrefix") && !jSONObject.isNull("channelUrlsPrefix")) {
                this.f25316d = jSONObject.getString("channelUrlsPrefix");
            }
            if (jSONObject.has("uploadUrlSuffix") && !jSONObject.isNull("uploadUrlSuffix")) {
                this.f25317e = jSONObject.getString("uploadUrlSuffix");
            }
            if (jSONObject.has("presignedUrlSuffix") && !jSONObject.isNull("presignedUrlSuffix")) {
                this.f25318f = jSONObject.getString("presignedUrlSuffix");
            }
            if (jSONObject.has("namedFilters") && !jSONObject.isNull("namedFilters")) {
                this.f25319g = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("namedFilters"));
            }
            if (!jSONObject.has("unSupportedVideoFormats") || jSONObject.isNull("unSupportedVideoFormats")) {
                return;
            }
            this.f25320h = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("unSupportedVideoFormats"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f25315c;
    }

    public String b() {
        return this.f25313a;
    }

    public String c() {
        return this.f25316d;
    }

    public String d() {
        return this.f25314b;
    }

    public ArrayList<String> e() {
        return this.f25319g;
    }

    public String f() {
        return this.f25318f;
    }

    public ArrayList<String> g() {
        return this.f25320h;
    }

    public String h() {
        return this.f25317e;
    }

    public String i() {
        try {
            return "{\"channelId\":" + C2606t1.c(this.f25313a) + ",\"domain\":" + C2606t1.c(this.f25314b) + ",\"apiKey\":" + C2606t1.c(this.f25315c) + ",\"channelUrlsPrefix\":" + C2606t1.c(this.f25316d) + ",\"uploadUrlSuffix\":" + C2606t1.c(this.f25317e) + ",\"presignedUrlSuffix\":" + C2606t1.c(this.f25318f) + ",\"namedFilters\":" + ModelFactory.getInstance().getStringArrayAsJsonString(this.f25319g) + ",\"unSupportedVideoFormats\":" + ModelFactory.getInstance().getStringArrayAsJsonString(this.f25320h) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
