package androidx.camera.camera2.impl;

import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.C3279g;
import p316te.C3304t;
import p316te.InterfaceC3301r0;

/* JADX INFO: compiled from: UseCaseThreads.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.impl.UseCaseCameraImpl$close$$inlined$confineLaunch$1", f = "UseCaseCamera.kt", l = {208}, m = "invokeSuspend", v = 1)
public final class S0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11889a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0 f11890b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(p045cd.b bVar, T0 t10) {
        super(2, bVar);
        this.f11890b = t10;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new S0(bVar, this.f11890b);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
        return ((S0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Exception {
        C3304t c3304tB;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f11889a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            String str = C1306c.f12063a;
            if (androidx.camera.core.h0.e(3, "CXCP")) {
                Log.d(C1306c.f12063a, "Closing " + this.f11890b);
            }
            T0 t10 = this.f11890b;
            O.l0 l0Var = t10.f11896c;
            B.y yVar = t10.f11894a;
            if (yVar.f310e.a()) {
                yVar.a().close();
            }
            k1 k1Var = (k1) this.f11890b.f11903j.getValue();
            synchronized (k1Var.f12244e) {
                try {
                    c3304tB = k1Var.f12248i;
                    if (c3304tB == null) {
                        p316te.N n10 = k1Var.f12245f;
                        if (n10 != null) {
                            InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                            n10.b(null);
                        }
                        k1Var.f12242c.a();
                        k1Var.f12247h = null;
                        c3304tB = C3279g.b();
                        k1Var.f12248i = c3304tB;
                        k1Var.f();
                    } else if (androidx.camera.core.h0.e(5, "CXCP")) {
                        Log.w(C1306c.f12063a, "UseCaseSurfaceManager is already stopping!");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f11889a = 1;
            if (c3304tB.y(this) == coroutineSingletons) {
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
