package i3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: i3.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class EnumC1053c {
    private static final /* synthetic */ EnumC1053c[] $VALUES;
    public static final EnumC1053c ALGORITHM_NOT_FIPS;
    public static final EnumC1053c ALGORITHM_REQUIRES_BORINGCRYPTO;

    static {
        EnumC1053c enumC1053c = new EnumC1053c() { // from class: i3.a
            @Override // i3.EnumC1053c
            public final boolean a() {
                return !AbstractC1054d.a();
            }
        };
        ALGORITHM_NOT_FIPS = enumC1053c;
        EnumC1053c enumC1053c2 = new EnumC1053c() { // from class: i3.b
            @Override // i3.EnumC1053c
            public final boolean a() {
                Boolean bool;
                if (AbstractC1054d.a()) {
                    try {
                        bool = (Boolean) Class.forName("org.conscrypt.Conscrypt").getMethod("isBoringSslFIPSBuild", null).invoke(null, null);
                    } catch (Exception unused) {
                        AbstractC1054d.f7739a.info("Conscrypt is not available or does not support checking for FIPS build.");
                        bool = Boolean.FALSE;
                    }
                    if (!bool.booleanValue()) {
                        return false;
                    }
                }
                return true;
            }
        };
        ALGORITHM_REQUIRES_BORINGCRYPTO = enumC1053c2;
        $VALUES = new EnumC1053c[]{enumC1053c, enumC1053c2};
    }

    public static EnumC1053c valueOf(String str) {
        return (EnumC1053c) Enum.valueOf(EnumC1053c.class, str);
    }

    public static EnumC1053c[] values() {
        return (EnumC1053c[]) $VALUES.clone();
    }

    public abstract boolean a();
}
