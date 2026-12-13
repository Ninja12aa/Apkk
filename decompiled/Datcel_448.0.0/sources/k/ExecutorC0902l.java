package k;

import java.util.concurrent.Executor;

/* renamed from: k.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ExecutorC0902l implements Executor {
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        new Thread(runnable).start();
    }
}
