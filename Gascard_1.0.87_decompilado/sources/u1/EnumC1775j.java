package u1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1775j {
    private static final /* synthetic */ EnumC1775j[] $VALUES;
    public static final EnumC1775j AUTO;
    public static final EnumC1775j EXPLICIT_ONLY;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, u1.j] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, u1.j] */
    static {
        ?? r02 = new Enum("AUTO", 0);
        AUTO = r02;
        ?? r12 = new Enum("EXPLICIT_ONLY", 1);
        EXPLICIT_ONLY = r12;
        $VALUES = new EnumC1775j[]{r02, r12};
    }

    public static EnumC1775j valueOf(String str) {
        return (EnumC1775j) Enum.valueOf(EnumC1775j.class, str);
    }

    public static EnumC1775j[] values() {
        return (EnumC1775j[]) $VALUES.clone();
    }
}
