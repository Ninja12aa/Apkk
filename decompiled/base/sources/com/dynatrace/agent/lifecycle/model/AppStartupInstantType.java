package com.dynatrace.agent.lifecycle.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppStartupInstant.kt */
/* loaded from: classes.dex */
public final class AppStartupInstantType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppStartupInstantType[] $VALUES;
    private final String value;
    public static final AppStartupInstantType APPLICATION_CREATE_START = new AppStartupInstantType("APPLICATION_CREATE_START", 0, "android.application.on_create.start_time");
    public static final AppStartupInstantType APPLICATION_CREATE_END = new AppStartupInstantType("APPLICATION_CREATE_END", 1, "android.application.on_create.end_time");
    public static final AppStartupInstantType ACTIVITY_CREATE_START = new AppStartupInstantType("ACTIVITY_CREATE_START", 2, "android.activity.on_create.start_time");
    public static final AppStartupInstantType ACTIVITY_CREATE_END = new AppStartupInstantType("ACTIVITY_CREATE_END", 3, "android.activity.on_create.end_time");
    public static final AppStartupInstantType ACTIVITY_START_START = new AppStartupInstantType("ACTIVITY_START_START", 4, "android.activity.on_start.start_time");
    public static final AppStartupInstantType ACTIVITY_START_END = new AppStartupInstantType("ACTIVITY_START_END", 5, "android.activity.on_start.end_time");
    public static final AppStartupInstantType ACTIVITY_RESUME_START = new AppStartupInstantType("ACTIVITY_RESUME_START", 6, "android.activity.on_resume.start_time");
    public static final AppStartupInstantType ACTIVITY_RESUME_END = new AppStartupInstantType("ACTIVITY_RESUME_END", 7, "android.activity.on_resume.end_time");

    private static final /* synthetic */ AppStartupInstantType[] $values() {
        return new AppStartupInstantType[]{APPLICATION_CREATE_START, APPLICATION_CREATE_END, ACTIVITY_CREATE_START, ACTIVITY_CREATE_END, ACTIVITY_START_START, ACTIVITY_START_END, ACTIVITY_RESUME_START, ACTIVITY_RESUME_END};
    }

    private AppStartupInstantType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        AppStartupInstantType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }

    public static AppStartupInstantType valueOf(String str) {
        return (AppStartupInstantType) Enum.valueOf(AppStartupInstantType.class, str);
    }

    public static AppStartupInstantType[] values() {
        return (AppStartupInstantType[]) $VALUES.clone();
    }
}
