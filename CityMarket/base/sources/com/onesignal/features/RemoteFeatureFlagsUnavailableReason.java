package com.onesignal.features;

import org.jetbrains.annotations.NotNull;
import p092fd.a;
import p092fd.b;
import p174kotlin.Metadata;

/* JADX INFO: compiled from: RemoteFeatureFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/onesignal/features/RemoteFeatureFlagsUnavailableReason;", "", "(Ljava/lang/String;I)V", "INVALID_APP_ID", "INVALID_SDK_VERSION", "NON_SUCCESS_HTTP", "EMPTY_BODY", "INVALID_JSON", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum RemoteFeatureFlagsUnavailableReason {
    INVALID_APP_ID,
    INVALID_SDK_VERSION,
    NON_SUCCESS_HTTP,
    EMPTY_BODY,
    INVALID_JSON;

    private static final /* synthetic */ a $ENTRIES = b.a(values());

    @NotNull
    public static a<RemoteFeatureFlagsUnavailableReason> getEntries() {
        return $ENTRIES;
    }
}
