package y1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: y1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1920b {
    private static final /* synthetic */ EnumC1920b[] $VALUES;
    public static final EnumC1920b INFERENCE;
    public static final EnumC1920b MANUAL;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, y1.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, y1.b] */
    static {
        ?? r02 = new Enum("MANUAL", 0);
        MANUAL = r02;
        ?? r12 = new Enum("INFERENCE", 1);
        INFERENCE = r12;
        $VALUES = new EnumC1920b[]{r02, r12};
    }

    public static EnumC1920b valueOf(String str) {
        return (EnumC1920b) Enum.valueOf(EnumC1920b.class, str);
    }

    public static EnumC1920b[] values() {
        return (EnumC1920b[]) $VALUES.clone();
    }
}
