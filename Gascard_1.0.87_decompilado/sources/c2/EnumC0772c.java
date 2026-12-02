package c2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: c2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0772c {
    private static final /* synthetic */ EnumC0772c[] $VALUES;
    public static final EnumC0772c FATAL_ERROR;
    public static final EnumC0772c INVALID_PAYLOAD;
    public static final EnumC0772c OK;
    public static final EnumC0772c TRANSIENT_ERROR;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, c2.c] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, c2.c] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, c2.c] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, c2.c] */
    static {
        ?? r02 = new Enum("OK", 0);
        OK = r02;
        ?? r12 = new Enum("TRANSIENT_ERROR", 1);
        TRANSIENT_ERROR = r12;
        ?? r22 = new Enum("FATAL_ERROR", 2);
        FATAL_ERROR = r22;
        ?? r32 = new Enum("INVALID_PAYLOAD", 3);
        INVALID_PAYLOAD = r32;
        $VALUES = new EnumC0772c[]{r02, r12, r22, r32};
    }

    public static EnumC0772c valueOf(String str) {
        return (EnumC0772c) Enum.valueOf(EnumC0772c.class, str);
    }

    public static EnumC0772c[] values() {
        return (EnumC0772c[]) $VALUES.clone();
    }
}
