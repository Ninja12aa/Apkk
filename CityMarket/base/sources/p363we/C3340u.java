package p363we;

import kotlin.q;
import p045cd.b;
import p077ed.e;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p203md.n;

/* JADX INFO: renamed from: we.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u00042\u0006\u0010\u0005\u001a\u0002H\u0003H\n"}, d2 = {"<anonymous>", "", "R", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "it"}, k = 3, mv = {2, 2, 0}, xi = 48)
@e(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", l = {213, 213}, m = "invokeSuspend", v = 1)
public final class C3340u extends i implements n<InterfaceC3326f<Object>, Object, b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC3326f f37102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f37103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ InterfaceC3326f f37104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f37105d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function2<Object, b<Object>, Object> f37106e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3340u(Function2<Object, ? super b<Object>, ? extends Object> function2, b<? super C3340u> bVar) {
        super(3, bVar);
        this.f37106e = function2;
    }

    @Override // p203md.n
    public final Object a(InterfaceC3326f<Object> interfaceC3326f, Object obj, b<? super Unit> bVar) {
        C3340u c3340u = new C3340u(this.f37106e, bVar);
        c3340u.f37104c = interfaceC3326f;
        c3340u.f37105d = obj;
        return c3340u.invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        InterfaceC3326f interfaceC3326f = this.f37104c;
        Object obj2 = this.f37105d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f37103b;
        if (i10 != 0) {
            if (i10 == 1) {
                interfaceC3326f = this.f37102a;
                q.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
        q.b(obj);
        this.f37104c = null;
        this.f37105d = null;
        this.f37102a = interfaceC3326f;
        this.f37103b = 1;
        obj = this.f37106e.invoke(obj2, this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        this.f37104c = null;
        this.f37105d = null;
        this.f37102a = null;
        this.f37103b = 2;
        if (interfaceC3326f.emit(obj, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.f31176a;
    }
}
