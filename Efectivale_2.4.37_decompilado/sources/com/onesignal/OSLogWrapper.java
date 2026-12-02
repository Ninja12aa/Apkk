package com.onesignal;

import androidx.annotation.NonNull;
import com.onesignal.OneSignal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
