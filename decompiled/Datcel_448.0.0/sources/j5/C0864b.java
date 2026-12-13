package j5;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* renamed from: j5.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0864b extends ScheduledThreadPoolExecutor {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p2.b f13386a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0864b(p2.b bVar, ThreadFactoryC0866d threadFactoryC0866d) {
        super(1, threadFactoryC0866d);
        this.f13386a = bVar;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        if (th == null && (runnable instanceof Future)) {
            Future future = (Future) runnable;
            try {
                if (future.isDone()) {
                    future.get();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (CancellationException unused2) {
            } catch (ExecutionException e9) {
                th = e9.getCause();
            }
        }
        if (th != null) {
            this.f13386a.u(th);
        }
    }
}
