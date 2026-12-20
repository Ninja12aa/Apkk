package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class e6 implements x0 {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<f6> f23353a;

    /* renamed from: b, reason: collision with root package name */
    private String f23354b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f23355c;

    /* renamed from: d, reason: collision with root package name */
    private String f23356d;

    public e6() {
    }

    protected e6(JSONObject jSONObject) {
        try {
            if (jSONObject.has("rulesStatus") && !jSONObject.isNull("rulesStatus") && (jSONObject.get("rulesStatus") instanceof JSONArray)) {
                this.f23353a = ModelFactory.getInstance().getRulesArray(jSONObject.getJSONArray("rulesStatus"));
            }
            if (!jSONObject.has("cuuidPath") || jSONObject.isNull("cuuidPath")) {
                return;
            }
            this.f23354b = jSONObject.getString("cuuidPath");
        } catch (Exception e10) {
            z3.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f23356d;
    }

    public String b() {
        return this.f23354b;
    }

    public ArrayList<f6> c() {
        return this.f23353a;
    }

    public boolean d() {
        return this.f23355c;
    }

    @Override // com.medallia.digital.mobilesdk.x0
    public String toJsonString() {
        try {
            return "{\"rulesStatus\":" + ModelFactory.getInstance().rulesAsJsoString(this.f23353a) + ",\"cuuidPath\":" + j3.c(this.f23354b) + "}";
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return "";
        }
    }

    public void a(String str) {
        this.f23356d = str;
    }

    public void a(boolean z10) {
        this.f23355c = z10;
    }
}
