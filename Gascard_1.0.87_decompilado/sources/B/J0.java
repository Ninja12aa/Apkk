package B;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class J0 {
    private static final /* synthetic */ J0[] $VALUES;
    public static final J0 ACTIVE;
    public static final J0 INACTIVE;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, B.J0] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, B.J0] */
    static {
        ?? r02 = new Enum("ACTIVE", 0);
        ACTIVE = r02;
        ?? r12 = new Enum("INACTIVE", 1);
        INACTIVE = r12;
        $VALUES = new J0[]{r02, r12};
    }

    public static J0 valueOf(String str) {
        return (J0) Enum.valueOf(J0.class, str);
    }

    public static J0[] values() {
        return (J0[]) $VALUES.clone();
    }
}
