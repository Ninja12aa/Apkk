package B0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l0 {
    private static final /* synthetic */ l0[] $VALUES;
    public static final l0 ADDING;
    public static final l0 NONE;
    public static final l0 REMOVING;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, B0.l0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, B0.l0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, B0.l0] */
    static {
        ?? r02 = new Enum("NONE", 0);
        NONE = r02;
        ?? r12 = new Enum("ADDING", 1);
        ADDING = r12;
        ?? r22 = new Enum("REMOVING", 2);
        REMOVING = r22;
        $VALUES = new l0[]{r02, r12, r22};
    }

    public static l0 valueOf(String str) {
        return (l0) Enum.valueOf(l0.class, str);
    }

    public static l0[] values() {
        return (l0[]) $VALUES.clone();
    }
}
