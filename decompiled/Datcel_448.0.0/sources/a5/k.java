package a5;

import I.RunnableC0054c;
import com.google.android.gms.common.internal.D;
import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class k implements Executor {

    /* renamed from: f, reason: collision with root package name */
    public static final Logger f8451f = Logger.getLogger(k.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final Executor f8452a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f8453b = new ArrayDeque();

    /* renamed from: c, reason: collision with root package name */
    public int f8454c = 1;

    /* renamed from: d, reason: collision with root package name */
    public long f8455d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final RunnableC0054c f8456e = new RunnableC0054c(this);

    public k(Executor executor) {
        D.g(executor);
        this.f8452a = executor;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        D.g(runnable);
        synchronized (this.f8453b) {
            int i9 = this.f8454c;
            if (i9 != 4 && i9 != 3) {
                long j9 = this.f8455d;
                C3.b bVar = new C3.b(runnable, 2);
                this.f8453b.add(bVar);
                this.f8454c = 2;
                try {
                    this.f8452a.execute(this.f8456e);
                    if (this.f8454c != 2) {
                        return;
                    }
                    synchronized (this.f8453b) {
                        try {
                            if (this.f8455d == j9 && this.f8454c == 2) {
                                this.f8454c = 3;
                            }
                        } finally {
                        }
                    }
                    return;
                } catch (Error | RuntimeException e9) {
                    synchronized (this.f8453b) {
                        try {
                            int i10 = this.f8454c;
                            boolean z8 = true;
                            if ((i10 != 1 && i10 != 2) || !this.f8453b.removeLastOccurrence(bVar)) {
                                z8 = false;
                            }
                            if (!(e9 instanceof RejectedExecutionException) || z8) {
                                throw e9;
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            this.f8453b.add(runnable);
        }
    }

    public final String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.f8452a + "}";
    }
}
