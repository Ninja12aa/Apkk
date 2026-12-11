package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0690o {

    /* renamed from: S, reason: collision with root package name */
    public static final EnumC0690o f6184S;

    /* renamed from: T, reason: collision with root package name */
    public static final EnumC0690o f6185T;

    /* renamed from: U, reason: collision with root package name */
    public static final EnumC0690o f6186U;

    /* renamed from: V, reason: collision with root package name */
    public static final EnumC0690o f6187V;

    /* renamed from: W, reason: collision with root package name */
    public static final EnumC0690o f6188W;

    /* renamed from: X, reason: collision with root package name */
    public static final /* synthetic */ EnumC0690o[] f6189X;

    static {
        EnumC0690o enumC0690o = new EnumC0690o("DESTROYED", 0);
        f6184S = enumC0690o;
        EnumC0690o enumC0690o2 = new EnumC0690o("INITIALIZED", 1);
        f6185T = enumC0690o2;
        EnumC0690o enumC0690o3 = new EnumC0690o("CREATED", 2);
        f6186U = enumC0690o3;
        EnumC0690o enumC0690o4 = new EnumC0690o("STARTED", 3);
        f6187V = enumC0690o4;
        EnumC0690o enumC0690o5 = new EnumC0690o("RESUMED", 4);
        f6188W = enumC0690o5;
        f6189X = new EnumC0690o[]{enumC0690o, enumC0690o2, enumC0690o3, enumC0690o4, enumC0690o5};
    }

    public static EnumC0690o valueOf(String str) {
        return (EnumC0690o) Enum.valueOf(EnumC0690o.class, str);
    }

    public static EnumC0690o[] values() {
        return (EnumC0690o[]) f6189X.clone();
    }
}
