package D;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: D.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0108u {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC0108u f1176S;

    /* renamed from: T, reason: collision with root package name */
    public static final EnumC0108u f1177T;

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC0108u f1178U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC0108u f1179V;

    /* renamed from: W, reason: collision with root package name */
    public static final EnumC0108u f1180W;

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ EnumC0108u[] f1181X;

    static {
        EnumC0108u enumC0108u = new EnumC0108u("UNKNOWN", 0);
        f1176S = enumC0108u;
        EnumC0108u enumC0108u2 = new EnumC0108u("INACTIVE", 1);
        f1177T = enumC0108u2;
        EnumC0108u enumC0108u3 = new EnumC0108u("METERING", 2);
        f1178U = enumC0108u3;
        EnumC0108u enumC0108u4 = new EnumC0108u("CONVERGED", 3);
        f1179V = enumC0108u4;
        EnumC0108u enumC0108u5 = new EnumC0108u("LOCKED", 4);
        f1180W = enumC0108u5;
        f1181X = new EnumC0108u[]{enumC0108u, enumC0108u2, enumC0108u3, enumC0108u4, enumC0108u5};
    }

    public static EnumC0108u valueOf(String str) {
        return (EnumC0108u) Enum.valueOf(EnumC0108u.class, str);
    }

    public static EnumC0108u[] values() {
        return (EnumC0108u[]) f1181X.clone();
    }
}
