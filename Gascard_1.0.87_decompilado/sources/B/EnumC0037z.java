package B;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: B.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0037z {
    private static final /* synthetic */ EnumC0037z[] $VALUES;
    public static final EnumC0037z INITIALIZED;
    public static final EnumC0037z INITIALIZING;
    public static final EnumC0037z INITIALIZING_ERROR;
    public static final EnumC0037z SHUTDOWN;
    public static final EnumC0037z UNINITIALIZED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, B.z] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, B.z] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, B.z] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, B.z] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, B.z] */
    static {
        ?? r02 = new Enum("UNINITIALIZED", 0);
        UNINITIALIZED = r02;
        ?? r12 = new Enum("INITIALIZING", 1);
        INITIALIZING = r12;
        ?? r22 = new Enum("INITIALIZING_ERROR", 2);
        INITIALIZING_ERROR = r22;
        ?? r32 = new Enum("INITIALIZED", 3);
        INITIALIZED = r32;
        ?? r42 = new Enum("SHUTDOWN", 4);
        SHUTDOWN = r42;
        $VALUES = new EnumC0037z[]{r02, r12, r22, r32, r42};
    }

    public static EnumC0037z valueOf(String str) {
        return (EnumC0037z) Enum.valueOf(EnumC0037z.class, str);
    }

    public static EnumC0037z[] values() {
        return (EnumC0037z[]) $VALUES.clone();
    }
}
