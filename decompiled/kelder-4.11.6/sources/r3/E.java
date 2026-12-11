package r3;

import g3.J1;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class E extends AtomicReference implements Executor, Runnable {

    /* renamed from: W, reason: collision with root package name */
    public static final /* synthetic */ int f11615W = 0;

    /* renamed from: S, reason: collision with root package name */
    public n2.g f11616S;

    /* renamed from: T, reason: collision with root package name */
    public Executor f11617T;

    /* renamed from: U, reason: collision with root package name */
    public Runnable f11618U;

    /* renamed from: V, reason: collision with root package name */
    public Thread f11619V;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (get() == D.f11612T) {
            this.f11617T = null;
            this.f11616S = null;
            return;
        }
        this.f11619V = Thread.currentThread();
        try {
            n2.g gVar = this.f11616S;
            Objects.requireNonNull(gVar);
            J1 j12 = (J1) gVar.f11325U;
            if (((Thread) j12.f9189T) == this.f11619V) {
                this.f11616S = null;
                if (((Runnable) j12.f9191V) != null) {
                    throw new IllegalStateException();
                }
                j12.f9191V = runnable;
                Executor executor = this.f11617T;
                Objects.requireNonNull(executor);
                j12.f9190U = executor;
                this.f11617T = null;
            } else {
                Executor executor2 = this.f11617T;
                Objects.requireNonNull(executor2);
                this.f11617T = null;
                this.f11618U = runnable;
                executor2.execute(this);
            }
            this.f11619V = null;
        } catch (Throwable th) {
            this.f11619V = null;
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Executor executor;
        Thread currentThread = Thread.currentThread();
        if (currentThread != this.f11619V) {
            Runnable runnable = this.f11618U;
            Objects.requireNonNull(runnable);
            this.f11618U = null;
            runnable.run();
            return;
        }
        J1 j12 = new J1(9);
        j12.f9189T = currentThread;
        n2.g gVar = this.f11616S;
        Objects.requireNonNull(gVar);
        gVar.f11325U = j12;
        this.f11616S = null;
        try {
            Runnable runnable2 = this.f11618U;
            Objects.requireNonNull(runnable2);
            this.f11618U = null;
            runnable2.run();
            while (true) {
                Runnable runnable3 = (Runnable) j12.f9191V;
                if (runnable3 == null || (executor = (Executor) j12.f9190U) == null) {
                    break;
                }
                j12.f9191V = null;
                j12.f9190U = null;
                executor.execute(runnable3);
            }
        } finally {
            j12.f9189T = null;
        }
    }
}
