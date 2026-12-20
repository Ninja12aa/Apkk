package p363we;

import kotlin.q;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: we.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0096@¢\u0006\u0002\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/FlowKt__LimitKt$collectWhile$collector$1", "Lkotlinx/coroutines/flow/FlowCollector;", "emit", "", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C3339t implements InterfaceC3326f<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f37095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3326f f37096b;

    /* JADX INFO: renamed from: we.t$a */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$lambda$0$$inlined$collectWhile$1", f = "Limit.kt", l = {142, 143}, m = "emit", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37098b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public Object f37100d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f37101e;

        public a(b bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            this.f37097a = obj;
            this.f37098b |= Integer.MIN_VALUE;
            return C3339t.this.emit(null, this);
        }
    }

    public C3339t(Function2 function2, InterfaceC3326f interfaceC3326f) {
        this.f37095a = function2;
        this.f37096b = interfaceC3326f;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p363we.InterfaceC3326f
    public final Object emit(Object obj, b<? super Unit> bVar) {
        a aVar;
        int i10;
        Object objInvoke;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i11 = aVar.f37098b;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f37098b = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object obj2 = aVar.f37097a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = aVar.f37098b;
        if (i12 != 0) {
            if (i12 == 1) {
                int i13 = aVar.f37101e;
                Object obj3 = aVar.f37100d;
                q.b(obj2);
                i10 = i13;
                obj = obj3;
                objInvoke = obj2;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj2);
            }
            return Unit.f31176a;
        }
        q.b(obj2);
        aVar.f37100d = obj;
        i10 = 0;
        aVar.f37101e = 0;
        aVar.f37098b = 1;
        objInvoke = this.f37095a.invoke(obj, aVar);
        if (objInvoke == coroutineSingletons) {
            return coroutineSingletons;
        }
        if (!((Boolean) objInvoke).booleanValue()) {
            throw new p379xe.a(this);
        }
        aVar.f37100d = null;
        aVar.f37101e = i10;
        aVar.f37098b = 2;
        if (this.f37096b.emit(obj, aVar) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }
}
