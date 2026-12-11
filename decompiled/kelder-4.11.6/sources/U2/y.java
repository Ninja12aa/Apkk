package U2;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class y implements Executor {

    /* renamed from: S, reason: collision with root package name */
    public static final y f3192S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ y[] f3193T;

    static {
        y yVar = new y("INSTANCE", 0);
        f3192S = yVar;
        f3193T = new y[]{yVar};
    }

    public static y[] values() {
        return (y[]) f3193T.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
