package io.sentry.util;

import io.sentry.ISentryLifecycleToken;

/* loaded from: classes4.dex */
public final class SentryCallbackReentrancyGuard {
    private static final ThreadLocal<Integer> depth = new ThreadLocal<>();
    private static final ISentryLifecycleToken TOKEN = new ISentryLifecycleToken() { // from class: io.sentry.util.SentryCallbackReentrancyGuard$$ExternalSyntheticLambda0
        @Override // io.sentry.ISentryLifecycleToken, java.lang.AutoCloseable
        public final void close() {
            SentryCallbackReentrancyGuard.exit();
        }
    };

    private SentryCallbackReentrancyGuard() {
    }

    public static boolean isActive() {
        Integer num = depth.get();
        return num != null && num.intValue() > 0;
    }

    public static ISentryLifecycleToken enter() {
        ThreadLocal<Integer> threadLocal = depth;
        Integer num = threadLocal.get();
        threadLocal.set(Integer.valueOf(num != null ? 1 + num.intValue() : 1));
        return TOKEN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void exit() {
        ThreadLocal<Integer> threadLocal = depth;
        Integer num = threadLocal.get();
        if (num == null || num.intValue() <= 1) {
            threadLocal.remove();
        } else {
            threadLocal.set(Integer.valueOf(num.intValue() - 1));
        }
    }
}
