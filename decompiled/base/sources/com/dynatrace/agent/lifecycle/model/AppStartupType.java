package com.dynatrace.agent.lifecycle.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppStartupType.kt */
/* loaded from: classes.dex */
public final class AppStartupType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppStartupType[] $VALUES;
    private final String value;
    public static final AppStartupType COLD = new AppStartupType("COLD", 0, "cold");
    public static final AppStartupType WARM = new AppStartupType("WARM", 1, "warm");
    public static final AppStartupType HOT = new AppStartupType("HOT", 2, "hot");

    private static final /* synthetic */ AppStartupType[] $values() {
        return new AppStartupType[]{COLD, WARM, HOT};
    }

    private AppStartupType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        AppStartupType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public static AppStartupType valueOf(String str) {
        return (AppStartupType) Enum.valueOf(AppStartupType.class, str);
    }

    public static AppStartupType[] values() {
        return (AppStartupType[]) $VALUES.clone();
    }
}
