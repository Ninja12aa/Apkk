package D;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c1 {

    /* renamed from: S, reason: collision with root package name */
    public static final c1 f1064S;

    /* renamed from: T, reason: collision with root package name */
    public static final c1 f1065T;

    /* renamed from: U, reason: collision with root package name */
    public static final c1 f1066U;

    /* renamed from: V, reason: collision with root package name */
    public static final c1 f1067V;

    /* renamed from: W, reason: collision with root package name */
    public static final c1 f1068W;

    /* renamed from: X, reason: collision with root package name */
    public static final c1 f1069X;

    /* renamed from: Y, reason: collision with root package name */
    public static final /* synthetic */ c1[] f1070Y;

    static {
        c1 c1Var = new c1("IMAGE_CAPTURE", 0);
        f1064S = c1Var;
        c1 c1Var2 = new c1("PREVIEW", 1);
        f1065T = c1Var2;
        c1 c1Var3 = new c1("IMAGE_ANALYSIS", 2);
        f1066U = c1Var3;
        c1 c1Var4 = new c1("VIDEO_CAPTURE", 3);
        f1067V = c1Var4;
        c1 c1Var5 = new c1("STREAM_SHARING", 4);
        f1068W = c1Var5;
        c1 c1Var6 = new c1("METERING_REPEATING", 5);
        f1069X = c1Var6;
        f1070Y = new c1[]{c1Var, c1Var2, c1Var3, c1Var4, c1Var5, c1Var6};
    }

    public static c1 valueOf(String str) {
        return (c1) Enum.valueOf(c1.class, str);
    }

    public static c1[] values() {
        return (c1[]) f1070Y.clone();
    }
}
