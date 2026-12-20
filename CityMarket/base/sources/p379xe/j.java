package p379xe;

import kotlinx.coroutines.channels.BufferOverflow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.a;
import p045cd.b;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.d;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.B;
import p348ve.w;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;
import p395ye.E;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b \u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u0002H\u00020\u0003B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001c\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H¤@¢\u0006\u0002\u0010\u0012J$\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u00112\u0006\u0010\u0014\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010\u0015J\u001c\u0010\u0016\u001a\u00020\u000f2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0018H\u0094@¢\u0006\u0002\u0010\u0019J\u001c\u0010\u001a\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0096@¢\u0006\u0002\u0010\u0012J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0004X\u0085\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lkotlinx/coroutines/flow/internal/ChannelFlowOperator;", "S", "T", "Lkotlinx/coroutines/flow/internal/ChannelFlow;", "flow", "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "<init>", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)V", "flowCollect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectWithContextUndispatched", "newContext", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectTo", "scope", "Lkotlinx/coroutines/channels/ProducerScope;", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collect", "toString", "", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class j<S, T> extends g<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final InterfaceC3325e<S> f37551d;

    /* JADX WARN: Multi-variable type inference failed */
    public j(@NotNull InterfaceC3325e<? extends S> interfaceC3325e, @NotNull CoroutineContext coroutineContext, int i10, @NotNull BufferOverflow bufferOverflow) {
        super(coroutineContext, i10, bufferOverflow);
        this.f37551d = interfaceC3325e;
    }

    @Override // p379xe.g
    @Nullable
    public final Object c(@NotNull w<? super T> wVar, @NotNull b<? super Unit> bVar) {
        Object objH = h(new u(wVar), bVar);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
    }

    @Override // p379xe.g, p363we.InterfaceC3325e
    @Nullable
    public final Object collect(@NotNull InterfaceC3326f<? super T> interfaceC3326f, @NotNull b<? super Unit> bVar) throws Throwable {
        if (this.f37539b == -3) {
            CoroutineContext f36328e = bVar.getF36328e();
            Boolean bool = Boolean.FALSE;
            a aVar = new a(1);
            CoroutineContext coroutineContext = this.f37538a;
            CoroutineContext coroutineContextK = !((Boolean) coroutineContext.q0(bool, aVar)).booleanValue() ? f36328e.k(coroutineContext) : B.a(f36328e, coroutineContext, false);
            if (Intrinsics.a(coroutineContextK, f36328e)) {
                Object objH = h(interfaceC3326f, bVar);
                return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f31176a;
            }
            d.a aVar2 = d.f31213f3;
            if (Intrinsics.a(coroutineContextK.j(aVar2), f36328e.j(aVar2))) {
                CoroutineContext f36328e2 = bVar.getF36328e();
                if (!(interfaceC3326f instanceof u) && !(interfaceC3326f instanceof q)) {
                    interfaceC3326f = new x(interfaceC3326f, f36328e2);
                }
                Object objA = h.a(coroutineContextK, interfaceC3326f, E.b(coroutineContextK), new i(this, null), bVar);
                return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : Unit.f31176a;
            }
        }
        Object objCollect = super.collect(interfaceC3326f, bVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
    }

    @Nullable
    public abstract Object h(@NotNull InterfaceC3326f<? super T> interfaceC3326f, @NotNull b<? super Unit> bVar);

    @Override // p379xe.g
    @NotNull
    public final String toString() {
        return this.f37551d + " -> " + super.toString();
    }
}
