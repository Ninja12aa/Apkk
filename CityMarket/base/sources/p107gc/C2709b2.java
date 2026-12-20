package p107gc;

import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: gc.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2709b2 {
    public C2709b2(int i10) {
    }

    public static H1 a(JSONArray jSONArray) throws JSONException {
        H1 h10 = new H1();
        for (int i10 = 0; i10 < jSONArray.length(); i10++) {
            Object objA = jSONArray.get(i10);
            if (objA instanceof JSONObject) {
                objA = b((JSONObject) objA);
            } else if (objA instanceof JSONArray) {
                objA = a((JSONArray) objA);
            }
            h10.add(objA);
        }
        return h10;
    }

    public static N1 b(JSONObject jSONObject) throws JSONException {
        N1 n10 = new N1();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objA = jSONObject.get(next);
            if (objA instanceof JSONObject) {
                objA = b((JSONObject) objA);
            } else if (objA instanceof JSONArray) {
                objA = a((JSONArray) objA);
            }
            n10.put(next, objA);
        }
        return n10;
    }
}
