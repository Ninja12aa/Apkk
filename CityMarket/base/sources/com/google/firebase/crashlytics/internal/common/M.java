package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;
import com.medallia.digital.mobilesdk.W0;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: IdManager.java */
/* JADX INFO: loaded from: classes.dex */
public class M implements N {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f21529g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f21530h = Pattern.quote(W0.f24417c);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O f21531a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f21532b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final O7.e f21534d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final H f21535e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C2435c f21536f;

    public M(Context context, String str, O7.e eVar, H h10) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f21532b = context;
        this.f21533c = str;
        this.f21534d = eVar;
        this.f21535e = h10;
        this.f21531a = new O();
    }

    @NonNull
    public final synchronized String a(SharedPreferences sharedPreferences, String str) {
        String lowerCase;
        lowerCase = f21529g.matcher(UUID.randomUUID().toString()).replaceAll("").toLowerCase(Locale.US);
        p293s7.f.f35828b.f("Created new Crashlytics installation ID: " + lowerCase + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", lowerCase).putString("firebase.installation.id", str).apply();
        return lowerCase;
    }

    @NonNull
    public final L b(boolean z10) {
        String strA;
        v7.f.a aVar = p341v7.f.f36689d;
        aVar.getClass();
        String str = null;
        if (!((Boolean) new p341v7.e(aVar).invoke()).booleanValue()) {
            p293s7.f.f35828b.b("Must not be called on a main thread, was called on " + v7.f.a.a() + '.', null);
        }
        O7.e eVar = this.f21534d;
        if (z10) {
            try {
                strA = ((O7.h) W5.m.b(eVar.a(), 10000L, TimeUnit.MILLISECONDS)).a();
            } catch (Exception e10) {
                p293s7.f.f35828b.g("Error getting Firebase authentication token.", e10);
                strA = null;
            }
        } else {
            strA = null;
        }
        try {
            str = (String) W5.m.b(eVar.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e11) {
            p293s7.f.f35828b.g("Error getting Firebase installation id.", e11);
        }
        return new L(str, strA);
    }

    @NonNull
    public final synchronized N.a c() {
        String str;
        C2435c c2435c = this.f21536f;
        if (c2435c != null && (c2435c.f21570b != null || !this.f21535e.b())) {
            return this.f21536f;
        }
        p293s7.f fVar = p293s7.f.f35828b;
        fVar.f("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferences = this.f21532b.getSharedPreferences("com.google.firebase.crashlytics", 0);
        String string = sharedPreferences.getString("firebase.installation.id", null);
        fVar.f("Cached Firebase Installation ID: " + string);
        if (this.f21535e.b()) {
            L lB = b(false);
            fVar.f("Fetched Firebase Installation ID: " + lB.f21527a);
            if (lB.f21527a == null) {
                if (string == null) {
                    str = "SYN_" + UUID.randomUUID().toString();
                } else {
                    str = string;
                }
                lB = new L(str, null);
            }
            if (Objects.equals(lB.f21527a, string)) {
                this.f21536f = new C2435c(sharedPreferences.getString("crashlytics.installation.id", null), lB.f21527a, lB.f21528b);
            } else {
                this.f21536f = new C2435c(a(sharedPreferences, lB.f21527a), lB.f21527a, lB.f21528b);
            }
        } else if (string == null || !string.startsWith("SYN_")) {
            this.f21536f = new C2435c(a(sharedPreferences, "SYN_" + UUID.randomUUID().toString()), null, null);
        } else {
            this.f21536f = new C2435c(sharedPreferences.getString("crashlytics.installation.id", null), null, null);
        }
        fVar.f("Install IDs: " + this.f21536f);
        return this.f21536f;
    }

    public final String d() {
        String str;
        O o10 = this.f21531a;
        Context context = this.f21532b;
        synchronized (o10) {
            try {
                if (o10.f21537a == null) {
                    String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                    if (installerPackageName == null) {
                        installerPackageName = "";
                    }
                    o10.f21537a = installerPackageName;
                }
                str = "".equals(o10.f21537a) ? null : o10.f21537a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
