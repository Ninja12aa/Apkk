package c3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: S, reason: collision with root package name */
    public static final q f6539S;

    /* renamed from: T, reason: collision with root package name */
    public static final q f6540T;

    /* renamed from: U, reason: collision with root package name */
    public static final /* synthetic */ q[] f6541U;

    static {
        q qVar = new q("LEGACY", 0);
        f6539S = qVar;
        q qVar2 = new q("LATEST", 1);
        f6540T = qVar2;
        f6541U = new q[]{qVar, qVar2};
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f6541U.clone();
    }
}
