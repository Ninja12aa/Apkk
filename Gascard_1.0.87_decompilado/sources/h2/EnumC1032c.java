package h2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: h2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1032c {
    private static final /* synthetic */ EnumC1032c[] $VALUES;
    public static final EnumC1032c DEVICE_CHARGING;
    public static final EnumC1032c DEVICE_IDLE;
    public static final EnumC1032c NETWORK_UNMETERED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, h2.c] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, h2.c] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, h2.c] */
    static {
        ?? r02 = new Enum("NETWORK_UNMETERED", 0);
        NETWORK_UNMETERED = r02;
        ?? r12 = new Enum("DEVICE_IDLE", 1);
        DEVICE_IDLE = r12;
        ?? r22 = new Enum("DEVICE_CHARGING", 2);
        DEVICE_CHARGING = r22;
        $VALUES = new EnumC1032c[]{r02, r12, r22};
    }

    public static EnumC1032c valueOf(String str) {
        return (EnumC1032c) Enum.valueOf(EnumC1032c.class, str);
    }

    public static EnumC1032c[] values() {
        return (EnumC1032c[]) $VALUES.clone();
    }
}
