package u;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i0 {
    private static final /* synthetic */ i0[] $VALUES;
    public static final i0 WITHOUT_FEATURE_COMBO;
    public static final i0 WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT;
    public static final i0 WITH_FEATURE_COMBO;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u.i0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u.i0] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, u.i0] */
    static {
        ?? r02 = new Enum("WITHOUT_FEATURE_COMBO", 0);
        WITHOUT_FEATURE_COMBO = r02;
        ?? r12 = new Enum("WITH_FEATURE_COMBO", 1);
        WITH_FEATURE_COMBO = r12;
        ?? r22 = new Enum("WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT", 2);
        WITHOUT_FEATURE_COMBO_FIRST_AND_THEN_WITH_IT = r22;
        $VALUES = new i0[]{r02, r12, r22};
    }

    public static i0 valueOf(String str) {
        return (i0) Enum.valueOf(i0.class, str);
    }

    public static i0[] values() {
        return (i0[]) $VALUES.clone();
    }
}
