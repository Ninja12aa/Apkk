package p111h0;

import com.google.common.util.concurrent.ListenableFuture;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ListenableFuture.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", "", "T", "it", "", "invoke", "androidx/concurrent/futures/ListenableFutureKt$await$2$1"}, k = 3, mv = {1, 1, 16})
public final class c extends Lambda implements Function1<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ListenableFuture f28631a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(ListenableFuture listenableFuture) {
        super(1);
        this.f28631a = listenableFuture;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Unit invoke(Throwable th) {
        this.f28631a.cancel(false);
        return Unit.f31176a;
    }
}
