package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T {
    private static final /* synthetic */ T[] $VALUES;
    public static final T ALWAYS_OVERRIDE;
    public static final T HIGH_PRIORITY_REQUIRED;
    public static final T OPTIONAL;
    public static final T REQUIRED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H.T] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, H.T] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, H.T] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, H.T] */
    static {
        ?? r02 = new Enum("ALWAYS_OVERRIDE", 0);
        ALWAYS_OVERRIDE = r02;
        ?? r12 = new Enum("HIGH_PRIORITY_REQUIRED", 1);
        HIGH_PRIORITY_REQUIRED = r12;
        ?? r22 = new Enum("REQUIRED", 2);
        REQUIRED = r22;
        ?? r32 = new Enum("OPTIONAL", 3);
        OPTIONAL = r32;
        $VALUES = new T[]{r02, r12, r22, r32};
    }

    public static T valueOf(String str) {
        return (T) Enum.valueOf(T.class, str);
    }

    public static T[] values() {
        return (T[]) $VALUES.clone();
    }
}
