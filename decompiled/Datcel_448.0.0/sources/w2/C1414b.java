package w2;

import J2.C0094v;
import J2.C0097y;
import J2.N;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.k;
import org.json.JSONArray;
import org.json.JSONObject;
import q2.s;
import r2.C1191e;

/* renamed from: w2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1414b {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f17287b;

    /* renamed from: a, reason: collision with root package name */
    public static final C1414b f17286a = new C1414b();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f17288c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f17289d = new HashSet();

    public static final void b(ArrayList events) {
        if (O2.a.b(C1414b.class)) {
            return;
        }
        try {
            k.f(events, "events");
            if (f17287b) {
                Iterator it = events.iterator();
                while (it.hasNext()) {
                    if (f17289d.contains(((C1191e) it.next()).f15684e)) {
                        it.remove();
                    }
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, C1414b.class);
        }
    }

    public final synchronized void a() {
        C0094v k2;
        if (O2.a.b(this)) {
            return;
        }
        try {
            k2 = C0097y.k(s.b(), false);
        } catch (Exception unused) {
        } catch (Throwable th) {
            O2.a.a(th, this);
            return;
        }
        if (k2 == null) {
            return;
        }
        String str = k2.l;
        if (str != null && str.length() > 0) {
            JSONObject jSONObject = new JSONObject(str);
            f17288c.clear();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(key);
                if (jSONObject2 != null) {
                    if (jSONObject2.optBoolean("is_deprecated_event")) {
                        HashSet hashSet = f17289d;
                        k.e(key, "key");
                        hashSet.add(key);
                    } else {
                        JSONArray optJSONArray = jSONObject2.optJSONArray("deprecated_param");
                        k.e(key, "key");
                        ArrayList arrayList = new ArrayList();
                        C1413a c1413a = new C1413a();
                        c1413a.f17284a = key;
                        c1413a.f17285b = arrayList;
                        if (optJSONArray != null) {
                            c1413a.f17285b = N.g(optJSONArray);
                        }
                        f17288c.add(c1413a);
                    }
                }
            }
        }
    }
}
