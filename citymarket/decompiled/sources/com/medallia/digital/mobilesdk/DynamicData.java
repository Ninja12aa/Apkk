package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class DynamicData {
    private ArrayList<r5> pages;

    protected DynamicData(JSONObject jSONObject) {
        this.pages = new ArrayList<>();
        try {
            if (!jSONObject.has("pages") || jSONObject.isNull("pages")) {
                return;
            }
            this.pages = ModelFactory.getInstance().getPageArray(jSONObject.getJSONArray("pages"));
        } catch (JSONException e10) {
            z3.c(e10.getMessage());
        }
    }

    protected ArrayList<r5> getPages() {
        return this.pages;
    }
}
