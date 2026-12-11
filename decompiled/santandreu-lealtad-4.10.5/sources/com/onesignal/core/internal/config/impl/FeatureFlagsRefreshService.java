package com.onesignal.core.internal.config.impl;

import com.onesignal.common.modeling.ISingletonModelStoreChangeHandler;
import com.onesignal.common.modeling.ModelChangeTags;
import com.onesignal.common.modeling.ModelChangedArgs;
import com.onesignal.common.threading.OneSignalDispatchers;
import com.onesignal.common.threading.ThreadUtilsKt;
import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.application.IApplicationLifecycleHandler;
import com.onesignal.core.internal.application.IApplicationService;
import com.onesignal.core.internal.backend.IFeatureFlagsBackendService;
import com.onesignal.core.internal.config.ConfigModel;
import com.onesignal.core.internal.config.ConfigModelStore;
import com.onesignal.core.internal.startup.IStartableService;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* compiled from: FeatureFlagsRefreshService.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 &2\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001&B\u001d\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0016\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u000fH\u0082@¢\u0006\u0002\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016J\u0018\u0010 \u001a\u00020\u00172\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u000fH\u0016J\b\u0010#\u001a\u00020\u0017H\u0016J\b\u0010$\u001a\u00020\u0017H\u0002J\b\u0010%\u001a\u00020\u0017H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lcom/onesignal/core/internal/config/impl/FeatureFlagsRefreshService;", "Lcom/onesignal/core/internal/startup/IStartableService;", "Lcom/onesignal/core/internal/application/IApplicationLifecycleHandler;", "Lcom/onesignal/common/modeling/ISingletonModelStoreChangeHandler;", "Lcom/onesignal/core/internal/config/ConfigModel;", "applicationService", "Lcom/onesignal/core/internal/application/IApplicationService;", "configModelStore", "Lcom/onesignal/core/internal/config/ConfigModelStore;", "featureFlagsBackend", "Lcom/onesignal/core/internal/backend/IFeatureFlagsBackendService;", "(Lcom/onesignal/core/internal/application/IApplicationService;Lcom/onesignal/core/internal/config/ConfigModelStore;Lcom/onesignal/core/internal/backend/IFeatureFlagsBackendService;)V", "pollJob", "Lkotlinx/coroutines/Job;", "pollingAppId", "", "refreshIntervalMs", "", "getRefreshIntervalMs$com_onesignal_core", "()J", "setRefreshIntervalMs$com_onesignal_core", "(J)V", "fetchAndApply", "", "appId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onFocus", "firedOnSubscribe", "", "onModelReplaced", "model", "tag", "onModelUpdated", "args", "Lcom/onesignal/common/modeling/ModelChangedArgs;", "onUnfocused", "restartForegroundPolling", "start", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeatureFlagsRefreshService implements IStartableService, IApplicationLifecycleHandler, ISingletonModelStoreChangeHandler<ConfigModel> {
    private static final long DEFAULT_REFRESH_INTERVAL_MS = 480000;
    private final IApplicationService applicationService;
    private final ConfigModelStore configModelStore;
    private final IFeatureFlagsBackendService featureFlagsBackend;
    private Job pollJob;
    private String pollingAppId;
    private long refreshIntervalMs;

    public FeatureFlagsRefreshService(IApplicationService applicationService, ConfigModelStore configModelStore, IFeatureFlagsBackendService featureFlagsBackend) {
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        Intrinsics.checkNotNullParameter(configModelStore, "configModelStore");
        Intrinsics.checkNotNullParameter(featureFlagsBackend, "featureFlagsBackend");
        this.applicationService = applicationService;
        this.configModelStore = configModelStore;
        this.featureFlagsBackend = featureFlagsBackend;
        this.refreshIntervalMs = DEFAULT_REFRESH_INTERVAL_MS;
    }

    /* renamed from: getRefreshIntervalMs$com_onesignal_core, reason: from getter */
    public final long getRefreshIntervalMs() {
        return this.refreshIntervalMs;
    }

    public final void setRefreshIntervalMs$com_onesignal_core(long j) {
        this.refreshIntervalMs = j;
    }

    @Override // com.onesignal.core.internal.startup.IStartableService
    public void start() {
        this.applicationService.addApplicationLifecycleHandler(this);
        this.configModelStore.subscribe((ISingletonModelStoreChangeHandler) this);
    }

    @Override // com.onesignal.core.internal.application.IApplicationLifecycleHandler
    public void onFocus(boolean firedOnSubscribe) {
        ThreadUtilsKt.runOnSerialIO(new Function0<Unit>() { // from class: com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$onFocus$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FeatureFlagsRefreshService.this.restartForegroundPolling();
            }
        });
    }

    @Override // com.onesignal.core.internal.application.IApplicationLifecycleHandler
    public void onUnfocused() {
        ThreadUtilsKt.runOnSerialIO(new Function0<Unit>() { // from class: com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$onUnfocused$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Job job;
                FeatureFlagsRefreshService featureFlagsRefreshService = FeatureFlagsRefreshService.this;
                synchronized (featureFlagsRefreshService) {
                    job = featureFlagsRefreshService.pollJob;
                    if (job != null) {
                        Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                    }
                    featureFlagsRefreshService.pollJob = null;
                    featureFlagsRefreshService.pollingAppId = null;
                    Unit unit = Unit.INSTANCE;
                }
            }
        });
    }

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelUpdated(ModelChangedArgs args, String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(args.getProperty(), "appId") && this.applicationService.isInForeground()) {
            restartForegroundPolling();
        }
    }

    @Override // com.onesignal.common.modeling.ISingletonModelStoreChangeHandler
    public void onModelReplaced(ConfigModel model, String tag) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if ((Intrinsics.areEqual(tag, ModelChangeTags.HYDRATE) || Intrinsics.areEqual(tag, ModelChangeTags.NORMAL)) && model.getAppId().length() > 0 && this.applicationService.isInForeground()) {
            restartForegroundPolling();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void restartForegroundPolling() {
        synchronized (this) {
            String appId = this.configModelStore.getModel().getAppId();
            if (appId.length() == 0) {
                Job job = this.pollJob;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
                this.pollJob = null;
                this.pollingAppId = null;
                return;
            }
            if (Intrinsics.areEqual(this.pollingAppId, appId)) {
                return;
            }
            Job job2 = this.pollJob;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
            this.pollingAppId = appId;
            this.pollJob = OneSignalDispatchers.INSTANCE.launchOnIO(new FeatureFlagsRefreshService$restartForegroundPolling$1$1(this, null));
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchAndApply(java.lang.String r11, kotlin.coroutines.Continuation<? super kotlin.Unit> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$fetchAndApply$1
            if (r0 == 0) goto L14
            r0 = r12
            com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$fetchAndApply$1 r0 = (com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$fetchAndApply$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$fetchAndApply$1 r0 = new com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$fetchAndApply$1
            r0.<init>(r10, r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r11 = r0.L$0
            com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService r11 = (com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L47
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            kotlin.ResultKt.throwOnFailure(r12)
            com.onesignal.core.internal.backend.IFeatureFlagsBackendService r12 = r10.featureFlagsBackend
            r0.L$0 = r10
            r0.label = r3
            java.lang.Object r12 = r12.fetchRemoteFeatureFlags(r11, r0)
            if (r12 != r1) goto L46
            return r1
        L46:
            r11 = r10
        L47:
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome r12 = (com.onesignal.features.RemoteFeatureFlagsFetchOutcome) r12
            boolean r0 = r12.getIsSuccess()
            if (r0 != 0) goto L52
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L52:
            com.onesignal.features.RemoteFeatureFlagsResult r12 = r12.getResult()
            if (r12 != 0) goto L5b
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L5b:
            com.onesignal.core.internal.config.ConfigModelStore r11 = r11.configModelStore
            com.onesignal.common.modeling.Model r11 = r11.getModel()
            com.onesignal.core.internal.config.ConfigModel r11 = (com.onesignal.core.internal.config.ConfigModel) r11
            java.lang.String r2 = r12.getMetadataJson()
            java.util.List r0 = r11.getSdkRemoteFeatureFlags()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Set r0 = kotlin.collections.CollectionsKt.toSet(r0)
            java.util.List r1 = r12.getEnabledKeys()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Set r1 = kotlin.collections.CollectionsKt.toSet(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8e
            java.lang.String r0 = r11.getSdkRemoteFeatureFlagMetadata()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L8e
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        L8e:
            r0 = r11
            com.onesignal.common.modeling.Model r0 = (com.onesignal.common.modeling.Model) r0
            java.util.List r5 = r12.getEnabledKeys()
            r8 = 8
            r9 = 0
            java.lang.String r4 = "sdkRemoteFeatureFlags"
            java.lang.String r3 = "REMOTE_FEATURE_FLAGS"
            r7 = 0
            r6 = r3
            r3 = r0
            com.onesignal.common.modeling.Model.setListProperty$default(r3, r4, r5, r6, r7, r8, r9)
            r3 = r6
            r5 = 8
            r6 = 0
            java.lang.String r1 = "sdkRemoteFeatureFlagMetadata"
            r4 = 0
            com.onesignal.common.modeling.Model.setOptStringProperty$default(r0, r1, r2, r3, r4, r5, r6)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService.fetchAndApply(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
