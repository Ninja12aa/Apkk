package p111h0;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;
import kotlin.Result;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3285j;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lh0/f;", "T", "Ljava/lang/Runnable;", "Lcom/google/common/util/concurrent/ListenableFuture;", "futureToObserve", "Lte/j;", "continuation", "<init>", "(Lcom/google/common/util/concurrent/ListenableFuture;Lte/j;)V", "concurrent-futures-ktx"}, k = 1, mv = {1, 4, 0})
public final class f<T> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final ListenableFuture<T> f28632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final InterfaceC3285j<T> f28633b;

    /* JADX WARN: Multi-variable type inference failed */
    public f(@NotNull ListenableFuture<T> futureToObserve, @NotNull InterfaceC3285j<? super T> continuation) {
        Intrinsics.e(futureToObserve, "futureToObserve");
        Intrinsics.e(continuation, "continuation");
        this.f28632a = futureToObserve;
        this.f28633b = continuation;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture<T> listenableFuture = this.f28632a;
        boolean zIsCancelled = listenableFuture.isCancelled();
        InterfaceC3285j<T> interfaceC3285j = this.f28633b;
        if (zIsCancelled) {
            interfaceC3285j.s(null);
            return;
        }
        try {
            Result.a aVar = Result.f10350b;
            interfaceC3285j.resumeWith(a.m(listenableFuture));
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                Intrinsics.k();
            }
            Result.a aVar2 = Result.f10350b;
            interfaceC3285j.resumeWith(q.a(cause));
        }
    }
}
