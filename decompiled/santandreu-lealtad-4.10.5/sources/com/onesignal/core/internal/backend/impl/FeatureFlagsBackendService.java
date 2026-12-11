package com.onesignal.core.internal.backend.impl;

import com.onesignal.core.BuildConfig;
import com.onesignal.core.internal.backend.IFeatureFlagsBackendService;
import com.onesignal.core.internal.http.IHttpClient;
import com.onesignal.debug.internal.logging.Logging;
import com.onesignal.features.FeatureFlagsClient;
import com.onesignal.features.RemoteFeatureFlagsFetchOutcome;
import com.onesignal.features.RemoteFeatureFlagsUnavailableReason;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FeatureFlagsBackendService.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0096@¢\u0006\u0002\u0010\u000bJ \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/onesignal/core/internal/backend/impl/FeatureFlagsBackendService;", "Lcom/onesignal/core/internal/backend/IFeatureFlagsBackendService;", "http", "Lcom/onesignal/core/internal/http/IHttpClient;", "(Lcom/onesignal/core/internal/http/IHttpClient;)V", "client", "Lcom/onesignal/features/FeatureFlagsClient;", "fetchRemoteFeatureFlags", "Lcom/onesignal/features/RemoteFeatureFlagsFetchOutcome;", "appId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logUnavailable", "", "outcome", "sdkVersion", "Companion", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeatureFlagsBackendService implements IFeatureFlagsBackendService {
    public static final String TURBINE_FEATURES_PLATFORM_ANDROID = "android";
    private final FeatureFlagsClient client;

    /* compiled from: FeatureFlagsBackendService.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RemoteFeatureFlagsUnavailableReason.values().length];
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.INVALID_APP_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.INVALID_SDK_VERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.NON_SUCCESS_HTTP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.EMPTY_BODY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RemoteFeatureFlagsUnavailableReason.INVALID_JSON.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FeatureFlagsBackendService(IHttpClient http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.client = new FeatureFlagsClient(new FeatureFlagsHttpAdapter(http));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.onesignal.core.internal.backend.IFeatureFlagsBackendService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object fetchRemoteFeatureFlags(java.lang.String r7, kotlin.coroutines.Continuation<? super com.onesignal.features.RemoteFeatureFlagsFetchOutcome> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.onesignal.core.internal.backend.impl.FeatureFlagsBackendService$fetchRemoteFeatureFlags$1
            if (r0 == 0) goto L14
            r0 = r8
            com.onesignal.core.internal.backend.impl.FeatureFlagsBackendService$fetchRemoteFeatureFlags$1 r0 = (com.onesignal.core.internal.backend.impl.FeatureFlagsBackendService$fetchRemoteFeatureFlags$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r8 = r0.label
            int r8 = r8 - r2
            r0.label = r8
            goto L19
        L14:
            com.onesignal.core.internal.backend.impl.FeatureFlagsBackendService$fetchRemoteFeatureFlags$1 r0 = new com.onesignal.core.internal.backend.impl.FeatureFlagsBackendService$fetchRemoteFeatureFlags$1
            r0.<init>(r6, r8)
        L19:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r7 = r0.L$2
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r1 = r0.L$1
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.L$0
            com.onesignal.core.internal.backend.impl.FeatureFlagsBackendService r0 = (com.onesignal.core.internal.backend.impl.FeatureFlagsBackendService) r0
            kotlin.ResultKt.throwOnFailure(r8)
            r5 = r8
            r8 = r7
            r7 = r1
            r1 = r0
            r0 = r5
            goto L7a
        L3b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L43:
            kotlin.ResultKt.throwOnFailure(r8)
            com.onesignal.debug.LogLevel r8 = com.onesignal.debug.LogLevel.DEBUG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "FeatureFlagsBackendService.fetchRemoteFeatureFlags(appId="
            r2.<init>(r4)
            java.lang.StringBuilder r2 = r2.append(r7)
            r4 = 41
            java.lang.StringBuilder r2 = r2.append(r4)
            java.lang.String r2 = r2.toString()
            com.onesignal.debug.internal.logging.Logging.log(r8, r2)
            com.onesignal.common.OneSignalUtils r8 = com.onesignal.common.OneSignalUtils.INSTANCE
            java.lang.String r8 = r8.getSdkVersion()
            com.onesignal.features.FeatureFlagsClient r2 = r6.client
            r0.L$0 = r6
            r0.L$1 = r7
            r0.L$2 = r8
            r0.label = r3
            java.lang.String r3 = "android"
            java.lang.Object r0 = r2.fetchRemoteFeatureFlags(r7, r3, r8, r0)
            if (r0 != r1) goto L79
            return r1
        L79:
            r1 = r6
        L7a:
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome r0 = (com.onesignal.features.RemoteFeatureFlagsFetchOutcome) r0
            boolean r2 = r0.isUnavailable()
            if (r2 == 0) goto L85
            r1.logUnavailable(r0, r7, r8)
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.core.internal.backend.impl.FeatureFlagsBackendService.fetchRemoteFeatureFlags(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void logUnavailable(RemoteFeatureFlagsFetchOutcome outcome, String appId, String sdkVersion) {
        RemoteFeatureFlagsUnavailableReason reason = outcome.getReason();
        int i = reason == null ? -1 : WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
        if (i == -1) {
            Logging.warn$default("FeatureFlagsBackendService: unavailable without reason", null, 2, null);
            return;
        }
        if (i == 1) {
            Logging.warn$default("FeatureFlagsBackendService: app id not usable for Turbine path: '" + appId + '\'', null, 2, null);
            return;
        }
        if (i == 2) {
            Logging.warn$default("FeatureFlagsBackendService: sdk version not usable for Turbine path (expected 6-digit label optional -suffix, e.g. 050801 or 050801-beta): '" + sdkVersion + '\'', null, 2, null);
            return;
        }
        if (i == 3) {
            String str = "FeatureFlagsBackendService: non-success status=" + outcome.getStatusCode() + " body=" + outcome.getBodySnippet();
            if (outcome.isClientError()) {
                Logging.warn$default(str, null, 2, null);
                return;
            } else {
                Logging.debug$default(str, null, 2, null);
                return;
            }
        }
        if (i == 4) {
            Logging.warn$default("FeatureFlagsBackendService: empty body for success status=" + outcome.getStatusCode(), null, 2, null);
        } else {
            if (i != 5) {
                return;
            }
            Logging.warn$default("FeatureFlagsBackendService: response body is not valid Turbine feature-flags JSON: " + outcome.getBodySnippet(), null, 2, null);
        }
    }
}
