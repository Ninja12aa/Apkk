package io.sentry.android.core.util;

import android.os.Looper;
import io.sentry.protocol.SentryThread;

/* loaded from: classes2.dex */
public final class MainThreadChecker {
    private MainThreadChecker() {
    }

    public static boolean isMainThread(final Thread thread) {
        return isMainThread(thread.getId());
    }

    public static boolean isMainThread() {
        return isMainThread(Thread.currentThread());
    }

    public static boolean isMainThread(final SentryThread sentryThread) {
        Long id = sentryThread.getId();
        return id != null && isMainThread(id.longValue());
    }

    private static boolean isMainThread(final long threadId) {
        return Looper.getMainLooper().getThread().getId() == threadId;
    }
}
