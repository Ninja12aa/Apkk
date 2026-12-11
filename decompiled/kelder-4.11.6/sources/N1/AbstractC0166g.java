package N1;

import B.AbstractC0020i;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: N1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0166g {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f2643a = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f2644b = 0;

    public static EnumC0174o a(int i5) {
        for (EnumC0174o enumC0174o : EnumC0174o.values()) {
            if (enumC0174o.f2696S == i5) {
                return enumC0174o;
            }
        }
        return EnumC0174o.Unknown;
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
        To view partially-correct add '--show-bad-code' argument
    */
    public static N1.C0162c b(android.content.Context r15) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.AbstractC0166g.b(android.content.Context):N1.c");
    }

    public static final String c() {
        if (!S1.a.b(AbstractC0166g.class)) {
            try {
                Context a3 = H1.w.a();
                List<ResolveInfo> queryIntentServices = a3.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
                kotlin.jvm.internal.l.e(queryIntentServices, "context.packageManager.q…ervices(serviceIntent, 0)");
                String[] strArr = f2643a;
                HashSet hashSet = new HashSet(G4.v.c(3));
                G4.j.j(strArr, hashSet);
                Iterator<ResolveInfo> it = queryIntentServices.iterator();
                while (it.hasNext()) {
                    ServiceInfo serviceInfo = it.next().serviceInfo;
                    if (serviceInfo != null && hashSet.contains(serviceInfo.packageName)) {
                        return serviceInfo.packageName;
                    }
                }
            } catch (Throwable th) {
                S1.a.a(AbstractC0166g.class, th);
                return null;
            }
        }
        return null;
    }

    public static final String d() {
        if (S1.a.b(AbstractC0166g.class)) {
            return null;
        }
        try {
            return "fbconnect://cct." + H1.w.a().getPackageName();
        } catch (Throwable th) {
            S1.a.a(AbstractC0166g.class, th);
            return null;
        }
    }

    public static final String e() {
        return String.format("m.%s", Arrays.copyOf(new Object[]{H1.w.f2002q}, 1));
    }

    public static final String f() {
        return String.format("m.%s", Arrays.copyOf(new Object[]{H1.w.f2001p}, 1));
    }

    public static void g(Context context) {
        kotlin.jvm.internal.l.f(context, "context");
        if (C0163d.a() != null) {
            C0163d.a();
            return;
        }
        C0163d c0163d = new C0163d(context);
        if (!S1.a.b(C0163d.class)) {
            try {
                if (!S1.a.b(c0163d)) {
                    try {
                        R0.b a3 = R0.b.a((Context) c0163d.f2640b);
                        kotlin.jvm.internal.l.e(a3, "getInstance(applicationContext)");
                        a3.b(c0163d, new IntentFilter("com.parse.bolts.measurement_event"));
                    } catch (Throwable th) {
                        S1.a.a(c0163d, th);
                    }
                }
            } catch (Throwable th2) {
                S1.a.a(C0163d.class, th2);
            }
        }
        if (!S1.a.b(C0163d.class)) {
            try {
                C0163d.f2638c = c0163d;
            } catch (Throwable th3) {
                S1.a.a(C0163d.class, th3);
            }
        }
        C0163d.a();
    }

    public static final String h(String developerDefinedRedirectURI) {
        if (S1.a.b(AbstractC0166g.class)) {
            return null;
        }
        try {
            kotlin.jvm.internal.l.f(developerDefinedRedirectURI, "developerDefinedRedirectURI");
            return i(H1.w.a(), developerDefinedRedirectURI) ? developerDefinedRedirectURI : i(H1.w.a(), d()) ? d() : FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        } catch (Throwable th) {
            S1.a.a(AbstractC0166g.class, th);
            return null;
        }
    }

    public static final boolean i(Context context, String redirectURI) {
        List<ResolveInfo> list;
        kotlin.jvm.internal.l.f(redirectURI, "redirectURI");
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
            boolean z2 = false;
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (kotlin.jvm.internal.l.a(activityInfo.name, "com.facebook.CustomTabActivity") && kotlin.jvm.internal.l.a(activityInfo.packageName, context.getPackageName())) {
                    z2 = true;
                }
            }
            return z2;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(android.content.Context r3) {
        /*
            android.content.pm.PackageManager r0 = r3.getPackageManager()
            if (r0 == 0) goto L13
            android.content.ComponentName r1 = new android.content.ComponentName
            java.lang.String r2 = "com.facebook.FacebookActivity"
            r1.<init>(r3, r2)
            r3 = 1
            android.content.pm.ActivityInfo r3 = r0.getActivityInfo(r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L13
            goto L14
        L13:
            r3 = 0
        L14:
            if (r3 != 0) goto L1d
            java.lang.String r3 = "N1.g"
            java.lang.String r0 = "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info."
            android.util.Log.w(r3, r0)
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: N1.AbstractC0166g.j(android.content.Context):void");
    }

    public static boolean k(Context context) {
        Method q2 = K.q("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (q2 != null) {
            Object t3 = K.t(null, q2, context);
            if ((t3 instanceof Integer) && kotlin.jvm.internal.l.a(t3, 0)) {
                return true;
            }
        }
        return false;
    }

    public static final void l(String arg, String str) {
        kotlin.jvm.internal.l.f(arg, "arg");
        if (arg.length() <= 0) {
            throw new IllegalArgumentException(AbstractC0020i.j("Argument '", str, "' cannot be empty").toString());
        }
    }

    public static final void m(H1.H container) {
        kotlin.jvm.internal.l.f(container, "container");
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

    public static final void n(String str, String str2) {
        if (str == null || str.length() <= 0) {
            throw new IllegalArgumentException(AbstractC0020i.j("Argument '", str2, "' cannot be null or empty").toString());
        }
    }

    public static final void o() {
        if (!H1.w.f2000o.get()) {
            throw new H1.x("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }
}
