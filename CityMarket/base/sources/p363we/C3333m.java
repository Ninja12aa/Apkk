package p363we;

import kotlin.q;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p379xe.s;

/* JADX INFO: renamed from: we.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C3333m implements InterfaceC3325e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f37057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3325e f37058b;

    /* JADX INFO: renamed from: we.m$a */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {115, 119}, m = "collect", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37059a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37060b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public InterfaceC3326f f37062d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public s f37063e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f37064f;

        public a(b bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            this.f37059a = obj;
            this.f37060b |= Integer.MIN_VALUE;
            return C3333m.this.collect(null, this);
        }
    }

    public C3333m(Function2 function2, InterfaceC3325e interfaceC3325e) {
        this.f37057a = function2;
        this.f37058b = interfaceC3325e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [ed.c] */
    /* JADX WARN: Type inference failed for: r2v3, types: [ed.c] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // p363we.InterfaceC3325e
    public final Object collect(InterfaceC3326f<? super Object> interfaceC3326f, b<? super Unit> bVar) {
        a aVar;
        int i10;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i11 = aVar.f37060b;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f37060b = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object obj = aVar.f37059a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r10 = aVar.f37060b;
        try {
            if (r10 != 0) {
                if (r10 == 1) {
                    int i12 = aVar.f37064f;
                    s sVar = aVar.f37063e;
                    InterfaceC3326f<? super Object> interfaceC3326f2 = aVar.f37062d;
                    q.b(obj);
                    i10 = i12;
                    interfaceC3326f = interfaceC3326f2;
                    r10 = sVar;
                } else {
                    if (r10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                return Unit.f31176a;
            }
            q.b(obj);
            s sVar2 = new s(interfaceC3326f, aVar.getF36328e());
            Function2 function2 = this.f37057a;
            aVar.f37062d = interfaceC3326f;
            aVar.f37063e = sVar2;
            i10 = 0;
            aVar.f37064f = 0;
            aVar.f37060b = 1;
            Object objInvoke = function2.invoke(sVar2, aVar);
            r10 = sVar2;
            if (objInvoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            r10.releaseIntercepted();
            aVar.f37062d = null;
            aVar.f37063e = null;
            aVar.f37064f = i10;
            aVar.f37060b = 2;
            if (this.f37058b.collect(interfaceC3326f, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        } catch (Throwable th) {
            r10.releaseIntercepted();
            throw th;
        }
    }
}
