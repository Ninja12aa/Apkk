package com.bugsnag.android;

import android.content.Context;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.huawei.location.lite.common.log.logwrite.LogWriteConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: ConfigInternal.kt */
@kotlin.Metadata(bv = {1, 0, 3}, d1 = {"\u0000ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u001e\n\u0002\b\u0002\b\u0000\u0018\u0000 À\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002À\u0001B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0013\u0010\u0095\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u0006H\u0016J\u001e\u0010\u0095\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u00062\t\u0010\u0098\u0001\u001a\u0004\u0018\u00010\u0006H\u0016J\u001b\u0010\u0099\u0001\u001a\u00030\u0096\u00012\u000f\u0010\u009a\u0001\u001a\n\u0012\u0005\u0012\u00030\u009c\u00010\u009b\u0001H\u0016J'\u0010\u009d\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u00062\u0007\u0010\u009f\u0001\u001a\u00020\u00062\t\u0010I\u001a\u0005\u0018\u00010 \u0001H\u0016J+\u0010\u009d\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u00062\u0016\u0010I\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0007\u0012\u0005\u0018\u00010 \u00010¡\u0001H\u0016J\u0014\u0010¢\u0001\u001a\u00030\u0096\u00012\b\u0010£\u0001\u001a\u00030¤\u0001H\u0016J\u0014\u0010¥\u0001\u001a\u00030\u0096\u00012\b\u0010¦\u0001\u001a\u00030§\u0001H\u0016J\u0012\u0010¨\u0001\u001a\u00030\u0096\u00012\b\u0010©\u0001\u001a\u00030ª\u0001J\u0014\u0010«\u0001\u001a\u00030\u0096\u00012\b\u0010¬\u0001\u001a\u00030\u00ad\u0001H\u0016J\u0011\u0010®\u0001\u001a\u00030\u0096\u00012\u0007\u0010¯\u0001\u001a\u00020sJ\u0013\u0010°\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u0097\u0001\u001a\u00020\u0006H\u0016J\n\u0010±\u0001\u001a\u00030\u0096\u0001H\u0016J\u0013\u0010²\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u0006H\u0016J\u001c\u0010²\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u00062\u0007\u0010\u009f\u0001\u001a\u00020\u0006H\u0016J\u0015\u0010³\u0001\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030 \u00010¡\u0001J\"\u0010´\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0005\u0012\u00030 \u0001\u0018\u00010¡\u00012\u0007\u0010\u009e\u0001\u001a\u00020\u0006H\u0016J\u001e\u0010´\u0001\u001a\u0005\u0018\u00010 \u00012\u0007\u0010\u009e\u0001\u001a\u00020\u00062\u0007\u0010\u009f\u0001\u001a\u00020\u0006H\u0016J\n\u0010µ\u0001\u001a\u00030\u008e\u0001H\u0016J\u0014\u0010¶\u0001\u001a\u00030\u0096\u00012\b\u0010£\u0001\u001a\u00030¤\u0001H\u0016J\u0014\u0010·\u0001\u001a\u00030\u0096\u00012\b\u0010¦\u0001\u001a\u00030§\u0001H\u0016J\u0012\u0010¸\u0001\u001a\u00030\u0096\u00012\b\u0010©\u0001\u001a\u00030ª\u0001J\u0014\u0010¹\u0001\u001a\u00030\u0096\u00012\b\u0010¬\u0001\u001a\u00030\u00ad\u0001H\u0016J+\u0010º\u0001\u001a\u00030\u0096\u00012\t\u0010»\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010¼\u0001\u001a\u0004\u0018\u00010\u00062\t\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u0006H\u0016J\u001c\u0010½\u0001\u001a\u00020\u00062\u0011\u0010¾\u0001\u001a\f\u0012\u0005\u0012\u00030 \u0001\u0018\u00010¿\u0001H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u0007R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u0007R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0017\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u001a\u0010\u001a\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b\u001c\u0010\u0016R\u0010\u0010\u001d\u001a\u00020\u001e8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\t\"\u0004\b!\u0010\u0007R\u001c\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R \u0010(\u001a\b\u0012\u0004\u0012\u00020\u00060)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010.\u001a\n\u0012\u0004\u0012\u00020/\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R\u001a\u00102\u001a\u000203X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010+\"\u0004\b:\u0010-R\u001a\u0010;\u001a\u00020<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0010\u0010A\u001a\u00020B8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u001a\u0010C\u001a\u00020DX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010K\u001a\u0004\u0018\u00010J2\b\u0010I\u001a\u0004\u0018\u00010J@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010P\u001a\u00020QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001a\u0010V\u001a\u00020QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010S\"\u0004\bX\u0010UR\u001a\u0010Y\u001a\u00020QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010S\"\u0004\b[\u0010UR\u001a\u0010\\\u001a\u00020QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010S\"\u0004\b^\u0010UR\u001a\u0010_\u001a\u00020QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010S\"\u0004\ba\u0010UR\u0010\u0010b\u001a\u00020c8\u0000X\u0081\u0004¢\u0006\u0002\n\u0000R\u0011\u0010d\u001a\u00020e¢\u0006\b\n\u0000\u001a\u0004\bf\u0010gR\u001a\u0010h\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0014\"\u0004\bj\u0010\u0016R\u001c\u0010k\u001a\u0004\u0018\u00010lX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010n\"\u0004\bo\u0010pR$\u0010q\u001a\u0012\u0012\u0004\u0012\u00020s0rj\b\u0012\u0004\u0012\u00020s`tX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\bu\u0010vR \u0010w\u001a\b\u0012\u0004\u0012\u00020\u00060)X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010+\"\u0004\by\u0010-R0\u0010z\u001a\b\u0012\u0004\u0012\u00020\u00060)2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00060)8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b{\u0010+\"\u0004\b|\u0010-R\u001c\u0010}\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010\t\"\u0004\b\u007f\u0010\u0007R\u001d\u0010\u0080\u0001\u001a\u00020\u0012X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u0014\"\u0005\b\u0082\u0001\u0010\u0016R \u0010\u0083\u0001\u001a\u00030\u0084\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R$\u0010\u0089\u0001\u001a\t\u0012\u0005\u0012\u00030\u008a\u00010)X\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010+\"\u0005\b\u008c\u0001\u0010-R\u0010\u0010\u008d\u0001\u001a\u00030\u008e\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\u008f\u0001\u001a\u0004\u0018\u00010QX\u0086\u000e¢\u0006\u0015\n\u0003\u0010\u0094\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001¨\u0006Á\u0001"}, d2 = {"Lcom/bugsnag/android/ConfigInternal;", "Lcom/bugsnag/android/CallbackAware;", "Lcom/bugsnag/android/MetadataAware;", "Lcom/bugsnag/android/UserAware;", "Lcom/bugsnag/android/FeatureFlagAware;", "apiKey", "", "(Ljava/lang/String;)V", "getApiKey", "()Ljava/lang/String;", "setApiKey", "appType", "getAppType", "setAppType", "appVersion", "getAppVersion", "setAppVersion", "attemptDeliveryOnCrash", "", "getAttemptDeliveryOnCrash", "()Z", "setAttemptDeliveryOnCrash", "(Z)V", "autoDetectErrors", "getAutoDetectErrors", "setAutoDetectErrors", "autoTrackSessions", "getAutoTrackSessions", "setAutoTrackSessions", "callbackState", "Lcom/bugsnag/android/CallbackState;", "context", "getContext", "setContext", "delivery", "Lcom/bugsnag/android/Delivery;", "getDelivery", "()Lcom/bugsnag/android/Delivery;", "setDelivery", "(Lcom/bugsnag/android/Delivery;)V", "discardClasses", "", "getDiscardClasses", "()Ljava/util/Set;", "setDiscardClasses", "(Ljava/util/Set;)V", "enabledBreadcrumbTypes", "Lcom/bugsnag/android/BreadcrumbType;", "getEnabledBreadcrumbTypes", "setEnabledBreadcrumbTypes", "enabledErrorTypes", "Lcom/bugsnag/android/ErrorTypes;", "getEnabledErrorTypes", "()Lcom/bugsnag/android/ErrorTypes;", "setEnabledErrorTypes", "(Lcom/bugsnag/android/ErrorTypes;)V", "enabledReleaseStages", "getEnabledReleaseStages", "setEnabledReleaseStages", "endpoints", "Lcom/bugsnag/android/EndpointConfiguration;", "getEndpoints", "()Lcom/bugsnag/android/EndpointConfiguration;", "setEndpoints", "(Lcom/bugsnag/android/EndpointConfiguration;)V", "featureFlagState", "Lcom/bugsnag/android/FeatureFlagState;", "launchDurationMillis", "", "getLaunchDurationMillis", "()J", "setLaunchDurationMillis", "(J)V", "value", "Lcom/bugsnag/android/Logger;", "logger", "getLogger", "()Lcom/bugsnag/android/Logger;", "setLogger", "(Lcom/bugsnag/android/Logger;)V", "maxBreadcrumbs", "", "getMaxBreadcrumbs", "()I", "setMaxBreadcrumbs", "(I)V", "maxPersistedEvents", "getMaxPersistedEvents", "setMaxPersistedEvents", "maxPersistedSessions", "getMaxPersistedSessions", "setMaxPersistedSessions", "maxReportedThreads", "getMaxReportedThreads", "setMaxReportedThreads", "maxStringValueLength", "getMaxStringValueLength", "setMaxStringValueLength", "metadataState", "Lcom/bugsnag/android/MetadataState;", "notifier", "Lcom/bugsnag/android/Notifier;", "getNotifier", "()Lcom/bugsnag/android/Notifier;", "persistUser", "getPersistUser", "setPersistUser", "persistenceDirectory", "Ljava/io/File;", "getPersistenceDirectory", "()Ljava/io/File;", "setPersistenceDirectory", "(Ljava/io/File;)V", "plugins", "Ljava/util/HashSet;", "Lcom/bugsnag/android/Plugin;", "Lkotlin/collections/HashSet;", "getPlugins", "()Ljava/util/HashSet;", "projectPackages", "getProjectPackages", "setProjectPackages", "redactedKeys", "getRedactedKeys", "setRedactedKeys", "releaseStage", "getReleaseStage", "setReleaseStage", "sendLaunchCrashesSynchronously", "getSendLaunchCrashesSynchronously", "setSendLaunchCrashesSynchronously", "sendThreads", "Lcom/bugsnag/android/ThreadSendPolicy;", "getSendThreads", "()Lcom/bugsnag/android/ThreadSendPolicy;", "setSendThreads", "(Lcom/bugsnag/android/ThreadSendPolicy;)V", "telemetry", "Lcom/bugsnag/android/Telemetry;", "getTelemetry", "setTelemetry", "user", "Lcom/bugsnag/android/User;", "versionCode", "getVersionCode", "()Ljava/lang/Integer;", "setVersionCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "addFeatureFlag", "", "name", "variant", "addFeatureFlags", "featureFlags", "", "Lcom/bugsnag/android/FeatureFlag;", "addMetadata", "section", SDKConstants.PARAM_KEY, "", "", "addOnBreadcrumb", "onBreadcrumb", "Lcom/bugsnag/android/OnBreadcrumbCallback;", "addOnError", "onError", "Lcom/bugsnag/android/OnErrorCallback;", "addOnSend", "onSend", "Lcom/bugsnag/android/OnSendCallback;", "addOnSession", "onSession", "Lcom/bugsnag/android/OnSessionCallback;", "addPlugin", "plugin", "clearFeatureFlag", "clearFeatureFlags", "clearMetadata", "getConfigDifferences", "getMetadata", "getUser", "removeOnBreadcrumb", "removeOnError", "removeOnSend", "removeOnSession", "setUser", "id", "email", "toCommaSeparated", "coll", "", "Companion", "bugsnag-android-core_release"}, k = 1, mv = {1, 4, 2})
/* loaded from: classes3.dex */
public final class ConfigInternal implements CallbackAware, MetadataAware, UserAware, FeatureFlagAware {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final long DEFAULT_LAUNCH_CRASH_THRESHOLD_MS = 5000;
    private static final int DEFAULT_MAX_BREADCRUMBS = 100;
    private static final int DEFAULT_MAX_PERSISTED_EVENTS = 32;
    private static final int DEFAULT_MAX_PERSISTED_SESSIONS = 128;
    private static final int DEFAULT_MAX_REPORTED_THREADS = 200;
    private static final int DEFAULT_MAX_STRING_VALUE_LENGTH = 10000;
    private String apiKey;
    private String appType;
    private String appVersion;
    private boolean attemptDeliveryOnCrash;
    private boolean autoDetectErrors;
    private boolean autoTrackSessions;
    public final CallbackState callbackState;
    private String context;
    private Delivery delivery;
    private Set<String> discardClasses;
    private Set<? extends BreadcrumbType> enabledBreadcrumbTypes;
    private ErrorTypes enabledErrorTypes;
    private Set<String> enabledReleaseStages;
    private EndpointConfiguration endpoints;
    public final FeatureFlagState featureFlagState;
    private long launchDurationMillis;
    private Logger logger;
    private int maxBreadcrumbs;
    private int maxPersistedEvents;
    private int maxPersistedSessions;
    private int maxReportedThreads;
    private int maxStringValueLength;
    public final MetadataState metadataState;
    private final Notifier notifier;
    private boolean persistUser;
    private File persistenceDirectory;
    private final HashSet<Plugin> plugins;
    private Set<String> projectPackages;
    private String releaseStage;
    private boolean sendLaunchCrashesSynchronously;
    private ThreadSendPolicy sendThreads;
    private Set<? extends Telemetry> telemetry;
    private User user;
    private Integer versionCode;

    @JvmStatic
    public static final Configuration load(Context context) {
        return INSTANCE.load(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @JvmStatic
    public static final Configuration load(Context context, String str) {
        return INSTANCE.load(context, str);
    }

    public ConfigInternal(String apiKey) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(apiKey, "apiKey");
        this.apiKey = apiKey;
        this.user = new User(null, null, null, 7, null);
        this.callbackState = new CallbackState(null, null, null, null, 15, null);
        this.metadataState = new MetadataState(null, 1, null);
        this.featureFlagState = new FeatureFlagState(null, 1, null);
        this.versionCode = 0;
        this.sendThreads = ThreadSendPolicy.ALWAYS;
        this.launchDurationMillis = 5000L;
        this.autoTrackSessions = true;
        this.sendLaunchCrashesSynchronously = true;
        this.enabledErrorTypes = new ErrorTypes(false, false, false, false, 15, null);
        this.autoDetectErrors = true;
        this.appType = "android";
        this.logger = DebugLogger.INSTANCE;
        this.endpoints = new EndpointConfiguration(null, null, 3, null);
        this.maxBreadcrumbs = 100;
        this.maxPersistedEvents = 32;
        this.maxPersistedSessions = 128;
        this.maxReportedThreads = 200;
        this.maxStringValueLength = 10000;
        this.discardClasses = SetsKt.emptySet();
        EnumSet of = EnumSet.of(Telemetry.INTERNAL_ERRORS, Telemetry.USAGE);
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(of, "EnumSet.of(Telemetry.INT…_ERRORS, Telemetry.USAGE)");
        this.telemetry = of;
        this.projectPackages = SetsKt.emptySet();
        this.notifier = new Notifier(null, null, null, 7, null);
        this.plugins = new HashSet<>();
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final void setApiKey(String str) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.apiKey = str;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final void setAppVersion(String str) {
        this.appVersion = str;
    }

    public final Integer getVersionCode() {
        return this.versionCode;
    }

    public final void setVersionCode(Integer num) {
        this.versionCode = num;
    }

    public final String getReleaseStage() {
        return this.releaseStage;
    }

    public final void setReleaseStage(String str) {
        this.releaseStage = str;
    }

    public final ThreadSendPolicy getSendThreads() {
        return this.sendThreads;
    }

    public final void setSendThreads(ThreadSendPolicy threadSendPolicy) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(threadSendPolicy, "<set-?>");
        this.sendThreads = threadSendPolicy;
    }

    public final boolean getPersistUser() {
        return this.persistUser;
    }

    public final void setPersistUser(boolean z) {
        this.persistUser = z;
    }

    public final long getLaunchDurationMillis() {
        return this.launchDurationMillis;
    }

    public final void setLaunchDurationMillis(long j) {
        this.launchDurationMillis = j;
    }

    public final boolean getAutoTrackSessions() {
        return this.autoTrackSessions;
    }

    public final void setAutoTrackSessions(boolean z) {
        this.autoTrackSessions = z;
    }

    public final boolean getSendLaunchCrashesSynchronously() {
        return this.sendLaunchCrashesSynchronously;
    }

    public final void setSendLaunchCrashesSynchronously(boolean z) {
        this.sendLaunchCrashesSynchronously = z;
    }

    public final ErrorTypes getEnabledErrorTypes() {
        return this.enabledErrorTypes;
    }

    public final void setEnabledErrorTypes(ErrorTypes errorTypes) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(errorTypes, "<set-?>");
        this.enabledErrorTypes = errorTypes;
    }

    public final boolean getAutoDetectErrors() {
        return this.autoDetectErrors;
    }

    public final void setAutoDetectErrors(boolean z) {
        this.autoDetectErrors = z;
    }

    public final String getAppType() {
        return this.appType;
    }

    public final void setAppType(String str) {
        this.appType = str;
    }

    public final Logger getLogger() {
        return this.logger;
    }

    public final void setLogger(Logger logger) {
        if (logger == null) {
            logger = NoopLogger.INSTANCE;
        }
        this.logger = logger;
    }

    public final Delivery getDelivery() {
        return this.delivery;
    }

    public final void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }

    public final EndpointConfiguration getEndpoints() {
        return this.endpoints;
    }

    public final void setEndpoints(EndpointConfiguration endpointConfiguration) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(endpointConfiguration, "<set-?>");
        this.endpoints = endpointConfiguration;
    }

    public final int getMaxBreadcrumbs() {
        return this.maxBreadcrumbs;
    }

    public final void setMaxBreadcrumbs(int i) {
        this.maxBreadcrumbs = i;
    }

    public final int getMaxPersistedEvents() {
        return this.maxPersistedEvents;
    }

    public final void setMaxPersistedEvents(int i) {
        this.maxPersistedEvents = i;
    }

    public final int getMaxPersistedSessions() {
        return this.maxPersistedSessions;
    }

    public final void setMaxPersistedSessions(int i) {
        this.maxPersistedSessions = i;
    }

    public final int getMaxReportedThreads() {
        return this.maxReportedThreads;
    }

    public final void setMaxReportedThreads(int i) {
        this.maxReportedThreads = i;
    }

    public final int getMaxStringValueLength() {
        return this.maxStringValueLength;
    }

    public final void setMaxStringValueLength(int i) {
        this.maxStringValueLength = i;
    }

    public final String getContext() {
        return this.context;
    }

    public final void setContext(String str) {
        this.context = str;
    }

    public final Set<String> getRedactedKeys() {
        return this.metadataState.getMetadata().getRedactedKeys();
    }

    public final void setRedactedKeys(Set<String> value) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(value, "value");
        this.metadataState.getMetadata().setRedactedKeys(value);
    }

    public final Set<String> getDiscardClasses() {
        return this.discardClasses;
    }

    public final void setDiscardClasses(Set<String> set) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(set, "<set-?>");
        this.discardClasses = set;
    }

    public final Set<String> getEnabledReleaseStages() {
        return this.enabledReleaseStages;
    }

    public final void setEnabledReleaseStages(Set<String> set) {
        this.enabledReleaseStages = set;
    }

    public final Set<BreadcrumbType> getEnabledBreadcrumbTypes() {
        return this.enabledBreadcrumbTypes;
    }

    public final void setEnabledBreadcrumbTypes(Set<? extends BreadcrumbType> set) {
        this.enabledBreadcrumbTypes = set;
    }

    public final Set<Telemetry> getTelemetry() {
        return this.telemetry;
    }

    public final void setTelemetry(Set<? extends Telemetry> set) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(set, "<set-?>");
        this.telemetry = set;
    }

    public final Set<String> getProjectPackages() {
        return this.projectPackages;
    }

    public final void setProjectPackages(Set<String> set) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(set, "<set-?>");
        this.projectPackages = set;
    }

    public final File getPersistenceDirectory() {
        return this.persistenceDirectory;
    }

    public final void setPersistenceDirectory(File file) {
        this.persistenceDirectory = file;
    }

    public final boolean getAttemptDeliveryOnCrash() {
        return this.attemptDeliveryOnCrash;
    }

    public final void setAttemptDeliveryOnCrash(boolean z) {
        this.attemptDeliveryOnCrash = z;
    }

    public final Notifier getNotifier() {
        return this.notifier;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final HashSet<Plugin> getPlugins() {
        return this.plugins;
    }

    @Override // com.bugsnag.android.CallbackAware
    public void addOnError(OnErrorCallback onError) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(onError, "onError");
        this.callbackState.addOnError(onError);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void removeOnError(OnErrorCallback onError) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(onError, "onError");
        this.callbackState.removeOnError(onError);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void addOnBreadcrumb(OnBreadcrumbCallback onBreadcrumb) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(onBreadcrumb, "onBreadcrumb");
        this.callbackState.addOnBreadcrumb(onBreadcrumb);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void removeOnBreadcrumb(OnBreadcrumbCallback onBreadcrumb) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(onBreadcrumb, "onBreadcrumb");
        this.callbackState.removeOnBreadcrumb(onBreadcrumb);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void addOnSession(OnSessionCallback onSession) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(onSession, "onSession");
        this.callbackState.addOnSession(onSession);
    }

    @Override // com.bugsnag.android.CallbackAware
    public void removeOnSession(OnSessionCallback onSession) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(onSession, "onSession");
        this.callbackState.removeOnSession(onSession);
    }

    public final void addOnSend(OnSendCallback onSend) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(onSend, "onSend");
        this.callbackState.addOnSend(onSend);
    }

    public final void removeOnSend(OnSendCallback onSend) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(onSend, "onSend");
        this.callbackState.removeOnSend(onSend);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void addMetadata(String section, Map<String, ? extends Object> value) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(section, "section");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(value, "value");
        this.metadataState.addMetadata(section, value);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void addMetadata(String section, String key, Object value) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(section, "section");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(key, "key");
        this.metadataState.addMetadata(section, key, value);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void clearMetadata(String section) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(section, "section");
        this.metadataState.clearMetadata(section);
    }

    @Override // com.bugsnag.android.MetadataAware
    public void clearMetadata(String section, String key) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(section, "section");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(key, "key");
        this.metadataState.clearMetadata(section, key);
    }

    @Override // com.bugsnag.android.MetadataAware
    public Map<String, Object> getMetadata(String section) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(section, "section");
        return this.metadataState.getMetadata(section);
    }

    @Override // com.bugsnag.android.MetadataAware
    public Object getMetadata(String section, String key) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(section, "section");
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(key, "key");
        return this.metadataState.getMetadata(section, key);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String name) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(name, "name");
        this.featureFlagState.addFeatureFlag(name);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlag(String name, String variant) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(name, "name");
        this.featureFlagState.addFeatureFlag(name, variant);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void addFeatureFlags(Iterable<FeatureFlag> featureFlags) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(featureFlags, "featureFlags");
        this.featureFlagState.addFeatureFlags(featureFlags);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlag(String name) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(name, "name");
        this.featureFlagState.clearFeatureFlag(name);
    }

    @Override // com.bugsnag.android.FeatureFlagAware
    public void clearFeatureFlags() {
        this.featureFlagState.clearFeatureFlags();
    }

    @Override // com.bugsnag.android.UserAware
    /* renamed from: getUser, reason: from getter */
    public User getUserImpl() {
        return this.user;
    }

    @Override // com.bugsnag.android.UserAware
    public void setUser(String id, String email, String name) {
        this.user = new User(id, email, name);
    }

    public final void addPlugin(Plugin plugin) {
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(plugin, "plugin");
        this.plugins.add(plugin);
    }

    private final String toCommaSeparated(Collection<? extends Object> coll) {
        String joinToString$default;
        if (coll != null) {
            Collection<? extends Object> collection = coll;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            List sorted = CollectionsKt.sorted(arrayList);
            if (sorted != null && (joinToString$default = CollectionsKt.joinToString$default(sorted, LogWriteConstants.SPLIT, null, null, 0, null, null, 62, null)) != null) {
                return joinToString$default;
            }
        }
        return "";
    }

    public final Map<String, Object> getConfigDifferences() {
        Pair pair;
        ConfigInternal configInternal = new ConfigInternal("");
        Pair[] pairArr = new Pair[15];
        pairArr[0] = this.plugins.size() > 0 ? TuplesKt.to("pluginCount", Integer.valueOf(this.plugins.size())) : null;
        boolean z = this.autoDetectErrors;
        pairArr[1] = z != configInternal.autoDetectErrors ? TuplesKt.to("autoDetectErrors", Boolean.valueOf(z)) : null;
        boolean z2 = this.autoTrackSessions;
        pairArr[2] = z2 != configInternal.autoTrackSessions ? TuplesKt.to("autoTrackSessions", Boolean.valueOf(z2)) : null;
        pairArr[3] = this.discardClasses.size() > 0 ? TuplesKt.to("discardClassesCount", Integer.valueOf(this.discardClasses.size())) : null;
        pairArr[4] = !kotlin.jvm.internal.Intrinsics.areEqual(this.enabledBreadcrumbTypes, configInternal.enabledBreadcrumbTypes) ? TuplesKt.to("enabledBreadcrumbTypes", toCommaSeparated(this.enabledBreadcrumbTypes)) : null;
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.enabledErrorTypes, configInternal.enabledErrorTypes)) {
            pair = null;
        } else {
            pair = TuplesKt.to("enabledErrorTypes", toCommaSeparated(CollectionsKt.listOfNotNull((Object[]) new String[]{this.enabledErrorTypes.getAnrs() ? "anrs" : null, this.enabledErrorTypes.getNdkCrashes() ? "ndkCrashes" : null, this.enabledErrorTypes.getUnhandledExceptions() ? "unhandledExceptions" : null, this.enabledErrorTypes.getUnhandledRejections() ? "unhandledRejections" : null})));
        }
        pairArr[5] = pair;
        long j = this.launchDurationMillis;
        pairArr[6] = j != 0 ? TuplesKt.to("launchDurationMillis", Long.valueOf(j)) : null;
        pairArr[7] = !kotlin.jvm.internal.Intrinsics.areEqual(this.logger, NoopLogger.INSTANCE) ? TuplesKt.to("logger", true) : null;
        int i = this.maxBreadcrumbs;
        pairArr[8] = i != configInternal.maxBreadcrumbs ? TuplesKt.to("maxBreadcrumbs", Integer.valueOf(i)) : null;
        int i2 = this.maxPersistedEvents;
        pairArr[9] = i2 != configInternal.maxPersistedEvents ? TuplesKt.to("maxPersistedEvents", Integer.valueOf(i2)) : null;
        int i3 = this.maxPersistedSessions;
        pairArr[10] = i3 != configInternal.maxPersistedSessions ? TuplesKt.to("maxPersistedSessions", Integer.valueOf(i3)) : null;
        int i4 = this.maxReportedThreads;
        pairArr[11] = i4 != configInternal.maxReportedThreads ? TuplesKt.to("maxReportedThreads", Integer.valueOf(i4)) : null;
        pairArr[12] = this.persistenceDirectory != null ? TuplesKt.to("persistenceDirectorySet", true) : null;
        ThreadSendPolicy threadSendPolicy = this.sendThreads;
        pairArr[13] = threadSendPolicy != configInternal.sendThreads ? TuplesKt.to("sendThreads", threadSendPolicy) : null;
        boolean z3 = this.attemptDeliveryOnCrash;
        pairArr[14] = z3 != configInternal.attemptDeliveryOnCrash ? TuplesKt.to("attemptDeliveryOnCrash", Boolean.valueOf(z3)) : null;
        return MapsKt.toMap(CollectionsKt.listOfNotNull((Object[]) pairArr));
    }

    /* compiled from: ConfigInternal.kt */
    @kotlin.Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0005R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/bugsnag/android/ConfigInternal$Companion;", "", "()V", "DEFAULT_LAUNCH_CRASH_THRESHOLD_MS", "", "DEFAULT_MAX_BREADCRUMBS", "", "DEFAULT_MAX_PERSISTED_EVENTS", "DEFAULT_MAX_PERSISTED_SESSIONS", "DEFAULT_MAX_REPORTED_THREADS", "DEFAULT_MAX_STRING_VALUE_LENGTH", "load", "Lcom/bugsnag/android/Configuration;", "context", "Landroid/content/Context;", "apiKey", "", "bugsnag-android-core_release"}, k = 1, mv = {1, 4, 2})
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final Configuration load(Context context) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(context, "context");
            return load(context, null);
        }

        @JvmStatic
        protected final Configuration load(Context context, String apiKey) {
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(context, "context");
            return new ManifestConfigLoader().load(context, apiKey);
        }
    }
}
