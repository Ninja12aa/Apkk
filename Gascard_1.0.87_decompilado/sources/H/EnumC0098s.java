package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0098s {
    private static final /* synthetic */ EnumC0098s[] $VALUES;
    public static final EnumC0098s INACTIVE;
    public static final EnumC0098s LOCKED_FOCUSED;
    public static final EnumC0098s LOCKED_NOT_FOCUSED;
    public static final EnumC0098s PASSIVE_FOCUSED;
    public static final EnumC0098s PASSIVE_NOT_FOCUSED;
    public static final EnumC0098s SCANNING;
    public static final EnumC0098s UNKNOWN;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H.s] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, H.s] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, H.s] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, H.s] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, H.s] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, H.s] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, H.s] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        UNKNOWN = r02;
        ?? r12 = new Enum("INACTIVE", 1);
        INACTIVE = r12;
        ?? r22 = new Enum("SCANNING", 2);
        SCANNING = r22;
        ?? r32 = new Enum("PASSIVE_FOCUSED", 3);
        PASSIVE_FOCUSED = r32;
        ?? r42 = new Enum("PASSIVE_NOT_FOCUSED", 4);
        PASSIVE_NOT_FOCUSED = r42;
        ?? r52 = new Enum("LOCKED_FOCUSED", 5);
        LOCKED_FOCUSED = r52;
        ?? r6 = new Enum("LOCKED_NOT_FOCUSED", 6);
        LOCKED_NOT_FOCUSED = r6;
        $VALUES = new EnumC0098s[]{r02, r12, r22, r32, r42, r52, r6};
    }

    public static EnumC0098s valueOf(String str) {
        return (EnumC0098s) Enum.valueOf(EnumC0098s.class, str);
    }

    public static EnumC0098s[] values() {
        return (EnumC0098s[]) $VALUES.clone();
    }
}
