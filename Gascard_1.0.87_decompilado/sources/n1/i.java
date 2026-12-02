package n1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class i {
    private static final /* synthetic */ i[] $VALUES;
    public static final i precise;
    public static final i reduced;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, n1.i] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, n1.i] */
    static {
        ?? r02 = new Enum("reduced", 0);
        reduced = r02;
        ?? r12 = new Enum("precise", 1);
        precise = r12;
        $VALUES = new i[]{r02, r12};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) $VALUES.clone();
    }
}
