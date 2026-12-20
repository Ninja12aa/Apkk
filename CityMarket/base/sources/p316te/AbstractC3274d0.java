package p316te;

import io.flutter.plugins.firebase.analytics.Constants;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.collections.ArrayDeque;

/* JADX INFO: renamed from: te.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\u0006\u0010\u0011\u001a\u00020\u0007J\u0012\u0010\u0012\u001a\u00020\u00132\n\u0010\u0014\u001a\u0006\u0012\u0002\b\u00030\nJ\u0010\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\u0010\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u0007J\u0010\u0010\u001b\u001a\u00020\u00132\b\b\u0002\u0010\u0019\u001a\u00020\u0007J\u0018\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 J\b\u0010!\u001a\u00020\u0013H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u00078TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0011\u0010\u0016\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\rR\u0011\u0010\u0017\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\r¨\u0006\""}, d2 = {"Lkotlinx/coroutines/EventLoop;", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "()V", "useCount", "", "shared", "", "unconfinedQueue", "Lkotlin/collections/ArrayDeque;", "Lkotlinx/coroutines/DispatchedTask;", "processNextEvent", "isEmpty", "()Z", "nextTime", "getNextTime", "()J", "processUnconfinedEvent", "dispatchUnconfined", "", "task", "isActive", "isUnconfinedLoopActive", "isUnconfinedQueueEmpty", "delta", "unconfined", "incrementUseCount", "decrementUseCount", "limitedParallelism", "parallelism", "", Constants.NAME, "", "shutdown", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractC3274d0 extends C {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f36300f = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f36301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f36302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public ArrayDeque<U<?>> f36303e;

    public final void d1(boolean z10) {
        long j10 = this.f36301c - (z10 ? 4294967296L : 1L);
        this.f36301c = j10;
        if (j10 <= 0 && this.f36302d) {
            shutdown();
        }
    }

    public final void e1(@NotNull U<?> u10) {
        ArrayDeque<U<?>> arrayDeque = this.f36303e;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque<>();
            this.f36303e = arrayDeque;
        }
        arrayDeque.addLast(u10);
    }

    public final void f1(boolean z10) {
        this.f36301c = (z10 ? 4294967296L : 1L) + this.f36301c;
        if (z10) {
            return;
        }
        this.f36302d = true;
    }

    public final boolean g1() {
        return this.f36301c >= 4294967296L;
    }

    public long h1() {
        return !i1() ? Long.MAX_VALUE : 0L;
    }

    public final boolean i1() {
        ArrayDeque<U<?>> arrayDeque = this.f36303e;
        if (arrayDeque == null) {
            return false;
        }
        U<?> uRemoveFirst = arrayDeque.isEmpty() ? null : arrayDeque.removeFirst();
        if (uRemoveFirst == null) {
            return false;
        }
        uRemoveFirst.run();
        return true;
    }

    public void shutdown() {
    }
}
