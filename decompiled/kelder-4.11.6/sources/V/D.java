package V;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: S, reason: collision with root package name */
    public static final D f3203S;

    /* renamed from: T, reason: collision with root package name */
    public static final D f3204T;

    /* renamed from: U, reason: collision with root package name */
    public static final D f3205U;

    /* renamed from: V, reason: collision with root package name */
    public static final D f3206V;

    /* renamed from: W, reason: collision with root package name */
    public static final D f3207W;

    /* renamed from: X, reason: collision with root package name */
    public static final D f3208X;

    /* renamed from: Y, reason: collision with root package name */
    public static final D f3209Y;

    /* renamed from: Z, reason: collision with root package name */
    public static final D f3210Z;

    /* renamed from: a0, reason: collision with root package name */
    public static final D f3211a0;

    /* renamed from: b0, reason: collision with root package name */
    public static final /* synthetic */ D[] f3212b0;

    static {
        D d4 = new D("CONFIGURING", 0);
        f3203S = d4;
        D d6 = new D("PENDING_RECORDING", 1);
        f3204T = d6;
        D d7 = new D("PENDING_PAUSED", 2);
        f3205U = d7;
        D d8 = new D("IDLING", 3);
        f3206V = d8;
        D d9 = new D("RECORDING", 4);
        f3207W = d9;
        D d10 = new D("PAUSED", 5);
        f3208X = d10;
        D d11 = new D("STOPPING", 6);
        f3209Y = d11;
        D d12 = new D("RESETTING", 7);
        f3210Z = d12;
        D d13 = new D("ERROR", 8);
        f3211a0 = d13;
        f3212b0 = new D[]{d4, d6, d7, d8, d9, d10, d11, d12, d13};
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f3212b0.clone();
    }
}
