package B2;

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
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f398a = new r();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f399b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f400c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final String f401d = q2.s.a().getPackageName();

    /* renamed from: e, reason: collision with root package name */
    public static final SharedPreferences f402e = q2.s.a().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* renamed from: f, reason: collision with root package name */
    public static final SharedPreferences f403f = q2.s.a().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    public static final ArrayList f(Context context, Object obj) {
        if (O2.a.b(r.class)) {
            return null;
        }
        try {
            r rVar = f398a;
            return rVar.a(rVar.e(context, obj, "inapp"));
        } catch (Throwable th) {
            O2.a.a(th, r.class);
            return null;
        }
    }

    public final ArrayList a(ArrayList arrayList) {
        SharedPreferences sharedPreferences = f403f;
        if (O2.a.b(this)) {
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
                    long j9 = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (currentTimeMillis - (j9 / 1000) <= 86400 && !kotlin.jvm.internal.k.a(sharedPreferences.getString(string, StringUtils.EMPTY), string2)) {
                        edit.putString(string, string2);
                        arrayList2.add(str);
                    }
                } catch (JSONException unused) {
                }
            }
            edit.apply();
            return arrayList2;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002d A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:7:0x000a, B:10:0x0013, B:14:0x002d, B:22:0x0027, B:18:0x001d), top: B:6:0x000a, inners: #1, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Class b(Context context, String str) {
        Class<?> loadClass;
        if (O2.a.b(this)) {
            return null;
        }
        HashMap hashMap = f400c;
        try {
            Class cls = (Class) hashMap.get(str);
            if (cls != null) {
                return cls;
            }
            if (!O2.a.b(x.class)) {
                try {
                    loadClass = context.getClassLoader().loadClass(str);
                } catch (ClassNotFoundException unused) {
                } catch (Throwable th) {
                    O2.a.a(th, x.class);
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
            O2.a.a(th2, this);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final Method c(Class cls, String str) {
        Class[] clsArr;
        if (O2.a.b(this)) {
            return null;
        }
        try {
            HashMap hashMap = f399b;
            Method method = (Method) hashMap.get(str);
            if (method != null) {
                return method;
            }
            int hashCode = str.hashCode();
            Class TYPE = Integer.TYPE;
            switch (hashCode) {
                case -1801122596:
                    if (str.equals("getPurchases")) {
                        kotlin.jvm.internal.k.e(TYPE, "TYPE");
                        clsArr = new Class[]{TYPE, String.class, String.class, String.class};
                        break;
                    }
                    clsArr = null;
                    break;
                case -1450694211:
                    if (!str.equals("isBillingSupported")) {
                        clsArr = null;
                        break;
                    } else {
                        kotlin.jvm.internal.k.e(TYPE, "TYPE");
                        clsArr = new Class[]{TYPE, String.class, String.class};
                        break;
                    }
                case -1123215065:
                    if (!str.equals("asInterface")) {
                        clsArr = null;
                        break;
                    } else {
                        clsArr = new Class[]{IBinder.class};
                        break;
                    }
                case -594356707:
                    if (!str.equals("getPurchaseHistory")) {
                        clsArr = null;
                        break;
                    } else {
                        kotlin.jvm.internal.k.e(TYPE, "TYPE");
                        clsArr = new Class[]{TYPE, String.class, String.class, String.class, Bundle.class};
                        break;
                    }
                case -573310373:
                    if (!str.equals("getSkuDetails")) {
                        clsArr = null;
                        break;
                    } else {
                        kotlin.jvm.internal.k.e(TYPE, "TYPE");
                        clsArr = new Class[]{TYPE, String.class, String.class, Bundle.class};
                        break;
                    }
                default:
                    clsArr = null;
                    break;
            }
            Method l = clsArr == null ? x.l(cls, str, null) : x.l(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (l != null) {
                hashMap.put(str, l);
            }
            return l;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final ArrayList d(Context context, Object obj) {
        ArrayList<String> stringArrayList;
        if (O2.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            Context context2 = context;
            Object obj2 = obj;
            if (i(context2, obj2, "inapp")) {
                int i9 = 0;
                boolean z8 = false;
                String str = null;
                while (true) {
                    Object h9 = h(context2, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj2, new Object[]{6, f401d, "inapp", str, new Bundle()});
                    if (h9 != null) {
                        long currentTimeMillis = System.currentTimeMillis() / 1000;
                        Bundle bundle = (Bundle) h9;
                        if (bundle.getInt("RESPONSE_CODE") == 0 && (stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) != null) {
                            Iterator<String> it = stringArrayList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                String next = it.next();
                                if (currentTimeMillis - (new JSONObject(next).getLong("purchaseTime") / 1000) > 1200) {
                                    z8 = true;
                                    break;
                                }
                                arrayList.add(next);
                                i9++;
                            }
                            str = bundle.getString("INAPP_CONTINUATION_TOKEN");
                            if (i9 < 30 || str == null || z8) {
                                break;
                                break;
                            }
                            context2 = context;
                            obj2 = obj;
                        }
                    }
                    str = null;
                    if (i9 < 30) {
                        break;
                    }
                    context2 = context;
                    obj2 = obj;
                }
            }
            return arrayList;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final ArrayList e(Context context, Object obj, String str) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (obj != null && i(context, obj, str)) {
                int i9 = 0;
                String str2 = null;
                while (true) {
                    Context context2 = context;
                    Object obj2 = obj;
                    try {
                        Object h9 = h(context2, "com.android.vending.billing.IInAppBillingService", "getPurchases", obj2, new Object[]{3, f401d, str, str2});
                        if (h9 != null) {
                            Bundle bundle = (Bundle) h9;
                            if (bundle.getInt("RESPONSE_CODE") == 0) {
                                ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                                if (stringArrayList == null) {
                                    break;
                                }
                                i9 += stringArrayList.size();
                                arrayList.addAll(stringArrayList);
                                str2 = bundle.getString("INAPP_CONTINUATION_TOKEN");
                                if (i9 < 30 || str2 == null) {
                                    break;
                                    break;
                                }
                                context = context2;
                                obj = obj2;
                            }
                        }
                        str2 = null;
                        if (i9 < 30) {
                            break;
                        }
                        context = context2;
                        obj = obj2;
                    } catch (Throwable th) {
                        th = th;
                        O2.a.a(th, this);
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
    public final LinkedHashMap g(Context context, ArrayList arrayList, Object obj, boolean z8) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                try {
                    Object h9 = h(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, new Object[]{3, f401d, z8 ? "subs" : "inapp", bundle});
                    if (h9 != null) {
                        Bundle bundle2 = (Bundle) h9;
                        if (bundle2.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                            if (stringArrayList != null && arrayList.size() == stringArrayList.size()) {
                                int size = arrayList.size();
                                for (int i9 = 0; i9 < size; i9++) {
                                    Object obj2 = arrayList.get(i9);
                                    kotlin.jvm.internal.k.e(obj2, "skuList[i]");
                                    String str = stringArrayList.get(i9);
                                    kotlin.jvm.internal.k.e(str, "skuDetailsList[i]");
                                    linkedHashMap.put(obj2, str);
                                }
                            }
                            k(linkedHashMap);
                            return linkedHashMap;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    O2.a.a(th, this);
                    return null;
                }
            }
            return linkedHashMap;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object h(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method c3;
        if (!O2.a.b(this)) {
            try {
                Class b9 = b(context, str);
                if (b9 != null && (c3 = c(b9, str2)) != null) {
                    return x.p(b9, c3, obj, Arrays.copyOf(objArr, objArr.length));
                }
            } catch (Throwable th) {
                O2.a.a(th, this);
                return null;
            }
        }
        return null;
    }

    public final boolean i(Context context, Object obj, String str) {
        if (!O2.a.b(this) && obj != null) {
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                Object h9 = h(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, f401d, str});
                if (h9 != null) {
                    if (((Integer) h9).intValue() == 0) {
                        return true;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                O2.a.a(th, this);
                return false;
            }
        }
        return false;
    }

    public final LinkedHashMap j(ArrayList arrayList) {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String sku = (String) it.next();
                String string = f402e.getString(sku, null);
                if (string != null) {
                    List O5 = P7.h.O(string, new String[]{";"}, 2, 2);
                    if (currentTimeMillis - Long.parseLong((String) O5.get(0)) < 43200) {
                        kotlin.jvm.internal.k.e(sku, "sku");
                        linkedHashMap.put(sku, O5.get(1));
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final void k(LinkedHashMap linkedHashMap) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor edit = f402e.edit();
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                edit.putString((String) entry.getKey(), currentTimeMillis + ';' + ((String) entry.getValue()));
            }
            edit.apply();
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
