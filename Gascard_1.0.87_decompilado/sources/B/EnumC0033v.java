package B;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0033v {
    private static final /* synthetic */ EnumC0033v[] $VALUES;
    public static final EnumC0033v CLOSED;
    public static final EnumC0033v CLOSING;
    public static final EnumC0033v OPEN;
    public static final EnumC0033v OPENING;
    public static final EnumC0033v PENDING_OPEN;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, B.v] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, B.v] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, B.v] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, B.v] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, B.v] */
    static {
        ?? r02 = new Enum("PENDING_OPEN", 0);
        PENDING_OPEN = r02;
        ?? r12 = new Enum("OPENING", 1);
        OPENING = r12;
        ?? r22 = new Enum("OPEN", 2);
        OPEN = r22;
        ?? r32 = new Enum("CLOSING", 3);
        CLOSING = r32;
        ?? r42 = new Enum("CLOSED", 4);
        CLOSED = r42;
        $VALUES = new EnumC0033v[]{r02, r12, r22, r32, r42};
    }

    public static EnumC0033v valueOf(String str) {
        return (EnumC0033v) Enum.valueOf(EnumC0033v.class, str);
    }

    public static EnumC0033v[] values() {
        return (EnumC0033v[]) $VALUES.clone();
    }
}
