package B2;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f314a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f315b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f316c;

    /* renamed from: d, reason: collision with root package name */
    public static b f317d;

    /* renamed from: e, reason: collision with root package name */
    public static d f318e;

    /* renamed from: f, reason: collision with root package name */
    public static Intent f319f;

    /* renamed from: g, reason: collision with root package name */
    public static Object f320g;

    /* renamed from: h, reason: collision with root package name */
    public static int f321h;

    public static final void a(Context context, ArrayList arrayList, boolean z8) {
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap hashMap = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String purchase = (String) it.next();
            try {
                String sku = new JSONObject(purchase).getString("productId");
                kotlin.jvm.internal.k.e(sku, "sku");
                kotlin.jvm.internal.k.e(purchase, "purchase");
                hashMap.put(sku, purchase);
                arrayList2.add(sku);
            } catch (JSONException e9) {
                Log.e("B2.e", "Error parsing in-app purchase data.", e9);
            }
        }
        Object obj = f320g;
        r rVar = r.f398a;
        LinkedHashMap linkedHashMap = null;
        if (!O2.a.b(r.class)) {
            r rVar2 = r.f398a;
            try {
                LinkedHashMap j9 = rVar2.j(arrayList2);
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (!j9.containsKey(str)) {
                        arrayList3.add(str);
                    }
                }
                j9.putAll(rVar2.g(context, arrayList3, obj, z8));
                linkedHashMap = j9;
            } catch (Throwable th) {
                O2.a.a(th, r.class);
            }
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            String str4 = (String) hashMap.get(str2);
            if (str4 != null) {
                D2.k.d(str4, str3, z8, f321h, false);
            }
        }
    }

    public static final void b(int i9) {
        h.e.m(i9, "billingClientVersion");
        if (f315b == null) {
            Boolean valueOf = Boolean.valueOf(x.j("com.android.vending.billing.IInAppBillingService$Stub") != null);
            f315b = valueOf;
            if (!valueOf.equals(Boolean.FALSE)) {
                f316c = Boolean.valueOf(x.j("com.android.billingclient.api.ProxyBillingActivity") != null);
                r rVar = r.f398a;
                if (!O2.a.b(r.class)) {
                    try {
                        long currentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences sharedPreferences = r.f402e;
                        long j9 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
                        if (j9 == 0) {
                            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
                        } else if (currentTimeMillis - j9 > 604800) {
                            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
                        }
                    } catch (Throwable th) {
                        O2.a.a(th, r.class);
                    }
                }
                Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
                kotlin.jvm.internal.k.e(intent, "Intent(\"com.android.vend…ge(\"com.android.vending\")");
                f319f = intent;
                f317d = new b();
                f318e = new d();
            }
        }
        if (!kotlin.jvm.internal.k.a(f315b, Boolean.FALSE) && D2.k.c()) {
            f321h = i9;
            if (f314a.compareAndSet(false, true)) {
                Context a2 = q2.s.a();
                if (a2 instanceof Application) {
                    Application application = (Application) a2;
                    d dVar = f318e;
                    if (dVar == null) {
                        kotlin.jvm.internal.k.k("callbacks");
                        throw null;
                    }
                    application.registerActivityLifecycleCallbacks(dVar);
                    Intent intent2 = f319f;
                    if (intent2 == null) {
                        kotlin.jvm.internal.k.k("intent");
                        throw null;
                    }
                    b bVar = f317d;
                    if (bVar != null) {
                        a2.bindService(intent2, bVar, 1);
                    } else {
                        kotlin.jvm.internal.k.k("serviceConnection");
                        throw null;
                    }
                }
            }
        }
    }
}
