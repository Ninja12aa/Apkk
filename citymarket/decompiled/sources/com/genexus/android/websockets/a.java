package com.genexus.android.websockets;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import u3.g0;

/* loaded from: classes.dex */
class a implements Application.ActivityLifecycleCallbacks {

    /* renamed from: f, reason: collision with root package name */
    public static final String f7795f = "com.genexus.android.websockets.a";

    /* renamed from: g, reason: collision with root package name */
    private static a f7796g;

    /* renamed from: c, reason: collision with root package name */
    private Handler f7799c;

    /* renamed from: e, reason: collision with root package name */
    private Runnable f7801e;

    /* renamed from: a, reason: collision with root package name */
    private boolean f7797a = false;

    /* renamed from: b, reason: collision with root package name */
    private boolean f7798b = true;

    /* renamed from: d, reason: collision with root package name */
    private List f7800d = new CopyOnWriteArrayList();

    /* renamed from: com.genexus.android.websockets.a$a, reason: collision with other inner class name */
    class RunnableC0125a implements Runnable {
        RunnableC0125a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!a.this.f7797a || !a.this.f7798b) {
                g0.f34465j.v(a.f7795f, "still foreground");
                return;
            }
            a.this.f7797a = false;
            g0.f34465j.v(a.f7795f, "went background");
            Iterator it = a.this.f7800d.iterator();
            while (it.hasNext()) {
                ((b) it.next()).c();
            }
        }
    }

    public interface b {
        void a(Activity activity);

        void c();
    }

    public a() {
        HandlerThread handlerThread = new HandlerThread("HandlerThread");
        handlerThread.start();
        this.f7799c = new Handler(handlerThread.getLooper());
    }

    public static synchronized a f() {
        a aVar;
        synchronized (a.class) {
            aVar = f7796g;
            if (aVar == null) {
                throw new IllegalStateException("Foreground is not initialised - invoke at least once with parameterised init/get");
            }
        }
        return aVar;
    }

    public static synchronized a g(Application application) {
        a aVar;
        synchronized (a.class) {
            try {
                if (f7796g == null) {
                    a aVar2 = new a();
                    f7796g = aVar2;
                    application.registerActivityLifecycleCallbacks(aVar2);
                }
                aVar = f7796g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public void e(b bVar) {
        this.f7800d.add(bVar);
    }

    public void h(b bVar) {
        this.f7800d.remove(bVar);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.f7798b = true;
        Runnable runnable = this.f7801e;
        if (runnable != null) {
            this.f7799c.removeCallbacks(runnable);
        }
        Handler handler = this.f7799c;
        RunnableC0125a runnableC0125a = new RunnableC0125a();
        this.f7801e = runnableC0125a;
        handler.postDelayed(runnableC0125a, 500L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.f7798b = false;
        boolean z10 = !this.f7797a;
        this.f7797a = true;
        Runnable runnable = this.f7801e;
        if (runnable != null) {
            this.f7799c.removeCallbacks(runnable);
        }
        if (!z10) {
            g0.f34465j.v(f7795f, "still foreground");
            return;
        }
        g0.f34465j.v(f7795f, "went foreground");
        Iterator it = this.f7800d.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
    }
}
