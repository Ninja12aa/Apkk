package com.medallia.digital.mobilesdk;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
final class c2 {

    /* renamed from: a, reason: collision with root package name */
    private static final String f23103a = "CSAT";

    c2() {
    }

    protected static JSONObject a(JSONObject jSONObject, FormConfigurations formConfigurations) {
        if (formConfigurations == null || formConfigurations.getFeedbackPayloadExcludedTypes() == null || formConfigurations.getFeedbackPayloadExcludedTypes().isEmpty()) {
            return new JSONObject();
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("components");
            JSONArray jSONArray2 = new JSONArray();
            ArrayList<String> feedbackPayloadExcludedTypes = formConfigurations.getFeedbackPayloadExcludedTypes();
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i10);
                if (jSONObject2.has("type") && !feedbackPayloadExcludedTypes.contains(jSONObject2.getString("type"))) {
                    jSONObject2.put("isCsat", jSONObject2.has("role") && f23103a.equals(jSONObject2.getString("role")));
                    jSONArray2.put(jSONObject2);
                }
            }
            jSONObject.put("components", jSONArray2);
            return jSONObject;
        } catch (Exception e10) {
            z3.c(e10.getMessage());
            return null;
        }
    }
}
