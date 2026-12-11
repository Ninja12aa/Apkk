package com.swmansion.rnscreens.gamma.tabs.container;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TabsNavigationState.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/container/TabsNavigationStateRejectionReason;", "", "<init>", "(Ljava/lang/String;I)V", "STALE", "REPEATED", InAppPurchaseConstants.METHOD_TO_STRING, "", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class TabsNavigationStateRejectionReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TabsNavigationStateRejectionReason[] $VALUES;
    public static final TabsNavigationStateRejectionReason STALE = new TabsNavigationStateRejectionReason("STALE", 0);
    public static final TabsNavigationStateRejectionReason REPEATED = new TabsNavigationStateRejectionReason("REPEATED", 1);

    /* compiled from: TabsNavigationState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TabsNavigationStateRejectionReason.values().length];
            try {
                iArr[TabsNavigationStateRejectionReason.STALE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TabsNavigationStateRejectionReason.REPEATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ TabsNavigationStateRejectionReason[] $values() {
        return new TabsNavigationStateRejectionReason[]{STALE, REPEATED};
    }

    public static EnumEntries<TabsNavigationStateRejectionReason> getEntries() {
        return $ENTRIES;
    }

    private TabsNavigationStateRejectionReason(String str, int i) {
    }

    static {
        TabsNavigationStateRejectionReason[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i == 1) {
            return "stale";
        }
        if (i != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return "repeated";
    }

    public static TabsNavigationStateRejectionReason valueOf(String str) {
        return (TabsNavigationStateRejectionReason) Enum.valueOf(TabsNavigationStateRejectionReason.class, str);
    }

    public static TabsNavigationStateRejectionReason[] values() {
        return (TabsNavigationStateRejectionReason[]) $VALUES.clone();
    }
}
