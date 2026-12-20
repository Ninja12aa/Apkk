package p316te;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.q;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: te.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Interruptible.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.InterruptibleKt$runInterruptible$2", f = "Interruptible.kt", l = {}, m = "invokeSuspend", v = 1)
public final class C3296o0 extends i implements Function2<G, b<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f36334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function0<Object> f36335b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3296o0(Function0<Object> function0, b<? super C3296o0> bVar) {
        super(2, bVar);
        this.f36335b = function0;
    }

    @Override // p077ed.a
    public final b<Unit> create(Object obj, b<?> bVar) {
        C3296o0 c3296o0 = new C3296o0(this.f36335b, bVar);
        c3296o0.f36334a = obj;
        return c3296o0;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, b<Object> bVar) {
        return ((C3296o0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        G g10 = (G) this.f36334a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        q.b(obj);
        CoroutineContext f26649a = g10.getF15310b();
        Function0<Object> function0 = this.f36335b;
        try {
            R0 r10 = new R0();
            InterfaceC3301r0 interfaceC3301r0 = (InterfaceC3301r0) f26649a.j(InterfaceC3301r0.f36340i3);
            if (interfaceC3301r0 == null) {
                throw new IllegalStateException(("Current context doesn't contain Job in it: " + f26649a).toString());
            }
            r10.f36265f = J.f(interfaceC3301r0, true, r10);
            do {
                atomicIntegerFieldUpdater = R0.f36263g;
                i10 = atomicIntegerFieldUpdater.get(r10);
                if (i10 != 0) {
                    if (i10 == 2 || i10 == 3) {
                        break;
                        break;
                    }
                    R0.m(i10);
                    throw null;
                }
            } while (!atomicIntegerFieldUpdater.compareAndSet(r10, i10, 0));
            try {
                return function0.invoke();
            } finally {
                r10.l();
            }
        } catch (InterruptedException e10) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e10);
        }
    }
}
