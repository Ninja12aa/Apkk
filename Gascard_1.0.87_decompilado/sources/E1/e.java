package E1;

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

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f791a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public static Boolean f792b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f793c;

    /* renamed from: d, reason: collision with root package name */
    public static b f794d;

    /* renamed from: e, reason: collision with root package name */
    public static d f795e;

    /* renamed from: f, reason: collision with root package name */
    public static Intent f796f;

    /* renamed from: g, reason: collision with root package name */
    public static Object f797g;

    /* renamed from: h, reason: collision with root package name */
    public static v f798h;

    public static final void a(Context context, ArrayList arrayList, boolean z3) {
        if (!arrayList.isEmpty()) {
            HashMap hashMap = new HashMap();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    String string = new JSONObject(str).getString("productId");
                    G5.i.e("sku", string);
                    G5.i.e("purchase", str);
                    hashMap.put(string, str);
                    arrayList2.add(string);
                } catch (JSONException e5) {
                    Log.e("E1.e", "Error parsing in-app purchase data.", e5);
                }
            }
            Object obj = f797g;
            q qVar = q.f874a;
            LinkedHashMap linkedHashMap = null;
            if (!R1.a.b(q.class)) {
                try {
                    LinkedHashMap j = qVar.j(arrayList2);
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        String str2 = (String) it2.next();
                        if (!j.containsKey(str2)) {
                            arrayList3.add(str2);
                        }
                    }
                    j.putAll(qVar.g(context, arrayList3, obj, z3));
                    linkedHashMap = j;
                } catch (Throwable th) {
                    R1.a.a(th, q.class);
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                String str5 = (String) hashMap.get(str3);
                if (str5 != null) {
                    G1.k.d(str5, str4, z3, f798h, false);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [E1.b, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v28, types: [E1.d, java.lang.Object] */
    public static final void b(v vVar) {
        boolean z3;
        boolean z4;
        G5.i.f("billingClientVersion", vVar);
        if (f792b == null) {
            if (x.e("com.android.vending.billing.IInAppBillingService$Stub") != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            Boolean valueOf = Boolean.valueOf(z3);
            f792b = valueOf;
            if (!valueOf.equals(Boolean.FALSE)) {
                if (x.e("com.android.billingclient.api.ProxyBillingActivity") != null) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                f793c = Boolean.valueOf(z4);
                q qVar = q.f874a;
                if (!R1.a.b(q.class)) {
                    try {
                        long currentTimeMillis = System.currentTimeMillis() / 1000;
                        SharedPreferences sharedPreferences = q.f878e;
                        long j = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
                        if (j == 0) {
                            sharedPreferences.edit().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
                        } else if (currentTimeMillis - j > 604800) {
                            sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", currentTimeMillis).apply();
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, q.class);
                    }
                }
                Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
                G5.i.e("Intent(\"com.android.vend…ge(\"com.android.vending\")", intent);
                f796f = intent;
                f794d = new Object();
                f795e = new Object();
            }
        }
        if (!G5.i.a(f792b, Boolean.FALSE) && G1.k.c()) {
            f798h = vVar;
            if (f791a.compareAndSet(false, true)) {
                Context a6 = t1.s.a();
                if (a6 instanceof Application) {
                    Application application = (Application) a6;
                    d dVar = f795e;
                    if (dVar != null) {
                        application.registerActivityLifecycleCallbacks(dVar);
                        Intent intent2 = f796f;
                        if (intent2 != null) {
                            b bVar = f794d;
                            if (bVar != null) {
                                a6.bindService(intent2, bVar, 1);
                                return;
                            } else {
                                G5.i.i("serviceConnection");
                                throw null;
                            }
                        }
                        G5.i.i("intent");
                        throw null;
                    }
                    G5.i.i("callbacks");
                    throw null;
                }
            }
        }
    }
}
