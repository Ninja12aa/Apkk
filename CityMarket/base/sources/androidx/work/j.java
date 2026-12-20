package androidx.work;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.InterfaceC3301r0;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/j;", "R", "Lcom/google/common/util/concurrent/ListenableFuture;", "Lte/r0;", "job", "Landroidx/work/impl/utils/futures/b;", "underlying", "<init>", "(Lte/r0;Landroidx/work/impl/utils/futures/b;)V", "work-runtime-ktx_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class j<R> implements ListenableFuture<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final InterfaceC3301r0 f16159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final androidx.work.impl.utils.futures.b<R> f16160b;

    /* JADX INFO: compiled from: ListenableFuture.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "R", "throwable", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j<R> f16161a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j<R> jVar) {
            super(1);
            this.f16161a = jVar;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th) {
            Throwable th2 = th;
            j<R> jVar = this.f16161a;
            if (th2 == null) {
                if (!jVar.f16160b.isDone()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            } else if (th2 instanceof CancellationException) {
                jVar.f16160b.cancel(true);
            } else {
                androidx.work.impl.utils.futures.b<R> bVar = jVar.f16160b;
                Throwable cause = th2.getCause();
                if (cause != null) {
                    th2 = cause;
                }
                bVar.l(th2);
            }
            return Unit.f31176a;
        }
    }

    public j(@NotNull InterfaceC3301r0 job, @NotNull androidx.work.impl.utils.futures.b<R> underlying) {
        Intrinsics.checkNotNullParameter(job, "job");
        Intrinsics.checkNotNullParameter(underlying, "underlying");
        this.f16159a = job;
        this.f16160b = underlying;
        job.L(new a(this));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ j(InterfaceC3301r0 interfaceC3301r0, androidx.work.impl.utils.futures.b bVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 2) != 0) {
            bVar = androidx.work.impl.utils.futures.b.j();
            Intrinsics.checkNotNullExpressionValue(bVar, "create()");
        }
        this(interfaceC3301r0, bVar);
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c(Runnable runnable, Executor executor) {
        this.f16160b.c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z10) {
        return this.f16160b.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public final R get() {
        return this.f16160b.get();
    }

    @Override // java.util.concurrent.Future
    public final R get(long j10, TimeUnit timeUnit) {
        return this.f16160b.get(j10, timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f16160b.f16131a instanceof androidx.work.impl.utils.futures.a.c;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.f16160b.isDone();
    }
}
