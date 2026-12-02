package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class E0 {
    private static final /* synthetic */ E0[] $VALUES;
    public static final E0 SESSION_ERROR_SURFACE_NEEDS_RESET;
    public static final E0 SESSION_ERROR_UNKNOWN;

    /* JADX WARN: Type inference failed for: r0v0, types: [H.E0, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [H.E0, java.lang.Enum] */
    static {
        ?? r02 = new Enum("SESSION_ERROR_SURFACE_NEEDS_RESET", 0);
        SESSION_ERROR_SURFACE_NEEDS_RESET = r02;
        ?? r12 = new Enum("SESSION_ERROR_UNKNOWN", 1);
        SESSION_ERROR_UNKNOWN = r12;
        $VALUES = new E0[]{r02, r12};
    }

    public static E0 valueOf(String str) {
        return (E0) Enum.valueOf(E0.class, str);
    }

    public static E0[] values() {
        return (E0[]) $VALUES.clone();
    }
}
