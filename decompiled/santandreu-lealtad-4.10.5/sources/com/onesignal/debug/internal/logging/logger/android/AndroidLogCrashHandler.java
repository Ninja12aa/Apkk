package com.onesignal.debug.internal.logging.logger.android;

import com.onesignal.core.BuildConfig;
import com.onesignal.logger.ILogCrashHandler;
import com.onesignal.logger.ILogCrashReporter;
import com.onesignal.logger.ILogger;
import io.sentry.SentryEvent;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: AndroidLogCrashHandler.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0014\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/android/AndroidLogCrashHandler;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "Lcom/onesignal/logger/ILogCrashHandler;", "crashReporter", "Lcom/onesignal/logger/ILogCrashReporter;", SentryEvent.JsonKeys.LOGGER, "Lcom/onesignal/logger/ILogger;", "(Lcom/onesignal/logger/ILogCrashReporter;Lcom/onesignal/logger/ILogger;)V", "existingHandler", "initialized", "", "seenThrowables", "", "", "initialize", "", "uncaughtException", "thread", "Ljava/lang/Thread;", "throwable", "unregister", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AndroidLogCrashHandler implements Thread.UncaughtExceptionHandler, ILogCrashHandler {
    private final ILogCrashReporter crashReporter;
    private Thread.UncaughtExceptionHandler existingHandler;
    private volatile boolean initialized;
    private final ILogger logger;
    private final List<Throwable> seenThrowables;

    public AndroidLogCrashHandler(ILogCrashReporter crashReporter, ILogger logger) {
        Intrinsics.checkNotNullParameter(crashReporter, "crashReporter");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.crashReporter = crashReporter;
        this.logger = logger;
        this.seenThrowables = new ArrayList();
    }

    @Override // com.onesignal.logger.ILogCrashHandler
    public void initialize() {
        if (this.initialized) {
            this.logger.warn("AndroidLogCrashHandler already initialized, skipping");
            return;
        }
        this.existingHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.initialized = true;
        this.logger.info("AndroidLogCrashHandler: registered as default uncaught exception handler");
    }

    @Override // com.onesignal.logger.ILogCrashHandler
    public void unregister() {
        if (!this.initialized) {
            this.logger.debug("AndroidLogCrashHandler: not initialized, nothing to unregister");
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this.existingHandler);
        this.existingHandler = null;
        this.initialized = false;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable throwable) {
        String message;
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        synchronized (this.seenThrowables) {
            if (this.seenThrowables.contains(throwable)) {
                this.logger.warn("AndroidLogCrashHandler: ignoring duplicate throwable instance");
                return;
            }
            this.seenThrowables.add(throwable);
            String simpleName = throwable.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (!StringsKt.contains((CharSequence) simpleName, (CharSequence) "ApplicationNotResponding", true) && (((message = throwable.getMessage()) == null || !StringsKt.contains((CharSequence) message, (CharSequence) "Application Not Responding", true)) && !AndroidLogCrashHandlerKt.isOneSignalAtFault(throwable))) {
                this.logger.debug("AndroidLogCrashHandler: crash not OneSignal-related, delegating");
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.existingHandler;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, throwable);
                    return;
                }
                return;
            }
            this.logger.info("AndroidLogCrashHandler: OneSignal-related crash detected, saving report");
            try {
                this.crashReporter.saveCrash(AndroidLogCrashHandlerKt.toCrashData(throwable, thread));
            } catch (Throwable th) {
                this.logger.error("AndroidLogCrashHandler: failed to save crash report: " + th.getMessage());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.existingHandler;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, throwable);
            }
        }
    }
}
