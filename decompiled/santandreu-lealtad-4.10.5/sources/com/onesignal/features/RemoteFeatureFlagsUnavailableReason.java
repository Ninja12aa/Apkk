package com.onesignal.features;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RemoteFeatureFlags.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/onesignal/features/RemoteFeatureFlagsUnavailableReason;", "", "(Ljava/lang/String;I)V", "INVALID_APP_ID", "INVALID_SDK_VERSION", "NON_SUCCESS_HTTP", "EMPTY_BODY", "INVALID_JSON", "kmp_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RemoteFeatureFlagsUnavailableReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RemoteFeatureFlagsUnavailableReason[] $VALUES;
    public static final RemoteFeatureFlagsUnavailableReason INVALID_APP_ID = new RemoteFeatureFlagsUnavailableReason("INVALID_APP_ID", 0);
    public static final RemoteFeatureFlagsUnavailableReason INVALID_SDK_VERSION = new RemoteFeatureFlagsUnavailableReason("INVALID_SDK_VERSION", 1);
    public static final RemoteFeatureFlagsUnavailableReason NON_SUCCESS_HTTP = new RemoteFeatureFlagsUnavailableReason("NON_SUCCESS_HTTP", 2);
    public static final RemoteFeatureFlagsUnavailableReason EMPTY_BODY = new RemoteFeatureFlagsUnavailableReason("EMPTY_BODY", 3);
    public static final RemoteFeatureFlagsUnavailableReason INVALID_JSON = new RemoteFeatureFlagsUnavailableReason("INVALID_JSON", 4);

    private static final /* synthetic */ RemoteFeatureFlagsUnavailableReason[] $values() {
        return new RemoteFeatureFlagsUnavailableReason[]{INVALID_APP_ID, INVALID_SDK_VERSION, NON_SUCCESS_HTTP, EMPTY_BODY, INVALID_JSON};
    }

    public static EnumEntries<RemoteFeatureFlagsUnavailableReason> getEntries() {
        return $ENTRIES;
    }

    public static RemoteFeatureFlagsUnavailableReason valueOf(String str) {
        return (RemoteFeatureFlagsUnavailableReason) Enum.valueOf(RemoteFeatureFlagsUnavailableReason.class, str);
    }

    public static RemoteFeatureFlagsUnavailableReason[] values() {
        return (RemoteFeatureFlagsUnavailableReason[]) $VALUES.clone();
    }

    private RemoteFeatureFlagsUnavailableReason(String str, int i) {
    }

    static {
        RemoteFeatureFlagsUnavailableReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
