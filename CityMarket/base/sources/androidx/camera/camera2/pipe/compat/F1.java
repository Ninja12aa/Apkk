package androidx.camera.camera2.pipe.compat;

import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: VirtualCamera.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.VirtualCameraState$connect$2$1", f = "VirtualCamera.kt", l = {177}, m = "invokeSuspend", v = 1)
public final class F1 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3325e<J0> f12547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ G1 f12548c;

    /* JADX INFO: compiled from: VirtualCamera.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a<T> implements InterfaceC3326f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ G1 f12549a;

        public a(G1 g10) {
            this.f12549a = g10;
        }

        @Override // p363we.InterfaceC3326f
        public final Object emit(Object obj, p045cd.b bVar) {
            J0 j10 = (J0) obj;
            G1 g10 = this.f12549a;
            synchronized (g10.f12556e) {
                try {
                    if (j10 instanceof M0) {
                        E0 e10 = ((M0) j10).f12612a;
                        Intrinsics.d(e10, "null cannot be cast to non-null type androidx.camera.camera2.pipe.compat.AndroidCameraDevice");
                        C1 c10 = new C1((C1365e) e10);
                        g10.f12558g = c10;
                        g10.b(new M0(c10));
                    } else {
                        g10.b(j10);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public F1(InterfaceC3325e<? extends J0> interfaceC3325e, G1 g10, p045cd.b<? super F1> bVar) {
        super(2, bVar);
        this.f12547b = interfaceC3325e;
        this.f12548c = g10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new F1(this.f12547b, this.f12548c, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((F1) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f12546a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            a aVar = new a(this.f12548c);
            this.f12546a = 1;
            if (this.f12547b.collect(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.q.b(obj);
        }
        return Unit.f31176a;
    }
}
