package P0;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p316te.C3279g;
import p316te.C3304t;

/* JADX INFO: compiled from: DataStoreImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LP0/m0;", "", "<init>", "()V", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Ce.d f5735a = Ce.e.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final C3304t f5736b = C3279g.b();

    @Nullable
    public abstract Object a(@NotNull p077ed.c cVar);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object b(@NotNull p077ed.c cVar) throws Throwable {
        l0 l0Var;
        Ce.a aVar;
        m0 m0Var;
        Ce.a aVar2;
        Throwable th;
        m0 m0Var2;
        if (cVar instanceof l0) {
            l0Var = (l0) cVar;
            int i10 = l0Var.f5733e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                l0Var.f5733e = i10 - Integer.MIN_VALUE;
            } else {
                l0Var = new l0(this, cVar);
            }
        } else {
            l0Var = new l0(this, cVar);
        }
        Object obj = l0Var.f5731c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = l0Var.f5733e;
        try {
            if (i11 == 0) {
                kotlin.q.b(obj);
                if (this.f5736b.B0()) {
                    return Unit.f31176a;
                }
                aVar = this.f5735a;
                l0Var.f5729a = this;
                l0Var.f5730b = aVar;
                l0Var.f5733e = 1;
                if (aVar.a(l0Var, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                m0Var = this;
            } else {
                if (i11 != 1) {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar2 = l0Var.f5730b;
                    m0Var2 = l0Var.f5729a;
                    try {
                        kotlin.q.b(obj);
                        C3304t c3304t = m0Var2.f5736b;
                        Unit unit = Unit.f31176a;
                        c3304t.W(unit);
                        aVar2.b(null);
                        return unit;
                    } catch (Throwable th2) {
                        th = th2;
                        aVar2.b(null);
                        throw th;
                    }
                }
                Ce.a aVar3 = l0Var.f5730b;
                m0Var = l0Var.f5729a;
                kotlin.q.b(obj);
                aVar = aVar3;
            }
            if (m0Var.f5736b.B0()) {
                Unit unit2 = Unit.f31176a;
                aVar.b(null);
                return unit2;
            }
            l0Var.f5729a = m0Var;
            l0Var.f5730b = aVar;
            l0Var.f5733e = 2;
            if (m0Var.a(l0Var) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar2 = aVar;
            m0Var2 = m0Var;
            C3304t c3304t2 = m0Var2.f5736b;
            Unit unit3 = Unit.f31176a;
            c3304t2.W(unit3);
            aVar2.b(null);
            return unit3;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            aVar2.b(null);
            throw th;
        }
    }
}
