package p207n1;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p079f.l;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TransactionExecutor.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Ln1/v;", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Ljava/util/concurrent/Executor;)V", "room-runtime_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class v implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Executor f33553a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final ArrayDeque<Runnable> f33554b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public Runnable f33555c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Object f33556d;

    public v(@NotNull Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.f33553a = executor;
        this.f33554b = new ArrayDeque<>();
        this.f33556d = new Object();
    }

    public final void a() {
        synchronized (this.f33556d) {
            try {
                Runnable runnablePoll = this.f33554b.poll();
                Runnable runnable = runnablePoll;
                this.f33555c = runnable;
                if (runnablePoll != null) {
                    this.f33553a.execute(runnable);
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(@NotNull Runnable command) {
        Intrinsics.checkNotNullParameter(command, "command");
        synchronized (this.f33556d) {
            try {
                this.f33554b.offer(new l(5, command, this));
                if (this.f33555c == null) {
                    a();
                }
                Unit unit = Unit.f31176a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
