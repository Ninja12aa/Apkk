package F4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d FNC_1;
    public static final d ONE_DIGIT;
    public static final d TWO_DIGITS;
    public static final d UNCODABLE;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, F4.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, F4.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, F4.d] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, F4.d] */
    static {
        ?? r02 = new Enum("UNCODABLE", 0);
        UNCODABLE = r02;
        ?? r12 = new Enum("ONE_DIGIT", 1);
        ONE_DIGIT = r12;
        ?? r22 = new Enum("TWO_DIGITS", 2);
        TWO_DIGITS = r22;
        ?? r32 = new Enum("FNC_1", 3);
        FNC_1 = r32;
        $VALUES = new d[]{r02, r12, r22, r32};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
