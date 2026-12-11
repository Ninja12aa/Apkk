package N1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: N1.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0179u {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC0179u f2735S;

    /* renamed from: T, reason: collision with root package name */
    public static final EnumC0179u f2736T;

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC0179u f2737U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC0179u f2738V;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ EnumC0179u[] f2739W;

    static {
        EnumC0179u enumC0179u = new EnumC0179u("NOT_LOADED", 0);
        f2735S = enumC0179u;
        EnumC0179u enumC0179u2 = new EnumC0179u("LOADING", 1);
        f2736T = enumC0179u2;
        EnumC0179u enumC0179u3 = new EnumC0179u("SUCCESS", 2);
        f2737U = enumC0179u3;
        EnumC0179u enumC0179u4 = new EnumC0179u("ERROR", 3);
        f2738V = enumC0179u4;
        f2739W = new EnumC0179u[]{enumC0179u, enumC0179u2, enumC0179u3, enumC0179u4};
    }

    public static EnumC0179u valueOf(String str) {
        return (EnumC0179u) Enum.valueOf(EnumC0179u.class, str);
    }

    public static EnumC0179u[] values() {
        return (EnumC0179u[]) f2739W.clone();
    }
}
