package com.huawei.hms.framework.common;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class ActivityUtil {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile ActivityUtil f22853d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22855b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f22854a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Application.ActivityLifecycleCallbacks f22856c = new Application.ActivityLifecycleCallbacks() { // from class: com.huawei.hms.framework.common.ActivityUtil.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22857a = 0;

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            int i10 = this.f22857a + 1;
            this.f22857a = i10;
            if (i10 == 1) {
                ActivityUtil.this.f22855b = true;
                Logger.d("ActivityUtil", "onActivityStarted");
                for (int i11 = 0; i11 < ActivityUtil.this.f22854a.size(); i11++) {
                    ((OnAppStatusListener) ActivityUtil.this.f22854a.get(i11)).onFront();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i10 = this.f22857a - 1;
            this.f22857a = i10;
            if (i10 == 0) {
                Logger.d("ActivityUtil", "onActivityStopped");
                ActivityUtil.this.f22855b = false;
                for (int i11 = 0; i11 < ActivityUtil.this.f22854a.size(); i11++) {
                    ((OnAppStatusListener) ActivityUtil.this.f22854a.get(i11)).onBack();
                }
            }
        }
    };

    public interface OnAppStatusListener {
        void onBack();

        void onFront();
    }

    private ActivityUtil() {
    }

    public static PendingIntent getActivities(Context context, int i10, Intent[] intentArr, int i11) {
        if (context == null) {
            Logger.w("ActivityUtil", "context is null");
            return null;
        }
        try {
            return PendingIntent.getActivities(context, i10, intentArr, i11);
        } catch (RuntimeException e10) {
            Logger.e("ActivityUtil", "dealType rethrowFromSystemServer:", e10);
            return null;
        }
    }

    public static ActivityUtil getInstance() {
        if (f22853d == null) {
            synchronized (ActivityUtil.class) {
                try {
                    if (f22853d == null) {
                        f22853d = new ActivityUtil();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f22853d;
    }

    @Deprecated
    public static boolean isForeground(Context context) {
        return getInstance().isForeground();
    }

    public boolean isForeground() {
        return this.f22855b;
    }

    public void register() {
        Context appContext = ContextHolder.getAppContext();
        if (appContext instanceof Application) {
            ((Application) appContext).registerActivityLifecycleCallbacks(this.f22856c);
        } else {
            Logger.w("ActivityUtil", "context is not application, register background fail");
        }
    }

    public void setOnAppStatusListener(OnAppStatusListener onAppStatusListener) {
        if (onAppStatusListener == null) {
            Logger.w("ActivityUtil", "onAppStatusListener is null");
            return;
        }
        ArrayList arrayList = this.f22854a;
        if (arrayList.size() >= 20) {
            Logger.w("ActivityUtil", "onAppStatusListener of count is max");
        } else {
            arrayList.add(onAppStatusListener);
        }
    }

    public void unRegister() {
        Context appContext = ContextHolder.getAppContext();
        if (appContext instanceof Application) {
            ((Application) appContext).unregisterActivityLifecycleCallbacks(this.f22856c);
        } else {
            Logger.w("ActivityUtil", "context is not application, unRegister background fail");
        }
    }
}
