package f5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class t {
    private static final /* synthetic */ t[] $VALUES;
    public static final t HYBRID_ONLY;
    public static final t TEXTURE_WITH_HYBRID_FALLBACK;
    public static final t TEXTURE_WITH_VIRTUAL_FALLBACK;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, f5.t] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, f5.t] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, f5.t] */
    static {
        ?? r02 = new Enum("TEXTURE_WITH_VIRTUAL_FALLBACK", 0);
        TEXTURE_WITH_VIRTUAL_FALLBACK = r02;
        ?? r12 = new Enum("TEXTURE_WITH_HYBRID_FALLBACK", 1);
        TEXTURE_WITH_HYBRID_FALLBACK = r12;
        ?? r22 = new Enum("HYBRID_ONLY", 2);
        HYBRID_ONLY = r22;
        $VALUES = new t[]{r02, r12, r22};
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) $VALUES.clone();
    }
}
