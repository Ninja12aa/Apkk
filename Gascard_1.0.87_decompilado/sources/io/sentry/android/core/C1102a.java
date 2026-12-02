package io.sentry.android.core;

import B.AbstractC0025m0;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Handler;
import android.os.SystemClock;
import io.sentry.ILogger;
import io.sentry.IScopes;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.android.core.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1102a extends Thread {

    /* renamed from: H, reason: collision with root package name */
    public final boolean f9037H;

    /* renamed from: L, reason: collision with root package name */
    public final C1110e f9038L;

    /* renamed from: M, reason: collision with root package name */
    public final Q f9039M;

    /* renamed from: Q, reason: collision with root package name */
    public final f3.p f9040Q;

    /* renamed from: X, reason: collision with root package name */
    public final long f9041X;

    /* renamed from: Y, reason: collision with root package name */
    public final long f9042Y;

    /* renamed from: Z, reason: collision with root package name */
    public final ILogger f9043Z;

    /* renamed from: a0, reason: collision with root package name */
    public volatile long f9044a0;

    /* renamed from: b0, reason: collision with root package name */
    public final AtomicBoolean f9045b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Context f9046c0;

    /* renamed from: d0, reason: collision with root package name */
    public final androidx.lifecycle.G f9047d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1102a(long j, boolean z3, C1110e c1110e, ILogger iLogger, Context context) {
        super("|ANR-WatchDog|");
        f3.p pVar = new f3.p(18);
        Q q6 = new Q();
        this.f9044a0 = 0L;
        this.f9045b0 = new AtomicBoolean(false);
        this.f9040Q = pVar;
        this.f9042Y = j;
        this.f9041X = 500L;
        this.f9037H = z3;
        this.f9038L = c1110e;
        this.f9043Z = iLogger;
        this.f9039M = q6;
        this.f9046c0 = context;
        this.f9047d0 = new androidx.lifecycle.G(this, pVar);
        if (j >= 1000) {
        } else {
            throw new IllegalArgumentException(String.format("ANRWatchDog: timeoutIntervalMillis has to be at least %d ms", 1000L));
        }
    }

    /* JADX WARN: Type inference failed for: r0v28, types: [java.lang.Object, io.sentry.protocol.k] */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ApplicationNotResponding applicationNotResponding;
        List<ActivityManager.ProcessErrorStateInfo> list;
        this.f9047d0.run();
        while (!isInterrupted()) {
            ((Handler) this.f9039M.f8967a).post(this.f9047d0);
            try {
                Thread.sleep(this.f9041X);
                this.f9040Q.getClass();
                if (SystemClock.uptimeMillis() - this.f9044a0 > this.f9042Y) {
                    if (!this.f9037H && (Debug.isDebuggerConnected() || Debug.waitingForDebugger())) {
                        this.f9043Z.r(SentryLevel.DEBUG, "An ANR was detected but ignored because the debugger is connected.", new Object[0]);
                        this.f9045b0.set(true);
                    } else {
                        ActivityManager activityManager = (ActivityManager) this.f9046c0.getSystemService("activity");
                        if (activityManager != null) {
                            try {
                                list = activityManager.getProcessesInErrorState();
                            } catch (Throwable th) {
                                this.f9043Z.E(SentryLevel.ERROR, "Error getting ActivityManager#getProcessesInErrorState.", th);
                                list = null;
                            }
                            if (list != null) {
                                Iterator<ActivityManager.ProcessErrorStateInfo> it = list.iterator();
                                while (it.hasNext()) {
                                    if (it.next().condition == 2) {
                                    }
                                }
                            }
                        }
                        if (this.f9045b0.compareAndSet(false, true)) {
                            ApplicationNotResponding applicationNotResponding2 = new ApplicationNotResponding("Application Not Responding for at least " + this.f9042Y + " ms.", ((Handler) this.f9039M.f8967a).getLooper().getThread());
                            C1110e c1110e = this.f9038L;
                            Object obj = c1110e.f9104H;
                            IScopes iScopes = (IScopes) c1110e.f9105L;
                            SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) c1110e.f9106M;
                            C1102a c1102a = AnrIntegration.f8846X;
                            sentryAndroidOptions.getLogger().r(SentryLevel.INFO, "ANR triggered with message: %s", applicationNotResponding2.getMessage());
                            boolean equals = Boolean.TRUE.equals(J.f8932X.f8936Q);
                            String str = "ANR for at least " + sentryAndroidOptions.getAnrTimeoutIntervalMillis() + " ms.";
                            if (equals) {
                                str = AbstractC0025m0.C("Background ", str);
                            }
                            Thread thread = applicationNotResponding2.f8863H;
                            if (thread == null) {
                                applicationNotResponding = new ApplicationNotResponding(str);
                            } else {
                                applicationNotResponding = new ApplicationNotResponding(str, thread);
                            }
                            ?? obj2 = new Object();
                            obj2.f10128H = "ANR";
                            SentryEvent sentryEvent = new SentryEvent(new io.sentry.exception.a(obj2, applicationNotResponding, thread, true));
                            sentryEvent.setLevel(SentryLevel.ERROR);
                            iScopes.captureEvent(sentryEvent, io.sentry.util.a.f(new B(equals)));
                        }
                    }
                }
            } catch (InterruptedException e5) {
                try {
                    Thread.currentThread().interrupt();
                    this.f9043Z.r(SentryLevel.WARNING, "Interrupted: %s", e5.getMessage());
                    return;
                } catch (SecurityException unused) {
                    this.f9043Z.r(SentryLevel.WARNING, "Failed to interrupt due to SecurityException: %s", e5.getMessage());
                    return;
                }
            }
        }
    }
}
