package V4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O {
    private static final /* synthetic */ O[] $VALUES;
    public static final O opaque;
    public static final O transparent;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, V4.O] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, V4.O] */
    static {
        ?? r02 = new Enum("opaque", 0);
        opaque = r02;
        ?? r12 = new Enum("transparent", 1);
        transparent = r12;
        $VALUES = new O[]{r02, r12};
    }

    public static O valueOf(String str) {
        return (O) Enum.valueOf(O.class, str);
    }

    public static O[] values() {
        return (O[]) $VALUES.clone();
    }
}
