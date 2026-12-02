package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0102u {
    private static final /* synthetic */ EnumC0102u[] $VALUES;
    public static final EnumC0102u FIRED;
    public static final EnumC0102u NONE;
    public static final EnumC0102u READY;
    public static final EnumC0102u UNKNOWN;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H.u] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, H.u] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, H.u] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, H.u] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        UNKNOWN = r02;
        ?? r12 = new Enum("NONE", 1);
        NONE = r12;
        ?? r22 = new Enum("READY", 2);
        READY = r22;
        ?? r32 = new Enum("FIRED", 3);
        FIRED = r32;
        $VALUES = new EnumC0102u[]{r02, r12, r22, r32};
    }

    public static EnumC0102u valueOf(String str) {
        return (EnumC0102u) Enum.valueOf(EnumC0102u.class, str);
    }

    public static EnumC0102u[] values() {
        return (EnumC0102u[]) $VALUES.clone();
    }
}
