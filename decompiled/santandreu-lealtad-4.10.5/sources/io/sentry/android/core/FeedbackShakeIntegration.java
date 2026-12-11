package io.sentry.android.core;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.os.Bundle;
import io.sentry.IScopes;
import io.sentry.Integration;
import io.sentry.NoOpLogger;
import io.sentry.SentryFeedbackOptions;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.SentryShakeDetector;
import io.sentry.android.core.SentryUserFeedbackForm;
import io.sentry.util.IntegrationUtils;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes4.dex */
public final class FeedbackShakeIntegration implements Integration, Closeable, Application.ActivityLifecycleCallbacks, SentryFeedbackOptions.IShakeController {
    private final Application application;
    private volatile WeakReference<Activity> currentActivityRef;
    private SentryAndroidOptions options;
    private volatile boolean enabled = false;
    private final CopyOnWriteArrayList<VisibleDialog> visibleDialogs = new CopyOnWriteArrayList<>();
    private DialogFactory dialogFactory = new DialogFactory() { // from class: io.sentry.android.core.FeedbackShakeIntegration$$ExternalSyntheticLambda2
        @Override // io.sentry.android.core.FeedbackShakeIntegration.DialogFactory
        public final Dialog create(Activity activity) {
            Dialog create;
            create = new SentryUserFeedbackForm.Builder(activity).create();
            return create;
        }
    };
    private final SentryShakeDetector shakeDetector = new SentryShakeDetector(NoOpLogger.getInstance());

    interface DialogFactory {
        Dialog create(Activity activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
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

    public FeedbackShakeIntegration(Application application) {
        this.application = (Application) Objects.requireNonNull(application, "Application is required");
    }

    @Override // io.sentry.Integration
    public void register(IScopes iScopes, SentryOptions sentryOptions) {
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) Objects.requireNonNull(sentryOptions instanceof SentryAndroidOptions ? (SentryAndroidOptions) sentryOptions : null, "SentryAndroidOptions is required");
        this.options = sentryAndroidOptions;
        sentryAndroidOptions.getFeedbackOptions().setShakeController(this);
        if (sentryAndroidOptions.getFeedbackOptions().isUseShakeGesture()) {
            enableOnShake();
        }
    }

