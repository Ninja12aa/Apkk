package com.swmansion.rnscreens.gamma.stack.header.toolbar;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: StackHeaderToolbarMenuItemShowAsAction.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\t\u001a\u00020\nH\u0000¢\u0006\u0002\b\u000bj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\f"}, d2 = {"Lcom/swmansion/rnscreens/gamma/stack/header/toolbar/StackHeaderToolbarMenuItemShowAsAction;", "", "<init>", "(Ljava/lang/String;I)V", "ALWAYS", "ALWAYS_WITH_TEXT", "IF_ROOM", "IF_ROOM_WITH_TEXT", "NEVER", "toNativeShowAsAction", "", "toNativeShowAsAction$react_native_screens_release", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class StackHeaderToolbarMenuItemShowAsAction {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ StackHeaderToolbarMenuItemShowAsAction[] $VALUES;
    public static final StackHeaderToolbarMenuItemShowAsAction ALWAYS = new StackHeaderToolbarMenuItemShowAsAction("ALWAYS", 0);
    public static final StackHeaderToolbarMenuItemShowAsAction ALWAYS_WITH_TEXT = new StackHeaderToolbarMenuItemShowAsAction("ALWAYS_WITH_TEXT", 1);
    public static final StackHeaderToolbarMenuItemShowAsAction IF_ROOM = new StackHeaderToolbarMenuItemShowAsAction("IF_ROOM", 2);
    public static final StackHeaderToolbarMenuItemShowAsAction IF_ROOM_WITH_TEXT = new StackHeaderToolbarMenuItemShowAsAction("IF_ROOM_WITH_TEXT", 3);
    public static final StackHeaderToolbarMenuItemShowAsAction NEVER = new StackHeaderToolbarMenuItemShowAsAction("NEVER", 4);

    /* compiled from: StackHeaderToolbarMenuItemShowAsAction.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StackHeaderToolbarMenuItemShowAsAction.values().length];
            try {
                iArr[StackHeaderToolbarMenuItemShowAsAction.ALWAYS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StackHeaderToolbarMenuItemShowAsAction.ALWAYS_WITH_TEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StackHeaderToolbarMenuItemShowAsAction.IF_ROOM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StackHeaderToolbarMenuItemShowAsAction.IF_ROOM_WITH_TEXT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StackHeaderToolbarMenuItemShowAsAction.NEVER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ StackHeaderToolbarMenuItemShowAsAction[] $values() {
        return new StackHeaderToolbarMenuItemShowAsAction[]{ALWAYS, ALWAYS_WITH_TEXT, IF_ROOM, IF_ROOM_WITH_TEXT, NEVER};
    }

    public static EnumEntries<StackHeaderToolbarMenuItemShowAsAction> getEntries() {
        return $ENTRIES;
    }

    private StackHeaderToolbarMenuItemShowAsAction(String str, int i) {
    }

    static {
        StackHeaderToolbarMenuItemShowAsAction[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public final int toNativeShowAsAction$react_native_screens_release() {
        int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        int i2 = 1;
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 6;
        }
        if (i != 3) {
            i2 = 5;
            if (i != 4) {
                if (i == 5) {
                    return 0;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return i2;
    }

    public static StackHeaderToolbarMenuItemShowAsAction valueOf(String str) {
        return (StackHeaderToolbarMenuItemShowAsAction) Enum.valueOf(StackHeaderToolbarMenuItemShowAsAction.class, str);
    }

    public static StackHeaderToolbarMenuItemShowAsAction[] values() {
        return (StackHeaderToolbarMenuItemShowAsAction[]) $VALUES.clone();
    }
}
