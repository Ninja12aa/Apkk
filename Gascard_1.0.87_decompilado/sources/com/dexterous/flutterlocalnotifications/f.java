package com.dexterous.flutterlocalnotifications;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f None;
    public static final f RequestingExactAlarmsPermission;
    public static final f RequestingFullScreenIntentPermission;
    public static final f RequestingNotificationPermission;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, com.dexterous.flutterlocalnotifications.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, com.dexterous.flutterlocalnotifications.f] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, com.dexterous.flutterlocalnotifications.f] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, com.dexterous.flutterlocalnotifications.f] */
    static {
        ?? r02 = new Enum("None", 0);
        None = r02;
        ?? r12 = new Enum("RequestingNotificationPermission", 1);
        RequestingNotificationPermission = r12;
        ?? r22 = new Enum("RequestingExactAlarmsPermission", 2);
        RequestingExactAlarmsPermission = r22;
        ?? r32 = new Enum("RequestingFullScreenIntentPermission", 3);
        RequestingFullScreenIntentPermission = r32;
        $VALUES = new f[]{r02, r12, r22, r32};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
