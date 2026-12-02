package E1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f874a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f875b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f876c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final String f877d = t1.s.a().getPackageName();

    /* renamed from: e, reason: collision with root package name */
    public static final SharedPreferences f878e = t1.s.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final SharedPreferences f879f = t1.s.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    public static final ArrayList f(Context context, Object obj) {
        if (R1.a.b(q.class)) {
            return null;
        }
        try {
            q qVar = f874a;
            return qVar.a(qVar.e(context, obj, "inapp"));
        } catch (Throwable th) {
            R1.a.a(th, q.class);
            return null;
        }
    }

    public final ArrayList a(ArrayList arrayList) {
        SharedPreferences sharedPreferences = f879f;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            SharedPreferences.Editor edit = sharedPreferences.edit();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString("productId");
                    long j = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (currentTimeMillis - (j / 1000) <= 86400 && !G5.i.a(sharedPreferences.getString(string, ""), string2)) {
                        edit.putString(string, string2);
                        arrayList2.add(str);
                    }
                } catch (JSONException unused) {
                }
            }
            edit.apply();
            return arrayList2;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:6:0x000a, B:9:0x0013, B:13:0x002d, B:21:0x0027, B:17:0x001d), top: B:5:0x000a, inners: #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class b(Context context, String str) {
        Class<?> loadClass;
        HashMap hashMap = f876c;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            Class cls = (Class) hashMap.get(str);
            if (cls != null) {
                return cls;
            }
            if (!R1.a.b(x.class)) {
                try {
                    loadClass = context.getClassLoader().loadClass(str);
                } catch (ClassNotFoundException unused) {
                } catch (Throwable th) {
                    R1.a.a(th, x.class);
                }
                if (loadClass != null) {
                    hashMap.put(str, loadClass);
                }
                return loadClass;
            }
            loadClass = null;
            if (loadClass != null) {
            }
            return loadClass;
        } catch (Throwable th2) {
            R1.a.a(th2, this);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Method c(Class cls, String str) {
        Class[] clsArr;
        Method f2;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            HashMap hashMap = f875b;
            Method method = (Method) hashMap.get(str);
            if (method != null) {
                return method;
            }
            int hashCode = str.hashCode();
            Class cls2 = Integer.TYPE;
            switch (hashCode) {
                case -1801122596:
                    if (str.equals("getPurchases")) {
                        G5.i.e("TYPE", cls2);
                        clsArr = new Class[]{cls2, String.class, String.class, String.class};
                        break;
                    }
                    clsArr = null;
                    break;
                case -1450694211:
                    if (str.equals("isBillingSupported")) {
                        G5.i.e("TYPE", cls2);
                        clsArr = new Class[]{cls2, String.class, String.class};
                        break;
                    } else {
                        clsArr = null;
                        break;
                    }
                case -1123215065:
                    if (str.equals("asInterface")) {
                        clsArr = new Class[]{IBinder.class};
                        break;
                    } else {
                        clsArr = null;
                        break;
                    }
                case -594356707:
                    if (str.equals("getPurchaseHistory")) {
                        G5.i.e("TYPE", cls2);
                        clsArr = new Class[]{cls2, String.class, String.class, String.class, Bundle.class};
                        break;
                    } else {
                        clsArr = null;
                        break;
                    }
                case -573310373:
                    if (str.equals("getSkuDetails")) {
                        G5.i.e("TYPE", cls2);
                        clsArr = new Class[]{cls2, String.class, String.class, Bundle.class};
                        break;
                    } else {
                        clsArr = null;
                        break;
                    }
                default:
                    clsArr = null;
                    break;
            }
            if (clsArr == null) {
                f2 = x.f(cls, str, null);
            } else {
                f2 = x.f(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            }
            if (f2 != null) {
                hashMap.put(str, f2);
            }
            return f2;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final ArrayList d(Context context, Object obj) {
        ArrayList<String> stringArrayList;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Context context2 = context;
            Object obj2 = obj;
            if (i(context2, obj2, "inapp")) {
                int i6 = 0;
                boolean z3 = false;
                String str = null;
                while (true) {
                    Object h6 = h(context2, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj2, new Object[]{6, f877d, "inapp", str, new Bundle()});
                    if (h6 != null) {
                        long currentTimeMillis = System.currentTimeMillis() / 1000;
                        Bundle bundle = (Bundle) h6;
                        if (bundle.getInt("RESPONSE_CODE") == 0 && (stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) != null) {
                            Iterator<String> it = stringArrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (currentTimeMillis - (new JSONObject(next).getLong("purchaseTime") / 1000) > 1200) {
                                    z3 = true;
                                    break;
                                }
                                arrayList.add(next);
                                i6++;
                            }
                            str = bundle.getString("INAPP_CONTINUATION_TOKEN");
                            if (i6 < 30 || str == null || z3) {
                                break;
                                break;
                            }
                            context2 = context;
                            obj2 = obj;
                        }
                    }
                    str = null;
                    if (i6 < 30) {
                        break;
                    }
                    context2 = context;
                    obj2 = obj;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final ArrayList e(Context context, Object obj, String str) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (obj != null && i(context, obj, str)) {
                int i6 = 0;
                String str2 = null;
                while (true) {
                    Context context2 = context;
                    Object obj2 = obj;
                    try {
                        Object h6 = h(context2, "com.android.vending.billing.IInAppBillingService", "getPurchases", obj2, new Object[]{3, f877d, str, str2});
                        if (h6 != null) {
                            Bundle bundle = (Bundle) h6;
                            if (bundle.getInt("RESPONSE_CODE") == 0) {
                                ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                if (stringArrayList == null) {
                                    break;
                                }
                                i6 += stringArrayList.size();
                                arrayList.addAll(stringArrayList);
                                str2 = bundle.getString("INAPP_CONTINUATION_TOKEN");
                                if (i6 < 30 || str2 == null) {
                                    break;
                                    break;
                                }
                                context = context2;
                                obj = obj2;
                            }
                        }
                        str2 = null;
                        if (i6 < 30) {
                            break;
                        }
                        context = context2;
                        obj = obj2;
                    } catch (Throwable th) {
                        th = th;
                        R1.a.a(th, this);
                        return null;
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final LinkedHashMap g(Context context, ArrayList arrayList, Object obj, boolean z3) {
        String str;
        if (R1.a.b(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                String str2 = f877d;
                if (z3) {
                    str = "subs";
                } else {
                    str = "inapp";
                }
                try {
                    Object h6 = h(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, new Object[]{3, str2, str, bundle});
                    if (h6 != null) {
                        Bundle bundle2 = (Bundle) h6;
                        if (bundle2.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                            if (stringArrayList != null && arrayList.size() == stringArrayList.size()) {
                                int size = arrayList.size();
                                for (int i6 = 0; i6 < size; i6++) {
                                    Object obj2 = arrayList.get(i6);
                                    G5.i.e("skuList[i]", obj2);
                                    String str3 = stringArrayList.get(i6);
                                    G5.i.e("skuDetailsList[i]", str3);
                                    linkedHashMap.put(obj2, str3);
                                }
                            }
                            k(linkedHashMap);
                            return linkedHashMap;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    R1.a.a(th, this);
                    return null;
                }
            }
            return linkedHashMap;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object h(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method c6;
        if (!R1.a.b(this)) {
            try {
                Class b6 = b(context, str);
                if (b6 != null && (c6 = c(b6, str2)) != null) {
                    return x.i(b6, c6, obj, Arrays.copyOf(objArr, objArr.length));
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final boolean i(Context context, Object obj, String str) {
        if (!R1.a.b(this) && obj != null) {
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                Object h6 = h(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, f877d, str});
                if (h6 != null) {
                    if (((Integer) h6).intValue() == 0) {
                        return true;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                R1.a.a(th, this);
                return false;
            }
        }
        return false;
    }

    public final LinkedHashMap j(ArrayList arrayList) {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                String string = f878e.getString(str, null);
                if (string != null) {
                    List q6 = O5.h.q(string, new String[]{";"}, 2, 2);
                    if (currentTimeMillis - Long.parseLong((String) q6.get(0)) < 43200) {
                        G5.i.e("sku", str);
                        linkedHashMap.put(str, q6.get(1));
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final void k(LinkedHashMap linkedHashMap) {
        if (R1.a.b(this)) {
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor edit = f878e.edit();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                edit.putString((String) entry.getKey(), currentTimeMillis + ';' + ((String) entry.getValue()));
            }
            edit.apply();
        } catch (Throwable th) {
            R1.a.a(th, this);
        }
    }
}
