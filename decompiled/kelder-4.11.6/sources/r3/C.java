package r3;

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class C implements Executor {

    /* renamed from: S, reason: collision with root package name */
    public static final C f11609S;

    /* renamed from: T, reason: collision with root package name */
    public static final /* synthetic */ C[] f11610T;

    static {
        C c6 = new C("INSTANCE", 0);
        f11609S = c6;
        f11610T = new C[]{c6};
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) f11610T.clone();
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
