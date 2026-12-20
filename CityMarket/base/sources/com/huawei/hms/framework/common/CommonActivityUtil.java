package com.huawei.hms.framework.common;

import android.app.Activity;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class CommonActivityUtil {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile CommonActivityUtil f22860e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f22862b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f22861a = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f22863c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Application.ActivityLifecycleCallbacks f22864d = new Application.ActivityLifecycleCallbacks() { // from class: com.huawei.hms.framework.common.CommonActivityUtil.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f22865a = 0;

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
            Logger.i("CommonActivityUtil", "onActivityStarted");
            int i10 = this.f22865a + 1;
            this.f22865a = i10;
            if (i10 == 1) {
                CommonActivityUtil.this.f22862b = true;
                Logger.d("CommonActivityUtil", "onActivityStarted");
                for (int i11 = 0; i11 < CommonActivityUtil.this.f22861a.size(); i11++) {
                    ((OnAppStatusListener) CommonActivityUtil.this.f22861a.get(i11)).onFront();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            this.f22865a--;
            Logger.i("CommonActivityUtil", "onActivityStopped");
            if (this.f22865a == 0) {
                Logger.d("CommonActivityUtil", "onActivityStopped");
                CommonActivityUtil.this.f22862b = false;
                for (int i10 = 0; i10 < CommonActivityUtil.this.f22861a.size(); i10++) {
                    ((OnAppStatusListener) CommonActivityUtil.this.f22861a.get(i10)).onBack();
                }
            }
        }
    };

    public interface OnAppStatusListener {
        void onBack();

        void onFront();
    }

    private CommonActivityUtil() {
    }

    public static PendingIntent getActivities(Context context, int i10, Intent[] intentArr, int i11) {
        if (context == null) {
            Logger.w("CommonActivityUtil", "context is null");
            return null;
        }
        try {
            return PendingIntent.getActivities(context, i10, intentArr, i11);
        } catch (RuntimeException e10) {
            Logger.e("CommonActivityUtil", "dealType rethrowFromSystemServer:", e10);
            return null;
        }
    }

    public static CommonActivityUtil getInstance() {
        if (f22860e == null) {
            synchronized (CommonActivityUtil.class) {
                try {
                    if (f22860e == null) {
                        Logger.i("CommonActivityUtil", "new CommonActivityUtil");
                        f22860e = new CommonActivityUtil();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f22860e;
    }

    @Deprecated
    public static boolean isForeground(Context context) {
        return getInstance().isForeground();
    }

    public boolean isForeground() {
        return this.f22862b;
    }

    public boolean isRegistered() {
        return this.f22863c;
    }

    public void register(Context context) {
        if (context == null) {
            Logger.i("CommonActivityUtil", "appContext is null");
        }
        if (!(context instanceof Application)) {
            Logger.w("CommonActivityUtil", "context is not application, register background fail");
        } else {
            ((Application) context).registerActivityLifecycleCallbacks(this.f22864d);
            this.f22863c = true;
        }
    }

    public void setOnAppStatusListener(OnAppStatusListener onAppStatusListener) {
        if (onAppStatusListener == null) {
            Logger.w("CommonActivityUtil", "onAppStatusListener is null");
            return;
        }
        ArrayList arrayList = this.f22861a;
        if (arrayList.size() >= 20) {
            Logger.w("CommonActivityUtil", "onAppStatusListener of count is max");
        } else {
            arrayList.add(onAppStatusListener);
        }
    }

    public void unRegister() {
        Context appContext = ContextHolder.getAppContext();
        if (appContext instanceof Application) {
            ((Application) appContext).unregisterActivityLifecycleCallbacks(this.f22864d);
        } else {
            Logger.w("CommonActivityUtil", "context is not application, unRegister background fail");
        }
    }
}
