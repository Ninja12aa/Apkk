package com.google.android.gms.internal.measurement;

import S5.C1158p3;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p275r5.C3247p;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C1860s6 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile C1860s6 f18335i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p370x5.b f18336a = p370x5.b.f37341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ExecutorService f18337b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AppMeasurementSdk f18338c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f18339d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f18340e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f18341f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile InterfaceC1758m5 f18342g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile long f18343h;

    public C1860s6(Context context, Bundle bundle) {
        C1657g5 c1657g5 = C1674h5.f18044a;
        ThreadFactoryC1556a6 threadFactoryC1556a6 = new ThreadFactoryC1556a6(this);
        c1657g5.getClass();
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactoryC1556a6);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f18337b = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f18338c = new AppMeasurementSdk(this);
        this.f18339d = new ArrayList();
        try {
            if (S5.Z3.a(context, C1158p3.a(context)) != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, C1860s6.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    this.f18341f = true;
                    Log.w("FA", "Disabling data collection. Found google_app_id in strings.xml but Google Analytics for Firebase is missing. Add Google Analytics for Firebase to resume data collection.");
                    return;
                }
            }
        } catch (IllegalStateException unused2) {
        }
        a(new N5(this, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            Log.w("FA", "Unable to register lifecycle notifications. Application null.");
        } else {
            application.registerActivityLifecycleCallbacks(new C1843r6(this));
        }
    }

    public static C1860s6 c(Context context, Bundle bundle) {
        C3247p.h(context);
        if (f18335i == null) {
            synchronized (C1860s6.class) {
                try {
                    if (f18335i == null) {
                        f18335i = new C1860s6(context, bundle == null ? new Bundle() : new Bundle(bundle));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f18335i;
    }

    public final void a(AbstractRunnableC1692i6 abstractRunnableC1692i6) {
        this.f18337b.execute(abstractRunnableC1692i6);
    }

    public final void b(Throwable th, boolean z10, boolean z11) {
        this.f18341f |= z10;
        if (z10) {
            Log.w("FA", "Data collection startup failed. No data will be collected.", th);
            return;
        }
        if (z11) {
            a(new Z5(this, false, 5, "Error with data collection. Data lost.", th, null, null));
        }
        Log.w("FA", "Error with data collection. Data lost.", th);
    }

    public final long d() {
        BinderC1707j5 binderC1707j5 = new BinderC1707j5();
        a(new U5(this, binderC1707j5));
        Long l9 = (Long) BinderC1707j5.U3(binderC1707j5.T3(500L), Long.class);
        if (l9 != null) {
            return l9.longValue();
        }
        long jNanoTime = System.nanoTime();
        this.f18336a.getClass();
        long jNextLong = new Random(jNanoTime ^ System.currentTimeMillis()).nextLong();
        int i10 = this.f18340e + 1;
        this.f18340e = i10;
        return jNextLong + ((long) i10);
    }
}
