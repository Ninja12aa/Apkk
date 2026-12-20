package F9;

import com.onesignal.common.threading.O;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "LF9/b$b;", "<anonymous>", "(Lte/G;)LF9/b$b;"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo$waitForNewOperationAndExecutionInterval$wakeMessage$1", f = "OperationRepo.kt", l = {422}, m = "invokeSuspend")
public final class l extends p077ed.i implements Function2<G, p045cd.b<? super b.C0027b>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f2184b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(b bVar, p045cd.b<? super l> bVar2) {
        super(2, bVar2);
        this.f2184b = bVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new l(this.f2184b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super b.C0027b> bVar) {
        return ((l) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f2183a;
        if (i10 == 0) {
            q.b(obj);
            O<b.C0027b> o10 = this.f2184b.f2120k;
            this.f2183a = 1;
            obj = o10.f25665a.B(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
        }
        return obj;
    }
}
