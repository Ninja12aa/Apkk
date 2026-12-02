package Y1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class d {
    private static final /* synthetic */ d[] $VALUES;
    public static final d DEFAULT;
    public static final d HIGHEST;
    public static final d VERY_LOW;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, Y1.d] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, Y1.d] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, Y1.d] */
    static {
        ?? r02 = new Enum("DEFAULT", 0);
        DEFAULT = r02;
        ?? r12 = new Enum("VERY_LOW", 1);
        VERY_LOW = r12;
        ?? r22 = new Enum("HIGHEST", 2);
        HIGHEST = r22;
        $VALUES = new d[]{r02, r12, r22};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) $VALUES.clone();
    }
}
