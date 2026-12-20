package T9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.text.StringsKt;

/* JADX INFO: compiled from: AndroidLogCrashHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"LT9/b;", "Ljava/lang/Thread$UncaughtExceptionHandler;", "LCa/c;", "LCa/d;", "crashReporter", "LCa/j;", "logger", "<init>", "(LCa/d;LCa/j;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements Thread.UncaughtExceptionHandler, Ca.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ca.d f7979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Ca.j f7980b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Thread.UncaughtExceptionHandler f7981c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ArrayList f7982d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile boolean f7983e;

    public b(@NotNull Ca.d crashReporter, @NotNull Ca.j logger) {
        Intrinsics.checkNotNullParameter(crashReporter, "crashReporter");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f7979a = crashReporter;
        this.f7980b = logger;
        this.f7982d = new ArrayList();
    }

    @Override // Ca.c
    public final void a() {
        if (this.f7983e) {
            this.f7980b.d("AndroidLogCrashHandler already initialized, skipping");
            return;
        }
        this.f7981c = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(this);
        this.f7983e = true;
        this.f7980b.c("AndroidLogCrashHandler: registered as default uncaught exception handler");
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(@NotNull Thread thread, @NotNull Throwable throwable) {
        String message;
        Intrinsics.checkNotNullParameter(thread, "thread");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        synchronized (this.f7982d) {
            if (this.f7982d.contains(throwable)) {
                this.f7980b.d("AndroidLogCrashHandler: ignoring duplicate throwable instance");
                return;
            }
            this.f7982d.add(throwable);
            String simpleName = throwable.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            if (!StringsKt.B(simpleName, "ApplicationNotResponding", true) && ((message = throwable.getMessage()) == null || !StringsKt.B(message, "Application Not Responding", true))) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap());
                ArrayDeque arrayDeque = new ArrayDeque();
                arrayDeque.addLast(throwable);
                while (true) {
                    if (arrayDeque.isEmpty()) {
                        this.f7980b.b("AndroidLogCrashHandler: crash not OneSignal-related, delegating");
                        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f7981c;
                        if (uncaughtExceptionHandler != null) {
                            uncaughtExceptionHandler.uncaughtException(thread, throwable);
                            return;
                        }
                        return;
                    }
                    Throwable th = (Throwable) arrayDeque.removeFirst();
                    if (setNewSetFromMap.add(th)) {
                        StackTraceElement[] stackTrace = th.getStackTrace();
                        Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                        if (c.a(stackTrace)) {
                            break;
                        }
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            arrayDeque.addLast(cause);
                        }
                        Throwable[] suppressed = th.getSuppressed();
                        Intrinsics.checkNotNullExpressionValue(suppressed, "getSuppressed(...)");
                        for (Throwable th2 : suppressed) {
                            Intrinsics.c(th2);
                            arrayDeque.addLast(th2);
                        }
                    }
                }
            }
            this.f7980b.c("AndroidLogCrashHandler: OneSignal-related crash detected, saving report");
            try {
                this.f7979a.a(c.b(thread, throwable));
            } catch (Throwable th3) {
                this.f7980b.a("AndroidLogCrashHandler: failed to save crash report: " + th3.getMessage());
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.f7981c;
            if (uncaughtExceptionHandler2 != null) {
                uncaughtExceptionHandler2.uncaughtException(thread, throwable);
            }
        }
    }

    @Override // Ca.c
    public final void unregister() {
        if (!this.f7983e) {
            this.f7980b.b("AndroidLogCrashHandler: not initialized, nothing to unregister");
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this.f7981c);
        this.f7981c = null;
        this.f7983e = false;
    }
}
