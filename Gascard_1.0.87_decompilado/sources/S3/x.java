package S3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x {
    private static final /* synthetic */ x[] $VALUES;
    public static final x ALLOW;
    public static final x BLOCK_ALL;
    public static final x BLOCK_INACCESSIBLE;
    public static final x INDECISIVE;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, S3.x] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, S3.x] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, S3.x] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, S3.x] */
    static {
        ?? r02 = new Enum("ALLOW", 0);
        ALLOW = r02;
        ?? r12 = new Enum("INDECISIVE", 1);
        INDECISIVE = r12;
        ?? r22 = new Enum("BLOCK_INACCESSIBLE", 2);
        BLOCK_INACCESSIBLE = r22;
        ?? r32 = new Enum("BLOCK_ALL", 3);
        BLOCK_ALL = r32;
        $VALUES = new x[]{r02, r12, r22, r32};
    }

    public static x valueOf(String str) {
        return (x) Enum.valueOf(x.class, str);
    }

    public static x[] values() {
        return (x[]) $VALUES.clone();
    }
}
