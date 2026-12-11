package io.sentry.react.expo;

import expo.modules.core.interfaces.ReactNativeHostHandler;
import io.sentry.Sentry;
import io.sentry.exception.ExceptionMechanismException;
import io.sentry.protocol.Mechanism;

/* loaded from: classes4.dex */
public class SentryReactNativeHostHandler implements ReactNativeHostHandler {
    private static final String EXPO_UPDATES_MARKER_CLASS = "expo.modules.updates.UpdatesPackage";
    private static final String MECHANISM_TYPE = "expoReactHost";

    @Override // expo.modules.core.interfaces.ReactNativeHostHandler
    public void onReactInstanceException(boolean z, Exception exc) {
        if (z) {
            return;
        }
        if (Sentry.isEnabled()) {
            try {
                Mechanism mechanism = new Mechanism();
                mechanism.setType(MECHANISM_TYPE);
                mechanism.setHandled(false);
                Sentry.captureException(new ExceptionMechanismException(mechanism, exc, Thread.currentThread()));
            } catch (Throwable unused) {
            }
        }
        if (isExpoUpdatesPresent()) {
            return;
        }
        sneakyThrow(exc);
    }

    boolean isExpoUpdatesPresent() {
        try {
            Class.forName(EXPO_UPDATES_MARKER_CLASS, false, getClass().getClassLoader());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static <E extends Throwable> void sneakyThrow(Throwable th) throws Throwable {
        throw th;
    }
}
