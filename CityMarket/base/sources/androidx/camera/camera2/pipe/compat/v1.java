package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p363we.C3327g;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Landroidx/camera/camera2/pipe/compat/J;", "<anonymous>", "(Lte/G;)Landroidx/camera/camera2/pipe/compat/J;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.RetryingCameraStateOpenerImpl$openAndAwaitCameraWithRetry$2", f = "RetryingCameraStateOpener.kt", l = {497, 503}, m = "invokeSuspend", v = 1)
public final class v1 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super J>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1371g f13077a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f13078b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ u1 f13079c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f13080d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1391p0 f13081e;

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/J0;", "it", "", "<anonymous>", "(Landroidx/camera/camera2/pipe/compat/J0;)Z"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.RetryingCameraStateOpenerImpl$openAndAwaitCameraWithRetry$2$cameraState$1", f = "RetryingCameraStateOpener.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<J0, p045cd.b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f13082a;

        public a(p045cd.b<? super a> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            a aVar = new a(bVar);
            aVar.f13082a = obj;
            return aVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(J0 j10, p045cd.b<? super Boolean> bVar) {
            return ((a) create(j10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            return Boolean.valueOf(!Intrinsics.a((J0) this.f13082a, Q0.f12721a));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(u1 u1Var, String str, InterfaceC1391p0 interfaceC1391p0, p045cd.b<? super v1> bVar) {
        super(2, bVar);
        this.f13079c = u1Var;
        this.f13080d = str;
        this.f13081e = interfaceC1391p0;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new v1(this.f13079c, this.f13080d, this.f13081e, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super J> bVar) {
        return ((v1) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:28:0x008b  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b6  */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x008b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00b6, please report this as an issue */
    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) throws Exception {
        C1371g c1371g;
        J0 j10;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f13078b;
        String str = this.f13080d;
        if (i10 != 0) {
            if (i10 == 1) {
                kotlin.q.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1371g = this.f13077a;
                kotlin.q.b(obj);
            }
            j10 = (J0) obj;
            if (j10 instanceof M0) {
                G.i.f2339a.getClass();
                if (G.i.f2341c) {
                    Log.i("CXCP", ((Object) C0575p.c(str)) + " opened successfully.");
                }
                return new J(((M0) j10).f12612a, c1371g);
            }
            G.i.f2339a.getClass();
            if (G.i.f2343e) {
                Log.e("CXCP", "Failed to open " + ((Object) C0575p.c(str)) + '!');
            }
            return new J(null, null);
        }
        kotlin.q.b(obj);
        this.f13078b = 1;
        obj = this.f13079c.a(str, this.f13081e, new Je.z(3), this);
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        C1371g c1371g2 = ((C1367e1) obj).f12861a;
        if (c1371g2 == null) {
            G.i.f2339a.getClass();
            if (G.i.f2343e) {
                Log.e("CXCP", "Failed to open " + ((Object) C0575p.c(str)) + '!');
            }
            return new J(null, null);
        }
        a aVar = new a(null);
        this.f13077a = c1371g2;
        this.f13078b = 2;
        Object objE = C3327g.e(c1371g2.f12895u, aVar, this);
        if (objE == coroutineSingletons) {
            return coroutineSingletons;
        }
        c1371g = c1371g2;
        obj = objE;
        j10 = (J0) obj;
        if (j10 instanceof M0) {
            G.i.f2339a.getClass();
            if (G.i.f2341c) {
                Log.i("CXCP", ((Object) C0575p.c(str)) + " opened successfully.");
            }
            return new J(((M0) j10).f12612a, c1371g);
        }
        G.i.f2339a.getClass();
        if (G.i.f2343e) {
            Log.e("CXCP", "Failed to open " + ((Object) C0575p.c(str)) + '!');
        }
        return new J(null, null);
    }
}
