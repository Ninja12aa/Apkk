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

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    protected static final Class f2642a;

    /* renamed from: b, reason: collision with root package name */
    protected static final Field f2643b;

    /* renamed from: c, reason: collision with root package name */
    protected static final Field f2644c;

    /* renamed from: d, reason: collision with root package name */
    protected static final Method f2645d;

    /* renamed from: e, reason: collision with root package name */
    protected static final Method f2646e;

    /* renamed from: f, reason: collision with root package name */
    protected static final Method f2647f;

    /* renamed from: g, reason: collision with root package name */
    private static final Handler f2648g = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f2649b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f2650e;

        a(d dVar, Object obj) {
            this.f2649b = dVar;
            this.f2650e = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2649b.f2655b = this.f2650e;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Application f2651b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ d f2652e;

        b(Application application, d dVar) {
            this.f2651b = application;
            this.f2652e = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2651b.unregisterActivityLifecycleCallbacks(this.f2652e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.core.app.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0021c implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f2653b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f2654e;

        RunnableC0021c(Object obj, Object obj2) {
            this.f2653b = obj;
            this.f2654e = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = c.f2645d;
                if (method != null) {
                    method.invoke(this.f2653b, this.f2654e, Boolean.FALSE, "AppCompat recreation");
                } else {
                    c.f2646e.invoke(this.f2653b, this.f2654e, Boolean.FALSE);
                }
            } catch (RuntimeException e6) {
                if (e6.getClass() == RuntimeException.class && e6.getMessage() != null && e6.getMessage().startsWith("Unable to stop")) {
                    throw e6;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th);
            }
        }
    }

    static {
        Class a7 = a();
        f2642a = a7;
        f2643b = b();
        f2644c = f();
        f2645d = d(a7);
        f2646e = c(a7);
        f2647f = e(a7);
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
        int i6 = Build.VERSION.SDK_INT;
        if (i6 != 26 && i6 != 27) {
            return false;
        }
        return true;
    }

    protected static boolean h(Object obj, int i6, Activity activity) {
        try {
            Object obj2 = f2644c.get(activity);
            if (obj2 == obj && activity.hashCode() == i6) {
                f2648g.postAtFrontOfQueue(new RunnableC0021c(f2643b.get(activity), obj2));
                return true;
            }
            return false;
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static boolean i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (g() && f2647f == null) {
            return false;
        }
        if (f2646e == null && f2645d == null) {
            return false;
        }
        try {
            Object obj2 = f2644c.get(activity);
            if (obj2 == null || (obj = f2643b.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            d dVar = new d(activity);
            application.registerActivityLifecycleCallbacks(dVar);
            Handler handler = f2648g;
            handler.post(new a(dVar, obj2));
            try {
                if (g()) {
                    Method method = f2647f;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                handler.post(new b(application, dVar));
                return true;
            } catch (Throwable th) {
                f2648g.post(new b(application, dVar));
                throw th;
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class d implements Application.ActivityLifecycleCallbacks {

        /* renamed from: b, reason: collision with root package name */
        Object f2655b;

        /* renamed from: e, reason: collision with root package name */
        private Activity f2656e;

        /* renamed from: f, reason: collision with root package name */
        private final int f2657f;

        /* renamed from: g, reason: collision with root package name */
        private boolean f2658g = false;

        /* renamed from: h, reason: collision with root package name */
        private boolean f2659h = false;

        /* renamed from: i, reason: collision with root package name */
        private boolean f2660i = false;

        d(Activity activity) {
            this.f2656e = activity;
            this.f2657f = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.f2656e == activity) {
                this.f2656e = null;
                this.f2659h = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (this.f2659h && !this.f2660i && !this.f2658g && c.h(this.f2655b, this.f2657f, activity)) {
                this.f2660i = true;
                this.f2655b = null;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.f2656e == activity) {
                this.f2658g = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
