package V4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: V4.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0635i {
    private static final /* synthetic */ EnumC0635i[] $VALUES;
    public static final EnumC0635i opaque;
    public static final EnumC0635i transparent;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, V4.i] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, V4.i] */
    static {
        ?? r02 = new Enum("opaque", 0);
        opaque = r02;
        ?? r12 = new Enum("transparent", 1);
        transparent = r12;
        $VALUES = new EnumC0635i[]{r02, r12};
    }

    public static EnumC0635i valueOf(String str) {
        return (EnumC0635i) Enum.valueOf(EnumC0635i.class, str);
    }

    public static EnumC0635i[] values() {
        return (EnumC0635i[]) $VALUES.clone();
    }
}
