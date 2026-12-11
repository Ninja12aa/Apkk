package E2;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: E2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ComponentCallbacks2C0122c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* renamed from: W, reason: collision with root package name */
    public static final ComponentCallbacks2C0122c f1325W = new ComponentCallbacks2C0122c();

    /* renamed from: S, reason: collision with root package name */
    public final AtomicBoolean f1326S = new AtomicBoolean();

    /* renamed from: T, reason: collision with root package name */
    public final AtomicBoolean f1327T = new AtomicBoolean();

    /* renamed from: U, reason: collision with root package name */
    public final ArrayList f1328U = new ArrayList();

    /* renamed from: V, reason: collision with root package name */
    public boolean f1329V = false;

    public static void b(Application application) {
        ComponentCallbacks2C0122c componentCallbacks2C0122c = f1325W;
        synchronized (componentCallbacks2C0122c) {
            try {
                if (!componentCallbacks2C0122c.f1329V) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C0122c);
                    application.registerComponentCallbacks(componentCallbacks2C0122c);
                    componentCallbacks2C0122c.f1329V = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(InterfaceC0121b interfaceC0121b) {
        synchronized (f1325W) {
            this.f1328U.add(interfaceC0121b);
        }
    }

    public final void c(boolean z2) {
        synchronized (f1325W) {
            try {
                Iterator it = this.f1328U.iterator();
                while (it.hasNext()) {
                    ((InterfaceC0121b) it.next()).onBackgroundStateChanged(z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f1327T;
        boolean compareAndSet = this.f1326S.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        AtomicBoolean atomicBoolean = this.f1327T;
        boolean compareAndSet = this.f1326S.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (compareAndSet) {
            c(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i5) {
        if (i5 == 20 && this.f1326S.compareAndSet(false, true)) {
            this.f1327T.set(true);
            c(true);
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
