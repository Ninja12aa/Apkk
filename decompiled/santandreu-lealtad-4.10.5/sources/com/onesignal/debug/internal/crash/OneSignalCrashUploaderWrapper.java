package com.onesignal.debug.internal.crash;

import android.content.Context;
import com.google.firebase.messaging.Constants;
import com.onesignal.common.threading.OneSignalDispatchers;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.core.internal.features.IFeatureManager;
import com.onesignal.core.internal.startup.IStartableService;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.debug.internal.logging.logger.android.AndroidLogger;
import com.onesignal.debug.internal.logging.logger.android.CrashDirCleanupKt;
import com.onesignal.debug.internal.logging.logger.android.CrashDirEntry;
import com.onesignal.debug.internal.logging.logger.android.FileLogStore;
import com.onesignal.debug.internal.logging.logger.android.LoggerPlatformFactoryKt;
import com.onesignal.debug.internal.logging.logger.android.OneSignalLogHttpSender;
import com.onesignal.debug.internal.logging.otel.android.AndroidOtelLogger;
import com.onesignal.debug.internal.logging.otel.android.OtelPlatformProviderKt;
import com.onesignal.logger.ILoggerPlatformProvider;
import com.onesignal.logger.LoggerFactory;
import com.onesignal.logger.crash.LogCrashUploader;
import com.onesignal.otel.OtelFactory;
import com.onesignal.otel.crash.OtelCrashUploader;
import java.io.File;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OneSignalCrashUploaderWrapper.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0019"}, d2 = {"Lcom/onesignal/debug/internal/crash/OneSignalCrashUploaderWrapper;", "Lcom/onesignal/core/internal/startup/IStartableService;", "applicationService", "Lcom/onesignal/core/internal/application/IApplicationService;", "featureManager", "Lcom/onesignal/core/internal/features/IFeatureManager;", "(Lcom/onesignal/core/internal/application/IApplicationService;Lcom/onesignal/core/internal/features/IFeatureManager;)V", "loggerUploader", "Lcom/onesignal/logger/crash/LogCrashUploader;", "getLoggerUploader", "()Lcom/onesignal/logger/crash/LogCrashUploader;", "loggerUploader$delegate", "Lkotlin/Lazy;", "otelUploader", "Lcom/onesignal/otel/crash/OtelCrashUploader;", "getOtelUploader", "()Lcom/onesignal/otel/crash/OtelCrashUploader;", "otelUploader$delegate", "crashStoragePath", "", "logCrashDirInventory", "", Constants.ScionAnalytics.PARAM_LABEL, "start", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class OneSignalCrashUploaderWrapper implements IStartableService {
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int MAX_INVENTORY_SAMPLE = 20;
    private final IApplicationService applicationService;
    private final IFeatureManager featureManager;

    /* renamed from: loggerUploader$delegate, reason: from kotlin metadata */
    private final Lazy loggerUploader;

    /* renamed from: otelUploader$delegate, reason: from kotlin metadata */
    private final Lazy otelUploader;

    public OneSignalCrashUploaderWrapper(IApplicationService applicationService, IFeatureManager featureManager) {
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        Intrinsics.checkNotNullParameter(featureManager, "featureManager");
        this.applicationService = applicationService;
        this.featureManager = featureManager;
        this.otelUploader = LazyKt.lazy(new Function0<OtelCrashUploader>() { // from class: com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper$otelUploader$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final OtelCrashUploader invoke() {
                IApplicationService iApplicationService;
                iApplicationService = OneSignalCrashUploaderWrapper.this.applicationService;
                Context appContext = iApplicationService.getAppContext();
                final OneSignalCrashUploaderWrapper oneSignalCrashUploaderWrapper = OneSignalCrashUploaderWrapper.this;
                return OtelFactory.INSTANCE.createCrashUploader(OtelPlatformProviderKt.createAndroidOtelPlatformProvider(appContext, new Function0<IFeatureManager>() { // from class: com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper$otelUploader$2$platformProvider$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final IFeatureManager invoke() {
                        IFeatureManager iFeatureManager;
                        iFeatureManager = OneSignalCrashUploaderWrapper.this.featureManager;
                        return iFeatureManager;
                    }
                }), new AndroidOtelLogger());
            }
        });
        this.loggerUploader = LazyKt.lazy(new Function0<LogCrashUploader>() { // from class: com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper$loggerUploader$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final LogCrashUploader invoke() {
                IApplicationService iApplicationService;
                iApplicationService = OneSignalCrashUploaderWrapper.this.applicationService;
                Context appContext = iApplicationService.getAppContext();
                final OneSignalCrashUploaderWrapper oneSignalCrashUploaderWrapper = OneSignalCrashUploaderWrapper.this;
                final ILoggerPlatformProvider createAndroidLoggerPlatformProvider = LoggerPlatformFactoryKt.createAndroidLoggerPlatformProvider(appContext, new Function0<IFeatureManager>() { // from class: com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper$loggerUploader$2$platformProvider$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final IFeatureManager invoke() {
                        IFeatureManager iFeatureManager;
                        iFeatureManager = OneSignalCrashUploaderWrapper.this.featureManager;
                        return iFeatureManager;
                    }
                });
                AndroidLogger androidLogger = new AndroidLogger();
                return LoggerFactory.INSTANCE.createCrashUploader(createAndroidLoggerPlatformProvider, LoggerFactory.INSTANCE.createRemoteTelemetry(createAndroidLoggerPlatformProvider, new OneSignalLogHttpSender(androidLogger, new Function0<Boolean>() { // from class: com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper$loggerUploader$2$httpSender$1
                    {
                        super(0);
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function0
                    public final Boolean invoke() {
                        return Boolean.valueOf(ILoggerPlatformProvider.this.isExporterLoggingEnabled());
                    }
                })), new FileLogStore(createAndroidLoggerPlatformProvider.getCrashStoragePath()), androidLogger);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OtelCrashUploader getOtelUploader() {
        return (OtelCrashUploader) this.otelUploader.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LogCrashUploader getLoggerUploader() {
        return (LogCrashUploader) this.loggerUploader.getValue();
    }

    @Override // com.onesignal.core.internal.startup.IStartableService
    public void start() {
        if (OtelSdkSupport.INSTANCE.isSupported()) {
            OneSignalDispatchers.INSTANCE.launchOnIO(new OneSignalCrashUploaderWrapper$start$1(this, null));
        }
    }

    private final String crashStoragePath() {
        return OtelPlatformProviderKt.createAndroidOtelPlatformProvider(this.applicationService.getAppContext(), new Function0<IFeatureManager>() { // from class: com.onesignal.debug.internal.crash.OneSignalCrashUploaderWrapper$crashStoragePath$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final IFeatureManager invoke() {
                IFeatureManager iFeatureManager;
                iFeatureManager = OneSignalCrashUploaderWrapper.this.featureManager;
                return iFeatureManager;
            }
        }).getCrashStoragePath();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logCrashDirInventory(String label) {
        ArrayList arrayList;
        try {
            String crashStoragePath = crashStoragePath();
            long currentTimeMillis = System.currentTimeMillis();
            File[] listFiles = new File(crashStoragePath).listFiles();
            if (listFiles != null) {
                ArrayList arrayList2 = new ArrayList();
                for (File file : listFiles) {
                    if (file.isFile()) {
                        arrayList2.add(file);
                    }
                }
                ArrayList<File> arrayList3 = arrayList2;
                ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                for (File file2 : arrayList3) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    arrayList4.add(new CrashDirEntry(name, file2.lastModified(), file2.length()));
                }
                arrayList = arrayList4;
            } else {
                arrayList = null;
            }
            if (arrayList == null) {
                arrayList = CollectionsKt.emptyList();
            }
            Logging.info$default(CrashDirCleanupKt.formatCrashDirInventory$default(label, crashStoragePath, arrayList, currentTimeMillis, 20, null, 32, null), null, 2, null);
        } catch (Throwable th) {
            Logging.warn("OneSignal: Crash storage inventory failed: " + th.getMessage(), th);
        }
    }

    /* compiled from: OneSignalCrashUploaderWrapper.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/onesignal/debug/internal/crash/OneSignalCrashUploaderWrapper$Companion;", "", "()V", "MAX_INVENTORY_SAMPLE", "", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
