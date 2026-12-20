package p363we;

import kotlin.q;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p203md.n;

/* JADX INFO: renamed from: we.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C3334n implements InterfaceC3325e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3325e f37065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f37066b;

    /* JADX INFO: renamed from: we.n$a */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", l = {112, 113}, m = "collect", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37067a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37068b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public InterfaceC3326f f37070d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f37071e;

        public a(b bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            this.f37067a = obj;
            this.f37068b |= Integer.MIN_VALUE;
            return C3334n.this.collect(null, this);
        }
    }

    public C3334n(InterfaceC3325e interfaceC3325e, n nVar) {
        this.f37065a = interfaceC3325e;
        this.f37066b = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p363we.InterfaceC3325e
    public final Object collect(InterfaceC3326f<? super Object> interfaceC3326f, b<? super Unit> bVar) {
        a aVar;
        int i10;
        Object objB;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i11 = aVar.f37068b;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f37068b = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object obj = aVar.f37067a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = aVar.f37068b;
        if (i12 != 0) {
            if (i12 == 1) {
                int i13 = aVar.f37071e;
                InterfaceC3326f<? super Object> interfaceC3326f2 = aVar.f37070d;
                q.b(obj);
                i10 = i13;
                interfaceC3326f = interfaceC3326f2;
                objB = obj;
            } else {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
        q.b(obj);
        aVar.f37070d = interfaceC3326f;
        i10 = 0;
        aVar.f37071e = 0;
        aVar.f37068b = 1;
        objB = C3327g.b(this.f37065a, interfaceC3326f, aVar);
        if (objB == coroutineSingletons) {
            return coroutineSingletons;
        }
        Throwable th = (Throwable) objB;
        if (th != null) {
            aVar.f37070d = null;
            aVar.f37071e = i10;
            aVar.f37068b = 2;
            if (this.f37066b.a(interfaceC3326f, th, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f31176a;
    }
}
