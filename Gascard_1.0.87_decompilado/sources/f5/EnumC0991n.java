package f5;

import B.AbstractC0025m0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: f5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0991n {
    private static final /* synthetic */ EnumC0991n[] $VALUES;
    public static final EnumC0991n PLAIN_TEXT;
    private String encodedName;

    /* JADX WARN: Type inference failed for: r0v0, types: [f5.n, java.lang.Enum] */
    static {
        ?? r02 = new Enum("PLAIN_TEXT", 0);
        ((EnumC0991n) r02).encodedName = "text/plain";
        PLAIN_TEXT = r02;
        $VALUES = new EnumC0991n[]{r02};
    }

    public static EnumC0991n a(String str) {
        for (EnumC0991n enumC0991n : values()) {
            if (enumC0991n.encodedName.equals(str)) {
                return enumC0991n;
            }
        }
        throw new NoSuchFieldException(AbstractC0025m0.C("No such ClipboardContentFormat: ", str));
    }

    public static EnumC0991n valueOf(String str) {
        return (EnumC0991n) Enum.valueOf(EnumC0991n.class, str);
    }

    public static EnumC0991n[] values() {
        return (EnumC0991n[]) $VALUES.clone();
    }
}
