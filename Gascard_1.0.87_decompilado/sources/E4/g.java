package E4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {
    private static final /* synthetic */ g[] $VALUES;
    public static final g FORCE_NONE;
    public static final g FORCE_RECTANGLE;
    public static final g FORCE_SQUARE;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, E4.g] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, E4.g] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, E4.g] */
    static {
        ?? r02 = new Enum("FORCE_NONE", 0);
        FORCE_NONE = r02;
        ?? r12 = new Enum("FORCE_SQUARE", 1);
        FORCE_SQUARE = r12;
        ?? r22 = new Enum("FORCE_RECTANGLE", 2);
        FORCE_RECTANGLE = r22;
        $VALUES = new g[]{r02, r12, r22};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
