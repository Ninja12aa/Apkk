package X2;

import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class I {
    public static String a(JSONObject jSONObject, String str) {
        if (jSONObject.has(str)) {
            return jSONObject.getString(str);
        }
        return null;
    }
}
