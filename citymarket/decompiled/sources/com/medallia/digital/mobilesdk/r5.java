package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class r5 {

    /* renamed from: a, reason: collision with root package name */
    private ArrayList<Component> f24265a;

    protected r5(JSONObject jSONObject) {
        this.f24265a = new ArrayList<>();
        try {
            if (!jSONObject.has("components") || jSONObject.isNull("components")) {
                return;
            }
            this.f24265a = ModelFactory.getInstance().getComponentsArray(jSONObject.getJSONArray("components"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    protected ArrayList<Component> a() {
        return this.f24265a;
    }
}
