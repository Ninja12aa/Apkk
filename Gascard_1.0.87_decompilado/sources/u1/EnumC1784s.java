package u1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: u1.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1784s {
    private static final /* synthetic */ EnumC1784s[] $VALUES;
    public static final EnumC1784s IAPParameters;
    private final String value = "iap_parameters";

    static {
        EnumC1784s enumC1784s = new EnumC1784s();
        IAPParameters = enumC1784s;
        $VALUES = new EnumC1784s[]{enumC1784s};
    }

    public static EnumC1784s valueOf(String str) {
        return (EnumC1784s) Enum.valueOf(EnumC1784s.class, str);
    }

    public static EnumC1784s[] values() {
        return (EnumC1784s[]) $VALUES.clone();
    }

    public final String a() {
        return this.value;
    }
}
