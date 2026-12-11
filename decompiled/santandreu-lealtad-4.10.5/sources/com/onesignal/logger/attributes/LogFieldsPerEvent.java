package com.onesignal.logger.attributes;

import com.onesignal.logger.ILoggerPlatformProvider;
import com.onesignal.logger.internal.Platform_androidKt;
import io.sentry.SpanDataConvention;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogFields.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/onesignal/logger/attributes/LogFieldsPerEvent;", "", "platformProvider", "Lcom/onesignal/logger/ILoggerPlatformProvider;", "(Lcom/onesignal/logger/ILoggerPlatformProvider;)V", "getAttributes", "", "", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LogFieldsPerEvent {
    private final ILoggerPlatformProvider platformProvider;

    public LogFieldsPerEvent(ILoggerPlatformProvider platformProvider) {
        Intrinsics.checkNotNullParameter(platformProvider, "platformProvider");
        this.platformProvider = platformProvider;
    }

    public final Map<String, String> getAttributes() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("log.record.uid", Platform_androidKt.randomUuidString());
        LogFieldsKt.putIfValueNotNull(LogFieldsKt.putIfValueNotNull(LogFieldsKt.putIfValueNotNull(linkedHashMap, "ossdk.app_id", this.platformProvider.getAppId()), "ossdk.onesignal_id", this.platformProvider.getOnesignalId()), "ossdk.push_subscription_id", this.platformProvider.getPushSubscriptionId());
        linkedHashMap.put("app.state", this.platformProvider.getAppState());
        linkedHashMap.put("process.uptime", String.valueOf(this.platformProvider.getProcessUptime()));
        linkedHashMap.put(SpanDataConvention.THREAD_NAME, this.platformProvider.getCurrentThreadName());
        List<String> enabledFeatureFlags = this.platformProvider.getEnabledFeatureFlags();
        if (!enabledFeatureFlags.isEmpty()) {
            linkedHashMap.put("ossdk.feature_flags", CollectionsKt.joinToString$default(CollectionsKt.sorted(enabledFeatureFlags), ",", null, null, 0, null, null, 62, null));
        }
        return MapsKt.toMap(linkedHashMap);
    }
}
