package q2;

import J2.AbstractC0082i;
import J2.C0076c;
import J2.C0094v;
import J2.C0097y;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.apache.tika.utils.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p7.C1073K;
import r2.C1196j;

/* loaded from: classes.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public static final I f15467a = new I();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f15468b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f15469c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public static final H f15470d = new H("com.facebook.sdk.AutoInitEnabled", true);

    /* renamed from: e, reason: collision with root package name */
    public static final H f15471e = new H("com.facebook.sdk.AutoLogAppEventsEnabled", true);

    /* renamed from: f, reason: collision with root package name */
    public static final H f15472f = new H("com.facebook.sdk.AdvertiserIDCollectionEnabled", true);

    /* renamed from: g, reason: collision with root package name */
    public static final H f15473g = new H("auto_event_setup_enabled", false);

    /* renamed from: h, reason: collision with root package name */
    public static final H f15474h = new H("com.facebook.sdk.MonitorEnabled", true);

    /* renamed from: i, reason: collision with root package name */
    public static SharedPreferences f15475i;

    public static final boolean b() {
        if (O2.a.b(I.class)) {
            return false;
        }
        try {
            f15467a.e();
            return f15472f.a();
        } catch (Throwable th) {
            O2.a.a(th, I.class);
            return false;
        }
    }

    public static final boolean c() {
        if (O2.a.b(I.class)) {
            return false;
        }
        try {
            I i9 = f15467a;
            i9.e();
            return i9.a();
        } catch (Throwable th) {
            O2.a.a(th, I.class);
            return false;
        }
    }

    public static final Boolean j() {
        SharedPreferences sharedPreferences;
        String str = StringUtils.EMPTY;
        if (O2.a.b(I.class)) {
            return null;
        }
        try {
            f15467a.l();
            try {
                sharedPreferences = f15475i;
            } catch (JSONException unused) {
                s sVar = s.f15565a;
            }
            if (sharedPreferences == null) {
                kotlin.jvm.internal.k.k("userSettingPref");
                throw null;
            }
            String string = sharedPreferences.getString(f15471e.f15464b, StringUtils.EMPTY);
            if (string != null) {
                str = string;
            }
            if (str.length() > 0) {
                return Boolean.valueOf(new JSONObject(str).getBoolean(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR));
            }
            return null;
        } catch (Throwable th) {
            O2.a.a(th, I.class);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0042, code lost:
    
        if (r2 != null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        if (O2.a.b(this)) {
            return false;
        }
        try {
            HashMap c3 = C0097y.c();
            if (c3 != null && !c3.isEmpty()) {
                Boolean bool = (Boolean) c3.get("auto_log_app_events_enabled");
                Boolean bool2 = (Boolean) c3.get("auto_log_app_events_default");
                if (bool != null) {
                    return bool.booleanValue();
                }
                Boolean bool3 = null;
                if (!O2.a.b(this)) {
                    try {
                        Boolean j9 = j();
                        if (j9 == null) {
                            j9 = f();
                        }
                        bool3 = j9;
                    } catch (Throwable th) {
                        O2.a.a(th, this);
                    }
                }
                if (bool3 != null) {
                    return bool3.booleanValue();
                }
                if (bool2 != null) {
                    return bool2.booleanValue();
                }
                return true;
            }
            return f15471e.a();
        } catch (Throwable th2) {
            O2.a.a(th2, this);
            return false;
        }
    }

    public final void d() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            H h9 = f15473g;
            k(h9);
            final long currentTimeMillis = System.currentTimeMillis();
            if (h9.f15465c == null || currentTimeMillis - h9.f15466d >= 604800000) {
                h9.f15465c = null;
                h9.f15466d = 0L;
                if (f15469c.compareAndSet(false, true)) {
                    s.c().execute(new Runnable() { // from class: q2.G
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0094v k2;
                            long j9 = currentTimeMillis;
                            if (O2.a.b(I.class)) {
                                return;
                            }
                            try {
                                if (I.f15472f.a() && (k2 = C0097y.k(s.b(), false)) != null && k2.f3632g) {
                                    C0076c b9 = AbstractC0082i.b(s.a());
                                    String a2 = (b9 == null || b9.a() == null) ? null : b9.a();
                                    if (a2 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("advertiser_id", a2);
                                        bundle.putString("fields", "auto_event_setup_enabled");
                                        String str = z.f15587j;
                                        z u6 = C1073K.u(null, "app", null);
                                        u6.f15592d = bundle;
                                        JSONObject jSONObject = u6.c().f15444b;
                                        if (jSONObject != null) {
                                            H h10 = I.f15473g;
                                            h10.f15465c = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                                            h10.f15466d = j9;
                                            I.f15467a.m(h10);
                                        }
                                    }
                                }
                                I.f15469c.set(false);
                            } catch (Throwable th) {
                                O2.a.a(th, I.class);
                            }
                        }
                    });
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void e() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            if (s.f15577o.get()) {
                if (f15468b.compareAndSet(false, true)) {
                    SharedPreferences sharedPreferences = s.a().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                    kotlin.jvm.internal.k.e(sharedPreferences, "getApplicationContext()\n…GS, Context.MODE_PRIVATE)");
                    f15475i = sharedPreferences;
                    H[] hArr = {f15471e, f15472f, f15470d};
                    if (!O2.a.b(this)) {
                        for (int i9 = 0; i9 < 3; i9++) {
                            try {
                                H h9 = hArr[i9];
                                if (h9 == f15473g) {
                                    d();
                                } else if (h9.f15465c == null) {
                                    k(h9);
                                    if (h9.f15465c == null) {
                                        g(h9);
                                    }
                                } else {
                                    m(h9);
                                }
                            } catch (Throwable th) {
                                O2.a.a(th, this);
                            }
                        }
                    }
                    d();
                    i();
                    h();
                }
            }
        } catch (Throwable th2) {
            O2.a.a(th2, this);
        }
    }

    public final Boolean f() {
        if (O2.a.b(this)) {
            return null;
        }
        try {
            l();
            try {
                Context a2 = s.a();
                ApplicationInfo applicationInfo = a2.getPackageManager().getApplicationInfo(a2.getPackageName(), 128);
                kotlin.jvm.internal.k.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    H h9 = f15471e;
                    if (bundle.containsKey(h9.f15464b)) {
                        return Boolean.valueOf(applicationInfo.metaData.getBoolean(h9.f15464b));
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                s sVar = s.f15565a;
            }
            return null;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return null;
        }
    }

    public final void g(H h9) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            l();
            try {
                Context a2 = s.a();
                ApplicationInfo applicationInfo = a2.getPackageManager().getApplicationInfo(a2.getPackageName(), 128);
                kotlin.jvm.internal.k.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(h9.f15464b)) {
                    return;
                }
                h9.f15465c = Boolean.valueOf(applicationInfo.metaData.getBoolean(h9.f15464b, h9.f15463a));
            } catch (PackageManager.NameNotFoundException unused) {
                s sVar = s.f15565a;
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00d8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9 A[Catch: all -> 0x00a8, TryCatch #1 {all -> 0x00a8, blocks: (B:4:0x000d, B:9:0x0017, B:13:0x0021, B:17:0x004e, B:19:0x0054, B:21:0x0058, B:23:0x0063, B:25:0x007a, B:29:0x008f, B:35:0x00b4, B:38:0x00df, B:40:0x00d9, B:47:0x00e5, B:48:0x00e8, B:50:0x00ea, B:51:0x00ed), top: B:3:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        int i9;
        int i10;
        Bundle bundle;
        ApplicationInfo applicationInfo;
        if (O2.a.b(this)) {
            return;
        }
        try {
            if (f15468b.get() && s.f15577o.get()) {
                Context a2 = s.a();
                int i11 = (f15470d.a() ? 1 : 0) | ((f15471e.a() ? 1 : 0) << 1) | ((f15472f.a() ? 1 : 0) << 2) | ((f15474h.a() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = f15475i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.k.k("userSettingPref");
                    throw null;
                }
                int i12 = 0;
                int i13 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i13 != i11) {
                    SharedPreferences sharedPreferences2 = f15475i;
                    if (sharedPreferences2 == null) {
                        kotlin.jvm.internal.k.k("userSettingPref");
                        throw null;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i11).apply();
                    try {
                        applicationInfo = a2.getPackageManager().getApplicationInfo(a2.getPackageName(), 128);
                        kotlin.jvm.internal.k.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                    } catch (PackageManager.NameNotFoundException unused) {
                        i9 = 0;
                    }
                    if (applicationInfo.metaData == null) {
                        i10 = 0;
                        C1196j c1196j = new C1196j(a2, (String) null);
                        bundle = new Bundle();
                        bundle.putInt("usage", i12);
                        bundle.putInt("initial", i10);
                        bundle.putInt("previous", i13);
                        bundle.putInt("current", i11);
                        if ((bundle.getInt("previous") & 2) != 0) {
                            return;
                        }
                        c1196j.g("fb_sdk_settings_changed", bundle);
                    }
                    String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                    boolean[] zArr = {true, true, true, true};
                    i10 = 0;
                    i9 = 0;
                    while (i12 < 4) {
                        try {
                            i9 |= (applicationInfo.metaData.containsKey(strArr[i12]) ? 1 : 0) << i12;
                            i10 |= (applicationInfo.metaData.getBoolean(strArr[i12], zArr[i12]) ? 1 : 0) << i12;
                            i12++;
                        } catch (PackageManager.NameNotFoundException unused2) {
                            i12 = i10;
                            i10 = i12;
                            i12 = i9;
                            C1196j c1196j2 = new C1196j(a2, (String) null);
                            bundle = new Bundle();
                            bundle.putInt("usage", i12);
                            bundle.putInt("initial", i10);
                            bundle.putInt("previous", i13);
                            bundle.putInt("current", i11);
                            if ((bundle.getInt("previous") & 2) != 0) {
                            }
                            c1196j2.g("fb_sdk_settings_changed", bundle);
                        }
                    }
                    i12 = i9;
                    C1196j c1196j22 = new C1196j(a2, (String) null);
                    bundle = new Bundle();
                    bundle.putInt("usage", i12);
                    bundle.putInt("initial", i10);
                    bundle.putInt("previous", i13);
                    bundle.putInt("current", i11);
                    if ((bundle.getInt("previous") & 2) != 0 && !c()) {
                        return;
                    }
                    c1196j22.g("fb_sdk_settings_changed", bundle);
                }
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void i() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            Context a2 = s.a();
            ApplicationInfo applicationInfo = a2.getPackageManager().getApplicationInfo(a2.getPackageName(), 128);
            kotlin.jvm.internal.k.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                if (!bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    Log.w("q2.I", "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (b()) {
                    return;
                }
                Log.w("q2.I", "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void k(H h9) {
        String str = StringUtils.EMPTY;
        if (O2.a.b(this)) {
            return;
        }
        try {
            l();
            try {
                SharedPreferences sharedPreferences = f15475i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.k.k("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(h9.f15464b, StringUtils.EMPTY);
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    h9.f15465c = Boolean.valueOf(jSONObject.getBoolean(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR));
                    h9.f15466d = jSONObject.getLong("last_timestamp");
                }
            } catch (JSONException unused) {
                s sVar = s.f15565a;
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void l() {
        if (O2.a.b(this)) {
            return;
        }
        try {
            if (f15468b.get()) {
            } else {
                throw new t("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }

    public final void m(H h9) {
        if (O2.a.b(this)) {
            return;
        }
        try {
            l();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, h9.f15465c);
                jSONObject.put("last_timestamp", h9.f15466d);
                SharedPreferences sharedPreferences = f15475i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.k.k("userSettingPref");
                    throw null;
                }
                sharedPreferences.edit().putString(h9.f15464b, jSONObject.toString()).apply();
                h();
            } catch (Exception unused) {
                s sVar = s.f15565a;
            }
        } catch (Throwable th) {
            O2.a.a(th, this);
        }
    }
}
