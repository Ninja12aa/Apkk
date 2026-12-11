package D;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: D.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0106t {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC0106t f1168S;

    /* renamed from: T, reason: collision with root package name */
    public static final EnumC0106t f1169T;

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC0106t f1170U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC0106t f1171V;

    /* renamed from: W, reason: collision with root package name */
    public static final EnumC0106t f1172W;

    /* renamed from: X, reason: collision with root package name */
    public static final EnumC0106t f1173X;

    /* renamed from: Y, reason: collision with root package name */
    public static final EnumC0106t f1174Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final /* synthetic */ EnumC0106t[] f1175Z;

    static {
        EnumC0106t enumC0106t = new EnumC0106t("UNKNOWN", 0);
        f1168S = enumC0106t;
        EnumC0106t enumC0106t2 = new EnumC0106t("INACTIVE", 1);
        f1169T = enumC0106t2;
        EnumC0106t enumC0106t3 = new EnumC0106t("SCANNING", 2);
        f1170U = enumC0106t3;
        EnumC0106t enumC0106t4 = new EnumC0106t("PASSIVE_FOCUSED", 3);
        f1171V = enumC0106t4;
        EnumC0106t enumC0106t5 = new EnumC0106t("PASSIVE_NOT_FOCUSED", 4);
        f1172W = enumC0106t5;
        EnumC0106t enumC0106t6 = new EnumC0106t("LOCKED_FOCUSED", 5);
        f1173X = enumC0106t6;
        EnumC0106t enumC0106t7 = new EnumC0106t("LOCKED_NOT_FOCUSED", 6);
        f1174Y = enumC0106t7;
        f1175Z = new EnumC0106t[]{enumC0106t, enumC0106t2, enumC0106t3, enumC0106t4, enumC0106t5, enumC0106t6, enumC0106t7};
    }

    public static EnumC0106t valueOf(String str) {
        return (EnumC0106t) Enum.valueOf(EnumC0106t.class, str);
    }

    public static EnumC0106t[] values() {
        return (EnumC0106t[]) f1175Z.clone();
    }
}
