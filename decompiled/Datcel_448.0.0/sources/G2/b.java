package G2;

import J2.C0094v;
import J2.C0097y;
import J2.N;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.k;
import org.json.JSONObject;
import q2.s;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f2430b;

    /* renamed from: a, reason: collision with root package name */
    public static final b f2429a = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f2431c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static final CopyOnWriteArraySet f2432d = new CopyOnWriteArraySet();

    public final String a(String str, String str2) {
        if (!O2.a.b(this)) {
            try {
                try {
                    Iterator it = new ArrayList(f2431c).iterator();
                    while (it.hasNext()) {
                        a aVar = (a) it.next();
                        if (aVar != null && k.a(str, aVar.f2427a)) {
                            for (String str3 : aVar.f2428b.keySet()) {
                                if (k.a(str2, str3)) {
                                    return (String) aVar.f2428b.get(str3);
                                }
                            }
                        }
                    }
                } catch (Exception e9) {
                    Log.w("G2.b", "getMatchedRuleType failed", e9);
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final void b() {
        String str;
        if (O2.a.b(this)) {
            return;
        }
        try {
            C0094v k2 = C0097y.k(s.b(), false);
            if (k2 != null && (str = k2.l) != null && str.length() != 0) {
                JSONObject jSONObject = new JSONObject(str);
                ArrayList arrayList = f2431c;
                arrayList.clear();
                CopyOnWriteArraySet copyOnWriteArraySet = f2432d;
                copyOnWriteArraySet.clear();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                    if (jSONObject2 != null) {
                        JSONObject optJSONObject = jSONObject2.optJSONObject("restrictive_param");
                        k.e(key, "key");
                        HashMap hashMap = new HashMap();
                        a aVar = new a();
                        aVar.f2427a = key;
                        aVar.f2428b = hashMap;
                        if (optJSONObject != null) {
                            aVar.f2428b = N.i(optJSONObject);
                            arrayList.add(aVar);
                        }
                        if (jSONObject2.has("process_event_name")) {
                            copyOnWriteArraySet.add(key);
                        }
                    }
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
