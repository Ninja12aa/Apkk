package p379xe;

import kotlin.q;
import p045cd.b;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, d2 = {"<anonymous>", "", "T", "it", "Lkotlinx/coroutines/flow/FlowCollector;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.internal.ChannelFlowOperator$collectWithContextUndispatched$2", f = "ChannelFlow.kt", l = {148}, m = "invokeSuspend", v = 1)
public final class i extends p077ed.i implements Function2<InterfaceC3326f<Object>, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f37548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f37549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j<Object, Object> f37550c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(j<Object, Object> jVar, b<? super i> bVar) {
        super(2, bVar);
        this.f37550c = jVar;
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        i iVar = new i(this.f37550c, bVar);
        iVar.f37549b = obj;
        return iVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC3326f<Object> interfaceC3326f, b<? super Unit> bVar) {
        return ((i) create(interfaceC3326f, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC3326f<? super Object> interfaceC3326f = (InterfaceC3326f) this.f37549b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f37548a;
        if (i10 == 0) {
            q.b(obj);
            this.f37549b = null;
            this.f37548a = 1;
            if (this.f37550c.h(interfaceC3326f, this) == coroutineSingletons) {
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
