package com.onesignal;

import androidx.annotation.NonNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class OSInAppMessageOutcome {
    private static final String OUTCOME_NAME = "name";
    private static final String OUTCOME_UNIQUE = "unique";
    private static final String OUTCOME_WEIGHT = "weight";
    private String name;
    private boolean unique;
    private float weight;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OSInAppMessageOutcome(@NonNull JSONObject jSONObject) {
        float f6;
        boolean z6;
        this.name = jSONObject.getString("name");
        if (jSONObject.has("weight")) {
            f6 = (float) jSONObject.getDouble("weight");
        } else {
            f6 = 0.0f;
        }
        this.weight = f6;
        if (jSONObject.has(OUTCOME_UNIQUE) && jSONObject.getBoolean(OUTCOME_UNIQUE)) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.unique = z6;
    }

    public String getName() {
        return this.name;
    }

    public float getWeight() {
        return this.weight;
    }

    public boolean isUnique() {
        return this.unique;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setUnique(boolean z6) {
        this.unique = z6;
    }

    public void setWeight(float f6) {
        this.weight = f6;
    }

    public JSONObject toJSONObject() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("name", this.name);
            jSONObject.put("weight", this.weight);
            jSONObject.put(OUTCOME_UNIQUE, this.unique);
            return jSONObject;
        } catch (JSONException e6) {
            e6.printStackTrace();
            return jSONObject;
        }
    }

    public String toString() {
        return "OSInAppMessageOutcome{name='" + this.name + "', weight=" + this.weight + ", unique=" + this.unique + '}';
    }
}
