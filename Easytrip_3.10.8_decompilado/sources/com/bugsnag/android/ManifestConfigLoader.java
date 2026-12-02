package com.bugsnag.android;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.text.StringsKt;

/* compiled from: ManifestConfigLoader.kt */
@kotlin.Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0005¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J!\u0010\n\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0001¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0016"}, d2 = {"Lcom/bugsnag/android/ManifestConfigLoader;", "", "()V", "getStrArray", "", "", "data", "Landroid/os/Bundle;", SDKConstants.PARAM_KEY, "default", "load", "Lcom/bugsnag/android/Configuration;", "ctx", "Landroid/content/Context;", "userSuppliedApiKey", "load$bugsnag_android_core_release", "loadAppConfig", "", "config", "loadDetectionConfig", "loadEndpointsConfig", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final class ManifestConfigLoader {
    private static final String API_KEY = "com.bugsnag.android.API_KEY";
    private static final String APP_TYPE = "com.bugsnag.android.APP_TYPE";
    private static final String APP_VERSION = "com.bugsnag.android.APP_VERSION";
    private static final String ATTEMPT_DELIVERY_ON_CRASH = "com.bugsnag.android.ATTEMPT_DELIVERY_ON_CRASH";
    private static final String AUTO_DETECT_ERRORS = "com.bugsnag.android.AUTO_DETECT_ERRORS";
    private static final String AUTO_TRACK_SESSIONS = "com.bugsnag.android.AUTO_TRACK_SESSIONS";
    private static final String BUGSNAG_NS = "com.bugsnag.android";
    public static final String BUILD_UUID = "com.bugsnag.android.BUILD_UUID";
    private static final String DISCARD_CLASSES = "com.bugsnag.android.DISCARD_CLASSES";
    private static final String ENABLED_RELEASE_STAGES = "com.bugsnag.android.ENABLED_RELEASE_STAGES";
    private static final String ENDPOINT_NOTIFY = "com.bugsnag.android.ENDPOINT_NOTIFY";
    private static final String ENDPOINT_SESSIONS = "com.bugsnag.android.ENDPOINT_SESSIONS";
    private static final String LAUNCH_CRASH_THRESHOLD_MS = "com.bugsnag.android.LAUNCH_CRASH_THRESHOLD_MS";
    private static final String LAUNCH_DURATION_MILLIS = "com.bugsnag.android.LAUNCH_DURATION_MILLIS";
    private static final String MAX_BREADCRUMBS = "com.bugsnag.android.MAX_BREADCRUMBS";
    private static final String MAX_PERSISTED_EVENTS = "com.bugsnag.android.MAX_PERSISTED_EVENTS";
    private static final String MAX_PERSISTED_SESSIONS = "com.bugsnag.android.MAX_PERSISTED_SESSIONS";
    private static final String MAX_REPORTED_THREADS = "com.bugsnag.android.MAX_REPORTED_THREADS";
    private static final String PERSIST_USER = "com.bugsnag.android.PERSIST_USER";
    private static final String PROJECT_PACKAGES = "com.bugsnag.android.PROJECT_PACKAGES";
    private static final String REDACTED_KEYS = "com.bugsnag.android.REDACTED_KEYS";
    private static final String RELEASE_STAGE = "com.bugsnag.android.RELEASE_STAGE";
    private static final String SEND_LAUNCH_CRASHES_SYNCHRONOUSLY = "com.bugsnag.android.SEND_LAUNCH_CRASHES_SYNCHRONOUSLY";
    private static final String SEND_THREADS = "com.bugsnag.android.SEND_THREADS";
    private static final String VERSION_CODE = "com.bugsnag.android.VERSION_CODE";

    public final Configuration load(Context ctx, String userSuppliedApiKey) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(ctx, "ctx");
        try {
            ApplicationInfo applicationInfo = ctx.getPackageManager().getApplicationInfo(ctx.getPackageName(), 128);
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(applicationInfo, "packageManager.getApplic…ageManager.GET_META_DATA)");
            return load$bugsnag_android_core_release(applicationInfo.metaData, userSuppliedApiKey);
        } catch (Exception e) {
            throw new IllegalStateException("Bugsnag is unable to read config from manifest.", e);
        }
    }

    public final Configuration load$bugsnag_android_core_release(Bundle data, String userSuppliedApiKey) {
        if (userSuppliedApiKey == null) {
            userSuppliedApiKey = data != null ? data.getString(API_KEY) : null;
        }
        if (userSuppliedApiKey == null) {
            throw new IllegalArgumentException("No Bugsnag API key set");
        }
        Configuration configuration = new Configuration(userSuppliedApiKey);
        if (data != null) {
            loadDetectionConfig(configuration, data);
            loadEndpointsConfig(configuration, data);
            loadAppConfig(configuration, data);
            configuration.setMaxBreadcrumbs(data.getInt(MAX_BREADCRUMBS, configuration.getMaxBreadcrumbs()));
            configuration.setMaxPersistedEvents(data.getInt(MAX_PERSISTED_EVENTS, configuration.getMaxPersistedEvents()));
            configuration.setMaxPersistedSessions(data.getInt(MAX_PERSISTED_SESSIONS, configuration.getMaxPersistedSessions()));
            configuration.setMaxReportedThreads(data.getInt(MAX_REPORTED_THREADS, configuration.getMaxReportedThreads()));
            configuration.setLaunchDurationMillis(data.getInt(LAUNCH_CRASH_THRESHOLD_MS, (int) configuration.getLaunchDurationMillis()));
            configuration.setLaunchDurationMillis(data.getInt(LAUNCH_DURATION_MILLIS, (int) configuration.getLaunchDurationMillis()));
            configuration.setSendLaunchCrashesSynchronously(data.getBoolean(SEND_LAUNCH_CRASHES_SYNCHRONOUSLY, configuration.getSendLaunchCrashesSynchronously()));
            configuration.setAttemptDeliveryOnCrash(data.getBoolean(ATTEMPT_DELIVERY_ON_CRASH, configuration.isAttemptDeliveryOnCrash()));
        }
        return configuration;
    }

    private final void loadDetectionConfig(Configuration config, Bundle data) {
        config.setAutoTrackSessions(data.getBoolean(AUTO_TRACK_SESSIONS, config.getAutoTrackSessions()));
        config.setAutoDetectErrors(data.getBoolean(AUTO_DETECT_ERRORS, config.getAutoDetectErrors()));
        config.setPersistUser(data.getBoolean(PERSIST_USER, config.getPersistUser()));
        String string = data.getString(SEND_THREADS);
        if (string != null) {
            config.setSendThreads(ThreadSendPolicy.INSTANCE.fromString(string));
        }
    }

    private final void loadEndpointsConfig(Configuration config, Bundle data) {
        if (data.containsKey(ENDPOINT_NOTIFY)) {
            String endpoint = data.getString(ENDPOINT_NOTIFY, config.getEndpoints().getNotify());
            String sessionEndpoint = data.getString(ENDPOINT_SESSIONS, config.getEndpoints().getSessions());
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(endpoint, "endpoint");
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(sessionEndpoint, "sessionEndpoint");
            config.setEndpoints(new EndpointConfiguration(endpoint, sessionEndpoint));
        }
    }

    private final void loadAppConfig(Configuration config, Bundle data) {
        config.setReleaseStage(data.getString(RELEASE_STAGE, config.getReleaseStage()));
        config.setAppVersion(data.getString(APP_VERSION, config.getAppVersion()));
        config.setAppType(data.getString(APP_TYPE, config.getAppType()));
        if (data.containsKey(VERSION_CODE)) {
            config.setVersionCode(Integer.valueOf(data.getInt(VERSION_CODE)));
        }
        if (data.containsKey(ENABLED_RELEASE_STAGES)) {
            config.setEnabledReleaseStages(getStrArray(data, ENABLED_RELEASE_STAGES, config.getEnabledReleaseStages()));
        }
        Set<String> strArray = getStrArray(data, DISCARD_CLASSES, config.getDiscardClasses());
        if (strArray == null) {
            strArray = SetsKt.emptySet();
        }
        config.setDiscardClasses(strArray);
        Set<String> strArray2 = getStrArray(data, PROJECT_PACKAGES, SetsKt.emptySet());
        if (strArray2 == null) {
            strArray2 = SetsKt.emptySet();
        }
        config.setProjectPackages(strArray2);
        Set<String> strArray3 = getStrArray(data, REDACTED_KEYS, config.getRedactedKeys());
        if (strArray3 == null) {
            strArray3 = SetsKt.emptySet();
        }
        config.setRedactedKeys(strArray3);
    }

    private final Set<String> getStrArray(Bundle data, String key, Set<String> r9) {
        String string = data.getString(key);
        List split$default = string != null ? StringsKt.split$default((CharSequence) string, new String[]{LogWriteConstants.SPLIT}, false, 0, 6, (Object) null) : null;
        return split$default == null ? r9 : CollectionsKt.toSet(split$default);
    }
}
