package D3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {
    private static final /* synthetic */ e[] $VALUES;
    public static final e DEFAULT;
    public static final e FIXED;
    public static final e SIGNED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, D3.e] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, D3.e] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, D3.e] */
    static {
        ?? r02 = new Enum("DEFAULT", 0);
        DEFAULT = r02;
        ?? r12 = new Enum("SIGNED", 1);
        SIGNED = r12;
        ?? r22 = new Enum("FIXED", 2);
        FIXED = r22;
        $VALUES = new e[]{r02, r12, r22};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) $VALUES.clone();
    }
}
