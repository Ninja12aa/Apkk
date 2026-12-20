package p363we;

import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p045cd.b;
import p077ed.c;
import p077ed.e;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p379xe.s;

/* JADX INFO: renamed from: we.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Flow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0086@¢\u0006\u0002\u0010\nJ\u001c\u0010\u000b\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\tH¦@¢\u0006\u0002\u0010\n¨\u0006\f"}, d2 = {"Lkotlinx/coroutines/flow/AbstractFlow;", "T", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "<init>", "()V", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectSafely", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractC3321a<T> implements InterfaceC3325e<T> {

    /* JADX INFO: renamed from: we.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Flow.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @e(c = "kotlinx.coroutines.flow.AbstractFlow", f = "Flow.kt", l = {226}, m = "collect", v = 1)
    public static final class C0486a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public s f37015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f37016b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ AbstractC3321a<T> f37017c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37018d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0486a(AbstractC3321a<T> abstractC3321a, b<? super C0486a> bVar) {
            super(bVar);
            this.f37017c = abstractC3321a;
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37016b = obj;
            this.f37018d |= Integer.MIN_VALUE;
            return this.f37017c.collect(null, this);
        }
    }

    @Nullable
    public abstract Object c(@NotNull s sVar, @NotNull C0486a c0486a);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p363we.InterfaceC3325e
    @Nullable
    public final Object collect(@NotNull InterfaceC3326f<? super T> interfaceC3326f, @NotNull b<? super Unit> bVar) throws Throwable {
        C0486a c0486a;
        Throwable th;
        s sVar;
        if (bVar instanceof C0486a) {
            c0486a = (C0486a) bVar;
            int i10 = c0486a.f37018d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0486a.f37018d = i10 - Integer.MIN_VALUE;
            } else {
                c0486a = new C0486a(this, bVar);
            }
        } else {
            c0486a = new C0486a(this, bVar);
        }
        Object obj = c0486a.f37016b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = c0486a.f37018d;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sVar = c0486a.f37015a;
            try {
                q.b(obj);
                sVar.releaseIntercepted();
                return Unit.f31176a;
            } catch (Throwable th2) {
                th = th2;
                sVar.releaseIntercepted();
                throw th;
            }
        }
        q.b(obj);
        s sVar2 = new s(interfaceC3326f, c0486a.getF36282c());
        try {
            c0486a.f37015a = sVar2;
            c0486a.f37018d = 1;
            if (c(sVar2, c0486a) == coroutineSingletons) {
                return coroutineSingletons;
            }
            sVar = sVar2;
            sVar.releaseIntercepted();
            return Unit.f31176a;
        } catch (Throwable th3) {
            th = th3;
            sVar = sVar2;
            sVar.releaseIntercepted();
            throw th;
        }
    }
}
