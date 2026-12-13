package q2;

import J2.AbstractC0082i;
import J2.C0077d;
import J2.C0091s;
import J2.C0097y;
import J2.EnumC0090q;
import J2.N;
import S0.f0;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f15565a = new s();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f15566b = t2.c.q(E.f15453d);

    /* renamed from: c, reason: collision with root package name */
    public static Executor f15567c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile String f15568d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile String f15569e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile String f15570f;

    /* renamed from: g, reason: collision with root package name */
    public static volatile Boolean f15571g;

    /* renamed from: h, reason: collision with root package name */
    public static Context f15572h;

    /* renamed from: i, reason: collision with root package name */
    public static int f15573i;

    /* renamed from: j, reason: collision with root package name */
    public static final ReentrantLock f15574j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f15575k;
    public static boolean l;
    public static boolean m;

    /* renamed from: n, reason: collision with root package name */
    public static boolean f15576n;

    /* renamed from: o, reason: collision with root package name */
    public static final AtomicBoolean f15577o;

    /* renamed from: p, reason: collision with root package name */
    public static volatile String f15578p;

    /* renamed from: q, reason: collision with root package name */
    public static volatile String f15579q;

    /* renamed from: r, reason: collision with root package name */
    public static final f0 f15580r;

    /* renamed from: s, reason: collision with root package name */
    public static boolean f15581s;

    static {
        new AtomicLong(65536L);
        f15573i = 64206;
        f15574j = new ReentrantLock();
        f15575k = "v16.0";
        f15577o = new AtomicBoolean(false);
        f15578p = "instagram.com";
        f15579q = "facebook.com";
        f15580r = new f0(29);
    }

    public static final Context a() {
        AbstractC0082i.k();
        Context context = f15572h;
        if (context != null) {
            return context;
        }
        kotlin.jvm.internal.k.k("applicationContext");
        throw null;
    }

    public static final String b() {
        AbstractC0082i.k();
        String str = f15568d;
        if (str != null) {
            return str;
        }
        throw new m("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final Executor c() {
        ReentrantLock reentrantLock = f15574j;
        reentrantLock.lock();
        try {
            if (f15567c == null) {
                f15567c = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            reentrantLock.unlock();
            Executor executor = f15567c;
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
        String str = f15575k;
        String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{str}, 1));
        return str;
    }

    public static final String e() {
        Date date = C1156a.f15477y;
        C1156a o8 = E2.e.o();
        String str = o8 != null ? o8.f15489x : null;
        String str2 = f15579q;
        if (str != null) {
            if (str.equals("gaming")) {
                return P7.p.C(str2, "facebook.com", "fb.gg");
            }
            if (str.equals("instagram")) {
                return P7.p.C(str2, "facebook.com", "instagram.com");
            }
        }
        return str2;
    }

    public static final boolean f(Context context) {
        AbstractC0082i.k();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final synchronized boolean g() {
        boolean z8;
        synchronized (s.class) {
            z8 = f15581s;
        }
        return z8;
    }

    public static final void h(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            kotlin.jvm.internal.k.e(applicationInfo, "try {\n                co…     return\n            }");
            if (applicationInfo.metaData == null) {
                return;
            }
            if (f15568d == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale ROOT = Locale.ROOT;
                    kotlin.jvm.internal.k.e(ROOT, "ROOT");
                    String lowerCase = str.toLowerCase(ROOT);
                    kotlin.jvm.internal.k.e(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    if (P7.p.D(lowerCase, "fb")) {
                        String substring = str.substring(2);
                        kotlin.jvm.internal.k.e(substring, "this as java.lang.String).substring(startIndex)");
                        f15568d = substring;
                    } else {
                        f15568d = str;
                    }
                } else if (obj instanceof Number) {
                    throw new m("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                }
            }
            if (f15569e == null) {
                f15569e = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f15570f == null) {
                f15570f = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (f15573i == 64206) {
                f15573i = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (f15571g == null) {
                f15571g = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0025 A[Catch: all -> 0x00a4, TRY_ENTER, TryCatch #1 {all -> 0x00a4, blocks: (B:4:0x0005, B:9:0x000f, B:11:0x0016, B:13:0x001d, B:15:0x0025, B:16:0x002c, B:18:0x0035, B:19:0x003c, B:21:0x004e, B:23:0x0055, B:25:0x005b, B:27:0x005f, B:29:0x0065, B:33:0x0088, B:34:0x008a, B:36:0x008e, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00b0, B:45:0x00b8, B:47:0x00bc, B:53:0x00cf, B:54:0x00d3, B:55:0x00d8, B:56:0x00d9, B:58:0x00e5, B:61:0x0154, B:62:0x0159, B:63:0x00a7, B:64:0x00ac, B:65:0x00ad, B:66:0x015a, B:67:0x015f, B:72:0x0082, B:73:0x0160, B:74:0x0167, B:75:0x0168, B:76:0x016f, B:77:0x0170, B:78:0x0175, B:69:0x0075, B:50:0x00c5), top: B:3:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0035 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:4:0x0005, B:9:0x000f, B:11:0x0016, B:13:0x001d, B:15:0x0025, B:16:0x002c, B:18:0x0035, B:19:0x003c, B:21:0x004e, B:23:0x0055, B:25:0x005b, B:27:0x005f, B:29:0x0065, B:33:0x0088, B:34:0x008a, B:36:0x008e, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00b0, B:45:0x00b8, B:47:0x00bc, B:53:0x00cf, B:54:0x00d3, B:55:0x00d8, B:56:0x00d9, B:58:0x00e5, B:61:0x0154, B:62:0x0159, B:63:0x00a7, B:64:0x00ac, B:65:0x00ad, B:66:0x015a, B:67:0x015f, B:72:0x0082, B:73:0x0160, B:74:0x0167, B:75:0x0168, B:76:0x016f, B:77:0x0170, B:78:0x0175, B:69:0x0075, B:50:0x00c5), top: B:3:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:4:0x0005, B:9:0x000f, B:11:0x0016, B:13:0x001d, B:15:0x0025, B:16:0x002c, B:18:0x0035, B:19:0x003c, B:21:0x004e, B:23:0x0055, B:25:0x005b, B:27:0x005f, B:29:0x0065, B:33:0x0088, B:34:0x008a, B:36:0x008e, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00b0, B:45:0x00b8, B:47:0x00bc, B:53:0x00cf, B:54:0x00d3, B:55:0x00d8, B:56:0x00d9, B:58:0x00e5, B:61:0x0154, B:62:0x0159, B:63:0x00a7, B:64:0x00ac, B:65:0x00ad, B:66:0x015a, B:67:0x015f, B:72:0x0082, B:73:0x0160, B:74:0x0167, B:75:0x0168, B:76:0x016f, B:77:0x0170, B:78:0x0175, B:69:0x0075, B:50:0x00c5), top: B:3:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:4:0x0005, B:9:0x000f, B:11:0x0016, B:13:0x001d, B:15:0x0025, B:16:0x002c, B:18:0x0035, B:19:0x003c, B:21:0x004e, B:23:0x0055, B:25:0x005b, B:27:0x005f, B:29:0x0065, B:33:0x0088, B:34:0x008a, B:36:0x008e, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00b0, B:45:0x00b8, B:47:0x00bc, B:53:0x00cf, B:54:0x00d3, B:55:0x00d8, B:56:0x00d9, B:58:0x00e5, B:61:0x0154, B:62:0x0159, B:63:0x00a7, B:64:0x00ac, B:65:0x00ad, B:66:0x015a, B:67:0x015f, B:72:0x0082, B:73:0x0160, B:74:0x0167, B:75:0x0168, B:76:0x016f, B:77:0x0170, B:78:0x0175, B:69:0x0075, B:50:0x00c5), top: B:3:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:4:0x0005, B:9:0x000f, B:11:0x0016, B:13:0x001d, B:15:0x0025, B:16:0x002c, B:18:0x0035, B:19:0x003c, B:21:0x004e, B:23:0x0055, B:25:0x005b, B:27:0x005f, B:29:0x0065, B:33:0x0088, B:34:0x008a, B:36:0x008e, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00b0, B:45:0x00b8, B:47:0x00bc, B:53:0x00cf, B:54:0x00d3, B:55:0x00d8, B:56:0x00d9, B:58:0x00e5, B:61:0x0154, B:62:0x0159, B:63:0x00a7, B:64:0x00ac, B:65:0x00ad, B:66:0x015a, B:67:0x015f, B:72:0x0082, B:73:0x0160, B:74:0x0167, B:75:0x0168, B:76:0x016f, B:77:0x0170, B:78:0x0175, B:69:0x0075, B:50:0x00c5), top: B:3:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015a A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:4:0x0005, B:9:0x000f, B:11:0x0016, B:13:0x001d, B:15:0x0025, B:16:0x002c, B:18:0x0035, B:19:0x003c, B:21:0x004e, B:23:0x0055, B:25:0x005b, B:27:0x005f, B:29:0x0065, B:33:0x0088, B:34:0x008a, B:36:0x008e, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00b0, B:45:0x00b8, B:47:0x00bc, B:53:0x00cf, B:54:0x00d3, B:55:0x00d8, B:56:0x00d9, B:58:0x00e5, B:61:0x0154, B:62:0x0159, B:63:0x00a7, B:64:0x00ac, B:65:0x00ad, B:66:0x015a, B:67:0x015f, B:72:0x0082, B:73:0x0160, B:74:0x0167, B:75:0x0168, B:76:0x016f, B:77:0x0170, B:78:0x0175, B:69:0x0075, B:50:0x00c5), top: B:3:0x0005, inners: #0, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0170 A[Catch: all -> 0x00a4, TryCatch #1 {all -> 0x00a4, blocks: (B:4:0x0005, B:9:0x000f, B:11:0x0016, B:13:0x001d, B:15:0x0025, B:16:0x002c, B:18:0x0035, B:19:0x003c, B:21:0x004e, B:23:0x0055, B:25:0x005b, B:27:0x005f, B:29:0x0065, B:33:0x0088, B:34:0x008a, B:36:0x008e, B:38:0x0092, B:40:0x0098, B:42:0x009c, B:43:0x00b0, B:45:0x00b8, B:47:0x00bc, B:53:0x00cf, B:54:0x00d3, B:55:0x00d8, B:56:0x00d9, B:58:0x00e5, B:61:0x0154, B:62:0x0159, B:63:0x00a7, B:64:0x00ac, B:65:0x00ad, B:66:0x015a, B:67:0x015f, B:72:0x0082, B:73:0x0160, B:74:0x0167, B:75:0x0168, B:76:0x016f, B:77:0x0170, B:78:0x0175, B:69:0x0075, B:50:0x00c5), top: B:3:0x0005, inners: #0, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void i(Context context) {
        ActivityInfo activityInfo;
        Context context2;
        boolean a2;
        Context context3;
        int i9 = 1;
        int i10 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        synchronized (s.class) {
            try {
                if (f15577o.get()) {
                    return;
                }
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null) {
                    try {
                        activityInfo = packageManager.getActivityInfo(new ComponentName(context, "com.facebook.FacebookActivity"), 1);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    if (activityInfo == null) {
                        Log.w("J2.i", "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.");
                    }
                    if (context.checkCallingOrSelfPermission("android.permission.INTERNET") == -1) {
                        Log.w("J2.i", "No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
                    }
                    Context applicationContext = context.getApplicationContext();
                    kotlin.jvm.internal.k.e(applicationContext, "applicationContext.applicationContext");
                    f15572h = applicationContext;
                    s8.k.h(context);
                    context2 = f15572h;
                    if (context2 != null) {
                        kotlin.jvm.internal.k.k("applicationContext");
                        throw null;
                    }
                    h(context2);
                    String str = f15568d;
                    if (str == null || str.length() == 0) {
                        throw new m("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
                    }
                    String str2 = f15570f;
                    if (str2 == null || str2.length() == 0) {
                        throw new m("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
                    }
                    f15577o.set(true);
                    I i11 = I.f15467a;
                    if (!O2.a.b(I.class)) {
                        try {
                            I.f15467a.e();
                            a2 = I.f15470d.a();
                        } catch (Throwable th) {
                            O2.a.a(th, I.class);
                        }
                        if (a2) {
                            f15581s = true;
                        }
                        context3 = f15572h;
                        if (context3 != null) {
                            kotlin.jvm.internal.k.k("applicationContext");
                            throw null;
                        }
                        if ((context3 instanceof Application) && I.c()) {
                            Context context4 = f15572h;
                            if (context4 == null) {
                                kotlin.jvm.internal.k.k("applicationContext");
                                throw null;
                            }
                            D2.d.c((Application) context4, f15568d);
                        } else {
                            B2.s.l();
                        }
                        D2.i a4 = D2.i.f1403b.a();
                        if (a4 != null) {
                            Context context5 = f15572h;
                            if (context5 == null) {
                                kotlin.jvm.internal.k.k("applicationContext");
                                throw null;
                            }
                            Application application = (Application) context5;
                            if (!O2.a.b(a4)) {
                                try {
                                    application.registerActivityLifecycleCallbacks(new D2.c(i9));
                                } catch (Throwable th2) {
                                    O2.a.a(th2, a4);
                                }
                            }
                        }
                        C0097y.d();
                        J2.E.k();
                        C0077d c0077d = C0077d.f3550c;
                        Context context6 = f15572h;
                        if (context6 == null) {
                            kotlin.jvm.internal.k.k("applicationContext");
                            throw null;
                        }
                        N.s(context6);
                        q qVar = new q(i10);
                        A0.l lVar = new A0.l(12, (boolean) (objArr3 == true ? 1 : 0));
                        lVar.f51c = new CountDownLatch(1);
                        c().execute(new FutureTask(new J2.A(objArr2 == true ? 1 : 0, lVar, qVar)));
                        C0091s.a(new r(objArr == true ? 1 : 0), EnumC0090q.Instrument);
                        C0091s.a(new r(i9), EnumC0090q.AppEvents);
                        C0091s.a(new r(2), EnumC0090q.ChromeCustomTabsPrefetching);
                        C0091s.a(new r(3), EnumC0090q.IgnoreAppSwitchToLoggedOut);
                        C0091s.a(new r(4), EnumC0090q.BypassAppSwitch);
                        c().execute(new FutureTask(new q(i9)));
                        return;
                    }
                    a2 = false;
                    if (a2) {
                    }
                    context3 = f15572h;
                    if (context3 != null) {
                    }
                }
                activityInfo = null;
                if (activityInfo == null) {
                }
                if (context.checkCallingOrSelfPermission("android.permission.INTERNET") == -1) {
                }
                Context applicationContext2 = context.getApplicationContext();
                kotlin.jvm.internal.k.e(applicationContext2, "applicationContext.applicationContext");
                f15572h = applicationContext2;
                s8.k.h(context);
                context2 = f15572h;
                if (context2 != null) {
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
