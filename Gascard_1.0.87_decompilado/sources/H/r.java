package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class r {
    private static final /* synthetic */ r[] $VALUES;
    public static final r CONVERGED;
    public static final r FLASH_REQUIRED;
    public static final r INACTIVE;
    public static final r LOCKED;
    public static final r SEARCHING;
    public static final r UNKNOWN;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H.r] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, H.r] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, H.r] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, H.r] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, H.r] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, H.r] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        UNKNOWN = r02;
        ?? r12 = new Enum("INACTIVE", 1);
        INACTIVE = r12;
        ?? r22 = new Enum("SEARCHING", 2);
        SEARCHING = r22;
        ?? r32 = new Enum("FLASH_REQUIRED", 3);
        FLASH_REQUIRED = r32;
        ?? r42 = new Enum("CONVERGED", 4);
        CONVERGED = r42;
        ?? r52 = new Enum("LOCKED", 5);
        LOCKED = r52;
        $VALUES = new r[]{r02, r12, r22, r32, r42, r52};
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) $VALUES.clone();
    }
}
