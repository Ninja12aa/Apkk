package r2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: r2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1199m {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1199m f15698a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1199m f15699b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1199m f15700c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1199m[] f15701d;

    static {
        EnumC1199m enumC1199m = new EnumC1199m("SUCCESS", 0);
        f15698a = enumC1199m;
        EnumC1199m enumC1199m2 = new EnumC1199m("SERVER_ERROR", 1);
        f15699b = enumC1199m2;
        EnumC1199m enumC1199m3 = new EnumC1199m("NO_CONNECTIVITY", 2);
        f15700c = enumC1199m3;
        f15701d = new EnumC1199m[]{enumC1199m, enumC1199m2, enumC1199m3, new EnumC1199m("UNKNOWN_ERROR", 3)};
    }

    public static EnumC1199m valueOf(String str) {
        return (EnumC1199m) Enum.valueOf(EnumC1199m.class, str);
    }

    public static EnumC1199m[] values() {
        return (EnumC1199m[]) f15701d.clone();
    }
}
