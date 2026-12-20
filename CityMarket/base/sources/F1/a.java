package F1;

import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: CallbackToFlowAdapter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 8, 0})
@e(c = "androidx.window.java.core.CallbackToFlowAdapter$connect$1$1", f = "CallbackToFlowAdapter.kt", l = {46}, m = "invokeSuspend")
public final class a extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3325e<Object> f1962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D0.a<Object> f1963c;

    /* JADX INFO: renamed from: F1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CallbackToFlowAdapter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "value", "", "emit", "(Ljava/lang/Object;Lcd/b;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
    public static final class C0026a<T> implements InterfaceC3326f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ D0.a<T> f1964a;

        public C0026a(D0.a<T> aVar) {
            this.f1964a = aVar;
        }

        @Override // p363we.InterfaceC3326f
        @Nullable
        public final Object emit(@NotNull T t10, @NotNull p045cd.b<? super Unit> bVar) {
            this.f1964a.accept(t10);
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(InterfaceC3325e<Object> interfaceC3325e, D0.a<Object> aVar, p045cd.b<? super a> bVar) {
        super(2, bVar);
        this.f1962b = interfaceC3325e;
        this.f1963c = aVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new a(this.f1962b, this.f1963c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f1961a;
        if (i10 == 0) {
            q.b(obj);
            C0026a c0026a = new C0026a(this.f1963c);
            this.f1961a = 1;
            if (this.f1962b.collect(c0026a, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return Unit.f31176a;
    }
}
