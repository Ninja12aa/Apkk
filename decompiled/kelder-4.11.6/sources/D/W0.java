package D;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class W0 {

    /* renamed from: S, reason: collision with root package name */
    public static final W0 f1008S;

    /* renamed from: T, reason: collision with root package name */
    public static final W0 f1009T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ W0[] f1010U;

    static {
        W0 w02 = new W0("UPTIME", 0);
        f1008S = w02;
        W0 w03 = new W0("REALTIME", 1);
        f1009T = w03;
        f1010U = new W0[]{w02, w03};
    }

    public static W0 valueOf(String str) {
        return (W0) Enum.valueOf(W0.class, str);
    }

    public static W0[] values() {
        return (W0[]) f1010U.clone();
    }
}
