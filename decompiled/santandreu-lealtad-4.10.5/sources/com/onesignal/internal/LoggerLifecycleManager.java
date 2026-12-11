package com.onesignal.internal;

import android.content.Context;
import com.facebook.react.modules.appstate.AppStateModule;
import com.onesignal.common.modeling.ISingletonModelStoreChangeHandler;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.common.modeling.ModelChangedArgs;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.config.ConfigModel;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.features.IFeatureManager;
import com.onesignal.debug.LogLevel;
import com.onesignal.debug.internal.crash.OtelSdkSupport;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.debug.internal.logging.logger.android.AndroidLogAnrDetector;
import com.onesignal.debug.internal.logging.logger.android.AndroidLogCrashHandler;
import com.onesignal.debug.internal.logging.logger.android.AndroidLogger;
import com.onesignal.debug.internal.logging.logger.android.FileLogStore;
import com.onesignal.debug.internal.logging.logger.android.LoggerPlatformFactoryKt;
import com.onesignal.debug.internal.logging.logger.android.OneSignalLogHttpSender;
import com.onesignal.internal.OtelConfigAction;
import com.onesignal.logger.ILogAnrDetector;
import com.onesignal.logger.ILogCrashHandler;
import com.onesignal.logger.ILogTelemetryRemote;
import com.onesignal.logger.ILoggerPlatformProvider;
import com.onesignal.logger.LoggerFactory;
import io.sentry.SentryEvent;
import io.sentry.protocol.SentryStackFrame;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LoggerLifecycleManager.kt */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\u0018\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000fH\u0002J\b\u0010(\u001a\u00020$H\u0002J\u0010\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+H\u0002J\b\u0010,\u001a\u00020$H\u0016J\u0018\u0010-\u001a\u00020$2\u0006\u0010.\u001a\u00020\u00022\u0006\u0010/\u001a\u000200H\u0016J\u0018\u00101\u001a\u00020$2\u0006\u00102\u001a\u0002032\u0006\u0010/\u001a\u000200H\u0016J\b\u00104\u001a\u00020\u000fH\u0002J\b\u00105\u001a\u00020$H\u0002J\b\u00106\u001a\u00020$H\u0002J\u0010\u00107\u001a\u00020$2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u00108\u001a\u00020$2\u0006\u00109\u001a\u00020:H\u0016J\u0010\u0010;\u001a\u00020$2\u0006\u0010<\u001a\u00020+H\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0015\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lcom/onesignal/internal/LoggerLifecycleManager;", "Lcom/onesignal/common/modeling/ISingletonModelStoreChangeHandler;", "Lcom/onesignal/core/internal/config/ConfigModel;", "Lcom/onesignal/internal/IObservabilityLifecycleManager;", "context", "Landroid/content/Context;", "featureManagerProvider", "Lkotlin/Function0;", "Lcom/onesignal/core/internal/features/IFeatureManager;", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "anrDetector", "Lcom/onesignal/logger/ILogAnrDetector;", "crashHandler", "Lcom/onesignal/logger/ILogCrashHandler;", "currentConfig", "Lcom/onesignal/internal/OtelConfig;", "fileStore", "Lcom/onesignal/debug/internal/logging/logger/android/FileLogStore;", "getFileStore", "()Lcom/onesignal/debug/internal/logging/logger/android/FileLogStore;", "fileStore$delegate", "Lkotlin/Lazy;", "httpSender", "Lcom/onesignal/debug/internal/logging/logger/android/OneSignalLogHttpSender;", SentryStackFrame.JsonKeys.LOCK, "", SentryEvent.JsonKeys.LOGGER, "Lcom/onesignal/debug/internal/logging/logger/android/AndroidLogger;", "platformProvider", "Lcom/onesignal/logger/ILoggerPlatformProvider;", "getPlatformProvider", "()Lcom/onesignal/logger/ILoggerPlatformProvider;", "platformProvider$delegate", "remoteTelemetry", "Lcom/onesignal/logger/ILogTelemetryRemote;", "applyAction", "", "action", "Lcom/onesignal/internal/OtelConfigAction;", "newConfig", "disableFeatures", "enableFeatures", "logLevel", "Lcom/onesignal/debug/LogLevel;", "initializeFromCachedConfig", "onModelReplaced", "model", "tag", "", "onModelUpdated", "args", "Lcom/onesignal/common/modeling/ModelChangedArgs;", "readCurrentCachedConfig", "startAnrDetector", "startCrashHandler", "startLogging", "subscribeToConfigStore", "configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "updateLogLevel", "newLevel", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class LoggerLifecycleManager implements ISingletonModelStoreChangeHandler<ConfigModel>, IObservabilityLifecycleManager {
    private ILogAnrDetector anrDetector;
    private final Context context;
    private ILogCrashHandler crashHandler;
    private OtelConfig currentConfig;
    private final Function0<IFeatureManager> featureManagerProvider;

    /* renamed from: fileStore$delegate, reason: from kotlin metadata */
    private final Lazy fileStore;
    private final OneSignalLogHttpSender httpSender;
    private final Object lock;
    private final AndroidLogger logger;

    /* renamed from: platformProvider$delegate, reason: from kotlin metadata */
    private final Lazy platformProvider;
    private ILogTelemetryRemote remoteTelemetry;

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelUpdated(ModelChangedArgs args, String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LoggerLifecycleManager(Context context, Function0<? extends IFeatureManager> featureManagerProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureManagerProvider, "featureManagerProvider");
        this.context = context;
        this.featureManagerProvider = featureManagerProvider;
        this.lock = new Object();
        this.platformProvider = LazyKt.lazy(new Function0<ILoggerPlatformProvider>() { // from class: com.onesignal.internal.LoggerLifecycleManager$platformProvider$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ILoggerPlatformProvider invoke() {
                Context context2;
                Function0 function0;
                context2 = LoggerLifecycleManager.this.context;
                function0 = LoggerLifecycleManager.this.featureManagerProvider;
                return LoggerPlatformFactoryKt.createAndroidLoggerPlatformProvider(context2, function0);
            }
        });
        AndroidLogger androidLogger = new AndroidLogger();
        this.logger = androidLogger;
        this.httpSender = new OneSignalLogHttpSender(androidLogger, new Function0<Boolean>() { // from class: com.onesignal.internal.LoggerLifecycleManager$httpSender$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                ILoggerPlatformProvider platformProvider;
                platformProvider = LoggerLifecycleManager.this.getPlatformProvider();
                return Boolean.valueOf(platformProvider.isExporterLoggingEnabled());
            }
        });
        this.fileStore = LazyKt.lazy(new Function0<FileLogStore>() { // from class: com.onesignal.internal.LoggerLifecycleManager$fileStore$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final FileLogStore invoke() {
                ILoggerPlatformProvider platformProvider;
                platformProvider = LoggerLifecycleManager.this.getPlatformProvider();
                return new FileLogStore(platformProvider.getCrashStoragePath());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ILoggerPlatformProvider getPlatformProvider() {
        return (ILoggerPlatformProvider) this.platformProvider.getValue();
    }

    private final FileLogStore getFileStore() {
        return (FileLogStore) this.fileStore.getValue();
    }

    @Override // com.onesignal.internal.IObservabilityLifecycleManager
    public void initializeFromCachedConfig() {
        if (!OtelSdkSupport.INSTANCE.isSupported()) {
            Logging.info$default("OneSignal: Device SDK < 26, logger module not supported — skipping", null, 2, null);
            return;
        }
        try {
            OtelConfig readCurrentCachedConfig = readCurrentCachedConfig();
            synchronized (this.lock) {
                applyAction(OtelConfigEvaluator.INSTANCE.evaluate(this.currentConfig, readCurrentCachedConfig), readCurrentCachedConfig);
                Unit unit = Unit.INSTANCE;
            }
        } catch (Throwable th) {
            Logging.warn("OneSignal: Failed to initialize logger module from cached config: " + th.getMessage(), th);
        }
    }

    @Override // com.onesignal.internal.IObservabilityLifecycleManager
    public void subscribeToConfigStore(ConfigModelStore configModelStore) {
        Intrinsics.checkNotNullParameter(configModelStore, "configModelStore");
        configModelStore.subscribe((ISingletonModelStoreChangeHandler) this);
    }

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelReplaced(ConfigModel model, String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(tag, ModelChangeTags.HYDRATE) && OtelSdkSupport.INSTANCE.isSupported()) {
            try {
                OtelConfig otelConfig = new OtelConfig(model.getRemoteLoggingParams().isEnabled(), model.getRemoteLoggingParams().getLogLevel());
                synchronized (this.lock) {
                    applyAction(OtelConfigEvaluator.INSTANCE.evaluate(this.currentConfig, otelConfig), otelConfig);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                Logging.warn("OneSignal: Failed to refresh logger module from remote config: " + th.getMessage(), th);
            }
        }
    }

    private final OtelConfig readCurrentCachedConfig() {
        return new OtelConfig(getPlatformProvider().isRemoteLoggingEnabled(), LogLevel.INSTANCE.fromString(getPlatformProvider().getRemoteLogLevel()));
    }

    private final void applyAction(OtelConfigAction action, OtelConfig newConfig) {
        if (action instanceof OtelConfigAction.Enable) {
            LogLevel logLevel = newConfig.getLogLevel();
            if (logLevel == null) {
                logLevel = LogLevel.ERROR;
            }
            enableFeatures(logLevel);
        } else if (action instanceof OtelConfigAction.Disable) {
            disableFeatures();
        } else if (action instanceof OtelConfigAction.UpdateLogLevel) {
            updateLogLevel(((OtelConfigAction.UpdateLogLevel) action).getNewLevel());
        } else if (action instanceof OtelConfigAction.NoChange) {
            Logging.debug$default("OneSignal: logger config unchanged", null, 2, null);
        }
        this.currentConfig = newConfig;
    }

    private final void enableFeatures(LogLevel logLevel) {
        Logging.info$default("OneSignal: Enabling logger module features at level " + logLevel, null, 2, null);
        try {
            startCrashHandler();
        } catch (Throwable th) {
            Logging.warn("OneSignal: Failed to start logger crash handler: " + th.getMessage(), th);
        }
        try {
            startAnrDetector();
        } catch (Throwable th2) {
            Logging.warn("OneSignal: Failed to start logger ANR detector: " + th2.getMessage(), th2);
        }
        try {
            startLogging(logLevel);
        } catch (Throwable th3) {
            Logging.warn("OneSignal: Failed to start logger logging: " + th3.getMessage(), th3);
        }
    }

    private final void disableFeatures() {
        Logging.info$default("OneSignal: Disabling logger module features", null, 2, null);
        try {
            ILogAnrDetector iLogAnrDetector = this.anrDetector;
            if (iLogAnrDetector != null) {
                iLogAnrDetector.stop();
            }
            this.anrDetector = null;
        } catch (Throwable th) {
            Logging.warn("OneSignal: Error stopping logger ANR detector: " + th.getMessage(), th);
        }
        try {
            ILogCrashHandler iLogCrashHandler = this.crashHandler;
            if (iLogCrashHandler != null) {
                iLogCrashHandler.unregister();
            }
            this.crashHandler = null;
        } catch (Throwable th2) {
            Logging.warn("OneSignal: Error unregistering logger crash handler: " + th2.getMessage(), th2);
        }
        try {
            Logging.INSTANCE.setLoggerTelemetry(null, new Function1<LogLevel, Boolean>() { // from class: com.onesignal.internal.LoggerLifecycleManager$disableFeatures$1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(LogLevel it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return false;
                }
            });
            ILogTelemetryRemote iLogTelemetryRemote = this.remoteTelemetry;
            if (iLogTelemetryRemote != null) {
                iLogTelemetryRemote.shutdown();
            }
            this.remoteTelemetry = null;
        } catch (Throwable th3) {
            Logging.warn("OneSignal: Error disabling logger logging: " + th3.getMessage(), th3);
        }
    }

    private final void updateLogLevel(LogLevel newLevel) {
        Logging.info$default("OneSignal: Updating logger module log level to " + newLevel, null, 2, null);
        try {
            startLogging(newLevel);
        } catch (Throwable th) {
            Logging.warn("OneSignal: Failed to update logger log level: " + th.getMessage(), th);
        }
    }

    private final void startCrashHandler() {
        if (this.crashHandler != null) {
            return;
        }
        AndroidLogCrashHandler androidLogCrashHandler = new AndroidLogCrashHandler(LoggerFactory.INSTANCE.createCrashReporter(LoggerFactory.INSTANCE.createCrashLocalTelemetry(getPlatformProvider(), getFileStore()), this.logger), this.logger);
        androidLogCrashHandler.initialize();
        this.crashHandler = androidLogCrashHandler;
        Logging.info$default("OneSignal: logger crash handler initialized — logs at: " + getPlatformProvider().getCrashStoragePath(), null, 2, null);
    }

    private final void startAnrDetector() {
        if (this.anrDetector != null) {
            return;
        }
        AndroidLogAnrDetector androidLogAnrDetector = new AndroidLogAnrDetector(LoggerFactory.INSTANCE.createCrashReporter(LoggerFactory.INSTANCE.createCrashLocalTelemetry(getPlatformProvider(), getFileStore()), this.logger), this.logger, 5000L, 2000L, 10000L, new Function0<Boolean>() { // from class: com.onesignal.internal.LoggerLifecycleManager$startAnrDetector$detector$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                ILoggerPlatformProvider platformProvider;
                platformProvider = LoggerLifecycleManager.this.getPlatformProvider();
                return Boolean.valueOf(!Intrinsics.areEqual(platformProvider.getAppState(), AppStateModule.APP_STATE_BACKGROUND));
            }
        });
        androidLogAnrDetector.start();
        this.anrDetector = androidLogAnrDetector;
        Logging.info$default("OneSignal: logger ANR detector started", null, 2, null);
    }

    private final void startLogging(final LogLevel logLevel) {
        ILogTelemetryRemote iLogTelemetryRemote = this.remoteTelemetry;
        if (iLogTelemetryRemote != null) {
            iLogTelemetryRemote.shutdown();
        }
        ILogTelemetryRemote createRemoteTelemetry = LoggerFactory.INSTANCE.createRemoteTelemetry(getPlatformProvider(), this.httpSender);
        this.remoteTelemetry = createRemoteTelemetry;
        Logging.INSTANCE.setLoggerTelemetry(createRemoteTelemetry, new Function1<LogLevel, Boolean>() { // from class: com.onesignal.internal.LoggerLifecycleManager$startLogging$shouldSend$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Boolean invoke(LogLevel level) {
                Intrinsics.checkNotNullParameter(level, "level");
                return Boolean.valueOf(LogLevel.this != LogLevel.NONE && level.compareTo(LogLevel.this) <= 0);
            }
        });
        Logging.info$default("OneSignal: logger module logging active at level " + logLevel, null, 2, null);
    }
}
