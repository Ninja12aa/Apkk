package u2;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C1805d implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: X, reason: collision with root package name */
    public static final ComponentCallbacks2C1805d f13511X = new ComponentCallbacks2C1805d();

    /* renamed from: H, reason: collision with root package name */
    public final AtomicBoolean f13512H = new AtomicBoolean();

    /* renamed from: L, reason: collision with root package name */
    public final AtomicBoolean f13513L = new AtomicBoolean();

    /* renamed from: M, reason: collision with root package name */
    public final ArrayList f13514M = new ArrayList();

    /* renamed from: Q, reason: collision with root package name */
    public boolean f13515Q = false;

    public static void a(Application application) {
        ComponentCallbacks2C1805d componentCallbacks2C1805d = f13511X;
        synchronized (componentCallbacks2C1805d) {
            try {
                if (!componentCallbacks2C1805d.f13515Q) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C1805d);
                    application.registerComponentCallbacks(componentCallbacks2C1805d);
                    componentCallbacks2C1805d.f13515Q = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(boolean z3) {
        synchronized (f13511X) {
            try {
                Iterator it = this.f13514M.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1804c) it.next()).a(z3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean compareAndSet = this.f13512H.compareAndSet(true, false);
        this.f13513L.set(true);
        if (compareAndSet) {
            b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean compareAndSet = this.f13512H.compareAndSet(true, false);
        this.f13513L.set(true);
        if (compareAndSet) {
            b(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i6) {
        if (i6 == 20 && this.f13512H.compareAndSet(false, true)) {
            this.f13513L.set(true);
            b(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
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

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
