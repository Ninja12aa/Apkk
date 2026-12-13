package J2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: J2.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0096x {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0096x f3650a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0096x f3651b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0096x f3652c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0096x f3653d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0096x[] f3654e;

    static {
        EnumC0096x enumC0096x = new EnumC0096x("NOT_LOADED", 0);
        f3650a = enumC0096x;
        EnumC0096x enumC0096x2 = new EnumC0096x("LOADING", 1);
        f3651b = enumC0096x2;
        EnumC0096x enumC0096x3 = new EnumC0096x("SUCCESS", 2);
        f3652c = enumC0096x3;
        EnumC0096x enumC0096x4 = new EnumC0096x("ERROR", 3);
        f3653d = enumC0096x4;
        f3654e = new EnumC0096x[]{enumC0096x, enumC0096x2, enumC0096x3, enumC0096x4};
    }

    public static EnumC0096x valueOf(String str) {
        return (EnumC0096x) Enum.valueOf(EnumC0096x.class, str);
    }

    public static EnumC0096x[] values() {
        return (EnumC0096x[]) f3654e.clone();
    }
}
