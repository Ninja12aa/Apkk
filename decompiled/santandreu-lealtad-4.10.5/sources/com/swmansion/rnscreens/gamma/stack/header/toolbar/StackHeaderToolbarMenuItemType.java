package com.swmansion.rnscreens.gamma.stack.header.toolbar;

import com.facebook.share.internal.ShareConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StackHeaderToolbarMenuItemType.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemType;", "", "<init>", "(Ljava/lang/String;I)V", ShareConstants.ACTION, "TOGGLE", "AUTOMATIC", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class StackHeaderToolbarMenuItemType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StackHeaderToolbarMenuItemType[] $VALUES;
    public static final StackHeaderToolbarMenuItemType ACTION = new StackHeaderToolbarMenuItemType(ShareConstants.ACTION, 0);
    public static final StackHeaderToolbarMenuItemType TOGGLE = new StackHeaderToolbarMenuItemType("TOGGLE", 1);
    public static final StackHeaderToolbarMenuItemType AUTOMATIC = new StackHeaderToolbarMenuItemType("AUTOMATIC", 2);

    private static final /* synthetic */ StackHeaderToolbarMenuItemType[] $values() {
        return new StackHeaderToolbarMenuItemType[]{ACTION, TOGGLE, AUTOMATIC};
    }

    public static EnumEntries<StackHeaderToolbarMenuItemType> getEntries() {
        return $ENTRIES;
    }

    private StackHeaderToolbarMenuItemType(String str, int i) {
    }

    static {
        StackHeaderToolbarMenuItemType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public static StackHeaderToolbarMenuItemType valueOf(String str) {
        return (StackHeaderToolbarMenuItemType) Enum.valueOf(StackHeaderToolbarMenuItemType.class, str);
    }

    public static StackHeaderToolbarMenuItemType[] values() {
        return (StackHeaderToolbarMenuItemType[]) $VALUES.clone();
    }
}
