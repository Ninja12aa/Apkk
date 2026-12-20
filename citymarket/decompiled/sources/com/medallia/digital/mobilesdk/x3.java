package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class x3 extends d0 {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<String> f24744a;

    /* renamed from: b, reason: collision with root package name */
    private ResourceContract f24745b;

    /* renamed from: c, reason: collision with root package name */
    private ResourceContract f24746c;

    /* renamed from: d, reason: collision with root package name */
    private String f24747d;

    /* renamed from: e, reason: collision with root package name */
    private String f24748e;

    /* renamed from: f, reason: collision with root package name */
    private String f24749f;

    x3(ArrayList<String> arrayList, ResourceContract resourceContract, String str, String str2, String str3) {
        this.f24744a = arrayList;
        this.f24745b = resourceContract;
        this.f24747d = str;
        this.f24748e = str2;
        this.f24749f = str3;
    }

    ArrayList<String> a() {
        return this.f24744a;
    }

    String b() {
        return this.f24749f;
    }

    String c() {
        return this.f24747d;
    }

    String d() {
        return this.f24748e;
    }

    ResourceContract e() {
        return this.f24745b;
    }

    ResourceContract f() {
        return this.f24746c;
    }

    protected String toJsonString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("{\"availableLanguages\":");
        sb2.append(ModelFactory.getInstance().getStringArrayAsJsonString(this.f24744a));
        sb2.append(",\"resource\":");
        ResourceContract resourceContract = this.f24745b;
        sb2.append(resourceContract == null ? null : resourceContract.toJsonString());
        sb2.append(",\"staticResource\":");
        ResourceContract resourceContract2 = this.f24746c;
        sb2.append(resourceContract2 != null ? resourceContract2.toJsonString() : null);
        sb2.append(",\"fileNamePattern\":");
        sb2.append(j3.c(this.f24747d));
        sb2.append(",\"localePlaceHolderInPattern\":");
        sb2.append(j3.c(this.f24748e));
        sb2.append(",\"defaultLocaleName\":");
        sb2.append(j3.c(this.f24749f));
        sb2.append("}");
        return sb2.toString();
    }

    x3(JSONObject jSONObject) {
        try {
            if (jSONObject.has("availableLanguages") && !jSONObject.isNull("availableLanguages")) {
                this.f24744a = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("availableLanguages"));
            }
            if (jSONObject.has("resource") && !jSONObject.isNull("resource")) {
                this.f24745b = new ResourceContract(jSONObject.getJSONObject("resource"));
            }
            if (jSONObject.has("staticResource") && !jSONObject.isNull("staticResource")) {
                this.f24746c = new ResourceContract(jSONObject.getJSONObject("staticResource"));
            }
            if (jSONObject.has("fileNamePattern") && !jSONObject.isNull("fileNamePattern")) {
                this.f24747d = jSONObject.getString("fileNamePattern");
            }
            if (jSONObject.has("localePlaceHolderInPattern") && !jSONObject.isNull("localePlaceHolderInPattern")) {
                this.f24748e = jSONObject.getString("localePlaceHolderInPattern");
            }
            if (!jSONObject.has("defaultLocaleName") || jSONObject.isNull("defaultLocaleName")) {
                return;
            }
            this.f24749f = jSONObject.getString("defaultLocaleName");
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }
}
