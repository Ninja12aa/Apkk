package P0;

import com.google.mlkit.common.MlKitException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Pair;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: P0.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0004\u0012\u00020\u00030\u0001\"\u0004\b\u0000\u0010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlin/Pair;", "LP0/u0;", "", "<anonymous>", "()Lkotlin/Pair;"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.DataStoreImpl$readDataAndUpdateCache$3", f = "DataStoreImpl.kt", l = {298, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE}, m = "invokeSuspend")
public final class C1004y extends p077ed.i implements Function1<p045cd.b<? super Pair<? extends u0<Object>, ? extends Boolean>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f5865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0994n<Object> f5867c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1004y(C0994n<Object> c0994n, p045cd.b<? super C1004y> bVar) {
        super(1, bVar);
        this.f5867c = c0994n;
    }

    @Override // p077ed.a
    @NotNull
    public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
        return new C1004y(this.f5867c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(p045cd.b<? super Pair<? extends u0<Object>, ? extends Boolean>> bVar) {
        return ((C1004y) create(bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Throwable th;
        u0 j0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f5866b;
        C0994n<Object> c0994n = this.f5867c;
        try {
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f5866b = 1;
                obj = C0994n.f(c0994n, true, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    th = this.f5865a;
                    kotlin.q.b(obj);
                    j0Var = new j0(th, ((Number) obj).intValue());
                    return new Pair(j0Var, Boolean.TRUE);
                }
                kotlin.q.b(obj);
            }
            j0Var = (u0) obj;
        } catch (Throwable th2) {
            int i11 = C0994n.f5737m;
            V vG = c0994n.g();
            this.f5865a = th2;
            this.f5866b = 2;
            Object objE = vG.e(this);
            if (objE == coroutineSingletons) {
                return coroutineSingletons;
            }
            th = th2;
            obj = objE;
        }
        return new Pair(j0Var, Boolean.TRUE);
    }
}
