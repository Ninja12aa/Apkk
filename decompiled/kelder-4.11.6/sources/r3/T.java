package r3;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public final class T implements Executor {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ Executor f11636S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ F f11637T;

    public T(Executor executor, F f6) {
        this.f11636S = executor;
        this.f11637T = f6;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        try {
            this.f11636S.execute(runnable);
        } catch (RejectedExecutionException e6) {
            this.f11637T.n(e6);
        }
    }
}
