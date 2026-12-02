package w1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l {
    private static final /* synthetic */ l[] $VALUES;
    public static final l ARRAY;
    public static final l BOOL;
    public static final k Companion;
    public static final l INT;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, w1.l] */
    /* JADX WARN: Type inference failed for: r0v2, types: [w1.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, w1.l] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, w1.l] */
    static {
        ?? r02 = new Enum("ARRAY", 0);
        ARRAY = r02;
        ?? r12 = new Enum("BOOL", 1);
        BOOL = r12;
        ?? r22 = new Enum("INT", 2);
        INT = r22;
        $VALUES = new l[]{r02, r12, r22};
        Companion = new Object();
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) $VALUES.clone();
    }
}
