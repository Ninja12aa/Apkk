package R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f {
    private static final /* synthetic */ f[] $VALUES;
    public static final f DEFAULT;
    public static final f UNKNOWN;
    public static final f YUV;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, R.f] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, R.f] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, R.f] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        UNKNOWN = r02;
        ?? r12 = new Enum("DEFAULT", 1);
        DEFAULT = r12;
        ?? r22 = new Enum("YUV", 2);
        YUV = r22;
        $VALUES = new f[]{r02, r12, r22};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) $VALUES.clone();
    }
}
