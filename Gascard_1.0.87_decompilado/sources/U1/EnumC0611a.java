package U1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: U1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0611a {
    private static final /* synthetic */ EnumC0611a[] $VALUES;
    public static final EnumC0611a PLAIN;
    public static final EnumC0611a S256;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Enum, U1.a] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Enum, U1.a] */
    static {
        ?? r02 = new Enum("S256", 0);
        S256 = r02;
        ?? r12 = new Enum("PLAIN", 1);
        PLAIN = r12;
        $VALUES = new EnumC0611a[]{r02, r12};
    }

    public static EnumC0611a valueOf(String str) {
        return (EnumC0611a) Enum.valueOf(EnumC0611a.class, str);
    }

    public static EnumC0611a[] values() {
        return (EnumC0611a[]) $VALUES.clone();
    }
}
