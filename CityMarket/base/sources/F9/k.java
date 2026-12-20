package F9;

import com.onesignal.common.threading.O;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;
import p316te.G;

/* JADX INFO: compiled from: OperationRepo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
@p077ed.e(c = "com.onesignal.core.internal.operations.impl.OperationRepo$waitForNewOperationAndExecutionInterval$waitedTheFullTime$1", f = "OperationRepo.kt", l = {432}, m = "invokeSuspend")
public final class k extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public I f2179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I<b.C0027b> f2181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f2182d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(I<b.C0027b> i10, b bVar, p045cd.b<? super k> bVar2) {
        super(2, bVar2);
        this.f2181c = i10;
        this.f2182d = bVar;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        return new k(this.f2181c, this.f2182d, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((k) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        I<b.C0027b> i10;
        T t10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = this.f2180b;
        if (i11 == 0) {
            q.b(obj);
            O<b.C0027b> o10 = this.f2182d.f2120k;
            I<b.C0027b> i12 = this.f2181c;
            this.f2179a = i12;
            this.f2180b = 1;
            Object objB = o10.f25665a.B(this);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            i10 = i12;
            t10 = objB;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i10 = this.f2179a;
            q.b(obj);
            t10 = obj;
        }
        i10.f31220a = t10;
        return Unit.f31176a;
    }
}
