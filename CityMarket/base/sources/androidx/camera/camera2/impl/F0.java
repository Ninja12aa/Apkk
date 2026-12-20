package androidx.camera.camera2.impl;

import androidx.camera.core.impl.SessionConfig;
import java.util.Set;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: UseCaseThreads.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.State3AControl$onRunningUseCasesChanged$$inlined$confineLaunch$1", f = "State3AControl.kt", l = {}, m = "invokeSuspend", v = 1)
public final class F0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Set f11762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E0 f11763b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(p045cd.b bVar, Set set, E0 e10) {
        super(2, bVar);
        this.f11762a = set;
        this.f11763b = e10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new F0(bVar, this.f11762a, this.f11763b);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((F0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        E0 e10;
        androidx.camera.core.impl.i iVar;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.q.b(obj);
        if (!this.f11762a.isEmpty()) {
            E0 e11 = this.f11763b;
            Set set = this.f11762a;
            e11.getClass();
            boolean z10 = false;
            p364x.C c10 = new p364x.C(set, false, 2, null);
            SessionConfig sessionConfig = ((SessionConfig.g) c10.f37132e.getValue()).c() ? (SessionConfig) c10.f37133f.getValue() : null;
            if (sessionConfig == null || (iVar = sessionConfig.f13652g) == null) {
                iIntValue = 1;
            } else {
                int i10 = iVar.f13737c;
                Integer numValueOf = i10 != -1 ? Integer.valueOf(i10) : null;
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 1;
                }
            }
            synchronized (this.f11763b.f11742d) {
                e10 = this.f11763b;
                if (e10.f11747i != iIntValue) {
                    e10.f11747i = iIntValue;
                    z10 = true;
                }
            }
            if (z10) {
                e10.g();
            }
        }
        return Unit.f31176a;
    }
}
