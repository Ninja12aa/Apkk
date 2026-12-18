package com.onesignal;

import androidx.annotation.NonNull;
import com.onesignal.OneSignal;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
class OSLogWrapper implements OSLogger {
    @Override // com.onesignal.OSLogger
    public void debug(@NonNull String str) {
        OneSignal.Log(OneSignal.LOG_LEVEL.DEBUG, str);
    }

    @Override // com.onesignal.OSLogger
    public void error(@NonNull String str) {
        OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, str);
    }

    @Override // com.onesignal.OSLogger
    public void info(@NonNull String str) {
        OneSignal.Log(OneSignal.LOG_LEVEL.INFO, str);
    }

    @Override // com.onesignal.OSLogger
    public void verbose(@NonNull String str) {
        OneSignal.Log(OneSignal.LOG_LEVEL.VERBOSE, str);
    }

    @Override // com.onesignal.OSLogger
    public void warning(@NonNull String str) {
        OneSignal.Log(OneSignal.LOG_LEVEL.WARN, str);
    }

    @Override // com.onesignal.OSLogger
    public void error(@NonNull String str, @NonNull Throwable th) {
        OneSignal.Log(OneSignal.LOG_LEVEL.ERROR, str, th);
    }
}
