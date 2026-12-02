package io.flutter.plugin.editing;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class k {
    private static final /* synthetic */ k[] $VALUES;
    public static final k FRAMEWORK_CLIENT;
    public static final k NO_TARGET;
    public static final k PHYSICAL_DISPLAY_PLATFORM_VIEW;
    public static final k VIRTUAL_DISPLAY_PLATFORM_VIEW;

    /* JADX WARN: Type inference failed for: r0v0, types: [io.flutter.plugin.editing.k, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [io.flutter.plugin.editing.k, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [io.flutter.plugin.editing.k, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.flutter.plugin.editing.k, java.lang.Enum] */
    static {
        ?? r02 = new Enum("NO_TARGET", 0);
        NO_TARGET = r02;
        ?? r12 = new Enum("FRAMEWORK_CLIENT", 1);
        FRAMEWORK_CLIENT = r12;
        ?? r22 = new Enum("VIRTUAL_DISPLAY_PLATFORM_VIEW", 2);
        VIRTUAL_DISPLAY_PLATFORM_VIEW = r22;
        ?? r32 = new Enum("PHYSICAL_DISPLAY_PLATFORM_VIEW", 3);
        PHYSICAL_DISPLAY_PLATFORM_VIEW = r32;
        $VALUES = new k[]{r02, r12, r22, r32};
    }

    public static k valueOf(String str) {
        return (k) Enum.valueOf(k.class, str);
    }

    public static k[] values() {
        return (k[]) $VALUES.clone();
    }
}