    @Override // io.sentry.SentryFeedbackOptions.IShakeController
    public synchronized void enableOnShake() {
        final SentryAndroidOptions sentryAndroidOptions = this.options;
        if (!this.enabled && sentryAndroidOptions != null) {
            this.enabled = true;
            this.shakeDetector.reopen();
            try {
                sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.FeedbackShakeIntegration$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        FeedbackShakeIntegration.this.m1772xd3fdc58b(sentryAndroidOptions);
                    }
                });
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().log(SentryLevel.WARNING, "Failed to submit shake detector initialization.", th);
            }
            IntegrationUtils.addIntegrationToSdkVersion("FeedbackShake");
            this.application.registerActivityLifecycleCallbacks(this);
            sentryAndroidOptions.getLogger().log(SentryLevel.DEBUG, "FeedbackShakeIntegration installed.", new Object[0]);
            Activity activity = CurrentActivityHolder.getInstance().getActivity();
            if (activity != null) {
                this.currentActivityRef = new WeakReference<>(activity);
                startShakeDetection(activity);
            }
        }
    }

    /* renamed from: lambda$enableOnShake$0$io-sentry-android-core-FeedbackShakeIntegration, reason: not valid java name */
    /* synthetic */ void m1772xd3fdc58b(SentryAndroidOptions sentryAndroidOptions) {
        this.shakeDetector.init(this.application, sentryAndroidOptions.getLogger());
    }

    @Override // io.sentry.SentryFeedbackOptions.IShakeController
    public synchronized void disableOnShake() {
        if (this.enabled) {
            this.enabled = false;
            this.application.unregisterActivityLifecycleCallbacks(this);
            this.shakeDetector.close();
            this.currentActivityRef = null;
        }
    }

    @Override // io.sentry.SentryFeedbackOptions.IShakeController
    public boolean isOnShakeEnabled() {
        return this.enabled;
    }

    void onDialogVisible(Activity activity, Dialog dialog) {
        this.visibleDialogs.add(new VisibleDialog(activity, dialog));
        stopShakeDetection();
    }

    void onDialogGone(Dialog dialog) {
        if (removeDialog(dialog)) {
            WeakReference<Activity> weakReference = this.currentActivityRef;
            Activity activity = weakReference == null ? null : weakReference.get();
            if (!this.enabled || activity == null) {
                return;
            }
            startShakeDetection(activity);
        }
    }

    private boolean removeDialog(Dialog dialog) {
        Iterator<VisibleDialog> it = this.visibleDialogs.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                VisibleDialog next = it.next();
                Dialog dialog2 = (Dialog) next.dialogRef.get();
                if (dialog2 == dialog) {
                    if (this.visibleDialogs.remove(next) || z) {
                        z = true;
                    }
                } else if (dialog2 == null) {
                    this.visibleDialogs.remove(next);
                }
            }
            return z;
        }
    }

    private boolean hasDialogOn(Activity activity) {
        Iterator<VisibleDialog> it = this.visibleDialogs.iterator();
        while (it.hasNext()) {
            VisibleDialog next = it.next();
            if (next.dialogRef.get() != null && next.activityRef.get() == activity) {
                return true;
            }
        }
        return false;
    }

    Activity getDialogActivity() {
        Iterator<VisibleDialog> it = this.visibleDialogs.iterator();
        while (it.hasNext()) {
            VisibleDialog next = it.next();
            if (next.dialogRef.get() != null) {
                return (Activity) next.activityRef.get();
            }
        }
        return null;
    }

    void setDialogFactory(DialogFactory dialogFactory) {
        this.dialogFactory = dialogFactory;
    }

    private static final class VisibleDialog {
        private final WeakReference<Activity> activityRef;
        private final WeakReference<Dialog> dialogRef;

        VisibleDialog(Activity activity, Dialog dialog) {
            this.activityRef = new WeakReference<>(activity);
            this.dialogRef = new WeakReference<>(dialog);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        disableOnShake();
        this.visibleDialogs.clear();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.currentActivityRef = new WeakReference<>(activity);
        startShakeDetection(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        WeakReference<Activity> weakReference = this.currentActivityRef;
        if (activity == (weakReference != null ? weakReference.get() : null)) {
            stopShakeDetection();
            this.currentActivityRef = null;
        }
    }

    private void startShakeDetection(Activity activity) {
        if (this.options == null) {
            return;
        }
        stopShakeDetection();
        if (hasDialogOn(activity)) {
            return;
        }
        this.shakeDetector.start(activity, new SentryShakeDetector.Listener() { // from class: io.sentry.android.core.FeedbackShakeIntegration$$ExternalSyntheticLambda1
            @Override // io.sentry.android.core.SentryShakeDetector.Listener
            public final void onShake() {
                FeedbackShakeIntegration.this.m1774xa72c95cb();
            }
        });
    }

    /* renamed from: lambda$startShakeDetection$3$io-sentry-android-core-FeedbackShakeIntegration, reason: not valid java name */
    /* synthetic */ void m1774xa72c95cb() {
        WeakReference<Activity> weakReference = this.currentActivityRef;
        final Activity activity = weakReference != null ? weakReference.get() : null;
        Boolean isInBackground = AppState.getInstance().isInBackground();
        if (activity == null || this.options == null || !this.enabled || hasDialogOn(activity) || Boolean.TRUE.equals(isInBackground)) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: io.sentry.android.core.FeedbackShakeIntegration$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FeedbackShakeIntegration.this.m1773xa7a2fbca(activity);
            }
        });
    }

    /* renamed from: lambda$startShakeDetection$2$io-sentry-android-core-FeedbackShakeIntegration, reason: not valid java name */
    /* synthetic */ void m1773xa7a2fbca(Activity activity) {
        if (!this.enabled || hasDialogOn(activity) || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        Dialog dialog = null;
        try {
            dialog = this.dialogFactory.create(activity);
            dialog.show();
        } catch (Throwable th) {
            if (dialog != null) {
                onDialogGone(dialog);
            }
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to show feedback dialog on shake.", th);
        }
    }

    private void stopShakeDetection() {
        this.shakeDetector.stop();
    }
}
