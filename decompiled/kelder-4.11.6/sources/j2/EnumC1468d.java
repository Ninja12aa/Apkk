package j2;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: j2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1468d {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC1468d f10266S;

    /* renamed from: T, reason: collision with root package name */
    public static final EnumC1468d f10267T;

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC1468d f10268U;

    /* renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ EnumC1468d[] f10269V;

    static {
        EnumC1468d enumC1468d = new EnumC1468d("DEFAULT", 0);
        f10266S = enumC1468d;
        EnumC1468d enumC1468d2 = new EnumC1468d("VERY_LOW", 1);
        f10267T = enumC1468d2;
        EnumC1468d enumC1468d3 = new EnumC1468d("HIGHEST", 2);
        f10268U = enumC1468d3;
        f10269V = new EnumC1468d[]{enumC1468d, enumC1468d2, enumC1468d3};
    }

    public static EnumC1468d valueOf(String str) {
        return (EnumC1468d) Enum.valueOf(EnumC1468d.class, str);
    }

    public static EnumC1468d[] values() {
        return (EnumC1468d[]) f10269V.clone();
    }
}
