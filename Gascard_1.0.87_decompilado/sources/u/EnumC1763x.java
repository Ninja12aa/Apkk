package u;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1763x {
    private static final /* synthetic */ EnumC1763x[] $VALUES;
    public static final EnumC1763x CLOSING;
    public static final EnumC1763x CONFIGURED;
    public static final EnumC1763x INITIALIZED;
    public static final EnumC1763x OPENED;
    public static final EnumC1763x OPENING;
    public static final EnumC1763x OPENING_WITH_ERROR;
    public static final EnumC1763x PENDING_OPEN;
    public static final EnumC1763x RELEASED;
    public static final EnumC1763x RELEASING;
    public static final EnumC1763x REOPENING;
    public static final EnumC1763x REOPENING_QUIRK;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Enum, u.x] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.lang.Enum, u.x] */
    static {
        ?? r02 = new Enum("RELEASED", 0);
        RELEASED = r02;
        ?? r12 = new Enum("RELEASING", 1);
        RELEASING = r12;
        ?? r22 = new Enum("INITIALIZED", 2);
        INITIALIZED = r22;
        ?? r32 = new Enum("PENDING_OPEN", 3);
        PENDING_OPEN = r32;
        ?? r42 = new Enum("OPENING_WITH_ERROR", 4);
        OPENING_WITH_ERROR = r42;
        ?? r52 = new Enum("CLOSING", 5);
        CLOSING = r52;
        ?? r6 = new Enum("REOPENING_QUIRK", 6);
        REOPENING_QUIRK = r6;
        ?? r7 = new Enum("REOPENING", 7);
        REOPENING = r7;
        ?? r8 = new Enum("OPENING", 8);
        OPENING = r8;
        ?? r9 = new Enum("OPENED", 9);
        OPENED = r9;
        ?? r10 = new Enum("CONFIGURED", 10);
        CONFIGURED = r10;
        $VALUES = new EnumC1763x[]{r02, r12, r22, r32, r42, r52, r6, r7, r8, r9, r10};
    }

    public static EnumC1763x valueOf(String str) {
        return (EnumC1763x) Enum.valueOf(EnumC1763x.class, str);
    }

    public static EnumC1763x[] values() {
        return (EnumC1763x[]) $VALUES.clone();
    }
}
