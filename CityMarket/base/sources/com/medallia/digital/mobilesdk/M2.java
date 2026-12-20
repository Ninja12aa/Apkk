package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class M2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ArrayList<Component> f23955a;

    public M2(JSONObject jSONObject) {
        this.f23955a = new ArrayList<>();
        try {
            if (!jSONObject.has("components") || jSONObject.isNull("components")) {
                return;
            }
            this.f23955a = ModelFactory.getInstance().getComponentsArray(jSONObject.getJSONArray("components"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public ArrayList<Component> a() {
        return this.f23955a;
    }
}
