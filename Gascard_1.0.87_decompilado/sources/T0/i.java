package T0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {
    private static final /* synthetic */ i[] $VALUES;
    public static final i LOG;
    public static final i QUIET;
    public static final i STRICT;

    /* JADX WARN: Type inference failed for: r0v0, types: [T0.i, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T0.i, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T0.i, java.lang.Enum] */
    static {
        ?? r02 = new Enum("STRICT", 0);
        STRICT = r02;
        ?? r12 = new Enum("LOG", 1);
        LOG = r12;
        ?? r22 = new Enum("QUIET", 2);
        QUIET = r22;
        $VALUES = new i[]{r02, r12, r22};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
