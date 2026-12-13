package J2;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.parser.external.ExternalParsersConfigReaderMetKeys;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;

/* renamed from: J2.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0093u {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f3621a;

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f3622b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f3623c;

    /* renamed from: d, reason: collision with root package name */
    public static Long f3624d;

    /* renamed from: e, reason: collision with root package name */
    public static E0.x f3625e;

    static {
        kotlin.jvm.internal.s.a(AbstractC0093u.class).c();
        f3621a = new AtomicBoolean(false);
        f3622b = new ConcurrentLinkedQueue();
        f3623c = new ConcurrentHashMap();
    }

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        bundle.putString("platform", "android");
        q2.s sVar = q2.s.f15565a;
        bundle.putString("sdk_version", "18.1.3");
        bundle.putString("fields", "gatekeepers");
        String str = q2.z.f15587j;
        q2.z u6 = C1073K.u(null, String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1)), null);
        u6.f15592d = bundle;
        JSONObject jSONObject = u6.c().f15446d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final boolean b(String name, String str, boolean z8) {
        HashMap hashMap;
        ConcurrentHashMap concurrentHashMap;
        Boolean bool;
        kotlin.jvm.internal.k.f(name, "name");
        ArrayList<K2.a> arrayList = null;
        c(null);
        ConcurrentHashMap concurrentHashMap2 = f3623c;
        if (concurrentHashMap2.containsKey(str)) {
            E0.x xVar = f3625e;
            if (xVar != null && (concurrentHashMap = (ConcurrentHashMap) ((ConcurrentHashMap) xVar.f2012b).get(str)) != null) {
                arrayList = new ArrayList(concurrentHashMap.size());
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((K2.a) ((Map.Entry) it.next()).getValue());
                }
            }
            if (arrayList != null) {
                hashMap = new HashMap();
                for (K2.a aVar : arrayList) {
                    hashMap.put(aVar.f4068a, Boolean.valueOf(aVar.f4069b));
                }
            } else {
                HashMap hashMap2 = new HashMap();
                JSONObject jSONObject = (JSONObject) concurrentHashMap2.get(str);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    kotlin.jvm.internal.k.e(key, "key");
                    hashMap2.put(key, Boolean.valueOf(jSONObject.optBoolean(key)));
                }
                E0.x xVar2 = f3625e;
                if (xVar2 == null) {
                    xVar2 = new E0.x(6);
                }
                ArrayList arrayList2 = new ArrayList(hashMap2.size());
                for (Map.Entry entry : hashMap2.entrySet()) {
                    arrayList2.add(new K2.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    K2.a aVar2 = (K2.a) it2.next();
                    concurrentHashMap3.put(aVar2.f4068a, aVar2);
                }
                ((ConcurrentHashMap) xVar2.f2012b).put(str, concurrentHashMap3);
                f3625e = xVar2;
                hashMap = hashMap2;
            }
        } else {
            hashMap = new HashMap();
        }
        return (hashMap.containsKey(name) && (bool = (Boolean) hashMap.get(name)) != null) ? bool.booleanValue() : z8;
    }

    public static final synchronized void c(r rVar) {
        synchronized (AbstractC0093u.class) {
            if (rVar != null) {
                try {
                    f3622b.add(rVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            String b9 = q2.s.b();
            Long l = f3624d;
            if (l != null && System.currentTimeMillis() - l.longValue() < 3600000 && f3623c.containsKey(b9)) {
                e();
                return;
            }
            Context a2 = q2.s.a();
            String format = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{b9}, 1));
            JSONObject jSONObject = null;
            String string = a2.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(format, null);
            if (!N.C(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException unused) {
                    q2.s sVar = q2.s.f15565a;
                }
                if (jSONObject != null) {
                    d(b9, jSONObject);
                }
            }
            Executor c3 = q2.s.c();
            if (f3621a.compareAndSet(false, true)) {
                c3.execute(new RunnableC0092t(b9, a2, format));
            }
        }
    }

    public static final synchronized JSONObject d(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        synchronized (AbstractC0093u.class) {
            try {
                jSONObject2 = (JSONObject) f3623c.get(str);
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("data");
                JSONObject optJSONObject = optJSONArray != null ? optJSONArray.optJSONObject(0) : null;
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("gatekeepers");
                if (optJSONArray2 == null) {
                    optJSONArray2 = new JSONArray();
                }
                int length = optJSONArray2.length();
                for (int i9 = 0; i9 < length; i9++) {
                    try {
                        JSONObject jSONObject3 = optJSONArray2.getJSONObject(i9);
                        jSONObject2.put(jSONObject3.getString(ExternalParsersConfigReaderMetKeys.METADATA_KEY_ATTR), jSONObject3.getBoolean(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR));
                    } catch (JSONException unused) {
                        q2.s sVar = q2.s.f15565a;
                    }
                }
                f3623c.put(str, jSONObject2);
            } catch (Throwable th) {
                throw th;
            }
        }
        return jSONObject2;
    }

    public static void e() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f3622b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            r rVar = (r) concurrentLinkedQueue.poll();
            if (rVar != null) {
                handler.post(new A6.m(rVar, 14));
            }
        }
    }
}
