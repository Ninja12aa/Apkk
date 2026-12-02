package u;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Q {
    private static final /* synthetic */ Q[] $VALUES;
    public static final Q CLOSED;
    public static final Q GET_SURFACE;
    public static final Q INITIALIZED;
    public static final Q OPENED;
    public static final Q OPENING;
    public static final Q RELEASED;
    public static final Q RELEASING;
    public static final Q UNINITIALIZED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u.Q] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u.Q] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, u.Q] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, u.Q] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, u.Q] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, u.Q] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, u.Q] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, u.Q] */
    static {
        ?? r02 = new Enum("UNINITIALIZED", 0);
        UNINITIALIZED = r02;
        ?? r12 = new Enum("RELEASED", 1);
        RELEASED = r12;
        ?? r22 = new Enum("INITIALIZED", 2);
        INITIALIZED = r22;
        ?? r32 = new Enum("GET_SURFACE", 3);
        GET_SURFACE = r32;
        ?? r42 = new Enum("RELEASING", 4);
        RELEASING = r42;
        ?? r52 = new Enum("CLOSED", 5);
        CLOSED = r52;
        ?? r6 = new Enum("OPENING", 6);
        OPENING = r6;
        ?? r7 = new Enum("OPENED", 7);
        OPENED = r7;
        $VALUES = new Q[]{r02, r12, r22, r32, r42, r52, r6, r7};
    }

    public static Q valueOf(String str) {
        return (Q) Enum.valueOf(Q.class, str);
    }

    public static Q[] values() {
        return (Q[]) $VALUES.clone();
    }
}
