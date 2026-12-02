package M1;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import io.sentry.SentryBaseEvent;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import o4.C1501b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import t1.C1693A;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0152y {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f2100a;

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f2101b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f2102c;

    /* renamed from: d, reason: collision with root package name */
    public static Long f2103d;

    /* renamed from: e, reason: collision with root package name */
    public static A.j f2104e;

    static {
        G5.q.a(AbstractC0152y.class).b();
        f2100a = new AtomicBoolean(false);
        f2101b = new ConcurrentLinkedQueue();
        f2102c = new ConcurrentHashMap();
    }

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        bundle.putString(SentryBaseEvent.JsonKeys.PLATFORM, "android");
        t1.s sVar = t1.s.f12996a;
        bundle.putString("sdk_version", "18.1.3");
        bundle.putString("fields", "gatekeepers");
        String str = C1693A.j;
        C1693A v6 = C1501b.v(null, String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1)), null);
        v6.f12879d = bundle;
        JSONObject jSONObject = v6.c().f12896d;
        if (jSONObject == null) {
            return new JSONObject();
        }
        return jSONObject;
    }

    public static final boolean b(String str, String str2, boolean z3) {
        HashMap hashMap;
        ConcurrentHashMap concurrentHashMap;
        Boolean bool;
        G5.i.f("name", str);
        ArrayList<N1.a> arrayList = null;
        c(null);
        ConcurrentHashMap concurrentHashMap2 = f2102c;
        if (!concurrentHashMap2.containsKey(str2)) {
            hashMap = new HashMap();
        } else {
            A.j jVar = f2104e;
            if (jVar != null && (concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) jVar.f24L).get(str2)) != null) {
                arrayList = new ArrayList(concurrentHashMap.size());
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((N1.a) ((Map.Entry) it.next()).getValue());
                }
            }
            if (arrayList != null) {
                hashMap = new HashMap();
                for (N1.a aVar : arrayList) {
                    hashMap.put(aVar.f2203a, Boolean.valueOf(aVar.f2204b));
                }
            } else {
                HashMap hashMap2 = new HashMap();
                JSONObject jSONObject = (JSONObject) concurrentHashMap2.get(str2);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    G5.i.e("key", next);
                    hashMap2.put(next, Boolean.valueOf(jSONObject.optBoolean(next)));
                }
                A.j jVar2 = f2104e;
                if (jVar2 == null) {
                    jVar2 = new A.j(13);
                }
                ArrayList arrayList2 = new ArrayList(hashMap2.size());
                for (Map.Entry entry : hashMap2.entrySet()) {
                    arrayList2.add(new N1.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    N1.a aVar2 = (N1.a) it2.next();
                    concurrentHashMap3.put(aVar2.f2203a, aVar2);
                }
                ((ConcurrentHashMap) jVar2.f24L).put(str2, concurrentHashMap3);
                f2104e = jVar2;
                hashMap = hashMap2;
            }
        }
        if (hashMap.containsKey(str) && (bool = (Boolean) hashMap.get(str)) != null) {
            return bool.booleanValue();
        }
        return z3;
    }

    public static final synchronized void c(C0149v c0149v) {
        synchronized (AbstractC0152y.class) {
            if (c0149v != null) {
                try {
                    f2101b.add(c0149v);
                } catch (Throwable th) {
                    throw th;
                }
            }
            String b6 = t1.s.b();
            Long l4 = f2103d;
            if (l4 != null && System.currentTimeMillis() - l4.longValue() < 3600000 && f2102c.containsKey(b6)) {
                e();
                return;
            }
            Context a6 = t1.s.a();
            String format = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{b6}, 1));
            JSONObject jSONObject = null;
            String string = a6.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(format, null);
            if (!T.y(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException unused) {
                    t1.s sVar = t1.s.f12996a;
                }
                if (jSONObject != null) {
                    d(b6, jSONObject);
                }
            }
            Executor c6 = t1.s.c();
            if (!f2100a.compareAndSet(false, true)) {
                return;
            }
            c6.execute(new RunnableC0151x(b6, a6, format));
        }
    }

    public static final synchronized JSONObject d(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        synchronized (AbstractC0152y.class) {
            try {
                G5.i.f("applicationId", str);
                jSONObject2 = (JSONObject) f2102c.get(str);
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("data");
                if (optJSONArray != null) {
                    jSONObject3 = optJSONArray.optJSONObject(0);
                } else {
                    jSONObject3 = null;
                }
                if (jSONObject3 == null) {
                    jSONObject3 = new JSONObject();
                }
                JSONArray optJSONArray2 = jSONObject3.optJSONArray("gatekeepers");
                if (optJSONArray2 == null) {
                    optJSONArray2 = new JSONArray();
                }
                int length = optJSONArray2.length();
                for (int i6 = 0; i6 < length; i6++) {
                    try {
                        JSONObject jSONObject4 = optJSONArray2.getJSONObject(i6);
                        jSONObject2.put(jSONObject4.getString("key"), jSONObject4.getBoolean("value"));
                    } catch (JSONException unused) {
                        t1.s sVar = t1.s.f12996a;
                    }
                }
                f2102c.put(str, jSONObject2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject2;
    }

    public static void e() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f2101b;
            if (!concurrentLinkedQueue.isEmpty()) {
                C0149v c0149v = (C0149v) concurrentLinkedQueue.poll();
                if (c0149v != null) {
                    handler.post(new A.d(15, c0149v));
                }
            } else {
                return;
            }
        }
    }
}
