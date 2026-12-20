package com.appsflyer.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.appsflyer.AFLogger;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class AFb1xSDK {
    public static AFa1vSDK AFKeystoreWrapper = null;
    public static long valueOf = 500;

    /* renamed from: com.appsflyer.internal.AFb1xSDK$1, reason: invalid class name */
    final class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        private /* synthetic */ Executor AFInAppEventType;
        boolean AFKeystoreWrapper = true;
        boolean values;

        AnonymousClass1(Executor executor) {
            this.AFInAppEventType = executor;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(final Activity activity, Bundle bundle) {
            this.AFInAppEventType.execute(new Runnable() { // from class: com.appsflyer.internal.AFb1xSDK.1.5
                @Override // java.lang.Runnable
                public final void run() {
                    AFa1sSDK.AFInAppEventType();
                    Intent intent = activity.getIntent();
                    if (AFa1sSDK.values(intent) == null || intent == AFa1sSDK.AFKeystoreWrapper) {
                        return;
                    }
                    AFa1sSDK.AFKeystoreWrapper = intent;
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(final Activity activity) {
            this.AFInAppEventType.execute(new Runnable() { // from class: com.appsflyer.internal.AFb1xSDK.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    AnonymousClass1.this.AFKeystoreWrapper = true;
                    final Context applicationContext = activity.getApplicationContext();
                    try {
                        new Timer().schedule(new TimerTask() { // from class: com.appsflyer.internal.AFb1xSDK.1.1.2
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public final void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                if (anonymousClass1.values && anonymousClass1.AFKeystoreWrapper) {
                                    anonymousClass1.values = false;
                                    try {
                                        AFb1xSDK.AFKeystoreWrapper.values(applicationContext);
                                    } catch (Exception e10) {
                                        AFLogger.afErrorLog("Listener threw exception! ", e10);
                                    }
                                }
                            }
                        }, AFb1xSDK.valueOf);
                    } catch (Throwable th) {
                        AFLogger.afErrorLog("Background task failed with a throwable: ", th);
                    }
                }
            });
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(final Activity activity) {
            this.AFInAppEventType.execute(new Runnable() { // from class: com.appsflyer.internal.AFb1xSDK.1.3
                @Override // java.lang.Runnable
                public final void run() {
                    if (!AnonymousClass1.this.values) {
                        try {
                            AFb1xSDK.AFKeystoreWrapper.AFInAppEventParameterName(activity);
                        } catch (Exception e10) {
                            AFLogger.afErrorLog("Listener thrown an exception: ", e10, true);
                        }
                    }
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    anonymousClass1.AFKeystoreWrapper = false;
                    anonymousClass1.values = true;
                }
            });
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
    }

    public interface AFa1vSDK {
        void AFInAppEventParameterName(Activity activity);

        void values(Context context);
    }

    static void AFInAppEventType(Context context, AFa1vSDK aFa1vSDK, Executor executor) {
        AFKeystoreWrapper = aFa1vSDK;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(executor);
        if (context instanceof Activity) {
            anonymousClass1.onActivityResumed((Activity) context);
        }
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(anonymousClass1);
    }
}
