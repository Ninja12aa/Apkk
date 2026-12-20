package p363we;

import kotlin.q;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.I;

/* JADX INFO: renamed from: we.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C3343x implements InterfaceC3326f<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f37109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f37110b;

    /* JADX INFO: renamed from: we.x$a */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__ReduceKt$first$$inlined$collectWhile$2", f = "Reduce.kt", l = {142}, m = "emit", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37111a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37112b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f37114d;

        public a(b bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            this.f37111a = obj;
            this.f37112b |= Integer.MIN_VALUE;
            return C3343x.this.emit(null, this);
        }
    }

    public C3343x(Function2 function2, I i10) {
        this.f37109a = function2;
        this.f37110b = i10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p363we.InterfaceC3326f
    public final Object emit(Object obj, b<? super Unit> bVar) {
        a aVar;
        T t10;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i10 = aVar.f37112b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f37112b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object objInvoke = aVar.f37111a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f37112b;
        if (i11 == 0) {
            q.b(objInvoke);
            aVar.f37114d = obj;
            aVar.f37112b = 1;
            objInvoke = this.f37109a.invoke(obj, aVar);
            if (objInvoke == coroutineSingletons) {
                t10 = obj;
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = aVar.f37114d;
            q.b(objInvoke);
            t10 = obj2;
        }
        t10 = obj;
        if (!((Boolean) objInvoke).booleanValue()) {
            return Unit.f31176a;
        }
        this.f37110b.f31220a = t10;
        throw new p379xe.a(this);
    }
}
