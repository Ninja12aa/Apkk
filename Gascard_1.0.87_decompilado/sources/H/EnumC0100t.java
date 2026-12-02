package H;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0100t {
    private static final /* synthetic */ EnumC0100t[] $VALUES;
    public static final EnumC0100t CONVERGED;
    public static final EnumC0100t INACTIVE;
    public static final EnumC0100t LOCKED;
    public static final EnumC0100t METERING;
    public static final EnumC0100t UNKNOWN;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, H.t] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, H.t] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, H.t] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, H.t] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, H.t] */
    static {
        ?? r02 = new Enum("UNKNOWN", 0);
        UNKNOWN = r02;
        ?? r12 = new Enum("INACTIVE", 1);
        INACTIVE = r12;
        ?? r22 = new Enum("METERING", 2);
        METERING = r22;
        ?? r32 = new Enum("CONVERGED", 3);
        CONVERGED = r32;
        ?? r42 = new Enum("LOCKED", 4);
        LOCKED = r42;
        $VALUES = new EnumC0100t[]{r02, r12, r22, r32, r42};
    }

    public static EnumC0100t valueOf(String str) {
        return (EnumC0100t) Enum.valueOf(EnumC0100t.class, str);
    }

    public static EnumC0100t[] values() {
        return (EnumC0100t[]) $VALUES.clone();
    }
}
