package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.Window;
import androidx.lifecycle.EnumC0717o;
import androidx.lifecycle.InterfaceC0722u;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.y1;
import java.io.Closeable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class UserInteractionIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks {

    /* renamed from: H, reason: collision with root package name */
    public final Application f9008H;

    /* renamed from: L, reason: collision with root package name */
    public IScopes f9009L;

    /* renamed from: X, reason: collision with root package name */
    public final WeakHashMap f9012X = new WeakHashMap();

    /* renamed from: Y, reason: collision with root package name */
    public final Object f9013Y = new Object();

    /* renamed from: M, reason: collision with root package name */
    public SentryAndroidOptions f9010M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f9011Q = io.sentry.util.g.k("androidx.lifecycle.Lifecycle", this.f9010M);

    public UserInteractionIntegration(Application application) {
        this.f9008H = application;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f9010M;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "Window was null in startTracking", new Object[0]);
                return;
            }
            return;
        }
        if (this.f9009L != null && this.f9010M != null) {
            synchronized (this.f9013Y) {
                try {
                    WeakReference weakReference = (WeakReference) this.f9012X.get(window);
                    if (weakReference != null && weakReference.get() != null) {
                        return;
                    }
                    Window.Callback callback = window.getCallback();
                    Window.Callback callback2 = callback;
                    if (callback == null) {
                        callback2 = new Object();
                    }
                    io.sentry.android.core.internal.gestures.h hVar = new io.sentry.android.core.internal.gestures.h(callback2, activity, new io.sentry.android.core.internal.gestures.g(activity, this.f9009L, this.f9010M), this.f9010M);
                    window.setCallback(hVar);
                    synchronized (this.f9013Y) {
                        this.f9012X.put(window, new WeakReference(hVar));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void b(Window window) {
        Window.Callback callback = window.getCallback();
        io.sentry.android.core.internal.gestures.h hVar = null;
        if (callback instanceof io.sentry.android.core.internal.gestures.h) {
            io.sentry.android.core.internal.gestures.h hVar2 = (io.sentry.android.core.internal.gestures.h) callback;
            hVar2.f9184Z = true;
            hVar2.f9180M.d(y1.CANCELLED);
            hVar2.f9181Q.a();
            Window.Callback callback2 = hVar2.f9179L;
            if (callback2 instanceof io.sentry.android.core.internal.gestures.b) {
                window.setCallback(null);
            } else {
                window.setCallback(callback2);
            }
            synchronized (this.f9013Y) {
                this.f9012X.remove(window);
            }
            return;
        }
        synchronized (this.f9013Y) {
            try {
                WeakReference weakReference = (WeakReference) this.f9012X.remove(window);
                if (weakReference != null) {
                    hVar = (io.sentry.android.core.internal.gestures.h) weakReference.get();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (hVar != null) {
            hVar.f9184Z = true;
            hVar.f9180M.d(y1.CANCELLED);
            hVar.f9181Q.a();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList;
        this.f9008H.unregisterActivityLifecycleCallbacks(this);
        synchronized (this.f9013Y) {
            arrayList = new ArrayList(this.f9012X.keySet());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Window window = (Window) it.next();
            if (window != null) {
                b(window);
            }
        }
        synchronized (this.f9013Y) {
            this.f9012X.clear();
        }
        SentryAndroidOptions sentryAndroidOptions = this.f9010M;
        if (sentryAndroidOptions != null) {
            sentryAndroidOptions.getLogger().r(SentryLevel.DEBUG, "UserInteractionIntegration removed.", new Object[0]);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        Window window = activity.getWindow();
        if (window == null) {
            SentryAndroidOptions sentryAndroidOptions = this.f9010M;
            if (sentryAndroidOptions != null) {
                sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "Window was null in stopTracking", new Object[0]);
                return;
            }
            return;
        }
        b(window);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        a(activity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.sentry.Integration
    public final void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions;
        boolean z3;
        if (sentryOptions instanceof SentryAndroidOptions) {
            sentryAndroidOptions = (SentryAndroidOptions) sentryOptions;
        } else {
            sentryAndroidOptions = null;
        }
        io.sentry.util.a.s("SentryAndroidOptions is required", sentryAndroidOptions);
        this.f9010M = sentryAndroidOptions;
        io.sentry.util.a.s("Scopes are required", iScopes);
        this.f9009L = iScopes;
        if (!this.f9010M.isEnableUserInteractionBreadcrumbs() && !this.f9010M.isEnableUserInteractionTracing()) {
            z3 = false;
        } else {
            z3 = true;
        }
        ILogger logger = this.f9010M.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        logger.r(sentryLevel, "UserInteractionIntegration enabled: %s", Boolean.valueOf(z3));
        if (z3) {
            this.f9008H.registerActivityLifecycleCallbacks(this);
            this.f9010M.getLogger().r(sentryLevel, "UserInteractionIntegration installed.", new Object[0]);
            io.sentry.util.a.a("UserInteraction");
            if (this.f9011Q) {
                Activity a6 = Q.f8966b.a();
                if ((a6 instanceof InterfaceC0722u) && ((InterfaceC0722u) a6).a().f6056c == EnumC0717o.RESUMED) {
                    a(a6);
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
