package io.sentry.android.core.performance;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ApplicationStartInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import io.sentry.C1153f0;
import io.sentry.P0;
import io.sentry.TracesSamplingDecision;
import io.sentry.android.core.ActivityLifecycleIntegration;
import io.sentry.android.core.C1108d;
import io.sentry.android.core.C1118i;
import io.sentry.android.core.C1136y;
import io.sentry.android.core.P;
import io.sentry.android.core.Q;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.internal.util.i;
import io.sentry.j1;
import io.sentry.protocol.SentryId;
import io.sentry.util.AutoClosableReentrantLock;
import io.sentry.y1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import u.f0;
import u0.j;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g extends a {

    /* renamed from: s0, reason: collision with root package name */
    public static volatile g f9369s0;

    /* renamed from: L, reason: collision with root package name */
    public volatile Boolean f9371L;

    /* renamed from: Q, reason: collision with root package name */
    public final TimeSpan f9373Q;

    /* renamed from: X, reason: collision with root package name */
    public final TimeSpan f9374X;

    /* renamed from: Y, reason: collision with root package name */
    public final TimeSpan f9375Y;

    /* renamed from: Z, reason: collision with root package name */
    public final HashMap f9376Z;

    /* renamed from: a0, reason: collision with root package name */
    public final ArrayList f9377a0;

    /* renamed from: k0, reason: collision with root package name */
    public volatile C1108d f9386k0;

    /* renamed from: l0, reason: collision with root package name */
    public SentryId f9387l0;

    /* renamed from: m0, reason: collision with root package name */
    public String f9388m0;

    /* renamed from: n0, reason: collision with root package name */
    public String f9389n0;

    /* renamed from: o0, reason: collision with root package name */
    public P0 f9390o0;

    /* renamed from: p0, reason: collision with root package name */
    public ApplicationStartInfo f9391p0;

    /* renamed from: q0, reason: collision with root package name */
    public final f0 f9392q0;

    /* renamed from: r0, reason: collision with root package name */
    public static long f9368r0 = SystemClock.uptimeMillis();
    public static final AutoClosableReentrantLock t0 = new Object();

    /* renamed from: H, reason: collision with root package name */
    public volatile f f9370H = f.UNKNOWN;

    /* renamed from: M, reason: collision with root package name */
    public volatile long f9372M = -1;

    /* renamed from: b0, reason: collision with root package name */
    public C1136y f9378b0 = null;

    /* renamed from: c0, reason: collision with root package name */
    public C1118i f9379c0 = null;

    /* renamed from: d0, reason: collision with root package name */
    public TracesSamplingDecision f9380d0 = null;

    /* renamed from: e0, reason: collision with root package name */
    public boolean f9381e0 = false;

    /* renamed from: f0, reason: collision with root package name */
    public volatile boolean f9382f0 = true;

    /* renamed from: g0, reason: collision with root package name */
    public final AtomicInteger f9383g0 = new AtomicInteger();
    public final AtomicBoolean h0 = new AtomicBoolean(false);

    /* renamed from: i0, reason: collision with root package name */
    public final AtomicBoolean f9384i0 = new AtomicBoolean(false);

    /* renamed from: j0, reason: collision with root package name */
    public final AtomicBoolean f9385j0 = new AtomicBoolean(false);

    /* JADX WARN: Type inference failed for: r0v4, types: [u.f0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [io.sentry.android.core.performance.TimeSpan, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [io.sentry.android.core.performance.TimeSpan, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [io.sentry.android.core.performance.TimeSpan, java.lang.Object] */
    public g() {
        ?? obj = new Object();
        obj.f13240L = new Object();
        obj.f13241M = new Object();
        obj.f13239H = this;
        this.f9392q0 = obj;
        this.f9373Q = new Object();
        this.f9374X = new Object();
        this.f9375Y = new Object();
        this.f9376Z = new HashMap();
        this.f9377a0 = new ArrayList();
    }

    public static g c() {
        if (f9369s0 == null) {
            AutoClosableReentrantLock autoClosableReentrantLock = t0;
            autoClosableReentrantLock.a();
            try {
                if (f9369s0 == null) {
                    f9369s0 = new g();
                }
                autoClosableReentrantLock.close();
            } catch (Throwable th) {
                try {
                    autoClosableReentrantLock.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        return f9369s0;
    }

    public final String a() {
        ApplicationStartInfo applicationStartInfo = this.f9391p0;
        if (applicationStartInfo == null || Build.VERSION.SDK_INT < 35) {
            return null;
        }
        switch (applicationStartInfo.getReason()) {
            case 0:
                return "alarm";
            case 1:
                return "backup";
            case 2:
                return "boot_complete";
            case 3:
                return "broadcast";
            case 4:
                return "content_provider";
            case 5:
                return "job";
            case j.STRING_SET_FIELD_NUMBER /* 6 */:
                return "launcher";
            case j.DOUBLE_FIELD_NUMBER /* 7 */:
                return "launcher_recents";
            case 8:
                return "other";
            case 9:
                return "push";
            case 10:
                return "service";
            case 11:
                return "start_activity";
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [io.sentry.android.core.performance.TimeSpan, java.lang.Object] */
    public final TimeSpan b(SentryAndroidOptions sentryAndroidOptions) {
        if (this.f9370H != f.UNKNOWN && Boolean.TRUE.equals(this.f9371L)) {
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                TimeSpan timeSpan = this.f9373Q;
                if (timeSpan.e() && timeSpan.a() <= TimeUnit.MINUTES.toMillis(1L)) {
                    return timeSpan;
                }
            }
            TimeSpan timeSpan2 = this.f9374X;
            if (timeSpan2.e() && timeSpan2.a() <= TimeUnit.MINUTES.toMillis(1L)) {
                return timeSpan2;
            }
        }
        return new Object();
    }

    public final void d() {
        j1 j1Var;
        if (this.f9383g0.get() == 0) {
            if (this.f9386k0 == null || !P.h()) {
                this.f9371L = Boolean.FALSE;
                if (this.f9370H == f.UNKNOWN) {
                    this.f9370H = f.COLD;
                }
                C1136y c1136y = this.f9378b0;
                if (c1136y != null && c1136y.f9454b0.get()) {
                    this.f9378b0.close();
                    this.f9378b0 = null;
                }
                C1118i c1118i = this.f9379c0;
                if (c1118i != null && c1118i.f9138b0) {
                    c1118i.close(true);
                    this.f9379c0 = null;
                }
                C1108d c1108d = this.f9386k0;
                if (c1108d != null && this.f9385j0.compareAndSet(false, true)) {
                    TimeSpan timeSpan = this.f9375Y;
                    if (timeSpan.f()) {
                        h(timeSpan.a() + timeSpan.f9356M);
                    } else {
                        ApplicationStartInfo applicationStartInfo = this.f9391p0;
                        if (applicationStartInfo != null && Build.VERSION.SDK_INT >= 35) {
                            try {
                                Long l4 = (Long) applicationStartInfo.getStartupTimestamps().get(2);
                                if (l4 != null) {
                                    h(TimeUnit.NANOSECONDS.toMillis(l4.longValue()));
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        h(f9368r0);
                    }
                    ActivityLifecycleIntegration activityLifecycleIntegration = c1108d.f9099a;
                    if (activityLifecycleIntegration.f8828M != null && activityLifecycleIntegration.f8829Q != null && activityLifecycleIntegration.f8830X) {
                        g c6 = c();
                        c6.f9380d0 = null;
                        TimeSpan timeSpan2 = c6.f9373Q;
                        if (!timeSpan2.e() || !timeSpan2.f()) {
                            timeSpan2 = c6.f9374X;
                        }
                        if (timeSpan2.e() && timeSpan2.f()) {
                            j1 c7 = timeSpan2.c();
                            if (timeSpan2.f()) {
                                j1Var = new j1(timeSpan2.b() * 1000000);
                            } else {
                                j1Var = null;
                            }
                            if (c7 != null && j1Var != null) {
                                c6.f9390o0 = j1Var;
                                f0 f0Var = c6.f9392q0;
                                if (f0Var.l()) {
                                    f0Var.h(j1Var);
                                } else if (c6.g(true)) {
                                    activityLifecycleIntegration.a(c7, null, false).t(y1.OK, j1Var);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public final synchronized void e() {
        if (!this.h0.getAndSet(true)) {
            g c6 = c();
            TimeSpan timeSpan = c6.f9374X;
            timeSpan.getClass();
            timeSpan.f9357Q = SystemClock.uptimeMillis();
            TimeSpan timeSpan2 = c6.f9373Q;
            timeSpan2.getClass();
            timeSpan2.f9357Q = SystemClock.uptimeMillis();
        }
    }

    public final void f(Application application) {
        ActivityManager activityManager;
        if (!this.f9381e0) {
            this.f9381e0 = true;
            Boolean bool = null;
            this.f9371L = null;
            application.registerActivityLifecycleCallbacks(f9369s0);
            if (Build.VERSION.SDK_INT >= 35 && (activityManager = (ActivityManager) application.getSystemService("activity")) != null) {
                try {
                    List historicalProcessStartReasons = activityManager.getHistoricalProcessStartReasons(1);
                    if (!historicalProcessStartReasons.isEmpty()) {
                        ApplicationStartInfo applicationStartInfo = (ApplicationStartInfo) historicalProcessStartReasons.get(0);
                        this.f9391p0 = applicationStartInfo;
                        if (applicationStartInfo.getStartupState() == 0) {
                            if (applicationStartInfo.getStartType() == 1) {
                                this.f9370H = f.COLD;
                            } else {
                                this.f9370H = f.WARM;
                            }
                            switch (applicationStartInfo.getReason()) {
                                case 0:
                                case 1:
                                case 2:
                                case 3:
                                case 4:
                                case 5:
                                case 9:
                                case 10:
                                    bool = Boolean.FALSE;
                                    break;
                                case j.STRING_SET_FIELD_NUMBER /* 6 */:
                                case j.DOUBLE_FIELD_NUMBER /* 7 */:
                                case 11:
                                    bool = Boolean.TRUE;
                                    break;
                            }
                            this.f9371L = bool;
                        }
                    }
                } catch (RuntimeException e5) {
                    Log.w("AppStartMetrics", e5);
                }
            }
            if (this.f9371L == null) {
                this.f9371L = Boolean.valueOf(P.h());
            }
            if ((this.f9370H == f.UNKNOWN || this.f9386k0 != null) && this.f9384i0.compareAndSet(false, true)) {
                Looper.getMainLooper().getQueue().addIdleHandler(new d(this));
            }
        }
    }

    public final boolean g(boolean z3) {
        if (this.f9382f0) {
            if (z3 || Boolean.TRUE.equals(this.f9371L)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void h(long j) {
        TimeSpan timeSpan = this.f9373Q;
        if (timeSpan.e()) {
            if (timeSpan.d()) {
                timeSpan.f9357Q = j;
            }
        } else {
            TimeSpan timeSpan2 = this.f9374X;
            if (timeSpan2.e() && timeSpan2.d()) {
                timeSpan2.f9357Q = j;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        long uptimeMillis = SystemClock.uptimeMillis();
        Q.f8966b.d(activity);
        if (this.f9383g0.incrementAndGet() == 1 && !this.h0.get()) {
            long uptimeMillis2 = SystemClock.uptimeMillis() - this.f9373Q.f9356M;
            if ((!Boolean.TRUE.equals(this.f9371L) || uptimeMillis2 > TimeUnit.MINUTES.toMillis(1L)) && !this.f9392q0.l()) {
                this.f9370H = f.WARM;
                this.f9382f0 = true;
                TimeSpan timeSpan = this.f9373Q;
                timeSpan.f9354H = null;
                timeSpan.f9356M = 0L;
                timeSpan.f9357Q = 0L;
                timeSpan.f9355L = 0L;
                timeSpan.g(uptimeMillis);
                f9368r0 = uptimeMillis;
                this.f9376Z.clear();
                TimeSpan timeSpan2 = this.f9375Y;
                timeSpan2.f9354H = null;
                timeSpan2.f9356M = 0L;
                timeSpan2.f9357Q = 0L;
                timeSpan2.f9355L = 0L;
            } else if (this.f9370H == f.UNKNOWN) {
                if (bundle != null) {
                    this.f9370H = f.WARM;
                } else if (this.f9372M != -1 && uptimeMillis > this.f9372M) {
                    this.f9370H = f.WARM;
                } else {
                    this.f9370H = f.COLD;
                }
            }
        }
        this.f9371L = Boolean.TRUE;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Q q6 = Q.f8966b;
        WeakReference weakReference = (WeakReference) q6.f8967a;
        if (weakReference == null || weakReference.get() == activity) {
            q6.f8967a = null;
        }
        int decrementAndGet = this.f9383g0.decrementAndGet();
        if (decrementAndGet < 0) {
            this.f9383g0.set(0);
            decrementAndGet = 0;
        }
        if (decrementAndGet == 0 && !activity.isChangingConfigurations()) {
            this.f9370H = f.WARM;
            this.f9371L = Boolean.TRUE;
            this.f9382f0 = true;
            this.h0.set(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Q q6 = Q.f8966b;
        WeakReference weakReference = (WeakReference) q6.f8967a;
        if (weakReference != null && weakReference.get() != activity) {
            return;
        }
        q6.f8967a = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Q.f8966b.d(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        Q.f8966b.d(activity);
        if (this.h0.get()) {
            return;
        }
        if (activity.getWindow() != null) {
            final int i6 = 0;
            i.a(activity, new Runnable(this) { // from class: io.sentry.android.core.performance.e

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ g f9367L;

                {
                    this.f9367L = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i6) {
                        case 0:
                            this.f9367L.e();
                            return;
                        default:
                            this.f9367L.e();
                            return;
                    }
                }
            }, new Q(C1153f0.f9885H));
        } else {
            final int i7 = 1;
            new Handler(Looper.getMainLooper()).post(new Runnable(this) { // from class: io.sentry.android.core.performance.e

                /* renamed from: L, reason: collision with root package name */
                public final /* synthetic */ g f9367L;

                {
                    this.f9367L = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    switch (i7) {
                        case 0:
                            this.f9367L.e();
                            return;
                        default:
                            this.f9367L.e();
                            return;
                    }
                }
            });
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        Q q6 = Q.f8966b;
        WeakReference weakReference = (WeakReference) q6.f8967a;
        if (weakReference != null && weakReference.get() != activity) {
            return;
        }
        q6.f8967a = null;
    }
}
