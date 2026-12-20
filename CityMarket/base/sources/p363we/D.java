package p363we;

import kotlin.q;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\b"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core", "kotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$$inlined$unsafeFlow$1"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class D implements InterfaceC3325e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3325e f36936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f36937b;

    /* JADX INFO: compiled from: Emitters.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a<T> implements InterfaceC3326f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3326f f36938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Function2 f36939b;

        /* JADX INFO: renamed from: we.D$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @e(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {217, 218}, m = "emit", v = 1)
        public static final class C0484a extends c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f36940a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public int f36941b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Object f36943d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public InterfaceC3326f f36944e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f36945f;

            public C0484a(b bVar) {
                super(bVar);
            }

            @Override // p077ed.a
            public final Object invokeSuspend(Object obj) {
                this.f36940a = obj;
                this.f36941b |= Integer.MIN_VALUE;
                return a.this.emit(null, this);
            }
        }

        public a(InterfaceC3326f interfaceC3326f, Function2 function2) {
            this.f36938a = interfaceC3326f;
            this.f36939b = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p363we.InterfaceC3326f
        public final Object emit(T t10, b<? super Unit> bVar) {
            C0484a c0484a;
            InterfaceC3326f interfaceC3326f;
            int i10;
            if (bVar instanceof C0484a) {
                c0484a = (C0484a) bVar;
                int i11 = c0484a.f36941b;
                if ((i11 & Integer.MIN_VALUE) != 0) {
                    c0484a.f36941b = i11 - Integer.MIN_VALUE;
                } else {
                    c0484a = new C0484a(bVar);
                }
            } else {
                c0484a = new C0484a(bVar);
            }
            Object obj = c0484a.f36940a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i12 = c0484a.f36941b;
            if (i12 != 0) {
                if (i12 == 1) {
                    int i13 = c0484a.f36945f;
                    interfaceC3326f = c0484a.f36944e;
                    Object obj2 = c0484a.f36943d;
                    q.b(obj);
                    i10 = i13;
                    t10 = (T) obj2;
                } else {
                    if (i12 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                return Unit.f31176a;
            }
            q.b(obj);
            c0484a.f36943d = t10;
            interfaceC3326f = this.f36938a;
            c0484a.f36944e = interfaceC3326f;
            i10 = 0;
            c0484a.f36945f = 0;
            c0484a.f36941b = 1;
            if (this.f36939b.invoke(t10, c0484a) == coroutineSingletons) {
                return coroutineSingletons;
            }
            c0484a.f36943d = null;
            c0484a.f36944e = null;
            c0484a.f36945f = i10;
            c0484a.f36941b = 2;
            if (interfaceC3326f.emit(t10, c0484a) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        }
    }

    public D(InterfaceC3325e interfaceC3325e, Function2 function2) {
        this.f36936a = interfaceC3325e;
        this.f36937b = function2;
    }

    @Override // p363we.InterfaceC3325e
    public final Object collect(InterfaceC3326f<? super Object> interfaceC3326f, b bVar) {
        Object objCollect = this.f36936a.collect(new a(interfaceC3326f, this.f36937b), bVar);
        return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
    }
}
