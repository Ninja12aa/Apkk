package H4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b AUTO;
    public static final b BYTE;
    public static final b NUMERIC;
    public static final b TEXT;

    /* JADX WARN: Type inference failed for: r0v0, types: [H4.b, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [H4.b, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [H4.b, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [H4.b, java.lang.Enum] */
    static {
        ?? r02 = new Enum("AUTO", 0);
        AUTO = r02;
        ?? r12 = new Enum("TEXT", 1);
        TEXT = r12;
        ?? r22 = new Enum("BYTE", 2);
        BYTE = r22;
        ?? r32 = new Enum("NUMERIC", 3);
        NUMERIC = r32;
        $VALUES = new b[]{r02, r12, r22, r32};
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
