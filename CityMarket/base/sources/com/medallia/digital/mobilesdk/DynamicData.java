package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class DynamicData {
    private ArrayList<M2> pages;

    public DynamicData(JSONObject jSONObject) {
        this.pages = new ArrayList<>();
        try {
            if (!jSONObject.has("pages") || jSONObject.isNull("pages")) {
                return;
            }
            this.pages = ModelFactory.getInstance().getPageArray(jSONObject.getJSONArray("pages"));
        } catch (JSONException e10) {
            J1.c(e10.getMessage());
        }
    }

    public ArrayList<M2> getPages() {
        return this.pages;
    }
}
