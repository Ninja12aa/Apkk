package B2;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f404a = new s();

    /* JADX WARN: Removed duplicated region for block: B:51:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018 A[Catch: all -> 0x01a0, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0003, B:9:0x0018, B:87:0x0012, B:84:0x000e), top: B:3:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static o c(Context context) {
        u uVar;
        u uVar2;
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        Object obj;
        Object p9;
        Object p10;
        synchronized (u.f410g) {
            if (!O2.a.b(u.class)) {
                try {
                    uVar = u.f411h;
                } catch (Throwable th) {
                    O2.a.a(th, u.class);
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
        Class j9 = x.j("com.android.billingclient.api.BillingClient");
        Class j10 = x.j("com.android.billingclient.api.Purchase");
        Class j11 = x.j("com.android.billingclient.api.Purchase$PurchasesResult");
        Class j12 = x.j("com.android.billingclient.api.SkuDetails");
        Class j13 = x.j("com.android.billingclient.api.PurchaseHistoryRecord");
        Class j14 = x.j("com.android.billingclient.api.SkuDetailsResponseListener");
        Class j15 = x.j("com.android.billingclient.api.PurchaseHistoryResponseListener");
        if (j9 == null || j11 == null || j10 == null || j12 == null || j14 == null || j13 == null || j15 == null) {
            Log.w(o.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
            return null;
        }
        Method n2 = x.n(j9, "queryPurchases", String.class);
        Method n5 = x.n(j11, "getPurchasesList", new Class[0]);
        Method n9 = x.n(j10, "getOriginalJson", new Class[0]);
        Method n10 = x.n(j12, "getOriginalJson", new Class[0]);
        Method n11 = x.n(j13, "getOriginalJson", new Class[0]);
        if (!O2.a.b(uVar2)) {
            try {
                cls = uVar2.f412a;
            } catch (Throwable th2) {
                O2.a.a(th2, uVar2);
            }
            Method n12 = x.n(j9, "querySkuDetailsAsync", cls, j14);
            Method n13 = x.n(j9, "queryPurchaseHistoryAsync", String.class, j15);
            if (n2 != null || n5 == null || n9 == null || n10 == null || n11 == null || n12 == null || n13 == null) {
                Log.w(o.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
                return null;
            }
            Class j16 = x.j("com.android.billingclient.api.BillingClient$Builder");
            Class j17 = x.j("com.android.billingclient.api.PurchasesUpdatedListener");
            if (j16 == null || j17 == null) {
                cls2 = j9;
                cls3 = j12;
            } else {
                Method n14 = x.n(j9, "newBuilder", Context.class);
                Method n15 = x.n(j16, "enablePendingPurchases", new Class[0]);
                Method n16 = x.n(j16, "setListener", j17);
                cls3 = j12;
                Method n17 = x.n(j16, "build", new Class[0]);
                if (n14 == null || n15 == null || n16 == null || n17 == null || (p9 = x.p(j9, n14, null, context)) == null) {
                    cls2 = j9;
                } else {
                    cls2 = j9;
                    cls4 = j13;
                    Object p11 = x.p(j16, n16, p9, Proxy.newProxyInstance(j17.getClassLoader(), new Class[]{j17}, new m(0)));
                    if (p11 != null && (p10 = x.p(j16, n15, p11, new Object[0])) != null) {
                        obj = x.p(j16, n17, p10, new Object[0]);
                        if (obj == null) {
                            Log.w(o.b(), "Failed to build a Google Play billing library wrapper for in-app purchase auto-logging");
                            return null;
                        }
                        o oVar = new o(obj, cls2, cls3, cls4, j14, j15, n10, n11, n12, n13, uVar2);
                        if (!O2.a.b(o.class)) {
                            try {
                                o.m = oVar;
                            } catch (Throwable th3) {
                                O2.a.a(th3, o.class);
                            }
                        }
                        if (!O2.a.b(o.class)) {
                            try {
                                return o.m;
                            } catch (Throwable th4) {
                                O2.a.a(th4, o.class);
                            }
                        }
                        return null;
                    }
                    obj = null;
                    if (obj == null) {
                    }
                }
            }
            cls4 = j13;
            obj = null;
            if (obj == null) {
            }
        }
        cls = null;
        Method n122 = x.n(j9, "querySkuDetailsAsync", cls, j14);
        Method n132 = x.n(j9, "queryPurchaseHistoryAsync", String.class, j15);
        if (n2 != null) {
        }
        Log.w(o.b(), "Failed to create Google Play billing library wrapper for in-app purchase auto-logging");
        return null;
    }

    public static u d() {
        Class j9 = x.j("com.android.billingclient.api.SkuDetailsParams");
        Class j10 = x.j("com.android.billingclient.api.SkuDetailsParams$Builder");
        if (j9 == null || j10 == null) {
            return null;
        }
        Method n2 = x.n(j9, "newBuilder", new Class[0]);
        Method n5 = x.n(j10, "setType", String.class);
        Method n9 = x.n(j10, "setSkusList", List.class);
        Method n10 = x.n(j10, "build", new Class[0]);
        if (n2 == null || n5 == null || n9 == null || n10 == null) {
            return null;
        }
        u uVar = new u(j9, j10, n2, n5, n9, n10);
        if (!O2.a.b(u.class)) {
            try {
                u.f411h = uVar;
            } catch (Throwable th) {
                O2.a.a(th, u.class);
            }
        }
        if (O2.a.b(u.class)) {
            return null;
        }
        try {
            return u.f411h;
        } catch (Throwable th2) {
            O2.a.a(th2, u.class);
            return null;
        }
    }

    public static final void e() {
        if (O2.a.b(s.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = q2.s.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);
            SharedPreferences sharedPreferences2 = q2.s.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);
            sharedPreferences.edit().clear().apply();
            sharedPreferences2.edit().clear().apply();
            q2.s.a().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0).edit().clear().apply();
        } catch (Throwable th) {
            O2.a.a(th, s.class);
        }
    }

    public static final void f(ConcurrentHashMap purchaseDetailsMap, ConcurrentHashMap skuDetailsMap, boolean z8, String str, int i9, boolean z9) {
        if (O2.a.b(s.class)) {
            return;
        }
        try {
            kotlin.jvm.internal.k.f(purchaseDetailsMap, "purchaseDetailsMap");
            kotlin.jvm.internal.k.f(skuDetailsMap, "skuDetailsMap");
            h.e.m(i9, "billingClientVersion");
            s sVar = f404a;
            LinkedHashMap b9 = sVar.b(sVar.a(purchaseDetailsMap, z8), skuDetailsMap, str);
            if (O2.a.b(sVar)) {
                return;
            }
            try {
                for (Map.Entry entry : b9.entrySet()) {
                    D2.k.d((String) entry.getKey(), (String) entry.getValue(), z8, i9, z9);
                }
            } catch (Throwable th) {
                O2.a.a(th, sVar);
            }
        } catch (Throwable th2) {
            O2.a.a(th2, s.class);
        }
    }

    public static ConcurrentHashMap g() {
        if (O2.a.b(o.class)) {
            return null;
        }
        try {
            return o.f344o;
        } catch (Throwable th) {
            O2.a.a(th, o.class);
            return null;
        }
    }

    public static ConcurrentHashMap h() {
        if (O2.a.b(o.class)) {
            return null;
        }
        try {
            return o.f346q;
        } catch (Throwable th) {
            O2.a.a(th, o.class);
            return null;
        }
    }

    public static ConcurrentHashMap i() {
        if (O2.a.b(o.class)) {
            return null;
        }
        try {
            return o.f345p;
        } catch (Throwable th) {
            O2.a.a(th, o.class);
            return null;
        }
    }

    public static final void j() {
        if (O2.a.b(s.class)) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = q2.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long max = Math.max(Math.max(sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 0L), sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 0L)), 1736528400000L);
            CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
            SharedPreferences sharedPreferences2 = q2.s.a().getSharedPreferences("com.facebook.internal.iap.PRODUCT_DETAILS", 0);
            if (sharedPreferences2.contains("PURCHASE_DETAILS_SET")) {
                Set<String> stringSet = sharedPreferences2.getStringSet("PURCHASE_DETAILS_SET", new HashSet());
                if (stringSet == null) {
                    stringSet = new HashSet<>();
                }
                copyOnWriteArraySet.addAll(stringSet);
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    try {
                        long parseLong = Long.parseLong((String) P7.h.O((String) it.next(), new String[]{";"}, 2, 2).get(1)) * 1000;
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
            O2.a.a(th, s.class);
        }
    }

    public static final void k() {
        if (O2.a.b(s.class)) {
            return;
        }
        try {
            try {
                q2.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0).edit().putBoolean("APP_HAS_BEEN_LAUNCHED_KEY", true).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            O2.a.a(th, s.class);
        }
    }

    public static final void l() {
        if (O2.a.b(s.class)) {
            return;
        }
        try {
            k();
            try {
                SharedPreferences sharedPreferences = q2.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
                long currentTimeMillis = System.currentTimeMillis();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", currentTimeMillis).apply();
                sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", currentTimeMillis).apply();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            O2.a.a(th, s.class);
        }
    }

    public HashMap a(ConcurrentHashMap purchaseDetailsMap, boolean z8) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(purchaseDetailsMap, "purchaseDetailsMap");
            SharedPreferences sharedPreferences = q2.s.a().getSharedPreferences("com.facebook.internal.iap.IAP_CACHE_GPBLV2V7", 0);
            long j9 = z8 ? sharedPreferences.getLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", 1736528400000L) : sharedPreferences.getLong("TIME_OF_LAST_LOGGED_PURCHASE", 1736528400000L);
            long j10 = 0;
            for (Map.Entry entry : y7.s.H(purchaseDetailsMap).entrySet()) {
                String str = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                try {
                    if (jSONObject.has("purchaseToken") && jSONObject.has("purchaseTime")) {
                        long j11 = jSONObject.getLong("purchaseTime");
                        if (j11 <= j9) {
                            purchaseDetailsMap.remove(str);
                        }
                        j10 = Math.max(j10, j11);
                    }
                } catch (Exception unused) {
                }
            }
            if (j10 >= j9) {
                if (z8) {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_SUBSCRIPTION", j10).apply();
                } else {
                    sharedPreferences.edit().putLong("TIME_OF_LAST_LOGGED_PURCHASE", j10).apply();
                }
            }
            return new HashMap(purchaseDetailsMap);
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public LinkedHashMap b(HashMap purchaseDetailsMap, ConcurrentHashMap skuDetailsMap, String str) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(purchaseDetailsMap, "purchaseDetailsMap");
            kotlin.jvm.internal.k.f(skuDetailsMap, "skuDetailsMap");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : purchaseDetailsMap.entrySet()) {
                String str2 = (String) entry.getKey();
                JSONObject jSONObject = (JSONObject) entry.getValue();
                JSONObject jSONObject2 = (JSONObject) skuDetailsMap.get(str2);
                try {
                    jSONObject.put("packageName", str);
                    if (jSONObject2 != null) {
                        String jSONObject3 = jSONObject.toString();
                        kotlin.jvm.internal.k.e(jSONObject3, "purchaseDetail.toString()");
                        String jSONObject4 = jSONObject2.toString();
                        kotlin.jvm.internal.k.e(jSONObject4, "skuDetail.toString()");
                        linkedHashMap.put(jSONObject3, jSONObject4);
                    }
                } catch (Exception unused) {
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }
}
