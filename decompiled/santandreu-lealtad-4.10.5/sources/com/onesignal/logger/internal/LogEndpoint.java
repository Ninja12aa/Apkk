package com.onesignal.logger.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.io.IOUtils;

/* compiled from: LogEndpoint.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/onesignal/logger/internal/LogEndpoint;", "", "()V", "LOG_PATH", "", "build", "apiBaseUrl", "appId", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LogEndpoint {
    public static final LogEndpoint INSTANCE = new LogEndpoint();
    private static final String LOG_PATH = "sdk/log";

    private LogEndpoint() {
    }

    public final String build(String apiBaseUrl, String appId) {
        Intrinsics.checkNotNullParameter(apiBaseUrl, "apiBaseUrl");
        Intrinsics.checkNotNullParameter(appId, "appId");
        return StringsKt.trimEnd(apiBaseUrl, IOUtils.DIR_SEPARATOR_UNIX) + "/sdk/log?app_id=" + appId;
    }
}
