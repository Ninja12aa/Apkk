package M1;

import B.AbstractC0025m0;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Looper;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import t5.AbstractC1728g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: M1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0138j {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f2077a = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2078b = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TryCatch #8 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0113, B:43:0x0132, B:45:0x0138, B:47:0x0144, B:49:0x0148, B:51:0x0151, B:87:0x011d, B:89:0x012a, B:91:0x01b4, B:92:0x01bb), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0138 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TryCatch #8 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0113, B:43:0x0132, B:45:0x0138, B:47:0x0144, B:49:0x0148, B:51:0x0151, B:87:0x011d, B:89:0x012a, B:91:0x01b4, B:92:0x01bb), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0144 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TryCatch #8 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0113, B:43:0x0132, B:45:0x0138, B:47:0x0144, B:49:0x0148, B:51:0x0151, B:87:0x011d, B:89:0x012a, B:91:0x01b4, B:92:0x01bb), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0148 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TryCatch #8 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0113, B:43:0x0132, B:45:0x0138, B:47:0x0144, B:49:0x0148, B:51:0x0151, B:87:0x011d, B:89:0x012a, B:91:0x01b4, B:92:0x01bb), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0151 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TRY_LEAVE, TryCatch #8 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0113, B:43:0x0132, B:45:0x0138, B:47:0x0144, B:49:0x0148, B:51:0x0151, B:87:0x011d, B:89:0x012a, B:91:0x01b4, B:92:0x01bb), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b4 A[Catch: all -> 0x00e3, Exception -> 0x00e7, TRY_ENTER, TryCatch #8 {Exception -> 0x00e7, all -> 0x00e3, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ec, B:39:0x0106, B:41:0x0113, B:43:0x0132, B:45:0x0138, B:47:0x0144, B:49:0x0148, B:51:0x0151, B:87:0x011d, B:89:0x012a, B:91:0x01b4, B:92:0x01bb), top: B:29:0x00c2 }] */
    /* JADX WARN: Type inference failed for: r15v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, M1.c] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [M1.c] */
    /* JADX WARN: Type inference failed for: r8v10, types: [java.lang.Object, M1.c] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0131c a(Context context) {
        ?? r8;
        Exception exc;
        Cursor cursor;
        Throwable th;
        Uri uri;
        Uri parse;
        PackageManager packageManager;
        String str;
        Method r6;
        Object t6;
        boolean z3;
        Cursor cursor2 = null;
        try {
        } catch (Exception unused) {
            t1.s sVar = t1.s.f12996a;
        }
        try {
            if (i(context) && (r6 = T.r("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) != null && (t6 = T.t(null, r6, context)) != null) {
                Method q6 = T.q(t6.getClass(), "getId", new Class[0]);
                Method q7 = T.q(t6.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                if (q6 != null && q7 != null) {
                    ?? obj = new Object();
                    obj.f2051a = (String) T.t(t6, q6, new Object[0]);
                    Boolean bool = (Boolean) T.t(t6, q7, new Object[0]);
                    if (bool != null) {
                        z3 = bool.booleanValue();
                    } else {
                        z3 = false;
                    }
                    obj.f2055e = z3;
                    r8 = obj;
                    if (r8 == 0) {
                        if (i(context)) {
                            ServiceConnectionC0130b serviceConnectionC0130b = new ServiceConnectionC0130b();
                            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                            intent.setPackage("com.google.android.gms");
                            if (context.bindService(intent, serviceConnectionC0130b, 1)) {
                                try {
                                    try {
                                        C0129a c0129a = new C0129a(serviceConnectionC0130b.a());
                                        ?? obj2 = new Object();
                                        obj2.f2051a = c0129a.c();
                                        obj2.f2055e = c0129a.f();
                                        context.unbindService(serviceConnectionC0130b);
                                        r8 = obj2;
                                    } catch (Exception unused2) {
                                        t1.s sVar2 = t1.s.f12996a;
                                        context.unbindService(serviceConnectionC0130b);
                                    }
                                    if (r8 == 0) {
                                        r8 = new Object();
                                    }
                                } catch (Throwable th2) {
                                    context.unbindService(serviceConnectionC0130b);
                                    throw th2;
                                }
                            }
                        }
                        r8 = 0;
                        if (r8 == 0) {
                        }
                    }
                    if (G5.i.a(Looper.myLooper(), Looper.getMainLooper())) {
                        C0131c c0131c = C0131c.f2050f;
                        if (c0131c != null && System.currentTimeMillis() - c0131c.f2052b < 3600000) {
                            return c0131c;
                        }
                        String[] strArr = {"aid", "androidid", "limit_tracking"};
                        ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                        ProviderInfo resolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                        if (resolveContentProvider != null) {
                            String str2 = resolveContentProvider.packageName;
                            G5.i.e("contentProviderInfo.packageName", str2);
                            if (AbstractC0143o.a(context, str2)) {
                                parse = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                                uri = parse;
                                packageManager = context.getPackageManager();
                                if (packageManager != null) {
                                    str = packageManager.getInstallerPackageName(context.getPackageName());
                                } else {
                                    str = null;
                                }
                                if (str != null) {
                                    r8.f2054d = str;
                                }
                                if (uri == null) {
                                    r8.f2052b = System.currentTimeMillis();
                                    C0131c.f2050f = r8;
                                } else {
                                    Cursor query = context.getContentResolver().query(uri, strArr, null, null, null);
                                    if (query != null) {
                                        try {
                                            if (query.moveToFirst()) {
                                                int columnIndex = query.getColumnIndex("aid");
                                                int columnIndex2 = query.getColumnIndex("androidid");
                                                int columnIndex3 = query.getColumnIndex("limit_tracking");
                                                r8.f2053c = query.getString(columnIndex);
                                                if (columnIndex2 > 0 && columnIndex3 > 0 && r8.a() == null) {
                                                    r8.f2051a = query.getString(columnIndex2);
                                                    r8.f2055e = Boolean.parseBoolean(query.getString(columnIndex3));
                                                }
                                                query.close();
                                                r8.f2052b = System.currentTimeMillis();
                                                C0131c.f2050f = r8;
                                                return r8;
                                            }
                                        } catch (Exception e5) {
                                            cursor = query;
                                            exc = e5;
                                            try {
                                                exc.toString();
                                                t1.s sVar3 = t1.s.f12996a;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                return null;
                                            } catch (Throwable th3) {
                                                th = th3;
                                                cursor2 = cursor;
                                                if (cursor2 == null) {
                                                    cursor2.close();
                                                    throw th;
                                                }
                                                throw th;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            cursor2 = query;
                                            th = th;
                                            if (cursor2 == null) {
                                            }
                                        }
                                    }
                                    r8.f2052b = System.currentTimeMillis();
                                    C0131c.f2050f = r8;
                                    if (query != null) {
                                        query.close();
                                    }
                                }
                                return r8;
                            }
                        }
                        if (resolveContentProvider2 != null) {
                            String str3 = resolveContentProvider2.packageName;
                            G5.i.e("wakizashiProviderInfo.packageName", str3);
                            if (AbstractC0143o.a(context, str3)) {
                                parse = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                                uri = parse;
                                packageManager = context.getPackageManager();
                                if (packageManager != null) {
                                }
                                if (str != null) {
                                }
                                if (uri == null) {
                                }
                                return r8;
                            }
                        }
                        uri = null;
                        packageManager = context.getPackageManager();
                        if (packageManager != null) {
                        }
                        if (str != null) {
                        }
                        if (uri == null) {
                        }
                        return r8;
                    }
                    throw new t1.n("getAttributionIdentifiers cannot be called on the main thread.");
                }
            }
            if (G5.i.a(Looper.myLooper(), Looper.getMainLooper())) {
            }
        } catch (Exception e6) {
            exc = e6;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
        r8 = 0;
        if (r8 == 0) {
        }
    }

    public static final String b() {
        if (!R1.a.b(AbstractC0138j.class)) {
            try {
                Context a6 = t1.s.a();
                List<ResolveInfo> queryIntentServices = a6.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                G5.i.e("context.packageManager.q…ervices(serviceIntent, 0)", queryIntentServices);
                String[] strArr = f2077a;
                HashSet hashSet = new HashSet(t5.s.c(3));
                AbstractC1728g.i(strArr, hashSet);
                Iterator<ResolveInfo> it = queryIntentServices.iterator();
                while (it.hasNext()) {
                    ServiceInfo serviceInfo = it.next().serviceInfo;
                    if (serviceInfo != null && hashSet.contains(serviceInfo.packageName)) {
                        return serviceInfo.packageName;
                    }
                }
            } catch (Throwable th) {
                R1.a.a(th, AbstractC0138j.class);
                return null;
            }
        }
        return null;
    }

    public static final String c() {
        if (R1.a.b(AbstractC0138j.class)) {
            return null;
        }
        try {
            return "fbconnect://cct." + t1.s.a().getPackageName();
        } catch (Throwable th) {
            R1.a.a(th, AbstractC0138j.class);
            return null;
        }
    }

    public static final String d() {
        return String.format("m.%s", Arrays.copyOf(new Object[]{t1.s.f13011q}, 1));
    }

    public static final String e() {
        return String.format("m.%s", Arrays.copyOf(new Object[]{t1.s.f13010p}, 1));
    }

    public static void f(Context context) {
        G5.i.f("context", context);
        if (C0132d.a() != null) {
            C0132d.a();
            return;
        }
        C0132d c0132d = new C0132d(context);
        if (!R1.a.b(C0132d.class)) {
            try {
                if (!R1.a.b(c0132d)) {
                    try {
                        G0.c a6 = G0.c.a(c0132d.f2058b);
                        G5.i.e("getInstance(applicationContext)", a6);
                        a6.b(c0132d, new IntentFilter("com.parse.bolts.measurement_event"));
                    } catch (Throwable th) {
                        R1.a.a(th, c0132d);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, C0132d.class);
            }
        }
        if (!R1.a.b(C0132d.class)) {
            try {
                C0132d.f2056c = c0132d;
            } catch (Throwable th3) {
                R1.a.a(th3, C0132d.class);
            }
        }
        C0132d.a();
    }

    public static final String g(String str) {
        if (R1.a.b(AbstractC0138j.class)) {
            return null;
        }
        try {
            G5.i.f("developerDefinedRedirectURI", str);
            if (h(t1.s.a(), str)) {
                return str;
            }
            if (h(t1.s.a(), c())) {
                return c();
            }
            return "";
        } catch (Throwable th) {
            R1.a.a(th, AbstractC0138j.class);
            return null;
        }
    }

    public static final boolean h(Context context, String str) {
        List<ResolveInfo> list;
        G5.i.f("redirectURI", str);
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse(str));
            list = packageManager.queryIntentActivities(intent, 64);
        } else {
            list = null;
        }
        if (list != null) {
            Iterator<ResolveInfo> it = list.iterator();
            boolean z3 = false;
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (G5.i.a(activityInfo.name, "com.facebook.CustomTabActivity") && G5.i.a(activityInfo.packageName, context.getPackageName())) {
                    z3 = true;
                }
            }
            return z3;
        }
        return false;
    }

    public static boolean i(Context context) {
        Method r6 = T.r("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (r6 != null) {
            Object t6 = T.t(null, r6, context);
            if ((t6 instanceof Integer) && t6.equals(0)) {
                return true;
            }
        }
        return false;
    }

    public static final void j(String str, String str2) {
        G5.i.f("arg", str);
        if (str.length() > 0) {
        } else {
            throw new IllegalArgumentException(AbstractC0025m0.D("Argument '", str2, "' cannot be empty").toString());
        }
    }

    public static final void k(t1.C c6) {
        G5.i.f("container", c6);
        Iterator it = c6.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("Container 'requests' cannot contain null values");
            }
        }
        if (!c6.isEmpty()) {
        } else {
            throw new IllegalArgumentException("Container 'requests' cannot be empty".toString());
        }
    }

    public static final void l(String str, String str2) {
        if (str != null && str.length() > 0) {
        } else {
            throw new IllegalArgumentException(AbstractC0025m0.D("Argument '", str2, "' cannot be null or empty").toString());
        }
    }

    public static final void m() {
        if (t1.s.f13009o.get()) {
        } else {
            throw new t1.n("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }
}
