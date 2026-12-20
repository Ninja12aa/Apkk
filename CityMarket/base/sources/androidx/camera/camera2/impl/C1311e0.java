package androidx.camera.camera2.impl;

import java.util.Collection;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3304t;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.e0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$updateRepeatingRequestAsync$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
public final class C1311e0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1307c0 f12136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f12137c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Collection f12138d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1311e0(C1307c0 c1307c0, p045cd.b bVar, boolean z10, Collection collection) {
        super(2, bVar);
        this.f12136b = c1307c0;
        this.f12137c = z10;
        this.f12138d = collection;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new C1311e0(this.f12136b, bVar, this.f12137c, this.f12138d);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((C1311e0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12135a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            p316te.M mC = C1307c0.n(this.f12136b).c(this.f12138d, this.f12137c);
            this.f12135a = 1;
            obj = ((C3304t) mC).y(this);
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
