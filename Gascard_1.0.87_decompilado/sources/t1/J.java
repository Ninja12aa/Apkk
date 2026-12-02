package t1;

import M1.AbstractC0138j;
import M1.C0131c;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.libraries.barhopper.RecognitionOptions;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import o4.C1501b;
import org.json.JSONException;
import org.json.JSONObject;
import u1.C1776k;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public static final J f12909a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f12910b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f12911c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public static final I f12912d = new I("com.facebook.sdk.AutoInitEnabled", true);

    /* renamed from: e, reason: collision with root package name */
    public static final I f12913e = new I("com.facebook.sdk.AutoLogAppEventsEnabled", true);

    /* renamed from: f, reason: collision with root package name */
    public static final I f12914f = new I("com.facebook.sdk.AdvertiserIDCollectionEnabled", true);

    /* renamed from: g, reason: collision with root package name */
    public static final I f12915g = new I("auto_event_setup_enabled", false);

    /* renamed from: h, reason: collision with root package name */
    public static final I f12916h = new I("com.facebook.sdk.MonitorEnabled", true);

    /* renamed from: i, reason: collision with root package name */
    public static SharedPreferences f12917i;

    public static final boolean b() {
        if (R1.a.b(J.class)) {
            return false;
        }
        try {
            f12909a.e();
            return f12914f.a();
        } catch (Throwable th) {
            R1.a.a(th, J.class);
            return false;
        }
    }

    public static final boolean c() {
        if (R1.a.b(J.class)) {
            return false;
        }
        try {
            J j = f12909a;
            j.e();
            return j.a();
        } catch (Throwable th) {
            R1.a.a(th, J.class);
            return false;
        }
    }

    public static final Boolean j() {
        SharedPreferences sharedPreferences;
        String str = "";
        if (R1.a.b(J.class)) {
            return null;
        }
        try {
            f12909a.l();
            try {
                sharedPreferences = f12917i;
            } catch (JSONException unused) {
                s sVar = s.f12996a;
            }
            if (sharedPreferences != null) {
                String string = sharedPreferences.getString(f12913e.f12906b, "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    return Boolean.valueOf(new JSONObject(str).getBoolean("value"));
                }
                return null;
            }
            G5.i.i("userSettingPref");
            throw null;
        } catch (Throwable th) {
            R1.a.a(th, J.class);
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
        if (R1.a.b(this)) {
            return false;
        }
        try {
            HashMap c6 = M1.D.c();
            if (c6 != null && !c6.isEmpty()) {
                Boolean bool = (Boolean) c6.get("auto_log_app_events_enabled");
                Boolean bool2 = (Boolean) c6.get("auto_log_app_events_default");
                if (bool != null) {
                    return bool.booleanValue();
                }
                Boolean bool3 = null;
                if (!R1.a.b(this)) {
                    try {
                        Boolean j = j();
                        if (j == null) {
                            j = f();
                        }
                        bool3 = j;
                    } catch (Throwable th) {
                        R1.a.a(th, this);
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
            return f12913e.a();
        } catch (Throwable th2) {
            R1.a.a(th2, this);
            return false;
        }
    }

    public final void d() {
        if (!R1.a.b(this)) {
            try {
                I i6 = f12915g;
                k(i6);
                final long currentTimeMillis = System.currentTimeMillis();
                if (i6.f12907c == null || currentTimeMillis - i6.f12908d >= 604800000) {
                    i6.f12907c = null;
                    i6.f12908d = 0L;
                    if (!f12911c.compareAndSet(false, true)) {
                        return;
                    }
                    s.c().execute(new Runnable() { // from class: t1.H
                        @Override // java.lang.Runnable
                        public final void run() {
                            M1.A k6;
                            String str;
                            long j = currentTimeMillis;
                            if (R1.a.b(J.class)) {
                                return;
                            }
                            try {
                                if (J.f12914f.a() && (k6 = M1.D.k(s.b(), false)) != null && k6.f1971g) {
                                    C0131c a6 = AbstractC0138j.a(s.a());
                                    if (a6 != null && a6.a() != null) {
                                        str = a6.a();
                                    } else {
                                        str = null;
                                    }
                                    if (str != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("advertiser_id", str);
                                        bundle.putString("fields", "auto_event_setup_enabled");
                                        String str2 = C1693A.j;
                                        C1693A v6 = C1501b.v(null, "app", null);
                                        v6.f12879d = bundle;
                                        JSONObject jSONObject = v6.c().f12894b;
                                        if (jSONObject != null) {
                                            I i7 = J.f12915g;
                                            i7.f12907c = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                                            i7.f12908d = j;
                                            J.f12909a.m(i7);
                                        }
                                    }
                                }
                                J.f12911c.set(false);
                            } catch (Throwable th) {
                                R1.a.a(th, J.class);
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final void e() {
        if (!R1.a.b(this)) {
            try {
                if (s.f13009o.get()) {
                    if (f12910b.compareAndSet(false, true)) {
                        SharedPreferences sharedPreferences = s.a().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                        G5.i.e("getApplicationContext()\n…GS, Context.MODE_PRIVATE)", sharedPreferences);
                        f12917i = sharedPreferences;
                        I[] iArr = {f12913e, f12914f, f12912d};
                        if (!R1.a.b(this)) {
                            for (int i6 = 0; i6 < 3; i6++) {
                                try {
                                    I i7 = iArr[i6];
                                    if (i7 == f12915g) {
                                        d();
                                    } else if (i7.f12907c == null) {
                                        k(i7);
                                        if (i7.f12907c == null) {
                                            g(i7);
                                        }
                                    } else {
                                        m(i7);
                                    }
                                } catch (Throwable th) {
                                    R1.a.a(th, this);
                                }
                            }
                        }
                        d();
                        i();
                        h();
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, this);
            }
        }
    }

    public final Boolean f() {
        if (R1.a.b(this)) {
            return null;
        }
        try {
            l();
            try {
                Context a6 = s.a();
                ApplicationInfo applicationInfo = a6.getPackageManager().getApplicationInfo(a6.getPackageName(), RecognitionOptions.ITF);
                G5.i.e("ctx.packageManager.getAp…ageManager.GET_META_DATA)", applicationInfo);
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    I i6 = f12913e;
                    if (bundle.containsKey(i6.f12906b)) {
                        return Boolean.valueOf(applicationInfo.metaData.getBoolean(i6.f12906b));
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                s sVar = s.f12996a;
            }
            return null;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return null;
        }
    }

    public final void g(I i6) {
        String str = i6.f12906b;
        if (!R1.a.b(this)) {
            try {
                l();
                try {
                    Context a6 = s.a();
                    ApplicationInfo applicationInfo = a6.getPackageManager().getApplicationInfo(a6.getPackageName(), RecognitionOptions.ITF);
                    G5.i.e("ctx.packageManager.getAp…ageManager.GET_META_DATA)", applicationInfo);
                    Bundle bundle = applicationInfo.metaData;
                    if (bundle != null && bundle.containsKey(str)) {
                        i6.f12907c = Boolean.valueOf(applicationInfo.metaData.getBoolean(str, i6.f12905a));
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    s sVar = s.f12996a;
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00db A[Catch: all -> 0x00aa, TryCatch #1 {all -> 0x00aa, blocks: (B:4:0x000c, B:9:0x0016, B:13:0x0020, B:17:0x004d, B:19:0x0053, B:21:0x0057, B:23:0x0062, B:25:0x0079, B:29:0x0090, B:33:0x00b0, B:38:0x00db, B:41:0x00e3, B:48:0x00e7, B:49:0x00ea, B:51:0x00ec, B:52:0x00ef), top: B:3:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        int i6;
        int i7;
        Bundle bundle;
        boolean z3;
        ApplicationInfo applicationInfo;
        if (!R1.a.b(this)) {
            try {
                if (f12910b.get() && s.f13009o.get()) {
                    Context a6 = s.a();
                    int i8 = (f12912d.a() ? 1 : 0) | ((f12913e.a() ? 1 : 0) << 1) | ((f12914f.a() ? 1 : 0) << 2) | ((f12916h.a() ? 1 : 0) << 3);
                    SharedPreferences sharedPreferences = f12917i;
                    if (sharedPreferences != null) {
                        int i9 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                        if (i9 != i8) {
                            SharedPreferences sharedPreferences2 = f12917i;
                            if (sharedPreferences2 != null) {
                                sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i8).apply();
                                try {
                                    applicationInfo = a6.getPackageManager().getApplicationInfo(a6.getPackageName(), RecognitionOptions.ITF);
                                    G5.i.e("ctx.packageManager.getAp…ageManager.GET_META_DATA)", applicationInfo);
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                                if (applicationInfo.metaData != null) {
                                    String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                                    boolean[] zArr = {true, true, true, true};
                                    i6 = 0;
                                    i7 = 0;
                                    for (int i10 = 0; i10 < 4; i10++) {
                                        try {
                                            i7 |= (applicationInfo.metaData.containsKey(strArr[i10]) ? 1 : 0) << i10;
                                            i6 |= (applicationInfo.metaData.getBoolean(strArr[i10], zArr[i10]) ? 1 : 0) << i10;
                                        } catch (PackageManager.NameNotFoundException unused2) {
                                        }
                                    }
                                    C1776k c1776k = new C1776k(a6, (String) null);
                                    bundle = new Bundle();
                                    bundle.putInt("usage", i7);
                                    bundle.putInt("initial", i6);
                                    bundle.putInt("previous", i9);
                                    bundle.putInt("current", i8);
                                    if ((bundle.getInt("previous") & 2) == 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (!z3) {
                                        s sVar = s.f12996a;
                                        if (!c()) {
                                            return;
                                        }
                                    }
                                    c1776k.g("fb_sdk_settings_changed", bundle);
                                    return;
                                }
                                i6 = 0;
                                i7 = 0;
                                C1776k c1776k2 = new C1776k(a6, (String) null);
                                bundle = new Bundle();
                                bundle.putInt("usage", i7);
                                bundle.putInt("initial", i6);
                                bundle.putInt("previous", i9);
                                bundle.putInt("current", i8);
                                if ((bundle.getInt("previous") & 2) == 0) {
                                }
                                if (!z3) {
                                }
                                c1776k2.g("fb_sdk_settings_changed", bundle);
                                return;
                            }
                            G5.i.i("userSettingPref");
                            throw null;
                        }
                        return;
                    }
                    G5.i.i("userSettingPref");
                    throw null;
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final void i() {
        if (!R1.a.b(this)) {
            try {
                Context a6 = s.a();
                ApplicationInfo applicationInfo = a6.getPackageManager().getApplicationInfo(a6.getPackageName(), RecognitionOptions.ITF);
                G5.i.e("ctx.packageManager.getAp…ageManager.GET_META_DATA)", applicationInfo);
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    if (!bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                        Log.w("t1.J", "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                    }
                    if (!b()) {
                        Log.w("t1.J", "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final void k(I i6) {
        String str = "";
        if (!R1.a.b(this)) {
            try {
                l();
                try {
                    SharedPreferences sharedPreferences = f12917i;
                    if (sharedPreferences != null) {
                        String string = sharedPreferences.getString(i6.f12906b, "");
                        if (string != null) {
                            str = string;
                        }
                        if (str.length() > 0) {
                            JSONObject jSONObject = new JSONObject(str);
                            i6.f12907c = Boolean.valueOf(jSONObject.getBoolean("value"));
                            i6.f12908d = jSONObject.getLong("last_timestamp");
                            return;
                        }
                        return;
                    }
                    G5.i.i("userSettingPref");
                    throw null;
                } catch (JSONException unused) {
                    s sVar = s.f12996a;
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final void l() {
        if (!R1.a.b(this)) {
            try {
                if (f12910b.get()) {
                } else {
                    throw new n("The UserSettingManager has not been initialized successfully");
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }

    public final void m(I i6) {
        if (!R1.a.b(this)) {
            try {
                l();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("value", i6.f12907c);
                    jSONObject.put("last_timestamp", i6.f12908d);
                    SharedPreferences sharedPreferences = f12917i;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString(i6.f12906b, jSONObject.toString()).apply();
                        h();
                    } else {
                        G5.i.i("userSettingPref");
                        throw null;
                    }
                } catch (Exception unused) {
                    s sVar = s.f12996a;
                }
            } catch (Throwable th) {
                R1.a.a(th, this);
            }
        }
    }
}
