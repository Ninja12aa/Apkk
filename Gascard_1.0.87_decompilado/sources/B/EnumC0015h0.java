package B;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0015h0 {
    private static final /* synthetic */ EnumC0015h0[] $VALUES;
    public static final EnumC0015h0 ERROR_CONVERSION;
    public static final EnumC0015h0 SUCCESS;
    public static final EnumC0015h0 UNKNOWN;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, B.h0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, B.h0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, B.h0] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        UNKNOWN = r02;
        ?? r12 = new Enum("SUCCESS", 1);
        SUCCESS = r12;
        ?? r22 = new Enum("ERROR_CONVERSION", 2);
        ERROR_CONVERSION = r22;
        $VALUES = new EnumC0015h0[]{r02, r12, r22};
    }

    public static EnumC0015h0 valueOf(String str) {
        return (EnumC0015h0) Enum.valueOf(EnumC0015h0.class, str);
    }

    public static EnumC0015h0[] values() {
        return (EnumC0015h0[]) $VALUES.clone();
    }
}
