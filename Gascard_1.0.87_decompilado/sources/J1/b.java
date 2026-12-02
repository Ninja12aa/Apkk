package J1;

import G5.i;
import M1.A;
import M1.D;
import M1.T;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f1564b;

    /* renamed from: a, reason: collision with root package name */
    public static final b f1563a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f1565c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArraySet f1566d = new CopyOnWriteArraySet();

    public final String a(String str, String str2) {
        if (!R1.a.b(this)) {
            try {
                try {
                    Iterator it = new ArrayList(f1565c).iterator();
                    while (it.hasNext()) {
                        a aVar = (a) it.next();
                        if (aVar != null && i.a(str, aVar.f1561a)) {
                            for (String str3 : aVar.f1562b.keySet()) {
                                if (i.a(str2, str3)) {
                                    return (String) aVar.f1562b.get(str3);
                                }
                            }
                        }
                    }
                } catch (Exception e5) {
                    Log.w("J1.b", "getMatchedRuleType failed", e5);
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [J1.a, java.lang.Object] */
    public final void b() {
        String str;
        CopyOnWriteArraySet copyOnWriteArraySet = f1566d;
        ArrayList arrayList = f1565c;
        if (!R1.a.b(this)) {
            try {
                A k6 = D.k(s.b(), false);
                if (k6 != null && (str = k6.f1975l) != null && str.length() != 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    arrayList.clear();
                    copyOnWriteArraySet.clear();
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                        if (jSONObject2 != null) {
                            JSONObject optJSONObject = jSONObject2.optJSONObject("restrictive_param");
                            i.e("key", next);
                            HashMap hashMap = new HashMap();
                            ?? obj = new Object();
                            obj.f1561a = next;
                            obj.f1562b = hashMap;
                            if (optJSONObject != null) {
                                obj.f1562b = T.i(optJSONObject);
                                arrayList.add(obj);
                            }
                            if (jSONObject2.has("process_event_name")) {
                                copyOnWriteArraySet.add(next);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
