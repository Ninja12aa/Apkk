package P0;

import io.flutter.Build;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: P0.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataMigrationInitializer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "LP0/U;", "api", "", "<anonymous>", "(LP0/U;)V"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.DataMigrationInitializer$Companion$getInitializer$1", f = "DataMigrationInitializer.kt", l = {Build.API_LEVELS.API_33}, m = "invokeSuspend")
public final class C0988h extends p077ed.i implements Function2<U<Object>, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5699a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f5700b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List<InterfaceC0987g<Object>> f5701c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0988h(List<? extends InterfaceC0987g<Object>> list, p045cd.b<? super C0988h> bVar) {
        super(2, bVar);
        this.f5701c = list;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
        C0988h c0988h = new C0988h(this.f5701c, bVar);
        c0988h.f5700b = obj;
        return c0988h;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(U<Object> u10, p045cd.b<? super Unit> bVar) {
        return ((C0988h) create(u10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f5699a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            U u10 = (U) this.f5700b;
            C0991k.a aVar = C0991k.f5728a;
            this.f5699a = 1;
            if (C0991k.a.a(aVar, this.f5701c, u10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return Unit.f31176a;
    }
}
