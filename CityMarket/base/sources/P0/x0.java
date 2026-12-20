package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;

/* JADX INFO: compiled from: StorageConnection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@"}, d2 = {"T", "LP0/k0;", "", "it", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@p077ed.e(c = "androidx.datastore.core.StorageConnectionKt$readData$2", f = "StorageConnection.kt", l = {74}, m = "invokeSuspend")
public final class x0 extends p077ed.i implements p203md.n<k0<Object>, Boolean, p045cd.b<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ k0 f5864b;

    public x0(p045cd.b<? super x0> bVar) {
        super(3, bVar);
    }

    @Override // p203md.n
    public final Object a(k0<Object> k0Var, Boolean bool, p045cd.b<Object> bVar) {
        bool.getClass();
        x0 x0Var = new x0(bVar);
        x0Var.f5864b = k0Var;
        return x0Var.invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f5863a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            k0 k0Var = this.f5864b;
            this.f5863a = 1;
            obj = k0Var.d(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return obj;
    }
}
