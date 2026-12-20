package p259q5;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: q5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C3185c implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ComponentCallbacks2C3185c f35071e = new ComponentCallbacks2C3185c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f35072a = new AtomicBoolean();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f35073b = new AtomicBoolean();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f35074c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35075d = false;

    /* JADX INFO: renamed from: q5.c$a */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface a {
        void a(boolean z10);
    }

    private ComponentCallbacks2C3185c() {
    }

    public static void a(@NonNull Application application) {
        ComponentCallbacks2C3185c componentCallbacks2C3185c = f35071e;
        synchronized (componentCallbacks2C3185c) {
            try {
                if (!componentCallbacks2C3185c.f35075d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C3185c);
                    application.registerComponentCallbacks(componentCallbacks2C3185c);
                    componentCallbacks2C3185c.f35075d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(boolean z10) {
        synchronized (f35071e) {
            try {
                Iterator it = this.f35074c.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).a(z10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(@NonNull Activity activity, Bundle bundle) {
        AtomicBoolean atomicBoolean = this.f35073b;
        boolean zCompareAndSet = this.f35072a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(@NonNull Activity activity) {
        AtomicBoolean atomicBoolean = this.f35073b;
        boolean zCompareAndSet = this.f35072a.compareAndSet(true, false);
        atomicBoolean.set(true);
        if (zCompareAndSet) {
            b(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(@NonNull Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        if (i10 == 20 && this.f35072a.compareAndSet(false, true)) {
            this.f35073b.set(true);
            b(true);
        }
    }
}
