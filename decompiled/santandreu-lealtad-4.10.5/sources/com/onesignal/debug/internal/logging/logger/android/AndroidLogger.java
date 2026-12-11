package com.onesignal.debug.internal.logging.logger.android;

import com.onesignal.core.BuildConfig;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.logger.ILogger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AndroidLogger.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\n"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/android/AndroidLogger;", "Lcom/onesignal/logger/ILogger;", "()V", "debug", "", "message", "", "error", "info", "warn", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AndroidLogger implements ILogger {
    @Override // com.onesignal.logger.ILogger
    public void error(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Logging.error$default(message, null, 2, null);
    }

    @Override // com.onesignal.logger.ILogger
    public void warn(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Logging.warn$default(message, null, 2, null);
    }

    @Override // com.onesignal.logger.ILogger
    public void info(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Logging.info$default(message, null, 2, null);
    }

    @Override // com.onesignal.logger.ILogger
    public void debug(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Logging.debug$default(message, null, 2, null);
    }
}
