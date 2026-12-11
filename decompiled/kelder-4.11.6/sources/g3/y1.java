package g3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y1 {

    /* renamed from: S, reason: collision with root package name */
    public static final y1 f9810S;

    /* renamed from: T, reason: collision with root package name */
    public static final y1 f9811T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ y1[] f9812U;

    static {
        y1 y1Var = new y1("CONSENT", 0);
        f9810S = y1Var;
        y1 y1Var2 = new y1("LEGITIMATE_INTEREST", 1);
        y1 y1Var3 = new y1("FLEXIBLE_CONSENT", 2);
        y1 y1Var4 = new y1("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        f9811T = y1Var4;
        f9812U = new y1[]{y1Var, y1Var2, y1Var3, y1Var4};
    }

    public static y1[] values() {
        return (y1[]) f9812U.clone();
    }
}
