package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.InterfaceC3302s;

/* JADX INFO: compiled from: Message.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0005B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0001\u0006¨\u0006\u0007"}, d2 = {"LP0/W;", "T", "", "<init>", "()V", "a", "LP0/W$a;", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class W<T> {

    /* JADX INFO: compiled from: Message.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002BQ\u0012\"\u0010\u0006\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"LP0/W$a;", "T", "LP0/W;", "Lkotlin/Function2;", "Lcd/b;", "", "transform", "Lte/s;", "ack", "LP0/u0;", "lastState", "Lkotlin/coroutines/CoroutineContext;", "callerContext", "<init>", "(Lkotlin/jvm/functions/Function2;Lte/s;LP0/u0;Lkotlin/coroutines/CoroutineContext;)V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a<T> extends W<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Function2<T, p045cd.b<? super T>, Object> f5651a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final InterfaceC3302s<T> f5652b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final u0<T> f5653c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final CoroutineContext f5654d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull Function2<? super T, ? super p045cd.b<? super T>, ? extends Object> transform, @NotNull InterfaceC3302s<T> ack, @Nullable u0<T> u0Var, @NotNull CoroutineContext callerContext) {
            super(null);
            Intrinsics.checkNotNullParameter(transform, "transform");
            Intrinsics.checkNotNullParameter(ack, "ack");
            Intrinsics.checkNotNullParameter(callerContext, "callerContext");
            this.f5651a = transform;
            this.f5652b = ack;
            this.f5653c = u0Var;
            this.f5654d = callerContext;
        }
    }

    private W() {
    }

    public /* synthetic */ W(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
