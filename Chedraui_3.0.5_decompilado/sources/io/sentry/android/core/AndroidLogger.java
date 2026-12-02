package io.sentry.android.core;

import android.util.Log;
import io.sentry.ILogger;
import io.sentry.SentryLevel;

/* loaded from: classes2.dex */
final class AndroidLogger implements ILogger {
    private static final String tag = "Sentry";

    @Override // io.sentry.ILogger
    public boolean isEnabled(SentryLevel level) {
        return true;
    }

    @Override // io.sentry.ILogger
    public void log(final SentryLevel level, final String message, final Object... args) {
        Log.println(toLogcatLevel(level), tag, String.format(message, args));
    }

    @Override // io.sentry.ILogger
    public void log(final SentryLevel level, final Throwable throwable, final String message, final Object... args) {
        log(level, String.format(message, args), throwable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.sentry.android.core.AndroidLogger$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$sentry$SentryLevel;

        static {
            int[] iArr = new int[SentryLevel.values().length];
            $SwitchMap$io$sentry$SentryLevel = iArr;
            try {
                iArr[SentryLevel.INFO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$sentry$SentryLevel[SentryLevel.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$io$sentry$SentryLevel[SentryLevel.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$io$sentry$SentryLevel[SentryLevel.FATAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$io$sentry$SentryLevel[SentryLevel.DEBUG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // io.sentry.ILogger
    public void log(final SentryLevel level, final String message, final Throwable throwable) {
        int i = AnonymousClass1.$SwitchMap$io$sentry$SentryLevel[level.ordinal()];
        if (i == 1) {
            Log.i(tag, message, throwable);
            return;
        }
        if (i == 2) {
            Log.w(tag, message, throwable);
            return;
        }
        if (i == 3) {
            Log.e(tag, message, throwable);
        } else if (i == 4) {
            Log.wtf(tag, message, throwable);
        } else {
            Log.d(tag, message, throwable);
        }
    }

    private int toLogcatLevel(final SentryLevel sentryLevel) {
        int i = AnonymousClass1.$SwitchMap$io$sentry$SentryLevel[sentryLevel.ordinal()];
        if (i == 1) {
            return 4;
        }
        if (i != 2) {
            return i != 4 ? 3 : 7;
        }
        return 5;
    }
}
