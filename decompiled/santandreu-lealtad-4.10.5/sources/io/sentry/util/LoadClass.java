package io.sentry.util;

import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.LazyEvaluator;
import java.util.Map;

/* loaded from: classes4.dex */
public class LoadClass {
    static Map<String, Boolean> classAvailability;

    public Class<?> loadClass(String str, ILogger iLogger) {
        return loadClass(str, iLogger, true);
    }

    private Class<?> loadClass(String str, ILogger iLogger, boolean z) {
        try {
            return Class.forName(str, z, LoadClass.class.getClassLoader());
        } catch (ClassNotFoundException unused) {
            if (iLogger == null) {
                return null;
            }
            iLogger.log(SentryLevel.INFO, "Class not available: " + str, new Object[0]);
            return null;
        } catch (UnsatisfiedLinkError e) {
            if (iLogger == null) {
                return null;
            }
            iLogger.log(SentryLevel.ERROR, "Failed to load (UnsatisfiedLinkError) " + str, e);
            return null;
        } catch (Throwable th) {
            if (iLogger == null) {
                return null;
            }
            iLogger.log(SentryLevel.ERROR, "Failed to initialize " + str, th);
            return null;
        }
    }

    public boolean isClassAvailable(String str, ILogger iLogger) {
        Boolean bool;
        Map<String, Boolean> map = classAvailability;
        if (map == null || (bool = map.get(str)) == null) {
            return loadClass(str, iLogger, false) != null;
        }
        if (!bool.booleanValue() && iLogger != null) {
            iLogger.log(SentryLevel.INFO, "Class not available: " + str, new Object[0]);
        }
        return bool.booleanValue();
    }

    public boolean isClassAvailable(String str, SentryOptions sentryOptions) {
        return isClassAvailable(str, sentryOptions != null ? sentryOptions.getLogger() : null);
    }

    public LazyEvaluator<Boolean> isClassAvailableLazy(final String str, final ILogger iLogger) {
        return new LazyEvaluator<>(new LazyEvaluator.Evaluator() { // from class: io.sentry.util.LoadClass$$ExternalSyntheticLambda0
            @Override // io.sentry.util.LazyEvaluator.Evaluator
            public final Object evaluate() {
                return LoadClass.this.m1867lambda$isClassAvailableLazy$0$iosentryutilLoadClass(str, iLogger);
            }
        });
    }

    /* renamed from: lambda$isClassAvailableLazy$0$io-sentry-util-LoadClass, reason: not valid java name */
    /* synthetic */ Boolean m1867lambda$isClassAvailableLazy$0$iosentryutilLoadClass(String str, ILogger iLogger) {
        return Boolean.valueOf(isClassAvailable(str, iLogger));
    }

    public LazyEvaluator<Boolean> isClassAvailableLazy(final String str, final SentryOptions sentryOptions) {
        return new LazyEvaluator<>(new LazyEvaluator.Evaluator() { // from class: io.sentry.util.LoadClass$$ExternalSyntheticLambda1
            @Override // io.sentry.util.LazyEvaluator.Evaluator
            public final Object evaluate() {
                return LoadClass.this.m1868lambda$isClassAvailableLazy$1$iosentryutilLoadClass(str, sentryOptions);
            }
        });
    }

    /* renamed from: lambda$isClassAvailableLazy$1$io-sentry-util-LoadClass, reason: not valid java name */
    /* synthetic */ Boolean m1868lambda$isClassAvailableLazy$1$iosentryutilLoadClass(String str, SentryOptions sentryOptions) {
        return Boolean.valueOf(isClassAvailable(str, sentryOptions));
    }
}
