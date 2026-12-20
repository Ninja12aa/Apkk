package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Y2 implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<Z2> f24484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f24485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f24486c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f24487d;

    public Y2() {
    }

    public Y2(JSONObject jSONObject) {
        try {
            if (jSONObject.has("rulesStatus") && !jSONObject.isNull("rulesStatus") && (jSONObject.get("rulesStatus") instanceof JSONArray)) {
                this.f24484a = ModelFactory.getInstance().getRulesArray(jSONObject.getJSONArray("rulesStatus"));
            }
            if (!jSONObject.has("cuuidPath") || jSONObject.isNull("cuuidPath")) {
                return;
            }
            this.f24485b = jSONObject.getString("cuuidPath");
        } catch (Exception e10) {
            J1.c(e10.getMessage());
        }
    }

    public String a() {
        return this.f24487d;
    }

    public void a(String str) {
        this.f24487d = str;
    }

    public void a(boolean z10) {
        this.f24486c = z10;
    }

    public String b() {
        return this.f24485b;
    }

    public ArrayList<Z2> c() {
        return this.f24484a;
    }

    public boolean d() {
        return this.f24486c;
    }

    @Override // com.medallia.digital.mobilesdk.Z
    public String toJsonString() {
        try {
            return "{\"rulesStatus\":" + ModelFactory.getInstance().rulesAsJsoString(this.f24484a) + ",\"cuuidPath\":" + C2606t1.c(this.f24485b) + "}";
        } catch (Exception e10) {
            J1.c(e10.getMessage());
            return "";
        }
    }
}
