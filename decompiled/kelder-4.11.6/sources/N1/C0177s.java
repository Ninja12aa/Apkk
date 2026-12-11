package N1;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.appevents.codeless.internal.Constants;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: N1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0177s {

    /* renamed from: a, reason: collision with root package name */
    public static final C0177s f2705a = new C0177s();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f2706b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f2707c = new ConcurrentLinkedQueue();

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f2708d = new ConcurrentHashMap();

    /* renamed from: e, reason: collision with root package name */
    public static volatile Long f2709e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile O1.b f2710f;

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        bundle.putString("platform", Constants.PLATFORM);
        H1.w wVar = H1.w.f1987a;
        bundle.putString("sdk_version", "18.3.0");
        bundle.putString("fields", "gatekeepers");
        String str = H1.F.j;
        H1.F p6 = W2.u.p(null, String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1)), null);
        p6.f1840d = bundle;
        JSONObject jSONObject = p6.c().f1857d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final boolean b(String name, String str, boolean z2) {
        HashMap hashMap;
        ConcurrentHashMap concurrentHashMap;
        Boolean bool;
        kotlin.jvm.internal.l.f(name, "name");
        C0177s c0177s = f2705a;
        ArrayList<O1.a> arrayList = null;
        d(null);
        if (c0177s.c(str) == null) {
            hashMap = new HashMap();
        } else {
            O1.b bVar = f2710f;
            if (bVar != null && (concurrentHashMap = (ConcurrentHashMap) bVar.f2806a.get(str)) != null) {
                arrayList = new ArrayList(concurrentHashMap.size());
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((O1.a) ((Map.Entry) it.next()).getValue());
                }
            }
            if (arrayList != null) {
                hashMap = new HashMap();
                for (O1.a aVar : arrayList) {
                    hashMap.put(aVar.f2804a, Boolean.valueOf(aVar.f2805b));
                }
            } else {
                HashMap hashMap2 = new HashMap();
                JSONObject c6 = c0177s.c(str);
                if (c6 == null) {
                    c6 = new JSONObject();
                }
                Iterator<String> keys = c6.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    kotlin.jvm.internal.l.e(key, "key");
                    hashMap2.put(key, Boolean.valueOf(c6.optBoolean(key)));
                }
                O1.b bVar2 = f2710f;
                if (bVar2 == null) {
                    bVar2 = new O1.b(0);
                }
                ArrayList arrayList2 = new ArrayList(hashMap2.size());
                for (Map.Entry entry : hashMap2.entrySet()) {
                    arrayList2.add(new O1.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    O1.a aVar2 = (O1.a) it2.next();
                    concurrentHashMap2.put(aVar2.f2804a, aVar2);
                }
                bVar2.f2806a.put(str, concurrentHashMap2);
                f2710f = bVar2;
                hashMap = hashMap2;
            }
        }
        return (hashMap.containsKey(name) && (bool = (Boolean) hashMap.get(name)) != null) ? bool.booleanValue() : z2;
    }

    public static final synchronized void d(C0175p c0175p) {
        synchronized (C0177s.class) {
            if (c0175p != null) {
                try {
                    f2707c.add(c0175p);
                } catch (Throwable th) {
                    throw th;
                }
            }
            String b2 = H1.w.b();
            C0177s c0177s = f2705a;
            Long l6 = f2709e;
            if (l6 != null && System.currentTimeMillis() - l6.longValue() < 3600000 && c0177s.c(b2) != null) {
                f();
                return;
            }
            Context a3 = H1.w.a();
            String format = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{b2}, 1));
            JSONObject jSONObject = null;
            String string = a3.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(format, null);
            if (!K.y(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException unused) {
                    H1.w wVar = H1.w.f1987a;
                }
                if (jSONObject != null) {
                    e(jSONObject, b2);
                }
            }
            Executor c6 = H1.w.c();
            if (f2706b.compareAndSet(false, true)) {
                c6.execute(new r(a3, b2, format));
            }
        }
    }

    public static final synchronized JSONObject e(JSONObject jSONObject, String str) {
        JSONObject jSONObject2;
        synchronized (C0177s.class) {
            try {
                JSONObject c6 = f2705a.c(str);
                jSONObject2 = c6 != null ? new JSONObject(c6.toString()) : new JSONObject();
                JSONArray optJSONArray = jSONObject.optJSONArray(Constants.ScionAnalytics.MessageType.DATA_MESSAGE);
                JSONObject optJSONObject = optJSONArray != null ? optJSONArray.optJSONObject(0) : null;
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("gatekeepers");
                if (optJSONArray2 == null) {
                    optJSONArray2 = new JSONArray();
                }
                int length = optJSONArray2.length();
                for (int i5 = 0; i5 < length; i5++) {
                    try {
                        JSONObject jSONObject3 = optJSONArray2.getJSONObject(i5);
                        jSONObject2.put(jSONObject3.getString(io.flutter.plugins.firebase.crashlytics.Constants.KEY), jSONObject3.getBoolean("value"));
                    } catch (JSONException unused) {
                        H1.w wVar = H1.w.f1987a;
                    }
                }
                synchronized (f2705a) {
                    f2708d.put(str, jSONObject2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject2;
    }

    public static void f() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f2707c;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            C0175p c0175p = (C0175p) concurrentLinkedQueue.poll();
            if (c0175p != null) {
                handler.post(new A.b(19, c0175p));
            }
        }
    }

    public final synchronized JSONObject c(String str) {
        return (JSONObject) f2708d.get(str);
    }
}
