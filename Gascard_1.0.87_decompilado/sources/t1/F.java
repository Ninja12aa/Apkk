package t1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F {
    private static final /* synthetic */ F[] $VALUES;
    public static final F APP_EVENTS;
    public static final F CACHE;
    public static final F DEVELOPER_ERRORS;
    public static final F GRAPH_API_DEBUG_INFO;
    public static final F GRAPH_API_DEBUG_WARNING;
    public static final F INCLUDE_ACCESS_TOKENS;
    public static final F INCLUDE_RAW_RESPONSES;
    public static final F REQUESTS;

    /* JADX WARN: Type inference failed for: r0v0, types: [t1.F, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r1v1, types: [t1.F, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r2v2, types: [t1.F, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r3v2, types: [t1.F, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r4v2, types: [t1.F, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r5v2, types: [t1.F, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r6v2, types: [t1.F, java.lang.Enum] */
    /* JADX WARN: Type inference failed for: r7v2, types: [t1.F, java.lang.Enum] */
    static {
        ?? r02 = new Enum("REQUESTS", 0);
        REQUESTS = r02;
        ?? r12 = new Enum("INCLUDE_ACCESS_TOKENS", 1);
        INCLUDE_ACCESS_TOKENS = r12;
        ?? r22 = new Enum("INCLUDE_RAW_RESPONSES", 2);
        INCLUDE_RAW_RESPONSES = r22;
        ?? r32 = new Enum("CACHE", 3);
        CACHE = r32;
        ?? r42 = new Enum("APP_EVENTS", 4);
        APP_EVENTS = r42;
        ?? r52 = new Enum("DEVELOPER_ERRORS", 5);
        DEVELOPER_ERRORS = r52;
        ?? r6 = new Enum("GRAPH_API_DEBUG_WARNING", 6);
        GRAPH_API_DEBUG_WARNING = r6;
        ?? r7 = new Enum("GRAPH_API_DEBUG_INFO", 7);
        GRAPH_API_DEBUG_INFO = r7;
        $VALUES = new F[]{r02, r12, r22, r32, r42, r52, r6, r7};
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) $VALUES.clone();
    }
}
