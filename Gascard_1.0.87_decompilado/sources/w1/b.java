package w1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ b[] $VALUES;
    public static final b CUSTOM;
    public static final a Companion;
    public static final b MOBILE_APP_INSTALL;
    public static final b OTHER;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, w1.b] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, w1.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, w1.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, w1.b] */
    static {
        ?? r02 = new Enum("MOBILE_APP_INSTALL", 0);
        MOBILE_APP_INSTALL = r02;
        ?? r12 = new Enum("CUSTOM", 1);
        CUSTOM = r12;
        ?? r22 = new Enum("OTHER", 2);
        OTHER = r22;
        $VALUES = new b[]{r02, r12, r22};
        Companion = new Object();
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }
}
