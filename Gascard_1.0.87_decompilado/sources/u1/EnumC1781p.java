package u1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1781p {
    private static final /* synthetic */ EnumC1781p[] $VALUES;
    public static final EnumC1781p NO_CONNECTIVITY;
    public static final EnumC1781p SERVER_ERROR;
    public static final EnumC1781p SUCCESS;
    public static final EnumC1781p UNKNOWN_ERROR;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u1.p] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u1.p] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, u1.p] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, u1.p] */
    static {
        ?? r02 = new Enum("SUCCESS", 0);
        SUCCESS = r02;
        ?? r12 = new Enum("SERVER_ERROR", 1);
        SERVER_ERROR = r12;
        ?? r22 = new Enum("NO_CONNECTIVITY", 2);
        NO_CONNECTIVITY = r22;
        ?? r32 = new Enum("UNKNOWN_ERROR", 3);
        UNKNOWN_ERROR = r32;
        $VALUES = new EnumC1781p[]{r02, r12, r22, r32};
    }

    public static EnumC1781p valueOf(String str) {
        return (EnumC1781p) Enum.valueOf(EnumC1781p.class, str);
    }

    public static EnumC1781p[] values() {
        return (EnumC1781p[]) $VALUES.clone();
    }
}
