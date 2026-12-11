package com.onesignal.debug.internal.logging.logger;

import android.content.Context;
import com.onesignal.core.BuildConfig;
import com.onesignal.debug.internal.logging.otel.android.OtelIdResolver;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoggerModuleSwitch.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/onesignal/debug/internal/logging/logger/LoggerModuleSwitch;", "", "()V", "useLoggerModule", "", "context", "Landroid/content/Context;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LoggerModuleSwitch {
    public static final LoggerModuleSwitch INSTANCE = new LoggerModuleSwitch();

    private LoggerModuleSwitch() {
    }

    public final boolean useLoggerModule(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new OtelIdResolver(context).resolveCustomLoggingEnabled();
    }
}
