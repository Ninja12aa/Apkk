package com.onesignal.features;

import io.sentry.clientreport.DiscardedEvent;
import io.sentry.protocol.FeatureFlag;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RemoteFeatureFlags.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B7\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Lcom/onesignal/features/RemoteFeatureFlagsFetchOutcome;", "", "isSuccess", "", FeatureFlag.JsonKeys.RESULT, "Lcom/onesignal/features/RemoteFeatureFlagsResult;", DiscardedEvent.JsonKeys.REASON, "Lcom/onesignal/features/RemoteFeatureFlagsUnavailableReason;", "statusCode", "", "bodySnippet", "", "(ZLcom/onesignal/features/RemoteFeatureFlagsResult;Lcom/onesignal/features/RemoteFeatureFlagsUnavailableReason;Ljava/lang/Integer;Ljava/lang/String;)V", "getBodySnippet", "()Ljava/lang/String;", "isClientError", "()Z", "isUnavailable", "getReason", "()Lcom/onesignal/features/RemoteFeatureFlagsUnavailableReason;", "getResult", "()Lcom/onesignal/features/RemoteFeatureFlagsResult;", "getStatusCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "Companion", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RemoteFeatureFlagsFetchOutcome {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String bodySnippet;
    private final boolean isSuccess;
    private final RemoteFeatureFlagsUnavailableReason reason;
    private final RemoteFeatureFlagsResult result;
    private final Integer statusCode;

    public /* synthetic */ RemoteFeatureFlagsFetchOutcome(boolean z, RemoteFeatureFlagsResult remoteFeatureFlagsResult, RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason, Integer num, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, remoteFeatureFlagsResult, remoteFeatureFlagsUnavailableReason, num, str);
    }

    private RemoteFeatureFlagsFetchOutcome(boolean z, RemoteFeatureFlagsResult remoteFeatureFlagsResult, RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason, Integer num, String str) {
        this.isSuccess = z;
        this.result = remoteFeatureFlagsResult;
        this.reason = remoteFeatureFlagsUnavailableReason;
        this.statusCode = num;
        this.bodySnippet = str;
    }

    /* renamed from: isSuccess, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    public final RemoteFeatureFlagsResult getResult() {
        return this.result;
    }

    public final RemoteFeatureFlagsUnavailableReason getReason() {
        return this.reason;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getBodySnippet() {
        return this.bodySnippet;
    }

    public final boolean isUnavailable() {
        return !this.isSuccess;
    }

    public final boolean isClientError() {
        Integer num = this.statusCode;
        if (num != null) {
            return IFeatureFlagsHttpKt.isHttpClientErrorStatus(num.intValue());
        }
        return false;
    }

    /* compiled from: RemoteFeatureFlags.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J+\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/onesignal/features/RemoteFeatureFlagsFetchOutcome$Companion;", "", "()V", "success", "Lcom/onesignal/features/RemoteFeatureFlagsFetchOutcome;", FeatureFlag.JsonKeys.RESULT, "Lcom/onesignal/features/RemoteFeatureFlagsResult;", "unavailable", DiscardedEvent.JsonKeys.REASON, "Lcom/onesignal/features/RemoteFeatureFlagsUnavailableReason;", "statusCode", "", "bodySnippet", "", "(Lcom/onesignal/features/RemoteFeatureFlagsUnavailableReason;Ljava/lang/Integer;Ljava/lang/String;)Lcom/onesignal/features/RemoteFeatureFlagsFetchOutcome;", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RemoteFeatureFlagsFetchOutcome success(RemoteFeatureFlagsResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new RemoteFeatureFlagsFetchOutcome(true, result, null, null, null, null);
        }

        public static /* synthetic */ RemoteFeatureFlagsFetchOutcome unavailable$default(Companion companion, RemoteFeatureFlagsUnavailableReason remoteFeatureFlagsUnavailableReason, Integer num, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                num = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.unavailable(remoteFeatureFlagsUnavailableReason, num, str);
        }

        public final RemoteFeatureFlagsFetchOutcome unavailable(RemoteFeatureFlagsUnavailableReason reason, Integer statusCode, String bodySnippet) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new RemoteFeatureFlagsFetchOutcome(false, null, reason, statusCode, bodySnippet, null);
        }
    }
}
