package com.onesignal.debug.internal.logging.logger.android;

import android.content.Context;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.features.IFeatureManager;
import com.onesignal.debug.internal.logging.otel.android.OtelPlatformProviderKt;
import com.onesignal.logger.ILoggerPlatformProvider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoggerPlatformFactory.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0000¨\u0006\u0007"}, d2 = {"createAndroidLoggerPlatformProvider", "Lcom/onesignal/logger/ILoggerPlatformProvider;", "context", "Landroid/content/Context;", "featureManagerProvider", "Lkotlin/Function0;", "Lcom/onesignal/core/internal/features/IFeatureManager;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LoggerPlatformFactoryKt {
    public static final ILoggerPlatformProvider createAndroidLoggerPlatformProvider(Context context, Function0<? extends IFeatureManager> featureManagerProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureManagerProvider, "featureManagerProvider");
        return new LoggerPlatformProviderAdapter(OtelPlatformProviderKt.createAndroidOtelPlatformProvider(context, featureManagerProvider));
    }
}
