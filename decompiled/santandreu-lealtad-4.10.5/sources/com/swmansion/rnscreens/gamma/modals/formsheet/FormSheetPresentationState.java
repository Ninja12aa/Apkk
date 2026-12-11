package com.swmansion.rnscreens.gamma.modals.formsheet;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: FormSheetPresentationState.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/swmansion/rnscreens/gamma/modals/formsheet/FormSheetPresentationState;", "", "<init>", "(Ljava/lang/String;I)V", "DISMISSED", "DISMISSING", "PRESENTED", "PRESENTING", "react-native-screens_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FormSheetPresentationState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FormSheetPresentationState[] $VALUES;
    public static final FormSheetPresentationState DISMISSED = new FormSheetPresentationState("DISMISSED", 0);
    public static final FormSheetPresentationState DISMISSING = new FormSheetPresentationState("DISMISSING", 1);
    public static final FormSheetPresentationState PRESENTED = new FormSheetPresentationState("PRESENTED", 2);
    public static final FormSheetPresentationState PRESENTING = new FormSheetPresentationState("PRESENTING", 3);

    private static final /* synthetic */ FormSheetPresentationState[] $values() {
        return new FormSheetPresentationState[]{DISMISSED, DISMISSING, PRESENTED, PRESENTING};
    }

    public static EnumEntries<FormSheetPresentationState> getEntries() {
        return $ENTRIES;
    }

    private FormSheetPresentationState(String str, int i) {
    }

    static {
        FormSheetPresentationState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public static FormSheetPresentationState valueOf(String str) {
        return (FormSheetPresentationState) Enum.valueOf(FormSheetPresentationState.class, str);
    }

    public static FormSheetPresentationState[] values() {
        return (FormSheetPresentationState[]) $VALUES.clone();
    }
}
