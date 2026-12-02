package V4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class K {
    private static final /* synthetic */ K[] $VALUES;
    public static final K image;
    public static final K surface;
    public static final K texture;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, V4.K] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, V4.K] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, V4.K] */
    static {
        ?? r02 = new Enum("surface", 0);
        surface = r02;
        ?? r12 = new Enum("texture", 1);
        texture = r12;
        ?? r22 = new Enum("image", 2);
        image = r22;
        $VALUES = new K[]{r02, r12, r22};
    }

    public static K valueOf(String str) {
        return (K) Enum.valueOf(K.class, str);
    }

    public static K[] values() {
        return (K[]) $VALUES.clone();
    }
}
