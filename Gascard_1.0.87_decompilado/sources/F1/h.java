package F1;

import M1.A;
import M1.D;
import M1.T;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f965b;

    /* renamed from: a, reason: collision with root package name */
    public static final h f964a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static HashSet f966c = new HashSet();

    /* renamed from: d, reason: collision with root package name */
    public static HashMap f967d = new HashMap();

    public static final void b(String str, Bundle bundle) {
        if (!R1.a.b(h.class)) {
            try {
                G5.i.f("eventName", str);
                if (f965b && bundle != null) {
                    if (!f966c.isEmpty() || f967d.containsKey(str)) {
                        JSONArray jSONArray = new JSONArray();
                        try {
                            HashSet hashSet = (HashSet) f967d.get(str);
                            Iterator it = new ArrayList(bundle.keySet()).iterator();
                            while (it.hasNext()) {
                                String str2 = (String) it.next();
                                h hVar = f964a;
                                G5.i.e("key", str2);
                                if (!R1.a.b(hVar)) {
                                    try {
                                        if (f966c.contains(str2) || (hashSet != null && !hashSet.isEmpty() && hashSet.contains(str2))) {
                                            bundle.remove(str2);
                                            jSONArray.put(str2);
                                        }
                                    } catch (Throwable th) {
                                        R1.a.a(th, hVar);
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                        if (jSONArray.length() > 0) {
                            bundle.putString("_filteredKey", jSONArray.toString());
                        }
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, h.class);
            }
        }
    }

    public final void a() {
        HashSet f2;
        if (!R1.a.b(this)) {
            try {
                A k6 = D.k(s.b(), false);
                if (k6 != null) {
                    try {
                        f966c = new HashSet();
                        f967d = new HashMap();
                        JSONArray jSONArray = k6.f1980q;
                        if (jSONArray != null && jSONArray.length() != 0) {
                            int length = jSONArray.length();
                            for (int i6 = 0; i6 < length; i6++) {
                                JSONObject jSONObject = jSONArray.getJSONObject(i6);
                                boolean has = jSONObject.has("key");
                                boolean has2 = jSONObject.has("value");
                                if (has && has2) {
                                    String string = jSONObject.getString("key");
                                    JSONArray jSONArray2 = jSONObject.getJSONArray("value");
                                    if (jSONArray2 != null && (f2 = T.f(jSONArray2)) != null) {
                                        if (string.equals("_MTSDK_Default_")) {
                                            f966c = f2;
                                        } else {
                                            f967d.put(string, f2);
                                        }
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
