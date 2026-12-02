package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.firebase.installations.FirebaseInstallationsApi;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class t implements InstallIdProvider {

    /* renamed from: g, reason: collision with root package name */
    private static final Pattern f10519g = Pattern.compile("[^\\p{Alnum}]");

    /* renamed from: h, reason: collision with root package name */
    private static final String f10520h = Pattern.quote("/");

    /* renamed from: a, reason: collision with root package name */
    private final u f10521a;

    /* renamed from: b, reason: collision with root package name */
    private final Context f10522b;

    /* renamed from: c, reason: collision with root package name */
    private final String f10523c;

    /* renamed from: d, reason: collision with root package name */
    private final FirebaseInstallationsApi f10524d;

    /* renamed from: e, reason: collision with root package name */
    private final p f10525e;

    /* renamed from: f, reason: collision with root package name */
    private String f10526f;

    public t(Context context, String str, FirebaseInstallationsApi firebaseInstallationsApi, p pVar) {
        if (context != null) {
            if (str != null) {
                this.f10522b = context;
                this.f10523c = str;
                this.f10524d = firebaseInstallationsApi;
                this.f10525e = pVar;
                this.f10521a = new u();
                return;
            }
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        throw new IllegalArgumentException("appContext must not be null");
    }

    private synchronized String b(String str, SharedPreferences sharedPreferences) {
        String e6;
        e6 = e(UUID.randomUUID().toString());
        n3.e.f().i("Created new Crashlytics installation ID: " + e6 + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", e6).putString("firebase.installation.id", str).apply();
        return e6;
    }

    static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    private String d() {
        try {
            return (String) e0.b(this.f10524d.getId());
        } catch (Exception e6) {
            n3.e.f().l("Failed to retrieve Firebase Installations ID.", e6);
            return null;
        }
    }

    private static String e(String str) {
        if (str == null) {
            return null;
        }
        return f10519g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    static boolean k(String str) {
        if (str != null && str.startsWith("SYN_")) {
            return true;
        }
        return false;
    }

    private String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String m(String str) {
        return str.replaceAll(f10520h, "");
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider
    public synchronized String a() {
        try {
            String str = this.f10526f;
            if (str != null) {
                return str;
            }
            n3.e.f().i("Determining Crashlytics installation ID...");
            SharedPreferences r6 = g.r(this.f10522b);
            String string = r6.getString("firebase.installation.id", null);
            n3.e.f().i("Cached Firebase Installation ID: " + string);
            if (this.f10525e.d()) {
                String d6 = d();
                n3.e.f().i("Fetched Firebase Installation ID: " + d6);
                if (d6 == null) {
                    if (string == null) {
                        d6 = c();
                    } else {
                        d6 = string;
                    }
                }
                if (d6.equals(string)) {
                    this.f10526f = l(r6);
                } else {
                    this.f10526f = b(d6, r6);
                }
            } else if (k(string)) {
                this.f10526f = l(r6);
            } else {
                this.f10526f = b(c(), r6);
            }
            if (this.f10526f == null) {
                n3.e.f().k("Unable to determine Crashlytics Install Id, creating a new one.");
                this.f10526f = b(c(), r6);
            }
            n3.e.f().i("Crashlytics installation ID: " + this.f10526f);
            return this.f10526f;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String f() {
        return this.f10523c;
    }

    public String g() {
        return this.f10521a.a(this.f10522b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }
}
