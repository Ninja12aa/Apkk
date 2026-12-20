package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* loaded from: classes.dex */
abstract class d {

    /* renamed from: a, reason: collision with root package name */
    protected static final Class f2596a;

    /* renamed from: b, reason: collision with root package name */
    protected static final Field f2597b;

    /* renamed from: c, reason: collision with root package name */
    protected static final Field f2598c;

    /* renamed from: d, reason: collision with root package name */
    protected static final Method f2599d;

    /* renamed from: e, reason: collision with root package name */
    protected static final Method f2600e;

    /* renamed from: f, reason: collision with root package name */
    protected static final Method f2601f;

    /* renamed from: g, reason: collision with root package name */
    private static final Handler f2602g = new Handler(Looper.getMainLooper());

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ C0024d f2603a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f2604b;

        a(C0024d c0024d, Object obj) {
            this.f2603a = c0024d;
            this.f2604b = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2603a.f2609a = this.f2604b;
        }
    }

    class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Application f2605a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ C0024d f2606b;

        b(Application application, C0024d c0024d) {
            this.f2605a = application;
            this.f2606b = c0024d;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2605a.unregisterActivityLifecycleCallbacks(this.f2606b);
        }
    }

    class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f2607a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f2608b;

        c(Object obj, Object obj2) {
            this.f2607a = obj;
            this.f2608b = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = d.f2599d;
                if (method != null) {
                    method.invoke(this.f2607a, this.f2608b, Boolean.FALSE, "AppCompat recreation");
                } else {
                    d.f2600e.invoke(this.f2607a, this.f2608b, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    /* renamed from: androidx.core.app.d$d, reason: collision with other inner class name */
    private static final class C0024d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: a, reason: collision with root package name */
        Object f2609a;

        /* renamed from: b, reason: collision with root package name */
        private Activity f2610b;

        /* renamed from: c, reason: collision with root package name */
        private final int f2611c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f2612d = false;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2613e = false;

        /* renamed from: f, reason: collision with root package name */
        private boolean f2614f = false;

        C0024d(Activity activity) {
            this.f2610b = activity;
            this.f2611c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f2610b == activity) {
                this.f2610b = null;
                this.f2613e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.f2613e || this.f2614f || this.f2612d || !d.h(this.f2609a, this.f2611c, activity)) {
                return;
            }
            this.f2614f = true;
            this.f2609a = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f2610b == activity) {
                this.f2612d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class a10 = a();
        f2596a = a10;
        f2597b = b();
        f2598c = f();
        f2599d = d(a10);
        f2600e = c(a10);
        f2601f = e(a10);
    }

    private static Class a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Field b() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method c(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method d(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Method e(Class cls) {
        if (g() && cls != null) {
            try {
                Class<?> cls2 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, Integer.TYPE, cls2, Configuration.class, Configuration.class, cls2, cls2);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static Field f() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean g() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    protected static boolean h(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = f2598c.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                f2602g.postAtFrontOfQueue(new c(f2597b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f2601f == null) {
            return false;
        }
        if (f2600e == null && f2599d == null) {
            return false;
        }
        try {
            Object obj2 = f2598c.get(activity);
            if (obj2 == null || (obj = f2597b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            C0024d c0024d = new C0024d(activity);
            application.registerActivityLifecycleCallbacks(c0024d);
            Handler handler = f2602g;
            handler.post(new a(c0024d, obj2));
            try {
                if (g()) {
                    Method method = f2601f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, c0024d));
                return true;
            } catch (Throwable th) {
                f2602g.post(new b(application, c0024d));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }
}
