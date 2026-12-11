package androidx.concurrent.futures;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class o implements Executor {

    /* renamed from: S, reason: collision with root package name */
    public static final o f5598S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ o[] f5599T;

    static {
        o oVar = new o("INSTANCE", 0);
        f5598S = oVar;
        f5599T = new o[]{oVar};
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f5599T.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}
