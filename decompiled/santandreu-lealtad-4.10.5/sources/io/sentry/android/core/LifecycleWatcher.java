package io.sentry.android.core;

import androidx.core.app.NotificationCompat;
import androidx.media3.exoplayer.offline.DownloadService;
import com.facebook.react.modules.appstate.AppStateModule;
import io.sentry.Breadcrumb;
import io.sentry.IScope;
import io.sentry.IScopes;
import io.sentry.ISentryLifecycleToken;
import io.sentry.ScopeCallback;
import io.sentry.SentryLevel;
import io.sentry.Session;
import io.sentry.android.core.AppState;
import io.sentry.transport.CurrentDateProvider;
import io.sentry.transport.ICurrentDateProvider;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes4.dex */
final class LifecycleWatcher implements AppState.AppStateListener {
    private final ICurrentDateProvider currentDateProvider;
    private final boolean enableAppLifecycleBreadcrumbs;
    private final boolean enableSessionTracking;
    private Future<?> endSessionFuture;
    private final AutoClosableReentrantLock endSessionLock;
    private final AtomicLong lastUpdatedSession;
    private final IScopes scopes;
    private final long sessionIntervalMillis;

    LifecycleWatcher(IScopes iScopes, long j, boolean z, boolean z2) {
        this(iScopes, j, z, z2, CurrentDateProvider.getInstance());
    }

    LifecycleWatcher(IScopes iScopes, long j, boolean z, boolean z2, ICurrentDateProvider iCurrentDateProvider) {
        this.lastUpdatedSession = new AtomicLong(0L);
        this.endSessionLock = new AutoClosableReentrantLock();
        this.sessionIntervalMillis = j;
        this.enableSessionTracking = z;
        this.enableAppLifecycleBreadcrumbs = z2;
        this.scopes = iScopes;
        this.currentDateProvider = iCurrentDateProvider;
    }

    @Override // io.sentry.android.core.AppState.AppStateListener
    public void onForeground() {
        startSession();
        addAppBreadcrumb(DownloadService.KEY_FOREGROUND);
    }

    private void startSession() {
        cancelTask();
        long currentTimeMillis = this.currentDateProvider.getCurrentTimeMillis();
        this.scopes.configureScope(new ScopeCallback() { // from class: io.sentry.android.core.LifecycleWatcher$$ExternalSyntheticLambda1
            @Override // io.sentry.ScopeCallback
            public final void run(IScope iScope) {
                LifecycleWatcher.this.m1776lambda$startSession$0$iosentryandroidcoreLifecycleWatcher(iScope);
            }
        });
        long j = this.lastUpdatedSession.get();
        boolean z = j == 0 || j + this.sessionIntervalMillis <= currentTimeMillis;
        if (z && this.enableSessionTracking) {
            this.scopes.startSession();
        }
        this.scopes.getOptions().getReplayController().onAppForegrounded(z);
        this.lastUpdatedSession.set(currentTimeMillis);
    }

    /* renamed from: lambda$startSession$0$io-sentry-android-core-LifecycleWatcher, reason: not valid java name */
    /* synthetic */ void m1776lambda$startSession$0$iosentryandroidcoreLifecycleWatcher(IScope iScope) {
        Session session;
        if (this.lastUpdatedSession.get() != 0 || (session = iScope.getSession()) == null || session.getStarted() == null) {
            return;
        }
        this.lastUpdatedSession.set(session.getStarted().getTime());
    }

    @Override // io.sentry.android.core.AppState.AppStateListener
    public void onBackground() {
        this.lastUpdatedSession.set(this.currentDateProvider.getCurrentTimeMillis());
        this.scopes.getOptions().getReplayController().onAppBackgrounded();
        scheduleEndSession();
        addAppBreadcrumb(AppStateModule.APP_STATE_BACKGROUND);
    }

    private void scheduleEndSession() {
        ISentryLifecycleToken acquire = this.endSessionLock.acquire();
        try {
            cancelTask();
            Runnable runnable = new Runnable() { // from class: io.sentry.android.core.LifecycleWatcher$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LifecycleWatcher.this.m1775x7d2300d3();
                }
            };
            try {
                this.endSessionFuture = this.scopes.getOptions().getTimerExecutorService().schedule(runnable, this.sessionIntervalMillis);
            } catch (Throwable th) {
                this.scopes.getOptions().getLogger().log(SentryLevel.WARNING, "Failed to schedule end of session. Ending it now.", th);
                runnable.run();
            }
            if (acquire != null) {
                acquire.close();
            }
        } catch (Throwable th2) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* renamed from: lambda$scheduleEndSession$1$io-sentry-android-core-LifecycleWatcher, reason: not valid java name */
    /* synthetic */ void m1775x7d2300d3() {
        if (this.enableSessionTracking) {
            this.scopes.endSession();
        }
        this.scopes.getOptions().getReplayController().onAppSessionEnded();
        this.scopes.getOptions().getContinuousProfiler().close(false);
    }

    private void cancelTask() {
        ISentryLifecycleToken acquire = this.endSessionLock.acquire();
        try {
            Future<?> future = this.endSessionFuture;
            if (future != null) {
                future.cancel(false);
                this.endSessionFuture = null;
            }
            if (acquire != null) {
                acquire.close();
            }
        } catch (Throwable th) {
            if (acquire != null) {
                try {
                    acquire.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private void addAppBreadcrumb(String str) {
        if (this.enableAppLifecycleBreadcrumbs) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.setType(NotificationCompat.CATEGORY_NAVIGATION);
            breadcrumb.setData("state", str);
            breadcrumb.setCategory("app.lifecycle");
            breadcrumb.setLevel(SentryLevel.INFO);
            this.scopes.addBreadcrumb(breadcrumb);
        }
    }

    Future<?> getEndSessionFuture() {
        return this.endSessionFuture;
    }
}
