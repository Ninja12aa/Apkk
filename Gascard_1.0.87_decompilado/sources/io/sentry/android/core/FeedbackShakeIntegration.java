package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import io.sentry.C1153f0;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.InterfaceC1101a1;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class FeedbackShakeIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks, InterfaceC1101a1 {

    /* renamed from: H, reason: collision with root package name */
    public final Application f8905H;

    /* renamed from: M, reason: collision with root package name */
    public SentryAndroidOptions f8907M;

    /* renamed from: X, reason: collision with root package name */
    public volatile WeakReference f8909X;

    /* renamed from: Q, reason: collision with root package name */
    public volatile boolean f8908Q = false;

    /* renamed from: Y, reason: collision with root package name */
    public final CopyOnWriteArrayList f8910Y = new CopyOnWriteArrayList();

    /* renamed from: Z, reason: collision with root package name */
    public final f3.p f8911Z = new f3.p(29);

    /* renamed from: L, reason: collision with root package name */
    public final A0 f8906L = new A0(C1153f0.f9885H);

    public FeedbackShakeIntegration(Application application) {
        this.f8905H = application;
    }

    public final boolean a(Activity activity) {
        Iterator it = this.f8910Y.iterator();
        while (it.hasNext()) {
            C1103a0 c1103a0 = (C1103a0) it.next();
            if (c1103a0.f9049b.get() != null && c1103a0.f9048a.get() == activity) {
                return true;
            }
        }
        return false;
    }

    public final void b(E0 e02) {
        boolean z3;
        Activity activity;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f8910Y;
        Iterator it = copyOnWriteArrayList.iterator();
        loop0: while (true) {
            z3 = false;
            while (it.hasNext()) {
                C1103a0 c1103a0 = (C1103a0) it.next();
                Dialog dialog = (Dialog) c1103a0.f9049b.get();
                if (dialog == e02) {
                    if (copyOnWriteArrayList.remove(c1103a0) || z3) {
                        z3 = true;
                    }
                } else if (dialog == null) {
                    copyOnWriteArrayList.remove(c1103a0);
                }
            }
        }
        if (z3) {
            WeakReference weakReference = this.f8909X;
            if (weakReference == null) {
                activity = null;
            } else {
                activity = (Activity) weakReference.get();
            }
            if (this.f8908Q && activity != null) {
                c(activity);
            }
        }
    }

    public final void c(Activity activity) {
        if (this.f8907M != null) {
            A0 a02 = this.f8906L;
            a02.d();
            if (a(activity)) {
                return;
            }
            a02.c(activity, new Z(0, this));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            if (this.f8908Q) {
                this.f8908Q = false;
                this.f8905H.unregisterActivityLifecycleCallbacks(this);
                this.f8906L.a();
                this.f8909X = null;
            }
        }
        this.f8910Y.clear();
    }

    @Override // io.sentry.InterfaceC1101a1
    public final boolean isOnShakeEnabled() {
        return this.f8908Q;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Activity activity2;
        WeakReference weakReference = this.f8909X;
        if (weakReference != null) {
            activity2 = (Activity) weakReference.get();
        } else {
            activity2 = null;
        }
        if (activity == activity2) {
            this.f8906L.d();
            this.f8909X = null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        this.f8909X = new WeakReference(activity);
        c(activity);
    }

    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions;
        if (sentryOptions instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        } else {
            sentryAndroidOptions = null;
        }
        io.sentry.util.a.s("SentryAndroidOptions is required", sentryAndroidOptions);
        this.f8907M = sentryAndroidOptions;
        sentryAndroidOptions.getFeedbackOptions().f8689x = this;
        if (sentryAndroidOptions.getFeedbackOptions().f8673g) {
            synchronized (this) {
                SentryAndroidOptions sentryAndroidOptions2 = this.f8907M;
                if (!this.f8908Q && sentryAndroidOptions2 != null) {
                    this.f8908Q = true;
                    A0 a02 = this.f8906L;
                    synchronized (a02) {
                        a02.f8818g = false;
                    }
                    try {
                        sentryAndroidOptions2.getExecutorService().submit(new U1.y(this, 10, sentryAndroidOptions2));
                    } catch (Throwable th) {
                        sentryAndroidOptions2.getLogger().E(SentryLevel.WARNING, "Failed to submit shake detector initialization.", th);
                    }
                    io.sentry.util.a.a("FeedbackShake");
                    this.f8905H.registerActivityLifecycleCallbacks(this);
                    sentryAndroidOptions2.getLogger().r(SentryLevel.DEBUG, "FeedbackShakeIntegration installed.", new Object[0]);
                    Activity a6 = Q.f8966b.a();
                    if (a6 != null) {
                        this.f8909X = new WeakReference(a6);
                        c(a6);
                    }
                }
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
