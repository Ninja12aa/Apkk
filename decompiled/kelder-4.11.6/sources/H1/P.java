package H1;

import N1.AbstractC0166g;
import N1.C0162c;
import N1.C0178t;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.facebook.appevents.InternalAppEventsLogger;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public static final P f1883a = new P();

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f1884b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f1885c = new AtomicBoolean(false);

    /* renamed from: d, reason: collision with root package name */
    public static final O f1886d = new O("com.facebook.sdk.AutoInitEnabled", true);

    /* renamed from: e, reason: collision with root package name */
    public static final O f1887e = new O("com.facebook.sdk.AutoLogAppEventsEnabled", true);

    /* renamed from: f, reason: collision with root package name */
    public static final O f1888f = new O("com.facebook.sdk.AdvertiserIDCollectionEnabled", true);

    /* renamed from: g, reason: collision with root package name */
    public static final O f1889g = new O("auto_event_setup_enabled", false);

    /* renamed from: h, reason: collision with root package name */
    public static final O f1890h = new O("com.facebook.sdk.MonitorEnabled", true);

    /* renamed from: i, reason: collision with root package name */
    public static SharedPreferences f1891i;

    public static final boolean b() {
        if (S1.a.b(P.class)) {
            return false;
        }
        try {
            f1883a.e();
            return f1888f.a();
        } catch (Throwable th) {
            S1.a.a(P.class, th);
            return false;
        }
    }

    public static final boolean c() {
        if (S1.a.b(P.class)) {
            return false;
        }
        try {
            P p6 = f1883a;
            p6.e();
            return p6.a();
        } catch (Throwable th) {
            S1.a.a(P.class, th);
            return false;
        }
    }

    public static final Boolean j() {
        SharedPreferences sharedPreferences;
        String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (S1.a.b(P.class)) {
            return null;
        }
        try {
            f1883a.l();
            try {
                sharedPreferences = f1891i;
            } catch (JSONException unused) {
                w wVar = w.f1987a;
            }
            if (sharedPreferences == null) {
                kotlin.jvm.internal.l.k("userSettingPref");
                throw null;
            }
            String string = sharedPreferences.getString(f1887e.f1880b, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
            if (string != null) {
                str = string;
            }
            if (str.length() > 0) {
                return Boolean.valueOf(new JSONObject(str).getBoolean("value"));
            }
            return null;
        } catch (Throwable th) {
            S1.a.a(P.class, th);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0042, code lost:
    
        if (r2 != null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a() {
        /*
            r4 = this;
            boolean r0 = S1.a.b(r4)
            r1 = 0
            if (r0 == 0) goto L8
            return r1
        L8:
            java.util.HashMap r0 = N1.w.c()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L59
            boolean r2 = r0.isEmpty()     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L15
            goto L59
        L15:
            java.lang.String r2 = "auto_log_app_events_enabled"
            java.lang.Object r2 = r0.get(r2)     // Catch: java.lang.Throwable -> L2c
            java.lang.Boolean r2 = (java.lang.Boolean) r2     // Catch: java.lang.Throwable -> L2c
            java.lang.String r3 = "auto_log_app_events_default"
            java.lang.Object r0 = r0.get(r3)     // Catch: java.lang.Throwable -> L2c
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L2c
            if (r2 == 0) goto L2e
            boolean r0 = r2.booleanValue()     // Catch: java.lang.Throwable -> L2c
            return r0
        L2c:
            r0 = move-exception
            goto L60
        L2e:
            boolean r2 = S1.a.b(r4)     // Catch: java.lang.Throwable -> L2c
            r3 = 0
            if (r2 == 0) goto L36
            goto L49
        L36:
            java.lang.Boolean r2 = j()     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L3e
        L3c:
            r3 = r2
            goto L49
        L3e:
            java.lang.Boolean r2 = r4.f()     // Catch: java.lang.Throwable -> L45
            if (r2 == 0) goto L49
            goto L3c
        L45:
            r2 = move-exception
            S1.a.a(r4, r2)     // Catch: java.lang.Throwable -> L2c
        L49:
            if (r3 == 0) goto L50
            boolean r0 = r3.booleanValue()     // Catch: java.lang.Throwable -> L2c
            return r0
        L50:
            if (r0 == 0) goto L57
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L2c
            return r0
        L57:
            r0 = 1
            return r0
        L59:
            H1.O r0 = H1.P.f1887e     // Catch: java.lang.Throwable -> L2c
            boolean r0 = r0.a()     // Catch: java.lang.Throwable -> L2c
            return r0
        L60:
            S1.a.a(r4, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: H1.P.a():boolean");
    }

    public final void d() {
        if (S1.a.b(this)) {
            return;
        }
        try {
            O o6 = f1889g;
            k(o6);
            final long currentTimeMillis = System.currentTimeMillis();
            if (o6.f1881c == null || currentTimeMillis - o6.f1882d >= 604800000) {
                o6.f1881c = null;
                o6.f1882d = 0L;
                if (f1885c.compareAndSet(false, true)) {
                    w.c().execute(new Runnable() { // from class: H1.N
                        @Override // java.lang.Runnable
                        public final void run() {
                            C0178t k6;
                            long j = currentTimeMillis;
                            if (S1.a.b(P.class)) {
                                return;
                            }
                            try {
                                if (P.f1888f.a() && (k6 = N1.w.k(w.b(), false)) != null && k6.f2717g) {
                                    C0162c b2 = AbstractC0166g.b(w.a());
                                    String a3 = (b2 == null || b2.a() == null) ? null : b2.a();
                                    if (a3 != null) {
                                        Bundle bundle = new Bundle();
                                        bundle.putString("advertiser_id", a3);
                                        bundle.putString("fields", "auto_event_setup_enabled");
                                        String str = F.j;
                                        F p6 = W2.u.p(null, "app", null);
                                        p6.f1840d = bundle;
                                        JSONObject jSONObject = p6.c().f1855b;
                                        if (jSONObject != null) {
                                            O o7 = P.f1889g;
                                            o7.f1881c = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                                            o7.f1882d = j;
                                            P.f1883a.m(o7);
                                        }
                                    }
                                }
                                P.f1885c.set(false);
                            } catch (Throwable th) {
                                S1.a.a(P.class, th);
                            }
                        }
                    });
                }
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void e() {
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (w.f2000o.get()) {
                if (f1884b.compareAndSet(false, true)) {
                    SharedPreferences sharedPreferences = w.a().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                    kotlin.jvm.internal.l.e(sharedPreferences, "getApplicationContext()\n…GS, Context.MODE_PRIVATE)");
                    f1891i = sharedPreferences;
                    O[] oArr = {f1887e, f1888f, f1886d};
                    if (!S1.a.b(this)) {
                        for (int i5 = 0; i5 < 3; i5++) {
                            try {
                                O o6 = oArr[i5];
                                if (o6 == f1889g) {
                                    d();
                                } else if (o6.f1881c == null) {
                                    k(o6);
                                    if (o6.f1881c == null) {
                                        g(o6);
                                    }
                                } else {
                                    m(o6);
                                }
                            } catch (Throwable th) {
                                S1.a.a(this, th);
                            }
                        }
                    }
                    d();
                    i();
                    h();
                }
            }
        } catch (Throwable th2) {
            S1.a.a(this, th2);
        }
    }

    public final Boolean f() {
        if (S1.a.b(this)) {
            return null;
        }
        try {
            l();
            try {
                Context a3 = w.a();
                ApplicationInfo applicationInfo = a3.getPackageManager().getApplicationInfo(a3.getPackageName(), 128);
                kotlin.jvm.internal.l.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle != null) {
                    O o6 = f1887e;
                    if (bundle.containsKey(o6.f1880b)) {
                        return Boolean.valueOf(applicationInfo.metaData.getBoolean(o6.f1880b));
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                w wVar = w.f1987a;
            }
            return null;
        } catch (Throwable th) {
            S1.a.a(this, th);
            return null;
        }
    }

    public final void g(O o6) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l();
            try {
                Context a3 = w.a();
                ApplicationInfo applicationInfo = a3.getPackageManager().getApplicationInfo(a3.getPackageName(), 128);
                kotlin.jvm.internal.l.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                Bundle bundle = applicationInfo.metaData;
                if (bundle == null || !bundle.containsKey(o6.f1880b)) {
                    return;
                }
                o6.f1881c = Boolean.valueOf(applicationInfo.metaData.getBoolean(o6.f1880b, o6.f1879a));
            } catch (PackageManager.NameNotFoundException unused) {
                w wVar = w.f1987a;
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void h() {
        int i5;
        int i6;
        ApplicationInfo applicationInfo;
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (f1884b.get() && w.f2000o.get()) {
                Context a3 = w.a();
                int i7 = 0;
                int i8 = (f1886d.a() ? 1 : 0) | ((f1887e.a() ? 1 : 0) << 1) | ((f1888f.a() ? 1 : 0) << 2) | ((f1890h.a() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = f1891i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.l.k("userSettingPref");
                    throw null;
                }
                int i9 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i9 != i8) {
                    SharedPreferences sharedPreferences2 = f1891i;
                    if (sharedPreferences2 == null) {
                        kotlin.jvm.internal.l.k("userSettingPref");
                        throw null;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i8).apply();
                    try {
                        applicationInfo = a3.getPackageManager().getApplicationInfo(a3.getPackageName(), 128);
                        kotlin.jvm.internal.l.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
                    } catch (PackageManager.NameNotFoundException unused) {
                        i5 = 0;
                    }
                    if (applicationInfo.metaData == null) {
                        i6 = 0;
                        InternalAppEventsLogger internalAppEventsLogger = new InternalAppEventsLogger(a3);
                        Bundle bundle = new Bundle();
                        bundle.putInt("usage", i7);
                        bundle.putInt("initial", i6);
                        bundle.putInt("previous", i9);
                        bundle.putInt("current", i8);
                        internalAppEventsLogger.logChangedSettingsEvent(bundle);
                    }
                    String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                    boolean[] zArr = {true, true, true, true};
                    i6 = 0;
                    i5 = 0;
                    while (i7 < 4) {
                        try {
                            i5 |= (applicationInfo.metaData.containsKey(strArr[i7]) ? 1 : 0) << i7;
                            i6 |= (applicationInfo.metaData.getBoolean(strArr[i7], zArr[i7]) ? 1 : 0) << i7;
                            i7++;
                        } catch (PackageManager.NameNotFoundException unused2) {
                            i7 = i6;
                            i6 = i7;
                            i7 = i5;
                            InternalAppEventsLogger internalAppEventsLogger2 = new InternalAppEventsLogger(a3);
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("usage", i7);
                            bundle2.putInt("initial", i6);
                            bundle2.putInt("previous", i9);
                            bundle2.putInt("current", i8);
                            internalAppEventsLogger2.logChangedSettingsEvent(bundle2);
                        }
                    }
                    i7 = i5;
                    InternalAppEventsLogger internalAppEventsLogger22 = new InternalAppEventsLogger(a3);
                    Bundle bundle22 = new Bundle();
                    bundle22.putInt("usage", i7);
                    bundle22.putInt("initial", i6);
                    bundle22.putInt("previous", i9);
                    bundle22.putInt("current", i8);
                    internalAppEventsLogger22.logChangedSettingsEvent(bundle22);
                }
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void i() {
        if (S1.a.b(this)) {
            return;
        }
        try {
            Context a3 = w.a();
            ApplicationInfo applicationInfo = a3.getPackageManager().getApplicationInfo(a3.getPackageName(), 128);
            kotlin.jvm.internal.l.e(applicationInfo, "ctx.packageManager.getAp…ageManager.GET_META_DATA)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle != null) {
                if (!bundle.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    Log.w("H1.P", "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (b()) {
                    return;
                }
                Log.w("H1.P", "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void k(O o6) {
        String str = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING;
        if (S1.a.b(this)) {
            return;
        }
        try {
            l();
            try {
                SharedPreferences sharedPreferences = f1891i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.l.k("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(o6.f1880b, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_STRING);
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    o6.f1881c = Boolean.valueOf(jSONObject.getBoolean("value"));
                    o6.f1882d = jSONObject.getLong("last_timestamp");
                }
            } catch (JSONException unused) {
                w wVar = w.f1987a;
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void l() {
        if (S1.a.b(this)) {
            return;
        }
        try {
            if (f1884b.get()) {
            } else {
                throw new x("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }

    public final void m(O o6) {
        if (S1.a.b(this)) {
            return;
        }
        try {
            l();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", o6.f1881c);
                jSONObject.put("last_timestamp", o6.f1882d);
                SharedPreferences sharedPreferences = f1891i;
                if (sharedPreferences == null) {
                    kotlin.jvm.internal.l.k("userSettingPref");
                    throw null;
                }
                sharedPreferences.edit().putString(o6.f1880b, jSONObject.toString()).apply();
                h();
            } catch (Exception unused) {
                w wVar = w.f1987a;
            }
        } catch (Throwable th) {
            S1.a.a(this, th);
        }
    }
}
