package p238p0;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: renamed from: p0.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityRecreator.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3149f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f34243a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Field f34244b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Field f34245c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Method f34246d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Method f34247e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Method f34248f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Handler f34249g = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: p0.f$a */
    /* JADX INFO: compiled from: ActivityRecreator.java */
    public static final class a implements Application.ActivityLifecycleCallbacks {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f34250a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public Activity f34251b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f34252c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f34253d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f34254e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f34255f = false;

        public a(@NonNull Activity activity) {
            this.f34251b = activity;
            this.f34252c = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            if (this.f34251b == activity) {
                this.f34251b = null;
                this.f34254e = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            if (!this.f34254e || this.f34255f || this.f34253d) {
                return;
            }
            Object obj = this.f34250a;
            try {
                Object obj2 = C3149f.f34245c.get(activity);
                if (obj2 == obj && activity.hashCode() == this.f34252c) {
                    C3149f.f34249g.postAtFrontOfQueue(new RunnableC3148e(C3149f.f34244b.get(activity), obj2));
                    this.f34255f = true;
                    this.f34250a = null;
                }
            } catch (Throwable th) {
                Log.e("ActivityRecreator", "Exception while fetching field values", th);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            if (this.f34251b == activity) {
                this.f34253d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
        }
    }

    static {
        Class<?> cls;
        Field declaredField;
        Field declaredField2;
        Method declaredMethod;
        Method declaredMethod2;
        Method method = null;
        try {
            cls = Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            cls = null;
        }
        f34243a = cls;
        try {
            declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
        } catch (Throwable unused2) {
            declaredField = null;
        }
        f34244b = declaredField;
        try {
            declaredField2 = Activity.class.getDeclaredField("mToken");
            declaredField2.setAccessible(true);
        } catch (Throwable unused3) {
            declaredField2 = null;
        }
        f34245c = declaredField2;
        Class<?> cls2 = f34243a;
        if (cls2 == null) {
            declaredMethod = null;
        } else {
            try {
                declaredMethod = cls2.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
                declaredMethod.setAccessible(true);
            } catch (Throwable unused4) {
                declaredMethod = null;
            }
        }
        f34246d = declaredMethod;
        Class<?> cls3 = f34243a;
        if (cls3 == null) {
            declaredMethod2 = null;
        } else {
            try {
                declaredMethod2 = cls3.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
                declaredMethod2.setAccessible(true);
            } catch (Throwable unused5) {
                declaredMethod2 = null;
            }
        }
        f34247e = declaredMethod2;
        Class<?> cls4 = f34243a;
        int i10 = Build.VERSION.SDK_INT;
        if ((i10 == 26 || i10 == 27) && cls4 != null) {
            try {
                Class cls5 = Integer.TYPE;
                Class cls6 = Boolean.TYPE;
                Method declaredMethod3 = cls4.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls5, cls6, Configuration.class, Configuration.class, cls6, cls6);
                declaredMethod3.setAccessible(true);
                method = declaredMethod3;
            } catch (Throwable unused6) {
            }
        }
        f34248f = method;
    }

    private C3149f() {
    }
}
