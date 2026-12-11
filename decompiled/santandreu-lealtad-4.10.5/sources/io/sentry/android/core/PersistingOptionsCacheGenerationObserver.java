package io.sentry.android.core;

import io.sentry.IOptionsObserver;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.cache.CacheUtils;
import io.sentry.cache.PersistingOptionsObserver;
import io.sentry.protocol.SdkVersion;
import java.util.Map;

/* loaded from: classes4.dex */
final class PersistingOptionsCacheGenerationObserver implements IOptionsObserver {
    static final String APP_LAST_UPDATE_TIME_FILENAME = "app-last-update-time.json";
    private final long lastUpdateTime;
    private final SentryOptions options;

    @Override // io.sentry.IOptionsObserver
    public void setDist(String str) {
    }

    @Override // io.sentry.IOptionsObserver
    public void setEnvironment(String str) {
    }

    @Override // io.sentry.IOptionsObserver
    public void setProguardUuid(String str) {
    }

    @Override // io.sentry.IOptionsObserver
    public void setReplayErrorSampleRate(Double d) {
    }

    @Override // io.sentry.IOptionsObserver
    public void setSdkVersion(SdkVersion sdkVersion) {
    }

    @Override // io.sentry.IOptionsObserver
    public void setTags(Map<String, String> map) {
    }

    PersistingOptionsCacheGenerationObserver(SentryOptions sentryOptions, long j) {
        this.options = sentryOptions;
        this.lastUpdateTime = j;
    }

    @Override // io.sentry.IOptionsObserver
    public void setRelease(String str) {
        CacheUtils.store(this.options, Long.toString(this.lastUpdateTime), PersistingOptionsObserver.OPTIONS_CACHE, APP_LAST_UPDATE_TIME_FILENAME);
    }

    static Long read(SentryOptions sentryOptions) {
        String str = (String) CacheUtils.read(sentryOptions, PersistingOptionsObserver.OPTIONS_CACHE, APP_LAST_UPDATE_TIME_FILENAME, String.class, null);
        if (str == null) {
            return null;
        }
        try {
            return Long.valueOf(str);
        } catch (NumberFormatException e) {
            sentryOptions.getLogger().log(SentryLevel.ERROR, e, "Failed to read options cache generation.", new Object[0]);
            return null;
        }
    }
}
