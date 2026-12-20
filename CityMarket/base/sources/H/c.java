package H;

import G.C;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p316te.H;
import p316te.M;

/* JADX INFO: compiled from: CameraGraphImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "LG/C;", "it", "Lte/M;", "<anonymous>", "(LG/C;)Lte/M;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.graph.CameraGraphImpl$withSessionLockAsync$1", f = "CameraGraphImpl.kt", l = {344}, m = "invokeSuspend", v = 1)
public final class c extends p077ed.i implements Function2<C, p045cd.b<? super M<Object>>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2<G, p045cd.b<? super M<Object>>, Object> f2534b;

    /* JADX INFO: compiled from: CameraGraphImpl.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lte/G;", "Lte/M;", "<anonymous>", "(Lte/G;)Lte/M;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.graph.CameraGraphImpl$withSessionLockAsync$1$1", f = "CameraGraphImpl.kt", l = {344}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<G, p045cd.b<? super M<Object>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f2536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Function2<G, p045cd.b<? super M<Object>>, Object> f2537c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super G, ? super p045cd.b<? super M<Object>>, ? extends Object> function2, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f2537c = function2;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            a aVar = new a(this.f2537c, bVar);
            aVar.f2536b = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super M<Object>> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f2535a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                G g10 = (G) this.f2536b;
                this.f2535a = 1;
                obj = this.f2537c.invoke(g10, this);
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
    public c(Function2<? super G, ? super p045cd.b<? super M<Object>>, ? extends Object> function2, p045cd.b<? super c> bVar) {
        super(2, bVar);
        this.f2534b = function2;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new c(this.f2534b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(C c10, p045cd.b<? super M<Object>> bVar) {
        return ((c) create(c10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f2533a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            a aVar = new a(this.f2534b, null);
            this.f2533a = 1;
            obj = H.c(aVar, this);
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
