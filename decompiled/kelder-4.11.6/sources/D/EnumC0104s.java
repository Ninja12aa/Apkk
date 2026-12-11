package D;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: D.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0104s {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC0104s f1161S;

    /* renamed from: T, reason: collision with root package name */
    public static final EnumC0104s f1162T;

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC0104s f1163U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC0104s f1164V;

    /* renamed from: W, reason: collision with root package name */
    public static final EnumC0104s f1165W;

    /* renamed from: X, reason: collision with root package name */
    public static final EnumC0104s f1166X;

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ EnumC0104s[] f1167Y;

    static {
        EnumC0104s enumC0104s = new EnumC0104s("UNKNOWN", 0);
        f1161S = enumC0104s;
        EnumC0104s enumC0104s2 = new EnumC0104s("INACTIVE", 1);
        f1162T = enumC0104s2;
        EnumC0104s enumC0104s3 = new EnumC0104s("SEARCHING", 2);
        f1163U = enumC0104s3;
        EnumC0104s enumC0104s4 = new EnumC0104s("FLASH_REQUIRED", 3);
        f1164V = enumC0104s4;
        EnumC0104s enumC0104s5 = new EnumC0104s("CONVERGED", 4);
        f1165W = enumC0104s5;
        EnumC0104s enumC0104s6 = new EnumC0104s("LOCKED", 5);
        f1166X = enumC0104s6;
        f1167Y = new EnumC0104s[]{enumC0104s, enumC0104s2, enumC0104s3, enumC0104s4, enumC0104s5, enumC0104s6};
    }

    public static EnumC0104s valueOf(String str) {
        return (EnumC0104s) Enum.valueOf(EnumC0104s.class, str);
    }

    public static EnumC0104s[] values() {
        return (EnumC0104s[]) f1167Y.clone();
    }
}
