package c5;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class D implements Executor {

    /* renamed from: S, reason: collision with root package name */
    public final j5.d f6562S;

    public D(j5.d dVar) {
        this.f6562S = dVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        I4.l lVar = I4.l.f2130S;
        j5.d dVar = this.f6562S;
        if (h5.b.j(dVar, lVar)) {
            h5.b.i(dVar, lVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        this.f6562S.getClass();
        return "Dispatchers.IO";
    }
}
