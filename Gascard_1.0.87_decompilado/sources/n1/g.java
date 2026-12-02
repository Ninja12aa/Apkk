package n1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class g {
    private static final /* synthetic */ g[] $VALUES;
    public static final g best;
    public static final g bestForNavigation;
    public static final g high;
    public static final g low;
    public static final g lowest;
    public static final g medium;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, n1.g] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, n1.g] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, n1.g] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, n1.g] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, n1.g] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, n1.g] */
    static {
        ?? r02 = new Enum("lowest", 0);
        lowest = r02;
        ?? r12 = new Enum("low", 1);
        low = r12;
        ?? r22 = new Enum("medium", 2);
        medium = r22;
        ?? r32 = new Enum("high", 3);
        high = r32;
        ?? r42 = new Enum("best", 4);
        best = r42;
        ?? r52 = new Enum("bestForNavigation", 5);
        bestForNavigation = r52;
        $VALUES = new g[]{r02, r12, r22, r32, r42, r52};
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }
}
