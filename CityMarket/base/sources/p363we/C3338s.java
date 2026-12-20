package p363we;

import kotlin.q;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.J;

/* JADX INFO: renamed from: we.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C3338s implements InterfaceC3325e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3325e f37089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f37090b;

    /* JADX INFO: renamed from: we.s$a */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$takeWhile$$inlined$unsafeFlow$1", f = "Limit.kt", l = {123}, m = "collect", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37092b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public C3339t f37094d;

        public a(b bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            this.f37091a = obj;
            this.f37092b |= Integer.MIN_VALUE;
            return C3338s.this.collect(null, this);
        }
    }

    public C3338s(InterfaceC3325e interfaceC3325e, Function2 function2) {
        this.f37089a = interfaceC3325e;
        this.f37090b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p363we.InterfaceC3325e
    public final Object collect(InterfaceC3326f<? super Object> interfaceC3326f, b<? super Unit> bVar) {
        a aVar;
        C3339t c3339t;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i10 = aVar.f37092b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f37092b = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object obj = aVar.f37091a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f37092b;
        if (i11 == 0) {
            q.b(obj);
            InterfaceC3325e interfaceC3325e = this.f37089a;
            C3339t c3339t2 = new C3339t(this.f37090b, interfaceC3326f);
            try {
                aVar.f37094d = c3339t2;
                aVar.f37092b = 1;
                if (interfaceC3325e.collect(c3339t2, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } catch (p379xe.a e10) {
                e = e10;
                c3339t = c3339t2;
                if (e.f37525a == c3339t) {
                    throw e;
                }
                J.c(aVar.getF37585b());
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3339t = aVar.f37094d;
            try {
                q.b(obj);
            } catch (p379xe.a e11) {
                e = e11;
                if (e.f37525a == c3339t) {
                    throw e;
                }
                J.c(aVar.getF37585b());
            }
        }
        return Unit.f31176a;
    }
}
