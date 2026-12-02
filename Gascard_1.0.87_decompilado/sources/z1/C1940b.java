package z1;

import G5.i;
import M1.A;
import M1.D;
import M1.T;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import t1.s;
import u1.C1770e;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: z1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1940b {

    /* renamed from: b, reason: collision with root package name */
    public static boolean f14210b;

    /* renamed from: a, reason: collision with root package name */
    public static final C1940b f14209a = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static final ArrayList f14211c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f14212d = new HashSet();

    public static final void b(ArrayList arrayList) {
        if (!R1.a.b(C1940b.class)) {
            try {
                i.f("events", arrayList);
                if (f14210b) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (f14212d.contains(((C1770e) it.next()).f13447X)) {
                            it.remove();
                        }
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, C1940b.class);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [z1.a, java.lang.Object] */
    public final synchronized void a() {
        A k6;
        if (R1.a.b(this)) {
            return;
        }
        try {
            k6 = D.k(s.b(), false);
        } catch (Exception unused) {
        } catch (Throwable th) {
            R1.a.a(th, this);
            return;
        }
        if (k6 == null) {
            return;
        }
        String str = k6.f1975l;
        if (str != null && str.length() > 0) {
            JSONObject jSONObject = new JSONObject(str);
            f14211c.clear();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                if (jSONObject2 != null) {
                    if (jSONObject2.optBoolean("is_deprecated_event")) {
                        HashSet hashSet = f14212d;
                        i.e("key", next);
                        hashSet.add(next);
                    } else {
                        JSONArray optJSONArray = jSONObject2.optJSONArray("deprecated_param");
                        i.e("key", next);
                        ArrayList arrayList = new ArrayList();
                        ?? obj = new Object();
                        obj.f14207a = next;
                        obj.f14208b = arrayList;
                        if (optJSONArray != null) {
                            obj.f14208b = T.g(optJSONArray);
                        }
                        f14211c.add(obj);
                    }
                }
            }
        }
    }
}
