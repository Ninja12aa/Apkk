package com.onesignal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import com.onesignal.j4;
import com.onesignal.w3;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
class a5 {

    /* renamed from: i, reason: collision with root package name */
    private static int f24919i = -99;

    /* renamed from: j, reason: collision with root package name */
    private static Class f24920j;

    /* renamed from: a, reason: collision with root package name */
    private ServiceConnection f24921a;

    /* renamed from: b, reason: collision with root package name */
    private Object f24922b;

    /* renamed from: c, reason: collision with root package name */
    private Method f24923c;

    /* renamed from: d, reason: collision with root package name */
    private Method f24924d;

    /* renamed from: e, reason: collision with root package name */
    private Context f24925e;

    /* renamed from: g, reason: collision with root package name */
    private boolean f24927g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f24928h = false;

    /* renamed from: f, reason: collision with root package name */
    private ArrayList f24926f = new ArrayList();

    class a implements ServiceConnection {
        a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                Method q10 = a5.q(Class.forName("com.android.vending.billing.IInAppBillingService$Stub"));
                q10.setAccessible(true);
                a5.this.f24922b = q10.invoke(null, iBinder);
                a5.this.b();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            int unused = a5.f24919i = -99;
            a5.this.f24922b = null;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a5.this.f24928h = true;
            try {
                if (a5.this.f24923c == null) {
                    a5.this.f24923c = a5.r(a5.f24920j);
                    a5.this.f24923c.setAccessible(true);
                }
                Bundle bundle = (Bundle) a5.this.f24923c.invoke(a5.this.f24922b, 3, a5.this.f24925e.getPackageName(), "inapp", null);
                if (bundle.getInt("RESPONSE_CODE") == 0) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_ITEM_LIST");
                    ArrayList<String> stringArrayList2 = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                    for (int i10 = 0; i10 < stringArrayList2.size(); i10++) {
                        String str = stringArrayList2.get(i10);
                        String str2 = stringArrayList.get(i10);
                        String string = new JSONObject(str).getString("purchaseToken");
                        if (!a5.this.f24926f.contains(string) && !arrayList2.contains(string)) {
                            arrayList2.add(string);
                            arrayList.add(str2);
                        }
                    }
                    if (arrayList.size() > 0) {
                        a5.this.t(arrayList, arrayList2);
                    } else if (stringArrayList2.size() == 0) {
                        a5.this.f24927g = false;
                        h4.j("GTPlayerPurchases", "ExistingPurchases", false);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            a5.this.f24928h = false;
        }
    }

    class c extends j4.g {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f24931a;

        c(ArrayList arrayList) {
            this.f24931a = arrayList;
        }

        @Override // com.onesignal.j4.g
        public void b(String str) {
            a5.this.f24926f.addAll(this.f24931a);
            h4.m("GTPlayerPurchases", "purchaseTokens", a5.this.f24926f.toString());
            h4.j("GTPlayerPurchases", "ExistingPurchases", true);
            a5.this.f24927g = false;
            a5.this.f24928h = false;
        }
    }

    a5(Context context) {
        this.f24927g = true;
        this.f24925e = context;
        try {
            JSONArray jSONArray = new JSONArray(h4.f("GTPlayerPurchases", "purchaseTokens", "[]"));
            for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                this.f24926f.add(jSONArray.get(i10).toString());
            }
            boolean z10 = jSONArray.length() == 0;
            this.f24927g = z10;
            if (z10) {
                this.f24927g = h4.b("GTPlayerPurchases", "ExistingPurchases", true);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        u();
    }

    static boolean a(Context context) {
        if (f24919i == -99) {
            f24919i = context.checkCallingOrSelfPermission("com.android.vending.BILLING");
        }
        try {
            if (f24919i == 0) {
                f24920j = Class.forName("com.android.vending.billing.IInAppBillingService");
            }
            return f24919i == 0;
        } catch (Throwable unused) {
            f24919i = 0;
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b() {
        if (this.f24928h) {
            return;
        }
        new Thread(new b()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Method q(Class cls) {
        for (Method method : cls.getMethods()) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 1 && parameterTypes[0] == IBinder.class) {
                return method;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Method r(Class cls) {
        for (Method method : cls.getMethods()) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 4 && parameterTypes[0] == Integer.TYPE && parameterTypes[1] == String.class && parameterTypes[2] == String.class && parameterTypes[3] == String.class) {
                return method;
            }
        }
        return null;
    }

    private static Method s(Class cls) {
        for (Method method : cls.getMethods()) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Class<?> returnType = method.getReturnType();
            if (parameterTypes.length == 4 && parameterTypes[0] == Integer.TYPE && parameterTypes[1] == String.class && parameterTypes[2] == String.class && parameterTypes[3] == Bundle.class && returnType == Bundle.class) {
                return method;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void t(ArrayList arrayList, ArrayList arrayList2) {
        try {
            if (this.f24924d == null) {
                Method s10 = s(f24920j);
                this.f24924d = s10;
                s10.setAccessible(true);
            }
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
            Bundle bundle2 = (Bundle) this.f24924d.invoke(this.f24922b, 3, this.f24925e.getPackageName(), "inapp", bundle);
            if (bundle2.getInt("RESPONSE_CODE") == 0) {
                ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                HashMap hashMap = new HashMap();
                Iterator<String> it = stringArrayList.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject = new JSONObject(it.next());
                    String string = jSONObject.getString("productId");
                    BigDecimal divide = new BigDecimal(jSONObject.getString("price_amount_micros")).divide(new BigDecimal(1000000));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("sku", string);
                    jSONObject2.put("iso", jSONObject.getString("price_currency_code"));
                    jSONObject2.put("amount", divide.toString());
                    hashMap.put(string, jSONObject2);
                }
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    String str = (String) it2.next();
                    if (hashMap.containsKey(str)) {
                        jSONArray.put(hashMap.get(str));
                    }
                }
                if (jSONArray.length() > 0) {
                    w3.B1(jSONArray, this.f24927g, new c(arrayList2));
                }
            }
        } catch (Throwable th) {
            w3.b(w3.w.WARN, "Failed to track IAP purchases", th);
        }
    }

    void u() {
        if (this.f24921a != null) {
            if (this.f24922b != null) {
                b();
            }
        } else {
            this.f24921a = new a();
            Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
            intent.setPackage("com.android.vending");
            this.f24925e.bindService(intent, this.f24921a, 1);
        }
    }
}
