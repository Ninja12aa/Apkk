package p363we;

import B8.h;
import java.io.Serializable;
import kotlin.q;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p203md.n;
import p379xe.s;

/* JADX INFO: renamed from: we.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SafeCollector.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0096@¢\u0006\u0002\u0010\u0006¨\u0006\u0007¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/Flow;", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class C3332l implements InterfaceC3325e<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3325e f37049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f37050b;

    /* JADX INFO: renamed from: we.l$a */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {113, 120, 127}, m = "collect", v = 1)
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f37051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f37052b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public InterfaceC3326f f37054d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Serializable f37055e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f37056f;

        public a(b bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            this.f37051a = obj;
            this.f37052b |= Integer.MIN_VALUE;
            return C3332l.this.collect(null, this);
        }
    }

    public C3332l(InterfaceC3325e interfaceC3325e, n nVar) {
        this.f37049a = interfaceC3325e;
        this.f37050b = nVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p363we.InterfaceC3325e
    public final Object collect(InterfaceC3326f<? super Object> interfaceC3326f, b<? super Unit> bVar) {
        a aVar;
        int i10;
        a0 a0Var;
        s sVar;
        s sVar2;
        if (bVar instanceof a) {
            aVar = (a) bVar;
            int i11 = aVar.f37052b;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                aVar.f37052b = i11 - Integer.MIN_VALUE;
            } else {
                aVar = new a(bVar);
            }
        } else {
            aVar = new a(bVar);
        }
        Object obj = aVar.f37051a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = aVar.f37052b;
        n nVar = this.f37050b;
        if (i12 == 0) {
            q.b(obj);
            i10 = 0;
            try {
                InterfaceC3325e interfaceC3325e = this.f37049a;
                aVar.f37054d = interfaceC3326f;
                aVar.f37056f = 0;
                aVar.f37052b = 1;
                if (interfaceC3325e.collect(interfaceC3326f, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                sVar = new s(interfaceC3326f, aVar.getF37585b());
                aVar.f37054d = null;
                aVar.f37055e = sVar;
                aVar.f37056f = i10;
                aVar.f37052b = 3;
                if (nVar.a(sVar, null, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                sVar2 = sVar;
                sVar2.releaseIntercepted();
                return Unit.f31176a;
            } catch (Throwable th) {
                th = th;
                a0Var = new a0(th);
                aVar.f37054d = null;
                aVar.f37055e = th;
                aVar.f37056f = i10;
                aVar.f37052b = 2;
                if (h.l(a0Var, nVar, th, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                throw th;
            }
        }
        if (i12 != 1) {
            if (i12 == 2) {
                Throwable th2 = (Throwable) aVar.f37055e;
                q.b(obj);
                throw th2;
            }
            if (i12 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar2 = (s) aVar.f37055e;
            try {
                q.b(obj);
                sVar2.releaseIntercepted();
                return Unit.f31176a;
            } catch (Throwable th3) {
                th = th3;
                sVar2.releaseIntercepted();
                throw th;
            }
        }
        int i13 = aVar.f37056f;
        InterfaceC3326f<? super Object> interfaceC3326f2 = aVar.f37054d;
        try {
            q.b(obj);
            i10 = i13;
            interfaceC3326f = interfaceC3326f2;
            sVar = new s(interfaceC3326f, aVar.getF37585b());
            try {
                aVar.f37054d = null;
                aVar.f37055e = sVar;
                aVar.f37056f = i10;
                aVar.f37052b = 3;
                if (nVar.a(sVar, null, aVar) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                sVar2 = sVar;
                sVar2.releaseIntercepted();
                return Unit.f31176a;
            } catch (Throwable th4) {
                th = th4;
                sVar2 = sVar;
                sVar2.releaseIntercepted();
                throw th;
            }
        } catch (Throwable th5) {
            i10 = i13;
            th = th5;
            a0Var = new a0(th);
            aVar.f37054d = null;
            aVar.f37055e = th;
            aVar.f37056f = i10;
            aVar.f37052b = 2;
            if (h.l(a0Var, nVar, th, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            throw th;
        }
    }
}
