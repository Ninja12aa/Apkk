package t1;

import M1.AbstractC0138j;
import M1.C0132d;
import M1.C0150w;
import M1.EnumC0147t;
import O2.AbstractC0213f8;
import O2.K7;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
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
import o0.C1492b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public static final s f12996a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f12997b = t5.v.a(F.DEVELOPER_ERRORS);

    /* renamed from: c, reason: collision with root package name */
    public static Executor f12998c;

    /* renamed from: d, reason: collision with root package name */
    public static volatile String f12999d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile String f13000e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile String f13001f;

    /* renamed from: g, reason: collision with root package name */
    public static volatile Boolean f13002g;

    /* renamed from: h, reason: collision with root package name */
    public static Context f13003h;

    /* renamed from: i, reason: collision with root package name */
    public static int f13004i;
    public static final ReentrantLock j;

    /* renamed from: k, reason: collision with root package name */
    public static final String f13005k;

    /* renamed from: l, reason: collision with root package name */
    public static boolean f13006l;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f13007m;

    /* renamed from: n, reason: collision with root package name */
    public static boolean f13008n;

    /* renamed from: o, reason: collision with root package name */
    public static final AtomicBoolean f13009o;

    /* renamed from: p, reason: collision with root package name */
    public static volatile String f13010p;

    /* renamed from: q, reason: collision with root package name */
    public static volatile String f13011q;

    /* renamed from: r, reason: collision with root package name */
    public static final C1492b f13012r;

    /* renamed from: s, reason: collision with root package name */
    public static boolean f13013s;

    /* JADX WARN: Type inference failed for: r0v0, types: [t1.s, java.lang.Object] */
    static {
        new AtomicLong(65536L);
        f13004i = 64206;
        j = new ReentrantLock();
        f13005k = "v16.0";
        f13009o = new AtomicBoolean(false);
        f13010p = "instagram.com";
        f13011q = "facebook.com";
        f13012r = new C1492b(10);
    }

    public static final Context a() {
        AbstractC0138j.m();
        Context context = f13003h;
        if (context != null) {
            return context;
        }
        G5.i.i("applicationContext");
        throw null;
    }

    public static final String b() {
        AbstractC0138j.m();
        String str = f12999d;
        if (str != null) {
            return str;
        }
        throw new n("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
    }

    public static final Executor c() {
        ReentrantLock reentrantLock = j;
        reentrantLock.lock();
        try {
            if (f12998c == null) {
                f12998c = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            reentrantLock.unlock();
            Executor executor = f12998c;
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
        String str = f13005k;
        String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{str}, 1));
        return str;
    }

    public static final String e() {
        String str;
        Date date = C1696b.f12919e0;
        C1696b b6 = K7.b();
        if (b6 != null) {
            str = b6.f12932d0;
        } else {
            str = null;
        }
        String str2 = f13011q;
        if (str != null) {
            if (str.equals("gaming")) {
                return O5.p.f(str2, "facebook.com", "fb.gg");
            }
            if (str.equals("instagram")) {
                return O5.p.f(str2, "facebook.com", "instagram.com");
            }
        }
        return str2;
    }

    public static final boolean f(Context context) {
        AbstractC0138j.m();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final synchronized boolean g() {
        boolean z3;
        synchronized (s.class) {
            z3 = f13013s;
        }
        return z3;
    }

    public static final void h(F f2) {
        G5.i.f("behavior", f2);
        synchronized (f12997b) {
        }
    }

    public static final void i(Context context) {
        if (context != null) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), RecognitionOptions.ITF);
                G5.i.e("try {\n                co…     return\n            }", applicationInfo);
                if (applicationInfo.metaData != null) {
                    if (f12999d == null) {
                        Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                        if (obj instanceof String) {
                            String str = (String) obj;
                            Locale locale = Locale.ROOT;
                            G5.i.e("ROOT", locale);
                            String lowerCase = str.toLowerCase(locale);
                            G5.i.e("this as java.lang.String).toLowerCase(locale)", lowerCase);
                            if (O5.p.g(lowerCase, "fb")) {
                                String substring = str.substring(2);
                                G5.i.e("this as java.lang.String).substring(startIndex)", substring);
                                f12999d = substring;
                            } else {
                                f12999d = str;
                            }
                        } else if (obj instanceof Number) {
                            throw new n("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                        }
                    }
                    if (f13000e == null) {
                        f13000e = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
                    }
                    if (f13001f == null) {
                        f13001f = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
                    }
                    if (f13004i == 64206) {
                        f13004i = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
                    }
                    if (f13002g == null) {
                        f13002g = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[Catch: all -> 0x008c, TRY_ENTER, TryCatch #3 {all -> 0x008c, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:34:0x0089, B:35:0x008f, B:37:0x0093, B:39:0x0097, B:41:0x009d, B:43:0x00a1, B:44:0x00b2, B:46:0x00ba, B:48:0x00be, B:54:0x00d1, B:55:0x00d5, B:56:0x00da, B:57:0x00db, B:59:0x00e7, B:62:0x015d, B:63:0x0162, B:64:0x00a9, B:65:0x00ae, B:66:0x00af, B:67:0x0163, B:68:0x0168, B:73:0x0083, B:74:0x0169, B:75:0x0170, B:76:0x0171, B:77:0x0178, B:78:0x0179, B:79:0x017e, B:51:0x00c7, B:70:0x0076), top: B:3:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036 A[Catch: all -> 0x008c, TryCatch #3 {all -> 0x008c, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:34:0x0089, B:35:0x008f, B:37:0x0093, B:39:0x0097, B:41:0x009d, B:43:0x00a1, B:44:0x00b2, B:46:0x00ba, B:48:0x00be, B:54:0x00d1, B:55:0x00d5, B:56:0x00da, B:57:0x00db, B:59:0x00e7, B:62:0x015d, B:63:0x0162, B:64:0x00a9, B:65:0x00ae, B:66:0x00af, B:67:0x0163, B:68:0x0168, B:73:0x0083, B:74:0x0169, B:75:0x0170, B:76:0x0171, B:77:0x0178, B:78:0x0179, B:79:0x017e, B:51:0x00c7, B:70:0x0076), top: B:3:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d A[Catch: all -> 0x008c, TryCatch #3 {all -> 0x008c, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:34:0x0089, B:35:0x008f, B:37:0x0093, B:39:0x0097, B:41:0x009d, B:43:0x00a1, B:44:0x00b2, B:46:0x00ba, B:48:0x00be, B:54:0x00d1, B:55:0x00d5, B:56:0x00da, B:57:0x00db, B:59:0x00e7, B:62:0x015d, B:63:0x0162, B:64:0x00a9, B:65:0x00ae, B:66:0x00af, B:67:0x0163, B:68:0x0168, B:73:0x0083, B:74:0x0169, B:75:0x0170, B:76:0x0171, B:77:0x0178, B:78:0x0179, B:79:0x017e, B:51:0x00c7, B:70:0x0076), top: B:3:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0089 A[Catch: all -> 0x008c, TryCatch #3 {all -> 0x008c, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:34:0x0089, B:35:0x008f, B:37:0x0093, B:39:0x0097, B:41:0x009d, B:43:0x00a1, B:44:0x00b2, B:46:0x00ba, B:48:0x00be, B:54:0x00d1, B:55:0x00d5, B:56:0x00da, B:57:0x00db, B:59:0x00e7, B:62:0x015d, B:63:0x0162, B:64:0x00a9, B:65:0x00ae, B:66:0x00af, B:67:0x0163, B:68:0x0168, B:73:0x0083, B:74:0x0169, B:75:0x0170, B:76:0x0171, B:77:0x0178, B:78:0x0179, B:79:0x017e, B:51:0x00c7, B:70:0x0076), top: B:3:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093 A[Catch: all -> 0x008c, TryCatch #3 {all -> 0x008c, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:34:0x0089, B:35:0x008f, B:37:0x0093, B:39:0x0097, B:41:0x009d, B:43:0x00a1, B:44:0x00b2, B:46:0x00ba, B:48:0x00be, B:54:0x00d1, B:55:0x00d5, B:56:0x00da, B:57:0x00db, B:59:0x00e7, B:62:0x015d, B:63:0x0162, B:64:0x00a9, B:65:0x00ae, B:66:0x00af, B:67:0x0163, B:68:0x0168, B:73:0x0083, B:74:0x0169, B:75:0x0170, B:76:0x0171, B:77:0x0178, B:78:0x0179, B:79:0x017e, B:51:0x00c7, B:70:0x0076), top: B:3:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0163 A[Catch: all -> 0x008c, TryCatch #3 {all -> 0x008c, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:34:0x0089, B:35:0x008f, B:37:0x0093, B:39:0x0097, B:41:0x009d, B:43:0x00a1, B:44:0x00b2, B:46:0x00ba, B:48:0x00be, B:54:0x00d1, B:55:0x00d5, B:56:0x00da, B:57:0x00db, B:59:0x00e7, B:62:0x015d, B:63:0x0162, B:64:0x00a9, B:65:0x00ae, B:66:0x00af, B:67:0x0163, B:68:0x0168, B:73:0x0083, B:74:0x0169, B:75:0x0170, B:76:0x0171, B:77:0x0178, B:78:0x0179, B:79:0x017e, B:51:0x00c7, B:70:0x0076), top: B:3:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0179 A[Catch: all -> 0x008c, TryCatch #3 {all -> 0x008c, blocks: (B:4:0x0003, B:9:0x000d, B:11:0x0017, B:13:0x001e, B:15:0x0026, B:16:0x002b, B:18:0x0036, B:19:0x003b, B:21:0x004d, B:23:0x0054, B:25:0x005a, B:27:0x005e, B:29:0x0064, B:34:0x0089, B:35:0x008f, B:37:0x0093, B:39:0x0097, B:41:0x009d, B:43:0x00a1, B:44:0x00b2, B:46:0x00ba, B:48:0x00be, B:54:0x00d1, B:55:0x00d5, B:56:0x00da, B:57:0x00db, B:59:0x00e7, B:62:0x015d, B:63:0x0162, B:64:0x00a9, B:65:0x00ae, B:66:0x00af, B:67:0x0163, B:68:0x0168, B:73:0x0083, B:74:0x0169, B:75:0x0170, B:76:0x0171, B:77:0x0178, B:78:0x0179, B:79:0x017e, B:51:0x00c7, B:70:0x0076), top: B:3:0x0003, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void j(Context context) {
        ActivityInfo activityInfo;
        Context context2;
        boolean a6;
        Context context3;
        synchronized (s.class) {
            try {
                if (f13009o.get()) {
                    return;
                }
                PackageManager packageManager = context.getPackageManager();
                int i6 = 1;
                if (packageManager != null) {
                    try {
                        activityInfo = packageManager.getActivityInfo(new ComponentName(context, "com.facebook.FacebookActivity"), 1);
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                    if (activityInfo == null) {
                        Log.w("M1.j", "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.");
                    }
                    if (context.checkCallingOrSelfPermission("android.permission.INTERNET") == -1) {
                        Log.w("M1.j", "No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
                    }
                    Context applicationContext = context.getApplicationContext();
                    G5.i.e("applicationContext.applicationContext", applicationContext);
                    f13003h = applicationContext;
                    AbstractC0213f8.a(context);
                    context2 = f13003h;
                    if (context2 == null) {
                        i(context2);
                        String str = f12999d;
                        if (str != null && str.length() != 0) {
                            String str2 = f13001f;
                            if (str2 != null && str2.length() != 0) {
                                f13009o.set(true);
                                J j6 = J.f12909a;
                                boolean z3 = false;
                                Object[] objArr = 0;
                                if (!R1.a.b(J.class)) {
                                    try {
                                        J.f12909a.e();
                                        a6 = J.f12912d.a();
                                    } catch (Throwable th) {
                                        R1.a.a(th, J.class);
                                    }
                                    if (a6) {
                                        f13013s = true;
                                    }
                                    context3 = f13003h;
                                    if (context3 == null) {
                                        if ((context3 instanceof Application) && J.c()) {
                                            Context context4 = f13003h;
                                            if (context4 != null) {
                                                G1.d.c((Application) context4, f12999d);
                                            } else {
                                                G5.i.i("applicationContext");
                                                throw null;
                                            }
                                        } else {
                                            E1.r.l();
                                        }
                                        G1.i a7 = G1.i.f1068b.a();
                                        if (a7 != null) {
                                            Context context5 = f13003h;
                                            if (context5 != null) {
                                                Application application = (Application) context5;
                                                if (!R1.a.b(a7)) {
                                                    try {
                                                        application.registerActivityLifecycleCallbacks(new G1.c(i6));
                                                    } catch (Throwable th2) {
                                                        R1.a.a(th2, a7);
                                                    }
                                                }
                                            } else {
                                                G5.i.i("applicationContext");
                                                throw null;
                                            }
                                        }
                                        M1.D.d();
                                        M1.J.k();
                                        C0132d c0132d = C0132d.f2056c;
                                        Context context6 = f13003h;
                                        if (context6 != null) {
                                            AbstractC0138j.f(context6);
                                            io.sentry.A a8 = new io.sentry.A(3);
                                            int i7 = 13;
                                            io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(i7, z3);
                                            bVar.f9934M = new CountDownLatch(1);
                                            c().execute(new FutureTask(new M1.G(bVar, objArr == true ? 1 : 0, a8)));
                                            C0150w.a(new C1492b(11), EnumC0147t.Instrument);
                                            C0150w.a(new C1492b(12), EnumC0147t.AppEvents);
                                            C0150w.a(new C1492b(i7), EnumC0147t.ChromeCustomTabsPrefetching);
                                            C0150w.a(new C1492b(14), EnumC0147t.IgnoreAppSwitchToLoggedOut);
                                            C0150w.a(new C1492b(15), EnumC0147t.BypassAppSwitch);
                                            c().execute(new FutureTask(new io.sentry.A(4)));
                                            return;
                                        }
                                        G5.i.i("applicationContext");
                                        throw null;
                                    }
                                    G5.i.i("applicationContext");
                                    throw null;
                                }
                                a6 = false;
                                if (a6) {
                                }
                                context3 = f13003h;
                                if (context3 == null) {
                                }
                            } else {
                                throw new n("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
                            }
                        } else {
                            throw new n("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
                        }
                    } else {
                        G5.i.i("applicationContext");
                        throw null;
                    }
                }
                activityInfo = null;
                if (activityInfo == null) {
                }
                if (context.checkCallingOrSelfPermission("android.permission.INTERNET") == -1) {
                }
                Context applicationContext2 = context.getApplicationContext();
                G5.i.e("applicationContext.applicationContext", applicationContext2);
                f13003h = applicationContext2;
                AbstractC0213f8.a(context);
                context2 = f13003h;
                if (context2 == null) {
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
