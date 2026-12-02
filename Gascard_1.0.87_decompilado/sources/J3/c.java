package J3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class c {
    private static final /* synthetic */ c[] $VALUES;
    public static final c ATTEMPT_MIGRATION;
    public static final c NOT_GENERATED;
    public static final c REGISTERED;
    public static final c REGISTER_ERROR;
    public static final c UNREGISTERED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, J3.c] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, J3.c] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, J3.c] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, J3.c] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, J3.c] */
    static {
        ?? r02 = new Enum("ATTEMPT_MIGRATION", 0);
        ATTEMPT_MIGRATION = r02;
        ?? r12 = new Enum("NOT_GENERATED", 1);
        NOT_GENERATED = r12;
        ?? r22 = new Enum("UNREGISTERED", 2);
        UNREGISTERED = r22;
        ?? r32 = new Enum("REGISTERED", 3);
        REGISTERED = r32;
        ?? r42 = new Enum("REGISTER_ERROR", 4);
        REGISTER_ERROR = r42;
        $VALUES = new c[]{r02, r12, r22, r32, r42};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) $VALUES.clone();
    }
}
