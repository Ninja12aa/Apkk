package O2;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import v1.C1830c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.k8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0263k8 {
    public static void a(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            JSONObject optJSONObject = jSONObject.optJSONObject(next);
            if (optJSONObject != null) {
                String optString = optJSONObject.optString("k");
                String optString2 = optJSONObject.optString("v");
                G5.i.e("k", optString);
                if (optString.length() != 0) {
                    CopyOnWriteArraySet a6 = C1830c.a();
                    G5.i.e("key", next);
                    List q6 = O5.h.q(optString, new String[]{","}, 0, 6);
                    G5.i.e("v", optString2);
                    a6.add(new C1830c(next, q6, optString2));
                }
            }
        }
    }
}
