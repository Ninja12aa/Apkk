package D;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Q {

    /* renamed from: S, reason: collision with root package name */
    public static final Q f964S;

    /* renamed from: T, reason: collision with root package name */
    public static final Q f965T;

    /* renamed from: U, reason: collision with root package name */
    public static final Q f966U;

    /* renamed from: V, reason: collision with root package name */
    public static final Q f967V;

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ Q[] f968W;

    static {
        Q q2 = new Q("ALWAYS_OVERRIDE", 0);
        f964S = q2;
        Q q6 = new Q("HIGH_PRIORITY_REQUIRED", 1);
        f965T = q6;
        Q q7 = new Q("REQUIRED", 2);
        f966U = q7;
        Q q8 = new Q("OPTIONAL", 3);
        f967V = q8;
        f968W = new Q[]{q2, q6, q7, q8};
    }

    public static Q valueOf(String str) {
        return (Q) Enum.valueOf(Q.class, str);
    }

    public static Q[] values() {
        return (Q[]) f968W.clone();
    }
}
