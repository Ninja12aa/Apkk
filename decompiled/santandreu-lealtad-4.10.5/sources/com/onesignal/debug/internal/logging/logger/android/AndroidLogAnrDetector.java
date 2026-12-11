package com.onesignal.debug.internal.logging.logger.android;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.onesignal.core.BuildConfig;
import com.onesignal.debug.internal.crash.AnrCheckEvaluator;
import com.onesignal.debug.internal.crash.AnrCheckEvaluatorKt;
import com.onesignal.debug.internal.crash.AnrCheckResult;
import com.onesignal.logger.CrashData;
import com.onesignal.logger.ILogAnrDetector;
import com.onesignal.logger.ILogCrashReporter;
import com.onesignal.logger.ILogger;
import io.sentry.SentryEvent;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndroidLogAnrDetector.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ\b\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u0007H\u0002J\b\u0010 \u001a\u00020\fH\u0002J\b\u0010!\u001a\u00020\u001aH\u0002J\b\u0010\"\u001a\u00020\u001aH\u0016J\b\u0010#\u001a\u00020\u001aH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/android/AndroidLogAnrDetector;", "Lcom/onesignal/logger/ILogAnrDetector;", "crashReporter", "Lcom/onesignal/logger/ILogCrashReporter;", SentryEvent.JsonKeys.LOGGER, "Lcom/onesignal/logger/ILogger;", "anrThresholdMs", "", "checkIntervalMs", "backgroundThresholdMs", "isAppInForeground", "Lkotlin/Function0;", "", "(Lcom/onesignal/logger/ILogCrashReporter;Lcom/onesignal/logger/ILogger;JJJLkotlin/jvm/functions/Function0;)V", "evaluator", "Lcom/onesignal/debug/internal/crash/AnrCheckEvaluator;", "isMonitoring", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mainHandler", "Landroid/os/Handler;", "mainThreadRunnable", "Ljava/lang/Runnable;", "watchdogRunnable", "watchdogThread", "Ljava/lang/Thread;", "checkForAnr", "", "evaluateCheck", "actualSleepMs", "reportAnr", "unresponsiveDurationMs", "reportBackgroundBlock", "resolveForeground", "setupRunnables", "start", "stop", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AndroidLogAnrDetector implements ILogAnrDetector {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final long FROZEN_PROCESS_SLACK_MS = 2000;

    @Deprecated
    public static final long MIN_TIME_BETWEEN_ANR_REPORTS_MS = 30000;

    @Deprecated
    public static final String TAG = "AndroidLogAnrDetector";
    private final long anrThresholdMs;
    private final long checkIntervalMs;
    private final ILogCrashReporter crashReporter;
    private final AnrCheckEvaluator evaluator;
    private final Function0<Boolean> isAppInForeground;
    private final AtomicBoolean isMonitoring;
    private final ILogger logger;
    private final Handler mainHandler;
    private Runnable mainThreadRunnable;
    private Runnable watchdogRunnable;
    private Thread watchdogThread;

    public AndroidLogAnrDetector(ILogCrashReporter crashReporter, ILogger logger, long j, long j2, long j3, Function0<Boolean> isAppInForeground) {
        Intrinsics.checkNotNullParameter(crashReporter, "crashReporter");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(isAppInForeground, "isAppInForeground");
        this.crashReporter = crashReporter;
        this.logger = logger;
        this.anrThresholdMs = j;
        this.checkIntervalMs = j2;
        this.isAppInForeground = isAppInForeground;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.isMonitoring = new AtomicBoolean(false);
        this.evaluator = new AnrCheckEvaluator(j, j2, j3, 2000L, 30000L, new Function0<Long>() { // from class: com.onesignal.debug.internal.logging.logger.android.AndroidLogAnrDetector$evaluator$1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Long invoke() {
                return Long.valueOf(SystemClock.uptimeMillis());
            }
        });
    }

    public /* synthetic */ AndroidLogAnrDetector(ILogCrashReporter iLogCrashReporter, ILogger iLogger, long j, long j2, long j3, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(iLogCrashReporter, iLogger, (i & 4) != 0 ? 5000L : j, (i & 8) != 0 ? 2000L : j2, (i & 16) != 0 ? 10000L : j3, (i & 32) != 0 ? new Function0<Boolean>() { // from class: com.onesignal.debug.internal.logging.logger.android.AndroidLogAnrDetector.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return true;
            }
        } : function0);
    }

    /* compiled from: AndroidLogAnrDetector.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/android/AndroidLogAnrDetector$Companion;", "", "()V", "FROZEN_PROCESS_SLACK_MS", "", "MIN_TIME_BETWEEN_ANR_REPORTS_MS", "TAG", "", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.onesignal.logger.ILogAnrDetector
    public void start() {
        if (this.isMonitoring.getAndSet(true)) {
            this.logger.warn("AndroidLogAnrDetector: already monitoring, skipping start");
            return;
        }
        this.evaluator.resetBaseline();
        setupRunnables();
        Thread thread = new Thread(this.watchdogRunnable, "OneSignal-Log-ANR-Watchdog");
        thread.setDaemon(true);
        thread.start();
        this.watchdogThread = thread;
        this.logger.info("AndroidLogAnrDetector: ANR detection started");
    }

    private final void setupRunnables() {
        this.mainThreadRunnable = new Runnable() { // from class: com.onesignal.debug.internal.logging.logger.android.AndroidLogAnrDetector$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AndroidLogAnrDetector.setupRunnables$lambda$1(AndroidLogAnrDetector.this);
            }
        };
        this.watchdogRunnable = new Runnable() { // from class: com.onesignal.debug.internal.logging.logger.android.AndroidLogAnrDetector$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AndroidLogAnrDetector.setupRunnables$lambda$2(AndroidLogAnrDetector.this);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupRunnables$lambda$1(AndroidLogAnrDetector this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.evaluator.recordHeartbeat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupRunnables$lambda$2(AndroidLogAnrDetector this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        while (this$0.isMonitoring.get()) {
            try {
                this$0.checkForAnr();
            } catch (InterruptedException unused) {
                return;
            } catch (Throwable th) {
                this$0.logger.error("AndroidLogAnrDetector: error in watchdog: " + th.getMessage());
            }
        }
    }

    private final void checkForAnr() {
        Runnable runnable = this.mainThreadRunnable;
        if (runnable == null) {
            return;
        }
        this.mainHandler.post(runnable);
        long uptimeMillis = SystemClock.uptimeMillis();
        Thread.sleep(this.checkIntervalMs);
        evaluateCheck(SystemClock.uptimeMillis() - uptimeMillis);
    }

    private final void evaluateCheck(long actualSleepMs) {
        AnrCheckResult evaluate = this.evaluator.evaluate(actualSleepMs, resolveForeground());
        if (evaluate instanceof AnrCheckResult.Responsive) {
            return;
        }
        if (evaluate instanceof AnrCheckResult.FrozenProcess) {
            AnrCheckResult.FrozenProcess frozenProcess = (AnrCheckResult.FrozenProcess) evaluate;
            this.logger.debug("AndroidLogAnrDetector: watchdog overslept " + frozenProcess.getActualSleepMs() + "ms (expected " + frozenProcess.getExpectedSleepMs() + "ms); process was frozen, not blocked");
            return;
        }
        if (evaluate instanceof AnrCheckResult.Deduped) {
            AnrCheckResult.Deduped deduped = (AnrCheckResult.Deduped) evaluate;
            this.logger.debug("AndroidLogAnrDetector: block still ongoing (" + deduped.getDurationMs() + "ms), already reported " + deduped.getSinceLastReportMs() + "ms ago");
        } else if (evaluate instanceof AnrCheckResult.ForegroundAnr) {
            AnrCheckResult.ForegroundAnr foregroundAnr = (AnrCheckResult.ForegroundAnr) evaluate;
            this.logger.info("AndroidLogAnrDetector: ANR detected! Main thread unresponsive for " + foregroundAnr.getDurationMs() + "ms (foreground)");
            reportAnr(foregroundAnr.getDurationMs());
        } else if (evaluate instanceof AnrCheckResult.BackgroundWarning) {
            AnrCheckResult.BackgroundWarning backgroundWarning = (AnrCheckResult.BackgroundWarning) evaluate;
            this.logger.info("AndroidLogAnrDetector: main thread blocked " + backgroundWarning.getDurationMs() + "ms while backgrounded — warning, not ANR");
            reportBackgroundBlock(backgroundWarning.getDurationMs());
        }
    }

    private final boolean resolveForeground() {
        try {
            return this.isAppInForeground.invoke().booleanValue();
        } catch (Throwable th) {
            this.logger.debug("AndroidLogAnrDetector: could not resolve app state (" + th.getMessage() + "), assuming foreground");
            return true;
        }
    }

    @Override // com.onesignal.logger.ILogAnrDetector
    public void stop() {
        if (!this.isMonitoring.getAndSet(false)) {
            this.logger.warn("AndroidLogAnrDetector: not monitoring, skipping stop");
            return;
        }
        Thread thread = this.watchdogThread;
        if (thread != null) {
            thread.interrupt();
        }
        this.watchdogThread = null;
        this.watchdogRunnable = null;
        Runnable runnable = this.mainThreadRunnable;
        if (runnable != null) {
            this.mainHandler.removeCallbacks(runnable);
        }
        this.mainThreadRunnable = null;
        this.logger.info("AndroidLogAnrDetector: ANR detection stopped");
    }

    private final void reportAnr(long unresponsiveDurationMs) {
        try {
            Thread thread = Looper.getMainLooper().getThread();
            Intrinsics.checkNotNullExpressionValue(thread, "getThread(...)");
            StackTraceElement[] stackTrace = thread.getStackTrace();
            Intrinsics.checkNotNull(stackTrace);
            if (!AndroidLogCrashHandlerKt.isOneSignalAtFault(stackTrace)) {
                this.logger.debug("AndroidLogAnrDetector: ANR not OneSignal-related, skipping report");
                return;
            }
            String name = thread.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.crashReporter.saveCrash(new CrashData(name, "ApplicationNotRespondingException", "Application Not Responding: Main thread blocked for " + unresponsiveDurationMs + "ms", ArraysKt.joinToString$default(stackTrace, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<StackTraceElement, CharSequence>() { // from class: com.onesignal.debug.internal.logging.logger.android.AndroidLogAnrDetector$reportAnr$crash$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(StackTraceElement stackTraceElement) {
                    String stackTraceElement2 = stackTraceElement.toString();
                    Intrinsics.checkNotNullExpressionValue(stackTraceElement2, "toString(...)");
                    return stackTraceElement2;
                }
            }, 30, (Object) null)));
            this.logger.info("AndroidLogAnrDetector: ANR report saved");
        } catch (Throwable th) {
            this.logger.error("AndroidLogAnrDetector: failed to report ANR: " + th.getMessage());
        }
    }

    private final void reportBackgroundBlock(long unresponsiveDurationMs) {
        try {
            Thread thread = Looper.getMainLooper().getThread();
            Intrinsics.checkNotNullExpressionValue(thread, "getThread(...)");
            StackTraceElement[] stackTrace = thread.getStackTrace();
            Intrinsics.checkNotNull(stackTrace);
            if (!AndroidLogCrashHandlerKt.isOneSignalAtFault(stackTrace)) {
                this.logger.debug("AndroidLogAnrDetector: background block not OneSignal-related, skipping");
                return;
            }
            String name = thread.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            this.crashReporter.saveNonFatal(new CrashData(name, "BackgroundMainThreadBlockException", "Background main-thread block for " + unresponsiveDurationMs + "ms | " + AnrCheckEvaluatorKt.buildBlockFingerprint(stackTrace), ArraysKt.joinToString$default(stackTrace, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1<StackTraceElement, CharSequence>() { // from class: com.onesignal.debug.internal.logging.logger.android.AndroidLogAnrDetector$reportBackgroundBlock$crash$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(StackTraceElement stackTraceElement) {
                    String stackTraceElement2 = stackTraceElement.toString();
                    Intrinsics.checkNotNullExpressionValue(stackTraceElement2, "toString(...)");
                    return stackTraceElement2;
                }
            }, 30, (Object) null)));
            this.logger.info("AndroidLogAnrDetector: background block warning recorded");
        } catch (Throwable th) {
            this.logger.error("AndroidLogAnrDetector: failed to record background block: " + th.getMessage());
        }
    }
}
