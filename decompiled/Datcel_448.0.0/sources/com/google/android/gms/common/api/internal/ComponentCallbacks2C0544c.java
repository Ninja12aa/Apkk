package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.gms.common.api.internal.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0544c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: e, reason: collision with root package name */
    public static final ComponentCallbacks2C0544c f10047e = new ComponentCallbacks2C0544c();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f10048a = new AtomicBoolean();

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f10049b = new AtomicBoolean();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f10050c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public boolean f10051d = false;

    public static void b(Application application) {
        ComponentCallbacks2C0544c componentCallbacks2C0544c = f10047e;
        synchronized (componentCallbacks2C0544c) {
            try {
                if (!componentCallbacks2C0544c.f10051d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C0544c);
                    application.registerComponentCallbacks(componentCallbacks2C0544c);
                    componentCallbacks2C0544c.f10051d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(InterfaceC0543b interfaceC0543b) {
        synchronized (f10047e) {
            this.f10050c.add(interfaceC0543b);
        }
    }

    public final void c(boolean z8) {
        synchronized (f10047e) {
            try {
                Iterator it = this.f10050c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0543b) it.next()).a(z8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f10049b;
        boolean compareAndSet = this.f10048a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f10049b;
        boolean compareAndSet = this.f10048a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i9) {
        if (i9 == 20 && this.f10048a.compareAndSet(false, true)) {
            this.f10049b.set(true);
            c(true);
        }
    }
}
