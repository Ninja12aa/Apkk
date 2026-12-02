package F1;

import M1.A;
import M1.D;
import M1.T;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONObject;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f962b;

    /* renamed from: a, reason: collision with root package name */
    public static final g f961a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static HashMap f963c = new HashMap();

    public final void a() {
        HashSet f2;
        if (!R1.a.b(this)) {
            try {
                A k6 = D.k(s.b(), false);
                if (k6 != null) {
                    try {
                        f963c = new HashMap();
                        JSONArray jSONArray = k6.f1979p;
                        if (jSONArray != null && jSONArray.length() != 0) {
                            int length = jSONArray.length();
                            for (int i6 = 0; i6 < length; i6++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i6);
                                boolean has = jSONObject.has("key");
                                boolean has2 = jSONObject.has("value");
                                if (has && has2) {
                                    String string = jSONObject.getString("key");
                                    JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                                    if (string != null && (f2 = T.f(jSONArray2)) != null) {
                                        f963c.put(string, f2);
                                    }
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
