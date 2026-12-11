package com.onesignal.features;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: RemoteFeatureFlags.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J%\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/onesignal/features/RemoteFeatureFlagsResult;", "", "enabledKeys", "", "", "metadataJson", "(Ljava/util/List;Ljava/lang/String;)V", "getEnabledKeys", "()Ljava/util/List;", "getMetadataJson", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "Companion", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class RemoteFeatureFlagsResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final RemoteFeatureFlagsResult EMPTY = new RemoteFeatureFlagsResult(CollectionsKt.emptyList(), null);
    private final List<String> enabledKeys;
    private final String metadataJson;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoteFeatureFlagsResult copy$default(RemoteFeatureFlagsResult remoteFeatureFlagsResult, List list, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            list = remoteFeatureFlagsResult.enabledKeys;
        }
        if ((i & 2) != 0) {
            str = remoteFeatureFlagsResult.metadataJson;
        }
        return remoteFeatureFlagsResult.copy(list, str);
    }

    public final List<String> component1() {
        return this.enabledKeys;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMetadataJson() {
        return this.metadataJson;
    }

    public final RemoteFeatureFlagsResult copy(List<String> enabledKeys, String metadataJson) {
        Intrinsics.checkNotNullParameter(enabledKeys, "enabledKeys");
        return new RemoteFeatureFlagsResult(enabledKeys, metadataJson);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoteFeatureFlagsResult)) {
            return false;
        }
        RemoteFeatureFlagsResult remoteFeatureFlagsResult = (RemoteFeatureFlagsResult) other;
        return Intrinsics.areEqual(this.enabledKeys, remoteFeatureFlagsResult.enabledKeys) && Intrinsics.areEqual(this.metadataJson, remoteFeatureFlagsResult.metadataJson);
    }

    public int hashCode() {
        int hashCode = this.enabledKeys.hashCode() * 31;
        String str = this.metadataJson;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "RemoteFeatureFlagsResult(enabledKeys=" + this.enabledKeys + ", metadataJson=" + this.metadataJson + ')';
    }

    public RemoteFeatureFlagsResult(List<String> enabledKeys, String str) {
        Intrinsics.checkNotNullParameter(enabledKeys, "enabledKeys");
        this.enabledKeys = enabledKeys;
        this.metadataJson = str;
    }

    public final List<String> getEnabledKeys() {
        return this.enabledKeys;
    }

    public final String getMetadataJson() {
        return this.metadataJson;
    }

    /* compiled from: RemoteFeatureFlags.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/onesignal/features/RemoteFeatureFlagsResult$Companion;", "", "()V", "EMPTY", "Lcom/onesignal/features/RemoteFeatureFlagsResult;", "getEMPTY", "()Lcom/onesignal/features/RemoteFeatureFlagsResult;", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RemoteFeatureFlagsResult getEMPTY() {
            return RemoteFeatureFlagsResult.EMPTY;
        }
    }
}
