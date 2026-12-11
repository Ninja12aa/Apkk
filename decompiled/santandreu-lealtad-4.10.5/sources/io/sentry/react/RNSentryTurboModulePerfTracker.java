package io.sentry.react;

import android.util.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class RNSentryTurboModulePerfTracker {
    private static final String LIB_NAME = "sentry-tm-perf-logger";
    private static final String TAG = "RNSentry";
    private static final AtomicBoolean nativeUnavailable = new AtomicBoolean(false);
    private static final AtomicBoolean libraryLoadAttempted = new AtomicBoolean(false);

    private static native void nativeSetEnabled(boolean z);

    private RNSentryTurboModulePerfTracker() {
    }

    public static synchronized void setEnabled(boolean z) {
        synchronized (RNSentryTurboModulePerfTracker.class) {
            if (nativeUnavailable.get()) {
                return;
            }
            if (z || libraryLoadAttempted.get()) {
                if (ensureNativeLibraryLoaded()) {
                    try {
                        nativeSetEnabled(z);
                    } catch (UnsatisfiedLinkError e) {
                        nativeUnavailable.set(true);
                        Log.i("RNSentry", "TurboModule perf-logger native symbol not found; tracking disabled: " + e.getMessage());
                    }
                }
            }
        }
    }

    private static boolean ensureNativeLibraryLoaded() {
        AtomicBoolean atomicBoolean = libraryLoadAttempted;
        if (atomicBoolean.get()) {
            return !nativeUnavailable.get();
        }
        synchronized (RNSentryTurboModulePerfTracker.class) {
            if (atomicBoolean.get()) {
                return !nativeUnavailable.get();
            }
            try {
                System.loadLibrary(LIB_NAME);
                atomicBoolean.set(true);
                return true;
            } catch (UnsatisfiedLinkError e) {
                nativeUnavailable.set(true);
                libraryLoadAttempted.set(true);
                Log.i("RNSentry", "libsentry-tm-perf-logger.so not loaded; TurboModule perf tracking unavailable: " + e.getMessage());
                return false;
            }
        }
    }

    public static boolean isNativeUnavailableForTests() {
        return nativeUnavailable.get();
    }

    public static void resetNativeUnavailableForTests() {
        nativeUnavailable.set(false);
        libraryLoadAttempted.set(false);
    }
}
