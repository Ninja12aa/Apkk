package H1;

import N1.AbstractC0166g;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    public static final w f1987a = new w();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f1988b = X2.C.a(K.f1864V);

    /* renamed from: c, reason: collision with root package name */
    public static Executor f1989c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile String f1990d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile String f1991e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile String f1992f;

    /* renamed from: g, reason: collision with root package name */
    public static volatile Boolean f1993g;

    /* renamed from: h, reason: collision with root package name */
    public static Context f1994h;

    /* renamed from: i, reason: collision with root package name */
    public static int f1995i;
    public static final ReentrantLock j;

    /* renamed from: k, reason: collision with root package name */
    public static String f1996k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f1997l;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f1998m;

    /* renamed from: n, reason: collision with root package name */
    public static boolean f1999n;

    /* renamed from: o, reason: collision with root package name */
    public static final AtomicBoolean f2000o;

    /* renamed from: p, reason: collision with root package name */
    public static volatile String f2001p;

    /* renamed from: q, reason: collision with root package name */
    public static volatile String f2002q;

    /* renamed from: r, reason: collision with root package name */
    public static final u f2003r;

    /* renamed from: s, reason: collision with root package name */
    public static boolean f2004s;

    static {
        new AtomicLong(65536L);
        f1995i = 64206;
        j = new ReentrantLock();
        f1996k = "v16.0";
        f2000o = new AtomicBoolean(false);
        f2001p = "instagram.com";
        f2002q = "facebook.com";
        f2003r = new u(0);
    }

    public static final Context a() {
        AbstractC0166g.o();
        Context context = f1994h;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.l.k("applicationContext");
        throw null;
    }

    public static final String b() {
        AbstractC0166g.o();
        String str = f1990d;
        if (str != null) {
            return str;
        }
        throw new q("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final Executor c() {
        ReentrantLock reentrantLock = j;
        reentrantLock.lock();
        try {
            if (f1989c == null) {
                f1989c = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            reentrantLock.unlock();
            Executor executor = f1989c;
            if (executor != null) {
                return executor;
            }
            throw new IllegalStateException("Required value was null.");
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String d() {
        String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{f1996k}, 1));
        return f1996k;
    }

    public static final String e() {
        Date date = C0144a.f1892d0;
        C0144a b2 = X2.H.b();
        String str = b2 != null ? b2.f1905c0 : null;
        String str2 = f2002q;
        if (str != null) {
            if (str.equals("gaming")) {
                return a5.o.k(str2, "facebook.com", "fb.gg");
            }
            if (str.equals("instagram")) {
                return a5.o.k(str2, "facebook.com", "instagram.com");
            }
        }
        return str2;
    }

    public static final boolean f(Context context) {
        AbstractC0166g.o();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final synchronized boolean g() {
        boolean z2;
        synchronized (w.class) {
            z2 = f2004s;
        }
        return z2;
    }

    public static final void h(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            kotlin.jvm.internal.l.e(applicationInfo, "try {\n                co…     return\n            }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f1990d == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale ROOT = Locale.ROOT;
                    kotlin.jvm.internal.l.e(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    kotlin.jvm.internal.l.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (a5.o.o(lowerCase, "fb")) {
                        String substring = str.substring(2);
                        kotlin.jvm.internal.l.e(substring, "this as java.lang.String).substring(startIndex)");
                        f1990d = substring;
                    } else {
                        f1990d = str;
                    }
                } else if (obj instanceof Number) {
                    throw new q("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            applicationInfo.metaData.getString("com.facebook.sdk.RedirectURI");
            applicationInfo.metaData.getString("com.facebook.sdk.IntentUriPackageTarget");
            if (f1991e == null) {
                f1991e = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f1992f == null) {
                f1992f = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f1995i == 64206) {
                f1995i = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f1993g == null) {
                f1993g = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[Catch: all -> 0x0015, TryCatch #2 {, blocks: (B:4:0x0005, B:10:0x000f, B:11:0x0018, B:13:0x0021, B:14:0x0028, B:16:0x003d, B:18:0x0044, B:20:0x004a, B:22:0x004e, B:24:0x0054, B:28:0x0077, B:29:0x0079, B:31:0x007d, B:33:0x0081, B:35:0x0087, B:37:0x008b, B:38:0x009c, B:40:0x00a4, B:42:0x00a8, B:43:0x00ae, B:44:0x00b3, B:45:0x00b4, B:47:0x00c0, B:50:0x0130, B:51:0x0135, B:52:0x0093, B:53:0x0098, B:54:0x0099, B:55:0x0136, B:56:0x013b, B:61:0x0071, B:62:0x013c, B:63:0x0143, B:64:0x0144, B:65:0x014b, B:66:0x014c, B:67:0x0151, B:58:0x0064), top: B:3:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: all -> 0x0015, TryCatch #2 {, blocks: (B:4:0x0005, B:10:0x000f, B:11:0x0018, B:13:0x0021, B:14:0x0028, B:16:0x003d, B:18:0x0044, B:20:0x004a, B:22:0x004e, B:24:0x0054, B:28:0x0077, B:29:0x0079, B:31:0x007d, B:33:0x0081, B:35:0x0087, B:37:0x008b, B:38:0x009c, B:40:0x00a4, B:42:0x00a8, B:43:0x00ae, B:44:0x00b3, B:45:0x00b4, B:47:0x00c0, B:50:0x0130, B:51:0x0135, B:52:0x0093, B:53:0x0098, B:54:0x0099, B:55:0x0136, B:56:0x013b, B:61:0x0071, B:62:0x013c, B:63:0x0143, B:64:0x0144, B:65:0x014b, B:66:0x014c, B:67:0x0151, B:58:0x0064), top: B:3:0x0005, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0136 A[Catch: all -> 0x0015, TryCatch #2 {, blocks: (B:4:0x0005, B:10:0x000f, B:11:0x0018, B:13:0x0021, B:14:0x0028, B:16:0x003d, B:18:0x0044, B:20:0x004a, B:22:0x004e, B:24:0x0054, B:28:0x0077, B:29:0x0079, B:31:0x007d, B:33:0x0081, B:35:0x0087, B:37:0x008b, B:38:0x009c, B:40:0x00a4, B:42:0x00a8, B:43:0x00ae, B:44:0x00b3, B:45:0x00b4, B:47:0x00c0, B:50:0x0130, B:51:0x0135, B:52:0x0093, B:53:0x0098, B:54:0x0099, B:55:0x0136, B:56:0x013b, B:61:0x0071, B:62:0x013c, B:63:0x0143, B:64:0x0144, B:65:0x014b, B:66:0x014c, B:67:0x0151, B:58:0x0064), top: B:3:0x0005, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final synchronized void i(android.content.Context r7) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H1.w.i(android.content.Context):void");
    }

    public static final void j(String str) {
        Log.w("H1.w", "WARNING: Calling setGraphApiVersion from non-DEBUG code.");
        if (N1.K.y(str) || kotlin.jvm.internal.l.a(f1996k, str)) {
            return;
        }
        f1996k = str;
    }
}
