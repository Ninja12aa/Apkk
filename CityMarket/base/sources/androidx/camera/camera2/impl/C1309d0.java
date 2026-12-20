package androidx.camera.camera2.impl;

import java.util.List;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$runOnSequentialList$2$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {108, 110}, m = "invokeSuspend", v = 1)
public final class C1309d0 extends p077ed.i implements Function2<p316te.G, p045cd.b<Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p316te.M<List<p316te.M<Object>>> f12124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12125c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1309d0(p316te.M<? extends List<? extends p316te.M<Object>>> m10, int i10, p045cd.b<? super C1309d0> bVar) {
        super(2, bVar);
        this.f12124b = m10;
        this.f12125c = i10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1309d0(this.f12124b, this.f12125c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<Object> bVar) {
        return ((C1309d0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12123a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            this.f12123a = 1;
            obj = this.f12124b.E(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
                return obj;
            }
            kotlin.q.b(obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i11 = this.f12125c;
        if (i11 >= size) {
            return null;
        }
        p316te.M m10 = (p316te.M) list.get(i11);
        this.f12123a = 2;
        Object objE = m10.E(this);
        return objE == coroutineSingletons ? coroutineSingletons : objE;
    }
}
