package e6;

import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class c {
    public static JSONObject a(String str, JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i10);
            if (str.equalsIgnoreCase(optJSONObject.optString("id"))) {
                return optJSONObject;
            }
        }
        return null;
    }

    public static String b(JSONObject jSONObject) {
        if (jSONObject.has("e")) {
            return jSONObject.optString("e");
        }
        return null;
    }

    public static JSONObject c(JSONObject jSONObject) {
        if (jSONObject.has("da")) {
            return jSONObject.optJSONObject("da");
        }
        return null;
    }

    public static String d(JSONObject jSONObject) {
        if (jSONObject.has("et")) {
            return jSONObject.optString("et");
        }
        return null;
    }

    public static String e(JSONObject jSONObject) {
        if (jSONObject.has("p")) {
            return jSONObject.optString("p");
        }
        return null;
    }
}
