package E1;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f880a = new Object();

    /* JADX WARN: Removed duplicated region for block: B:51:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018 A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0003, B:9:0x0018, B:87:0x0012, B:84:0x000e), top: B:3:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static n c(Context context) {
        u uVar;
        u uVar2;
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        Object obj;
        Object i6;
        Object i7;
        synchronized (u.f887g) {
            if (!R1.a.b(u.class)) {
                try {
                    uVar = u.f888h;
                } catch (Throwable th) {
                    R1.a.a(th, u.class);
                }
                if (uVar == null) {
                    uVar = d();
                }
                uVar2 = uVar;
            }
            uVar = null;
            if (uVar == null) {
            }
            uVar2 = uVar;
        }
        if (uVar2 == null) {
            return null;
        }
        Class e5 = x.e("com.android.billingclient.api.BillingClient");
        Class e6 = x.e("com.android.billingclient.api.Purchase");
        Class e7 = x.e("com.android.billingclient.api.Purchase$PurchasesResult");
        Class e8 = x.e("com.android.billingclient.api.SkuDetails");
        Class e9 = x.e("com.android.billingclient.api.PurchaseHistoryRecord");
        Class e10 = x.e("com.android.billingclient.api.SkuDetailsResponseListener");
        Class e11 = x.e("com.android.billingclient.api.PurchaseHistoryResponseListener");
        if (e5 != null && e7 != null && e6 != null && e8 != null && e10 != null && e9 != null && e11 != null) {
            Method g6 = x.g(e5, "queryPurchases", String.class);
            Method g7 = x.g(e7, "getPurchasesList", new Class[0]);
            Method g8 = x.g(e6, "getOriginalJson", new Class[0]);
            Method g9 = x.g(e8, "getOriginalJson", new Class[0]);
            Method g10 = x.g(e9, "getOriginalJson", new Class[0]);
            if (!R1.a.b(uVar2)) {
                try {
                    cls = uVar2.f889a;
                } catch (Throwable th2) {
                    R1.a.a(th2, uVar2);
                }
                Method g11 = x.g(e5, "querySkuDetailsAsync", cls, e10);
                Method g12 = x.g(e5, "queryPurchaseHistoryAsync", String.class, e11);
                if (g6 == null && g7 != null && g8 != null && g9 != null && g10 != null && g11 != null && g12 != null) {
                    Class e12 = x.e("com.android.billingclient.api.BillingClient$Builder");
                    Class e13 = x.e("com.android.billingclient.api.PurchasesUpdatedListener");
                    if (e12 == null || e13 == null) {
                        cls2 = e5;
                        cls3 = e8;
                    } else {
                        Method g13 = x.g(e5, "newBuilder", Context.class);
                        Method g14 = x.g(e12, "enablePendingPurchases", new Class[0]);
                        Method g15 = x.g(e12, "setListener", e13);
                        cls3 = e8;
                        Method g16 = x.g(e12, "build", new Class[0]);
                        if (g13 == null || g14 == null || g15 == null || g16 == null || (i6 = x.i(e5, g13, null, context)) == null) {
                            cls2 = e5;
                        } else {
                            cls2 = e5;
                            cls4 = e9;
                            Object i8 = x.i(e12, g15, i6, Proxy.newProxyInstance(e13.getClassLoader(), new Class[]{e13}, new l(0)));
                            if (i8 != null && (i7 = x.i(e12, g14, i8, new Object[0])) != null) {
                                obj = x.i(e12, g16, i7, new Object[0]);
                                if (obj == null) {
                                    Log.w(n.b(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                                    return null;
                                }
                                n nVar = new n(obj, cls2, cls3, cls4, e10, e11, g9, g10, g11, g12, uVar2);
                                if (!R1.a.b(n.class)) {
                                    try {
                                        n.f818m = nVar;
                                    } catch (Throwable th3) {
                                        R1.a.a(th3, n.class);
                                    }
                                }
                                if (!R1.a.b(n.class)) {
                                    try {
                                        return n.f818m;
                                    } catch (Throwable th4) {
                                        R1.a.a(th4, n.class);
                                    }
                                }
                                return null;
                            }
                            obj = null;
                            if (obj == null) {
                            }
                        }
                    }
                    cls4 = e9;
                    obj = null;
                    if (obj == null) {
                    }
                } else {
                    Log.w(n.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                    return null;
                }
            }
            cls = null;
            Method g112 = x.g(e5, "querySkuDetailsAsync", cls, e10);
            Method g122 = x.g(e5, "queryPurchaseHistoryAsync", String.class, e11);
            if (g6 == null) {
            }
            Log.w(n.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        Log.w(n.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
        return null;
    }

    public static u d() {
        Class e5 = x.e("com.android.billingclient.api.SkuDetailsParams");
        Class e6 = x.e("com.android.billingclient.api.SkuDetailsParams$Builder");
        if (e5 == null || e6 == null) {
            return null;
        }
        Method g6 = x.g(e5, "newBuilder", new Class[0]);
        Method g7 = x.g(e6, "setType", String.class);
        Method g8 = x.g(e6, "setSkusList", List.class);
        Method g9 = x.g(e6, "build", new Class[0]);
        if (g6 == null || g7 == null || g8 == null || g9 == null) {
            return null;
        }
        u uVar = new u(e5, e6, g6, g7, g8, g9);
        if (!R1.a.b(u.class)) {
            try {
                u.f888h = uVar;
            } catch (Throwable th) {
                R1.a.a(th, u.class);
            }
        }
        if (R1.a.b(u.class)) {
            return null;
        }
        try {
            return u.f888h;
        } catch (Throwable th2) {
            R1.a.a(th2, u.class);
            return null;
        }
    }

    public static final void e() {
        if (R1.a.b(r.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences2 = t1.s.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            sharedPreferences.edit().clear().apply();
            sharedPreferences2.edit().clear().apply();
            t1.s.a().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0).edit().clear().apply();
        } catch (Throwable th) {
            R1.a.a(th, r.class);
        }
    }

    public static final void f(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2, boolean z3, String str, v vVar, boolean z4) {
        if (!R1.a.b(r.class)) {
            try {
                G5.i.f("purchaseDetailsMap", concurrentHashMap);
                G5.i.f("skuDetailsMap", concurrentHashMap2);
                r rVar = f880a;
                LinkedHashMap b6 = rVar.b(rVar.a(concurrentHashMap, z3), concurrentHashMap2, str);
                if (!R1.a.b(rVar)) {
                    try {
                        for (Map.Entry entry : b6.entrySet()) {
                            G1.k.d((String) entry.getKey(), (String) entry.getValue(), z3, vVar, z4);
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, rVar);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, r.class);
            }
        }
    }

    public static ConcurrentHashMap g() {
        if (R1.a.b(n.class)) {
            return null;
        }
        try {
            return n.f820o;
        } catch (Throwable th) {
            R1.a.a(th, n.class);
            return null;
        }
    }

    public static ConcurrentHashMap h() {
        if (R1.a.b(n.class)) {
            return null;
        }
        try {
            return n.f822q;
        } catch (Throwable th) {
            R1.a.a(th, n.class);
            return null;
        }
    }

    public static ConcurrentHashMap i() {
        if (R1.a.b(n.class)) {
            return null;
        }
        try {
            return n.f821p;
        } catch (Throwable th) {
            R1.a.a(th, n.class);
            return null;
        }
    }

    public static final void j() {
        if (!R1.a.b(r.class)) {
            try {
                SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
                long max = Math.max(Math.max(sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 0L), sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 0L)), 1736528400000L);
                CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
                SharedPreferences sharedPreferences2 = t1.s.a().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
                if (sharedPreferences2.contains("PURCHASE_DETAILS_SET")) {
                    Set<String> stringSet = sharedPreferences2.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
                    if (stringSet == null) {
                        stringSet = new HashSet<>();
                    }
                    copyOnWriteArraySet.addAll(stringSet);
                    Iterator it = copyOnWriteArraySet.iterator();
                    while (it.hasNext()) {
                        try {
                            long parseLong = Long.parseLong((String) O5.h.q((String) it.next(), new String[]{";"}, 2, 2).get(1)) * 1000;
                            if (Math.abs(String.valueOf(parseLong).length() - 13) < Math.log10(1000.0d)) {
                                max = Math.max(max, parseLong);
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", max).apply();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", max).apply();
                e();
            } catch (Throwable th) {
                R1.a.a(th, r.class);
            }
        }
    }

    public static final void k() {
        if (!R1.a.b(r.class)) {
            try {
                try {
                    t1.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).edit().putBoolean("APP_HAS_BEEN_LAUNCHED_KEY", true).apply();
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                R1.a.a(th, r.class);
            }
        }
    }

    public static final void l() {
        if (!R1.a.b(r.class)) {
            try {
                k();
                try {
                    SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
                    long currentTimeMillis = System.currentTimeMillis();
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", currentTimeMillis).apply();
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", currentTimeMillis).apply();
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                R1.a.a(th, r.class);
            }
        }
    }

    public HashMap a(Map map, boolean z3) {
        long j;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            G5.i.f("purchaseDetailsMap", map);
            SharedPreferences sharedPreferences = t1.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            if (z3) {
                j = sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 1736528400000L);
            } else {
                j = sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 1736528400000L);
            }
            long j6 = 0;
            for (Map.Entry entry : t5.s.h(map).entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken") && jSONObject.has("purchaseTime")) {
                        long j7 = jSONObject.getLong("purchaseTime");
                        if (j7 <= j) {
                            map.remove(str);
                        }
                        j6 = Math.max(j6, j7);
                    }
                } catch (Exception unused) {
                }
            }
            if (j6 >= j) {
                if (z3) {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", j6).apply();
                } else {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", j6).apply();
                }
            }
            return new HashMap(map);
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public LinkedHashMap b(HashMap hashMap, Map map, String str) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            G5.i.f("purchaseDetailsMap", hashMap);
            G5.i.f("skuDetailsMap", map);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : hashMap.entrySet()) {
                String str2 = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                JSONObject jSONObject2 = (JSONObject) map.get(str2);
                try {
                    jSONObject.put("packageName", str);
                    if (jSONObject2 != null) {
                        String jSONObject3 = jSONObject.toString();
                        G5.i.e("purchaseDetail.toString()", jSONObject3);
                        String jSONObject4 = jSONObject2.toString();
                        G5.i.e("skuDetail.toString()", jSONObject4);
                        linkedHashMap.put(jSONObject3, jSONObject4);
                    }
                } catch (Exception unused) {
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }
}
