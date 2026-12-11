package com.onesignal.features;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;

/* compiled from: FeatureFlagsClient.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0086@¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/onesignal/features/FeatureFlagsClient;", "", "http", "Lcom/onesignal/features/IFeatureFlagsHttp;", "(Lcom/onesignal/features/IFeatureFlagsHttp;)V", "fetchRemoteFeatureFlags", "Lcom/onesignal/features/RemoteFeatureFlagsFetchOutcome;", "appId", "", "platform", "sdkVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FeatureFlagsClient {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int LOG_BODY_SNIPPET_MAX_CHARS = 200;
    private final IFeatureFlagsHttp http;

    public FeatureFlagsClient(IFeatureFlagsHttp http) {
        Intrinsics.checkNotNullParameter(http, "http");
        this.http = http;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchRemoteFeatureFlags(java.lang.String r11, java.lang.String r12, java.lang.String r13, kotlin.coroutines.Continuation<? super com.onesignal.features.RemoteFeatureFlagsFetchOutcome> r14) throws java.lang.Exception {
        /*
            r10 = this;
            boolean r0 = r14 instanceof com.onesignal.features.FeatureFlagsClient$fetchRemoteFeatureFlags$1
            if (r0 == 0) goto L14
            r0 = r14
            com.onesignal.features.FeatureFlagsClient$fetchRemoteFeatureFlags$1 r0 = (com.onesignal.features.FeatureFlagsClient$fetchRemoteFeatureFlags$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r14 = r0.label
            int r14 = r14 - r2
            r0.label = r14
            goto L19
        L14:
            com.onesignal.features.FeatureFlagsClient$fetchRemoteFeatureFlags$1 r0 = new com.onesignal.features.FeatureFlagsClient$fetchRemoteFeatureFlags$1
            r0.<init>(r10, r14)
        L19:
            java.lang.Object r14 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r14)
            goto L70
        L2a:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L32:
            kotlin.ResultKt.throwOnFailure(r14)
            com.onesignal.features.TurbineSdkFeatureFlagsPath r14 = com.onesignal.features.TurbineSdkFeatureFlagsPath.INSTANCE
            boolean r14 = r14.isValidAppIdSegment(r11)
            if (r14 != 0) goto L4a
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome$Companion r4 = com.onesignal.features.RemoteFeatureFlagsFetchOutcome.INSTANCE
            com.onesignal.features.RemoteFeatureFlagsUnavailableReason r5 = com.onesignal.features.RemoteFeatureFlagsUnavailableReason.INVALID_APP_ID
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome r11 = com.onesignal.features.RemoteFeatureFlagsFetchOutcome.Companion.unavailable$default(r4, r5, r6, r7, r8, r9)
            return r11
        L4a:
            com.onesignal.features.TurbineSdkFeatureFlagsPath r14 = com.onesignal.features.TurbineSdkFeatureFlagsPath.INSTANCE
            boolean r14 = r14.isValidFeaturesSdkVersionLabel(r13)
            if (r14 != 0) goto L5f
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome$Companion r4 = com.onesignal.features.RemoteFeatureFlagsFetchOutcome.INSTANCE
            com.onesignal.features.RemoteFeatureFlagsUnavailableReason r5 = com.onesignal.features.RemoteFeatureFlagsUnavailableReason.INVALID_SDK_VERSION
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome r11 = com.onesignal.features.RemoteFeatureFlagsFetchOutcome.Companion.unavailable$default(r4, r5, r6, r7, r8, r9)
            return r11
        L5f:
            com.onesignal.features.TurbineSdkFeatureFlagsPath r14 = com.onesignal.features.TurbineSdkFeatureFlagsPath.INSTANCE
            java.lang.String r11 = r14.buildGetPath(r11, r12, r13)
            com.onesignal.features.IFeatureFlagsHttp r12 = r10.http
            r0.label = r3
            java.lang.Object r14 = r12.get(r11, r0)
            if (r14 != r1) goto L70
            return r1
        L70:
            com.onesignal.features.FeatureFlagsHttpResponse r14 = (com.onesignal.features.FeatureFlagsHttpResponse) r14
            java.lang.String r11 = r14.getBody()
            boolean r12 = r14.isSuccess()
            if (r12 != 0) goto L93
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome$Companion r12 = com.onesignal.features.RemoteFeatureFlagsFetchOutcome.INSTANCE
            com.onesignal.features.RemoteFeatureFlagsUnavailableReason r13 = com.onesignal.features.RemoteFeatureFlagsUnavailableReason.NON_SUCCESS_HTTP
            int r14 = r14.getStatusCode()
            java.lang.Integer r14 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r14)
            com.onesignal.features.FeatureFlagsClient$Companion r0 = com.onesignal.features.FeatureFlagsClient.INSTANCE
            java.lang.String r11 = r0.bodySnippet(r11)
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome r11 = r12.unavailable(r13, r14, r11)
            return r11
        L93:
            r12 = r11
            java.lang.CharSequence r12 = (java.lang.CharSequence) r12
            if (r12 == 0) goto Lc5
            boolean r12 = kotlin.text.StringsKt.isBlank(r12)
            if (r12 == 0) goto L9f
            goto Lc5
        L9f:
            com.onesignal.features.FeatureFlagsJsonParser r12 = com.onesignal.features.FeatureFlagsJsonParser.INSTANCE
            com.onesignal.features.RemoteFeatureFlagsResult r12 = r12.parseSuccessful(r11)
            if (r12 == 0) goto Lae
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome$Companion r11 = com.onesignal.features.RemoteFeatureFlagsFetchOutcome.INSTANCE
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome r11 = r11.success(r12)
            return r11
        Lae:
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome$Companion r12 = com.onesignal.features.RemoteFeatureFlagsFetchOutcome.INSTANCE
            com.onesignal.features.RemoteFeatureFlagsUnavailableReason r13 = com.onesignal.features.RemoteFeatureFlagsUnavailableReason.INVALID_JSON
            int r14 = r14.getStatusCode()
            java.lang.Integer r14 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r14)
            com.onesignal.features.FeatureFlagsClient$Companion r0 = com.onesignal.features.FeatureFlagsClient.INSTANCE
            java.lang.String r11 = r0.bodySnippet(r11)
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome r11 = r12.unavailable(r13, r14, r11)
            return r11
        Lc5:
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome$Companion r12 = com.onesignal.features.RemoteFeatureFlagsFetchOutcome.INSTANCE
            com.onesignal.features.RemoteFeatureFlagsUnavailableReason r13 = com.onesignal.features.RemoteFeatureFlagsUnavailableReason.EMPTY_BODY
            int r14 = r14.getStatusCode()
            java.lang.Integer r14 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r14)
            com.onesignal.features.FeatureFlagsClient$Companion r0 = com.onesignal.features.FeatureFlagsClient.INSTANCE
            java.lang.String r11 = r0.bodySnippet(r11)
            com.onesignal.features.RemoteFeatureFlagsFetchOutcome r11 = r12.unavailable(r13, r14, r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.features.FeatureFlagsClient.fetchRemoteFeatureFlags(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* compiled from: FeatureFlagsClient.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/onesignal/features/FeatureFlagsClient$Companion;", "", "()V", "LOG_BODY_SNIPPET_MAX_CHARS", "", "bodySnippet", "", "body", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String bodySnippet(String body) {
            String str = body;
            if (str == null || str.length() == 0) {
                return "<empty>";
            }
            String replace$default = StringsKt.replace$default(StringsKt.replace$default(body, '\n', ' ', false, 4, (Object) null), '\r', ' ', false, 4, (Object) null);
            return replace$default.length() <= 200 ? replace$default : StringsKt.take(replace$default, 200) + Typography.ellipsis;
        }
    }
}
