package V4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0637k {
    private static final /* synthetic */ EnumC0637k[] $VALUES;
    public static final EnumC0637k background;
    public static final EnumC0637k overlay;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, V4.k] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, V4.k] */
    static {
        ?? r02 = new Enum("background", 0);
        background = r02;
        ?? r12 = new Enum("overlay", 1);
        overlay = r12;
        $VALUES = new EnumC0637k[]{r02, r12};
    }

    public static EnumC0637k valueOf(String str) {
        return (EnumC0637k) Enum.valueOf(EnumC0637k.class, str);
    }

    public static EnumC0637k[] values() {
        return (EnumC0637k[]) $VALUES.clone();
    }
}
