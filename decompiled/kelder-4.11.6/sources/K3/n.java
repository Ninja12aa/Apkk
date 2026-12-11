package K3;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class n implements Executor {

    /* renamed from: S, reason: collision with root package name */
    public static final n f2301S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ n[] f2302T;

    static {
        n nVar = new n("INSTANCE", 0);
        f2301S = nVar;
        f2302T = new n[]{nVar};
    }

    public static n[] values() {
        return (n[]) f2302T.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        g.a().f2283a.post(runnable);
    }
}
