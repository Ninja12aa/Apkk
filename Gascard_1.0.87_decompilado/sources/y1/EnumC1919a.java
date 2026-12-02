package y1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1919a {
    private static final /* synthetic */ EnumC1919a[] $VALUES;
    public static final EnumC1919a CLICK;
    public static final EnumC1919a SELECTED;
    public static final EnumC1919a TEXT_CHANGED;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, y1.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, y1.a] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, y1.a] */
    static {
        ?? r02 = new Enum("CLICK", 0);
        CLICK = r02;
        ?? r12 = new Enum("SELECTED", 1);
        SELECTED = r12;
        ?? r22 = new Enum("TEXT_CHANGED", 2);
        TEXT_CHANGED = r22;
        $VALUES = new EnumC1919a[]{r02, r12, r22};
    }

    public static EnumC1919a valueOf(String str) {
        return (EnumC1919a) Enum.valueOf(EnumC1919a.class, str);
    }

    public static EnumC1919a[] values() {
        return (EnumC1919a[]) $VALUES.clone();
    }
}
