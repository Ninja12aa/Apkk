package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class H1 extends D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<String> f23801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ResourceContract f23802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ResourceContract f23803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f23804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f23805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f23806f;

    public H1(ArrayList<String> arrayList, ResourceContract resourceContract, String str, String str2, String str3) {
        this.f23801a = arrayList;
        this.f23802b = resourceContract;
        this.f23804d = str;
        this.f23805e = str2;
        this.f23806f = str3;
    }

    public H1(JSONObject jSONObject) {
        try {
            if (jSONObject.has("availableLanguages") && !jSONObject.isNull("availableLanguages")) {
                this.f23801a = ModelFactory.getInstance().getStringArray(jSONObject.getJSONArray("availableLanguages"));
            }
            if (jSONObject.has("resource") && !jSONObject.isNull("resource")) {
                this.f23802b = new ResourceContract(jSONObject.getJSONObject("resource"));
            }
            if (jSONObject.has("staticResource") && !jSONObject.isNull("staticResource")) {
                this.f23803c = new ResourceContract(jSONObject.getJSONObject("staticResource"));
            }
            if (jSONObject.has("fileNamePattern") && !jSONObject.isNull("fileNamePattern")) {
                this.f23804d = jSONObject.getString("fileNamePattern");
            }
            if (jSONObject.has("localePlaceHolderInPattern") && !jSONObject.isNull("localePlaceHolderInPattern")) {
                this.f23805e = jSONObject.getString("localePlaceHolderInPattern");
            }
            if (!jSONObject.has("defaultLocaleName") || jSONObject.isNull("defaultLocaleName")) {
                return;
            }
            this.f23806f = jSONObject.getString("defaultLocaleName");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public ArrayList<String> a() {
        return this.f23801a;
    }

    public String b() {
        return this.f23806f;
    }

    public String c() {
        return this.f23804d;
    }

    public String d() {
        return this.f23805e;
    }

    public ResourceContract e() {
        return this.f23802b;
    }

    public ResourceContract f() {
        return this.f23803c;
    }

    public String toJsonString() {
        StringBuilder sb2 = new StringBuilder("{\"availableLanguages\":");
        sb2.append(ModelFactory.getInstance().getStringArrayAsJsonString(this.f23801a));
        sb2.append(",\"resource\":");
        ResourceContract resourceContract = this.f23802b;
        sb2.append(resourceContract == null ? null : resourceContract.toJsonString());
        sb2.append(",\"staticResource\":");
        ResourceContract resourceContract2 = this.f23803c;
        sb2.append(resourceContract2 != null ? resourceContract2.toJsonString() : null);
        sb2.append(",\"fileNamePattern\":");
        sb2.append(C2606t1.c(this.f23804d));
        sb2.append(",\"localePlaceHolderInPattern\":");
        sb2.append(C2606t1.c(this.f23805e));
        sb2.append(",\"defaultLocaleName\":");
        return p246p8.a.h(C2606t1.c(this.f23806f), "}", sb2);
    }
}
