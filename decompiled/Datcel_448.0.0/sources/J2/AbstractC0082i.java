package J2;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Looper;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.apache.tika.utils.StringUtils;

/* renamed from: J2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0082i {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f3558a = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f3559b = 0;

    public static EnumC0090q a(int i9) {
        for (EnumC0090q enumC0090q : EnumC0090q.values()) {
            if (enumC0090q.f3612a == i9) {
                return enumC0090q;
            }
        }
        return EnumC0090q.Unknown;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d0 A[Catch: all -> 0x00e6, Exception -> 0x00ea, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ed, B:39:0x0107, B:41:0x0114, B:43:0x0133, B:45:0x0139, B:47:0x0145, B:49:0x0149, B:51:0x0153, B:87:0x011e, B:89:0x012b, B:91:0x01b8, B:92:0x01bf), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0139 A[Catch: all -> 0x00e6, Exception -> 0x00ea, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ed, B:39:0x0107, B:41:0x0114, B:43:0x0133, B:45:0x0139, B:47:0x0145, B:49:0x0149, B:51:0x0153, B:87:0x011e, B:89:0x012b, B:91:0x01b8, B:92:0x01bf), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0145 A[Catch: all -> 0x00e6, Exception -> 0x00ea, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ed, B:39:0x0107, B:41:0x0114, B:43:0x0133, B:45:0x0139, B:47:0x0145, B:49:0x0149, B:51:0x0153, B:87:0x011e, B:89:0x012b, B:91:0x01b8, B:92:0x01bf), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0149 A[Catch: all -> 0x00e6, Exception -> 0x00ea, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ed, B:39:0x0107, B:41:0x0114, B:43:0x0133, B:45:0x0139, B:47:0x0145, B:49:0x0149, B:51:0x0153, B:87:0x011e, B:89:0x012b, B:91:0x01b8, B:92:0x01bf), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0153 A[Catch: all -> 0x00e6, Exception -> 0x00ea, TRY_LEAVE, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ed, B:39:0x0107, B:41:0x0114, B:43:0x0133, B:45:0x0139, B:47:0x0145, B:49:0x0149, B:51:0x0153, B:87:0x011e, B:89:0x012b, B:91:0x01b8, B:92:0x01bf), top: B:29:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b8 A[Catch: all -> 0x00e6, Exception -> 0x00ea, TRY_ENTER, TryCatch #8 {Exception -> 0x00ea, all -> 0x00e6, blocks: (B:30:0x00c2, B:32:0x00d0, B:34:0x00d4, B:37:0x00ed, B:39:0x0107, B:41:0x0114, B:43:0x0133, B:45:0x0139, B:47:0x0145, B:49:0x0149, B:51:0x0153, B:87:0x011e, B:89:0x012b, B:91:0x01b8, B:92:0x01bf), top: B:29:0x00c2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0076c b(Context context) {
        C0076c c0076c;
        Exception exc;
        Cursor cursor;
        Throwable th;
        Uri uri;
        Uri parse;
        String installerPackageName;
        Method u6;
        Object x8;
        Cursor cursor2 = null;
        try {
        } catch (Exception unused) {
            q2.s sVar = q2.s.f15565a;
        }
        try {
            if (g(context) && (u6 = N.u("com.google.android.gms.ads.identifier.AdvertisingIdClient", "getAdvertisingIdInfo", Context.class)) != null && (x8 = N.x(null, u6, context)) != null) {
                Method t5 = N.t(x8.getClass(), "getId", new Class[0]);
                Method t6 = N.t(x8.getClass(), "isLimitAdTrackingEnabled", new Class[0]);
                if (t5 != null && t6 != null) {
                    c0076c = new C0076c();
                    c0076c.f3545a = (String) N.x(x8, t5, new Object[0]);
                    Boolean bool = (Boolean) N.x(x8, t6, new Object[0]);
                    c0076c.f3549e = bool != null ? bool.booleanValue() : false;
                    if (c0076c == null) {
                        if (g(context)) {
                            ServiceConnectionC0075b serviceConnectionC0075b = new ServiceConnectionC0075b();
                            Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                            intent.setPackage("com.google.android.gms");
                            if (context.bindService(intent, serviceConnectionC0075b, 1)) {
                                try {
                                    try {
                                        C0074a c0074a = new C0074a(serviceConnectionC0075b.a());
                                        C0076c c0076c2 = new C0076c();
                                        c0076c2.f3545a = c0074a.d();
                                        c0076c2.f3549e = c0074a.e();
                                        context.unbindService(serviceConnectionC0075b);
                                        c0076c = c0076c2;
                                    } catch (Exception unused2) {
                                        q2.s sVar2 = q2.s.f15565a;
                                        context.unbindService(serviceConnectionC0075b);
                                    }
                                    if (c0076c == null) {
                                        c0076c = new C0076c();
                                    }
                                } catch (Throwable th2) {
                                    context.unbindService(serviceConnectionC0075b);
                                    throw th2;
                                }
                            }
                        }
                        c0076c = null;
                        if (c0076c == null) {
                        }
                    }
                    if (!kotlin.jvm.internal.k.a(Looper.myLooper(), Looper.getMainLooper())) {
                        throw new q2.m("getAttributionIdentifiers cannot be called on the main thread.");
                    }
                    C0076c c0076c3 = C0076c.f3544f;
                    if (c0076c3 != null && System.currentTimeMillis() - c0076c3.f3546b < 3600000) {
                        return c0076c3;
                    }
                    String[] strArr = {"aid", "androidid", "limit_tracking"};
                    ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider("com.facebook.katana.provider.AttributionIdProvider", 0);
                    ProviderInfo resolveContentProvider2 = context.getPackageManager().resolveContentProvider("com.facebook.wakizashi.provider.AttributionIdProvider", 0);
                    if (resolveContentProvider != null) {
                        String str = resolveContentProvider.packageName;
                        kotlin.jvm.internal.k.e(str, "contentProviderInfo.packageName");
                        if (AbstractC0087n.a(context, str)) {
                            parse = Uri.parse("content://com.facebook.katana.provider.AttributionIdProvider");
                            uri = parse;
                            PackageManager packageManager = context.getPackageManager();
                            installerPackageName = packageManager != null ? packageManager.getInstallerPackageName(context.getPackageName()) : null;
                            if (installerPackageName != null) {
                                c0076c.f3548d = installerPackageName;
                            }
                            if (uri == null) {
                                c0076c.f3546b = System.currentTimeMillis();
                                C0076c.f3544f = c0076c;
                            } else {
                                Cursor query = context.getContentResolver().query(uri, strArr, null, null, null);
                                if (query != null) {
                                    try {
                                        if (query.moveToFirst()) {
                                            int columnIndex = query.getColumnIndex("aid");
                                            int columnIndex2 = query.getColumnIndex("androidid");
                                            int columnIndex3 = query.getColumnIndex("limit_tracking");
                                            c0076c.f3547c = query.getString(columnIndex);
                                            if (columnIndex2 > 0 && columnIndex3 > 0 && c0076c.a() == null) {
                                                c0076c.f3545a = query.getString(columnIndex2);
                                                c0076c.f3549e = Boolean.parseBoolean(query.getString(columnIndex3));
                                            }
                                            query.close();
                                            c0076c.f3546b = System.currentTimeMillis();
                                            C0076c.f3544f = c0076c;
                                        }
                                    } catch (Exception e9) {
                                        cursor = query;
                                        exc = e9;
                                        try {
                                            exc.toString();
                                            q2.s sVar3 = q2.s.f15565a;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            return null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            cursor2 = cursor;
                                            if (cursor2 != null) {
                                                throw th;
                                            }
                                            cursor2.close();
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        cursor2 = query;
                                        th = th;
                                        if (cursor2 != null) {
                                        }
                                    }
                                }
                                c0076c.f3546b = System.currentTimeMillis();
                                C0076c.f3544f = c0076c;
                                if (query != null) {
                                    query.close();
                                }
                            }
                            return c0076c;
                        }
                    }
                    if (resolveContentProvider2 != null) {
                        String str2 = resolveContentProvider2.packageName;
                        kotlin.jvm.internal.k.e(str2, "wakizashiProviderInfo.packageName");
                        if (AbstractC0087n.a(context, str2)) {
                            parse = Uri.parse("content://com.facebook.wakizashi.provider.AttributionIdProvider");
                            uri = parse;
                            PackageManager packageManager2 = context.getPackageManager();
                            if (packageManager2 != null) {
                            }
                            if (installerPackageName != null) {
                            }
                            if (uri == null) {
                            }
                            return c0076c;
                        }
                    }
                    uri = null;
                    PackageManager packageManager22 = context.getPackageManager();
                    if (packageManager22 != null) {
                    }
                    if (installerPackageName != null) {
                    }
                    if (uri == null) {
                    }
                    return c0076c;
                }
            }
            if (!kotlin.jvm.internal.k.a(Looper.myLooper(), Looper.getMainLooper())) {
            }
        } catch (Exception e10) {
            exc = e10;
            cursor = null;
        } catch (Throwable th5) {
            th = th5;
        }
        c0076c = null;
        if (c0076c == null) {
        }
    }

    public static final String c() {
        if (!O2.a.b(AbstractC0082i.class)) {
            try {
                Context a2 = q2.s.a();
                List<ResolveInfo> queryIntentServices = a2.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                kotlin.jvm.internal.k.e(queryIntentServices, "context.packageManager.q…ervices(serviceIntent, 0)");
                String[] strArr = f3558a;
                HashSet hashSet = new HashSet(y7.s.D(3));
                y7.f.H(strArr, hashSet);
                Iterator<ResolveInfo> it = queryIntentServices.iterator();
                while (it.hasNext()) {
                    ServiceInfo serviceInfo = it.next().serviceInfo;
                    if (serviceInfo != null && hashSet.contains(serviceInfo.packageName)) {
                        return serviceInfo.packageName;
                    }
                }
            } catch (Throwable th) {
                O2.a.a(th, AbstractC0082i.class);
                return null;
            }
        }
        return null;
    }

    public static final String d() {
        if (O2.a.b(AbstractC0082i.class)) {
            return null;
        }
        try {
            return "fbconnect://cct." + q2.s.a().getPackageName();
        } catch (Throwable th) {
            O2.a.a(th, AbstractC0082i.class);
            return null;
        }
    }

    public static final String e(String developerDefinedRedirectURI) {
        if (O2.a.b(AbstractC0082i.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.k.f(developerDefinedRedirectURI, "developerDefinedRedirectURI");
            return f(q2.s.a(), developerDefinedRedirectURI) ? developerDefinedRedirectURI : f(q2.s.a(), d()) ? d() : StringUtils.EMPTY;
        } catch (Throwable th) {
            O2.a.a(th, AbstractC0082i.class);
            return null;
        }
    }

    public static final boolean f(Context context, String redirectURI) {
        List<ResolveInfo> list;
        kotlin.jvm.internal.k.f(redirectURI, "redirectURI");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse(redirectURI));
            list = packageManager.queryIntentActivities(intent, 64);
        } else {
            list = null;
        }
        if (list != null) {
            Iterator<ResolveInfo> it = list.iterator();
            boolean z8 = false;
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (kotlin.jvm.internal.k.a(activityInfo.name, "com.facebook.CustomTabActivity") && kotlin.jvm.internal.k.a(activityInfo.packageName, context.getPackageName())) {
                    z8 = true;
                }
            }
            return z8;
        }
        return false;
    }

    public static boolean g(Context context) {
        Method u6 = N.u("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (u6 != null) {
            Object x8 = N.x(null, u6, context);
            if ((x8 instanceof Integer) && kotlin.jvm.internal.k.a(x8, 0)) {
                return true;
            }
        }
        return false;
    }

    public static final void h(String arg, String str) {
        kotlin.jvm.internal.k.f(arg, "arg");
        if (arg.length() <= 0) {
            throw new IllegalArgumentException(B2.v.k("Argument '", str, "' cannot be empty").toString());
        }
    }

    public static final void i(q2.B container) {
        kotlin.jvm.internal.k.f(container, "container");
        Iterator it = container.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("Container 'requests' cannot contain null values");
            }
        }
        if (container.isEmpty()) {
            throw new IllegalArgumentException("Container 'requests' cannot be empty".toString());
        }
    }

    public static final void j(String str, String str2) {
        if (str == null || str.length() <= 0) {
            throw new IllegalArgumentException(B2.v.k("Argument '", str2, "' cannot be null or empty").toString());
        }
    }

    public static final void k() {
        if (!q2.s.f15577o.get()) {
            throw new q2.t("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }
}
