package X0;

import S0.f0;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* loaded from: classes.dex */
public final class a implements Executor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExecutorService f7331a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f0 f7332b;

    public a(ExecutorService executorService, f0 f0Var) {
        this.f7331a = executorService;
        this.f7332b = f0Var;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f7331a.execute(runnable);
    }
}
