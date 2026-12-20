package com.google.firebase.crashlytics;

import A7.i;
import N7.a;
import O7.e;
import W5.K;
import W5.m;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.datastore.preferences.protobuf.C1443e;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.B;
import com.google.firebase.crashlytics.internal.common.C;
import com.google.firebase.crashlytics.internal.common.C2433a;
import com.google.firebase.crashlytics.internal.common.C2438f;
import com.google.firebase.crashlytics.internal.common.C2440h;
import com.google.firebase.crashlytics.internal.common.C2444l;
import com.google.firebase.crashlytics.internal.common.C2447o;
import com.google.firebase.crashlytics.internal.common.C2449q;
import com.google.firebase.crashlytics.internal.common.CallableC2456y;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.common.F;
import com.google.firebase.crashlytics.internal.common.H;
import com.google.firebase.crashlytics.internal.common.M;
import com.google.firebase.crashlytics.internal.common.RunnableC2453v;
import com.google.firebase.crashlytics.internal.common.RunnableC2457z;
import com.google.firebase.crashlytics.internal.common.Z;
import com.google.firebase.crashlytics.internal.common.a0;
import com.google.firebase.crashlytics.internal.settings.g;
import com.google.firebase.crashlytics.internal.settings.j;
import com.google.firebase.sessions.api.SessionSubscriber;
import com.medallia.digital.mobilesdk.W0;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import p174kotlin.jvm.internal.Intrinsics;
import p183l7.f;
import p183l7.h;
import p261q7.q;
import p277r7.b;
import p293s7.c;
import p293s7.d;
import p357w7.o;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseCrashlytics {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f21472a;

    private FirebaseCrashlytics(@NonNull B b10) {
        this.f21472a = b10;
    }

    public static FirebaseCrashlytics a(@NonNull f fVar, @NonNull e eVar, @NonNull a<p293s7.a> aVar, @NonNull a<p213n7.a> aVar2, @NonNull a<X7.a> aVar3, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) {
        p341v7.f fVar2;
        B b10;
        IOException iOException;
        NetworkInfo activeNetworkInfo;
        fVar.a();
        Context context = fVar.f33069a;
        String packageName = context.getPackageName();
        p293s7.f fVar3 = p293s7.f.f35828b;
        fVar3.e("Initializing Firebase Crashlytics 21.0.1 for " + packageName);
        p341v7.f fVar4 = new p341v7.f(executorService, executorService2);
        i iVar = new i(context);
        H h10 = new H(fVar);
        M m10 = new M(context, packageName, eVar, h10);
        c cVar = new c(aVar);
        b bVar = new b(aVar2);
        C2444l subscriber = new C2444l(h10, iVar);
        com.google.firebase.sessions.api.a aVar4 = com.google.firebase.sessions.api.a.f22443a;
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        SessionSubscriber.Name name = SessionSubscriber.Name.CRASHLYTICS;
        com.google.firebase.sessions.api.a.f22443a.getClass();
        com.google.firebase.sessions.api.a.C0277a c0277aA = com.google.firebase.sessions.api.a.a(name);
        if (c0277aA.f22446b != null) {
            Log.d("FirebaseSessions", "Subscriber " + name + " already registered.");
        } else {
            c0277aA.f22446b = subscriber;
            Log.d("FirebaseSessions", "Subscriber " + name + " registered.");
            c0277aA.f22445a.countDown();
        }
        B b11 = new B(fVar, m10, cVar, h10, new p277r7.a(bVar), new I9.a(bVar, 22), iVar, subscriber, new p293s7.i(aVar3), fVar4);
        p341v7.f fVar5 = b11.f21491p;
        fVar.a();
        String str = fVar.f33071c.f33085b;
        int iF = CommonUtils.f(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iF == 0) {
            iF = CommonUtils.f(context, "com.crashlytics.android.build_id", "string");
        }
        String string = iF != 0 ? context.getResources().getString(iF) : null;
        ArrayList<C2438f> arrayList = new ArrayList();
        int iF2 = CommonUtils.f(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iF3 = CommonUtils.f(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iF4 = CommonUtils.f(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iF2 == 0 || iF3 == 0 || iF4 == 0) {
            fVar2 = fVar5;
            b10 = b11;
            String str2 = String.format("Could not find resources: %d %d %d", Integer.valueOf(iF2), Integer.valueOf(iF3), Integer.valueOf(iF4));
            iOException = null;
            fVar3.b(str2, null);
        } else {
            String[] stringArray = context.getResources().getStringArray(iF2);
            String[] stringArray2 = context.getResources().getStringArray(iF3);
            String[] stringArray3 = context.getResources().getStringArray(iF4);
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i10 = 0;
                while (i10 < stringArray3.length) {
                    arrayList.add(new C2438f(stringArray[i10], stringArray2[i10], stringArray3[i10]));
                    i10++;
                    fVar5 = fVar5;
                    b11 = b11;
                }
                fVar2 = fVar5;
                b10 = b11;
            } else {
                fVar2 = fVar5;
                b10 = b11;
                fVar3.b(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)), null);
            }
            iOException = null;
        }
        p293s7.f.f35828b.b("Mapping file ID is: " + string, iOException);
        for (C2438f c2438f : arrayList) {
            p293s7.f fVar6 = p293s7.f.f35828b;
            StringBuilder sbQ = C1443e.q("Build id for ", c2438f.f21574a, " on ");
            sbQ.append(c2438f.f21575b);
            sbQ.append(": ");
            sbQ.append(c2438f.f21576c);
            fVar6.b(sbQ.toString(), null);
        }
        p293s7.e eVar2 = new p293s7.e(context);
        try {
            String packageName2 = context.getPackageName();
            String strD = m10.d();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName2, 0);
            String string2 = Build.VERSION.SDK_INT >= 28 ? Long.toString(packageInfo.getLongVersionCode()) : Integer.toString(packageInfo.versionCode);
            String str3 = packageInfo.versionName;
            if (str3 == null) {
                str3 = "0.0";
            }
            C2433a c2433a = new C2433a(str, string, arrayList, strD, packageName2, string2, str3, eVar2);
            p293s7.f.f35828b.f("Installer package name is: " + c2433a.f21560d);
            p404z7.b bVar2 = new p404z7.b();
            String strD2 = m10.d();
            a0 a0Var = new a0();
            g gVar = new g(a0Var);
            com.google.firebase.crashlytics.internal.settings.a aVar5 = new com.google.firebase.crashlytics.internal.settings.a(iVar);
            Locale locale = Locale.US;
            com.google.firebase.crashlytics.internal.settings.c cVar2 = new com.google.firebase.crashlytics.internal.settings.c(android.support.v4.media.session.c.k("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str, "/settings"), bVar2);
            String str4 = Build.MANUFACTURER;
            String str5 = M.f21530h;
            String strL = Dc.a.l(str4.replaceAll(str5, ""), W0.f24417c, Build.MODEL.replaceAll(str5, ""));
            String strReplaceAll = Build.VERSION.INCREMENTAL.replaceAll(str5, "");
            String strReplaceAll2 = Build.VERSION.RELEASE.replaceAll(str5, "");
            int iF5 = CommonUtils.f(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (iF5 == 0) {
                iF5 = CommonUtils.f(context, "com.crashlytics.android.build_id", "string");
            }
            String string3 = iF5 != 0 ? context.getResources().getString(iF5) : null;
            String str6 = c2433a.f21563g;
            String str7 = c2433a.f21562f;
            String[] strArr = {string3, str, str6, str7};
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < 4; i11++) {
                String str8 = strArr[i11];
                if (str8 != null) {
                    arrayList2.add(str8.replace("-", "").toLowerCase(Locale.US));
                }
            }
            Collections.sort(arrayList2);
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                sb2.append((String) it.next());
            }
            String string4 = sb2.toString();
            com.google.firebase.crashlytics.internal.settings.f fVar7 = new com.google.firebase.crashlytics.internal.settings.f(context, new j(str, strL, strReplaceAll, strReplaceAll2, m10, string4.length() > 0 ? CommonUtils.j(string4) : null, str6, str7, DeliveryMechanism.determineFrom(strD2).getId()), a0Var, gVar, aVar5, cVar2, h10);
            fVar7.c(fVar4).d(executorService3, new h(4));
            B b12 = b10;
            i iVar2 = b12.f21485j;
            Context context2 = b12.f21476a;
            if (!CommonUtils.d(context2, "com.google.firebase.crashlytics.RequireBuildId", CommonUtils.d(context2, "com.crashlytics.RequireBuildId", true))) {
                p293s7.f.f35828b.f("Configured not to require a build ID.");
            } else if (TextUtils.isEmpty(c2433a.f21558b)) {
                Log.e("FirebaseCrashlytics", ".");
                Log.e("FirebaseCrashlytics", ".     |  | ");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".   \\ |  | /");
                Log.e("FirebaseCrashlytics", ".    \\    /");
                Log.e("FirebaseCrashlytics", ".     \\  /");
                Log.e("FirebaseCrashlytics", ".      \\/");
                Log.e("FirebaseCrashlytics", ".");
                Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                Log.e("FirebaseCrashlytics", ".");
                Log.e("FirebaseCrashlytics", ".      /\\");
                Log.e("FirebaseCrashlytics", ".     /  \\");
                Log.e("FirebaseCrashlytics", ".    /    \\");
                Log.e("FirebaseCrashlytics", ".   / |  | \\");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".     |  |");
                Log.e("FirebaseCrashlytics", ".");
                throw new IllegalStateException("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
            }
            String str9 = new C2440h().f21582a;
            try {
                b12.f21481f = new C("crash_marker", iVar2);
                b12.f21480e = new C("initialization_marker", iVar2);
                p341v7.f fVar8 = fVar2;
                o oVar = new o(str9, iVar2, fVar8);
                p357w7.f fVar9 = new p357w7.f(iVar2);
                C7.a aVar6 = new C7.a(1024, new C7.c(10));
                p293s7.i iVar3 = b12.f21490o;
                iVar3.getClass();
                ((q) iVar3.f35831a).c(new p246p8.a(new d(oVar)));
                b12.f21483h = new C2449q(b12.f21476a, b12.f21484i, b12.f21477b, b12.f21485j, b12.f21481f, c2433a, oVar, fVar9, Z.d(b12.f21476a, b12.f21484i, b12.f21485j, c2433a, fVar9, oVar, aVar6, fVar7, b12.f21478c, b12.f21488m, b12.f21491p), b12.f21489n, b12.f21487l, b12.f21488m, b12.f21491p);
                C c10 = b12.f21480e;
                i iVar4 = c10.f21493b;
                iVar4.getClass();
                boolean zExists = new File(iVar4.f164c, c10.f21492a).exists();
                try {
                    b12.f21482g = Boolean.TRUE.equals((Boolean) fVar8.f36690a.f36686a.submit(new L7.d(b12, 2)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                    b12.f21482g = false;
                }
                C2449q c2449q = b12.f21483h;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                c2449q.f21612o = fVar7;
                c2449q.f21602e.f36690a.a(new A3.d(28, c2449q, str9));
                F f10 = new F(new C2447o(c2449q), fVar7, defaultUncaughtExceptionHandler, c2449q.f21607j);
                c2449q.f21611n = f10;
                Thread.setDefaultUncaughtExceptionHandler(f10);
                if (Build.VERSION.SDK_INT >= 37) {
                    b12.f21483h.g(str9);
                }
                if (!zExists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    p293s7.f.f35828b.b("Successfully configured exception handler.", null);
                    fVar8.f36690a.a(new RunnableC2453v(b12, fVar7, 1));
                } else {
                    p293s7.f.f35828b.b("Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    b12.b(fVar7);
                }
            } catch (Exception e10) {
                p293s7.f.f35828b.c("Crashlytics was not started due to an exception during initialization", e10);
                b12.f21483h = null;
            }
            return new FirebaseCrashlytics(b12);
        } catch (PackageManager.NameNotFoundException e11) {
            p293s7.f.f35828b.c("Error retrieving app package info.", e11);
            return null;
        }
    }

    @NonNull
    public static FirebaseCrashlytics getInstance() {
        FirebaseCrashlytics firebaseCrashlytics = (FirebaseCrashlytics) f.e().c(FirebaseCrashlytics.class);
        if (firebaseCrashlytics != null) {
            return firebaseCrashlytics;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    @NonNull
    public Task<Boolean> checkForUnsentReports() {
        C2449q c2449q = this.f21472a.f21483h;
        if (c2449q.f21616s.compareAndSet(false, true)) {
            return c2449q.f21613p.f8920a;
        }
        p293s7.f.f35828b.g("checkForUnsentReports should only be called once per execution.", null);
        return m.e(Boolean.FALSE);
    }

    public void deleteUnsentReports() {
        C2449q c2449q = this.f21472a.f21483h;
        c2449q.f21614q.d(Boolean.FALSE);
        K k10 = c2449q.f21615r.f8920a;
    }

    public boolean didCrashOnPreviousExecution() {
        return this.f21472a.f21482g;
    }

    public boolean isCrashlyticsCollectionEnabled() {
        return this.f21472a.f21477b.b();
    }

    public void log(@NonNull String str) {
        B b10 = this.f21472a;
        b10.getClass();
        b10.f21491p.f36690a.b(new CallableC2456y(b10, System.currentTimeMillis() - b10.f21479d, str));
    }

    public void recordException(@NonNull Throwable th) {
        if (th == null) {
            p293s7.f.f35828b.g("A null value was passed to recordException. Ignoring.", null);
            return;
        }
        Map mapEmptyMap = Collections.emptyMap();
        B b10 = this.f21472a;
        b10.f21491p.f36690a.a(new Cc.g(5, b10, th, mapEmptyMap));
    }

    public void recordException(@NonNull Throwable th, @NonNull p277r7.d dVar) {
        if (th == null) {
            p293s7.f.f35828b.g("A null value was passed to recordException. Ignoring.", null);
            return;
        }
        HashMap map = dVar.f35667a;
        B b10 = this.f21472a;
        b10.f21491p.f36690a.a(new Cc.g(5, b10, th, map));
    }

    public void sendUnsentReports() {
        C2449q c2449q = this.f21472a.f21483h;
        c2449q.f21614q.d(Boolean.TRUE);
        K k10 = c2449q.f21615r.f8920a;
    }

    public void setCrashlyticsCollectionEnabled(Boolean bool) {
        this.f21472a.d(bool);
    }

    public void setCrashlyticsCollectionEnabled(boolean z10) {
        this.f21472a.d(Boolean.valueOf(z10));
    }

    public void setCustomKey(@NonNull String str, double d10) {
        this.f21472a.e(str, Double.toString(d10));
    }

    public void setCustomKey(@NonNull String str, float f10) {
        this.f21472a.e(str, Float.toString(f10));
    }

    public void setCustomKey(@NonNull String str, int i10) {
        this.f21472a.e(str, Integer.toString(i10));
    }

    public void setCustomKey(@NonNull String str, long j10) {
        this.f21472a.e(str, Long.toString(j10));
    }

    public void setCustomKey(@NonNull String str, @NonNull String str2) {
        this.f21472a.e(str, str2);
    }

    public void setCustomKey(@NonNull String str, boolean z10) {
        this.f21472a.e(str, Boolean.toString(z10));
    }

    public void setCustomKeys(@NonNull p277r7.d dVar) {
        HashMap map = dVar.f35667a;
        B b10 = this.f21472a;
        b10.getClass();
        if (map.isEmpty()) {
            return;
        }
        b10.f21491p.f36690a.a(new RunnableC2457z(0, b10, map));
    }

    public void setUserId(@NonNull String str) {
        B b10 = this.f21472a;
        b10.f21491p.f36690a.a(new A3.d(29, b10, str));
    }
}
