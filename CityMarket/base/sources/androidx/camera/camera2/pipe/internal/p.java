package androidx.camera.camera2.pipe.internal;

import G.C;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p316te.J;
import p316te.M;

/* JADX INFO: compiled from: GraphSessionLock.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.internal.GraphSessionLock$withTokenInAsync$1", f = "GraphSessionLock.kt", l = {105, 64, 67}, m = "invokeSuspend", v = 1)
public final class p extends p077ed.i implements Function2<G, p045cd.b<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ce.d f13248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q f13249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f13250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f13251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f13252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2<C, p045cd.b<? super M<Object>>, Object> f13253f;

    /* JADX INFO: compiled from: GraphSessionLock.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "LG/C;", "token", "Lte/M;", "<anonymous>", "(LG/C;)Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.internal.GraphSessionLock$withTokenInAsync$1$deferred$1", f = "GraphSessionLock.kt", l = {64}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<C, p045cd.b<? super M<Object>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f13255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2<C, p045cd.b<? super M<Object>>, Object> f13256c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super C, ? super p045cd.b<? super M<Object>>, ? extends Object> function2, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f13256c = function2;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            a aVar = new a(this.f13256c, bVar);
            aVar.f13255b = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(C c10, p045cd.b<? super M<Object>> bVar) {
            return ((a) create(c10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13254a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                C c10 = (C) this.f13255b;
                this.f13254a = 1;
                obj = this.f13256c.invoke(c10, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p(q qVar, Function2<? super C, ? super p045cd.b<? super M<Object>>, ? extends Object> function2, p045cd.b<? super p> bVar) {
        super(2, bVar);
        this.f13252e = qVar;
        this.f13253f = function2;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        p pVar = new p(this.f13252e, this.f13253f, bVar);
        pVar.f13251d = obj;
        return pVar;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<Object> bVar) {
        return ((p) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x007d A[RETURN] */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        G g10;
        q qVar;
        Ce.d dVar;
        G g11;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f13250c;
        if (i10 != 0) {
            if (i10 == 1) {
                qVar = this.f13249b;
                dVar = this.f13248a;
                G g12 = (G) this.f13251d;
                kotlin.q.b(obj);
                g10 = g12;
            } else if (i10 == 2) {
                g11 = (G) this.f13251d;
                kotlin.q.b(obj);
                J.c(g11.getF15310b());
                this.f13251d = null;
                this.f13250c = 3;
                obj = ((M) obj).E(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            return obj;
        }
        kotlin.q.b(obj);
        g10 = (G) this.f13251d;
        qVar = this.f13252e;
        Ce.d dVar2 = qVar.f13257a;
        this.f13251d = g10;
        this.f13248a = dVar2;
        this.f13249b = qVar;
        this.f13250c = 1;
        if (G.m.a(dVar2, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        dVar = dVar2;
        G.j jVar = new G.j(dVar);
        a aVar = new a(this.f13253f, null);
        this.f13251d = g10;
        this.f13248a = null;
        this.f13249b = null;
        this.f13250c = 2;
        Object objA = q.a(qVar, jVar, aVar, this);
        if (objA == coroutineSingletons) {
            return coroutineSingletons;
        }
        g11 = g10;
        obj = objA;
        J.c(g11.getF15310b());
        this.f13251d = null;
        this.f13250c = 3;
        obj = ((M) obj).E(this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        return obj;
    }
}
