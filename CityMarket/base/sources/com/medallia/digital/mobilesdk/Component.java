package com.medallia.digital.mobilesdk;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class Component {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f23425id;
    private boolean isCsat;
    private String role;
    private String type;
    private String uniqueName;
    private String value;

    public Component() {
    }

    public Component(String str, String str2, String str3, String str4, boolean z10, String str5) {
        this.f23425id = str;
        this.uniqueName = str2;
        this.type = str3;
        this.value = str4;
        this.isCsat = z10;
        this.role = str5;
    }

    public Component(JSONObject jSONObject) {
        try {
            if (jSONObject.has("id") && !jSONObject.isNull("id")) {
                this.f23425id = jSONObject.getString("id");
            }
            if (jSONObject.has("uniqueName") && !jSONObject.isNull("uniqueName")) {
                this.uniqueName = jSONObject.getString("uniqueName");
            }
            if (jSONObject.has(S0.f24292a) && !jSONObject.isNull(S0.f24292a)) {
                this.type = jSONObject.getString(S0.f24292a);
            }
            if (jSONObject.has("value") && !jSONObject.isNull("value")) {
                this.value = jSONObject.getString("value");
            }
            if (jSONObject.has("isCsat") && !jSONObject.isNull("isCsat")) {
                this.isCsat = jSONObject.getBoolean("isCsat");
            }
            if (!jSONObject.has("role") || jSONObject.isNull("role")) {
                return;
            }
            this.role = jSONObject.getString("role");
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public String getId() {
        return this.f23425id;
    }

    public String getRole() {
        return this.role;
    }

    public String getType() {
        return this.type;
    }

    public String getUniqueName() {
        return this.uniqueName;
    }

    public String getValue() {
        return this.value;
    }

    public boolean isCsat() {
        return this.isCsat;
    }

    public void setCsat(boolean z10) {
        this.isCsat = z10;
    }

    public void setId(String str) {
        this.f23425id = str;
    }

    public void setRole(String str) {
        this.role = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUniqueName(String str) {
        this.uniqueName = str;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
