package X2;

import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X2.i3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0262i3 {
    public static String a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
            H1.w wVar = H1.w.f1987a;
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.l.e(jSONObject2, "e2e.toString()");
        return jSONObject2;
    }
}
