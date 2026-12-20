package androidx.camera.camera2.pipe.internal;

import android.util.Log;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p316te.G;
import p316te.InterfaceC3301r0;
import p316te.V0;

/* JADX INFO: compiled from: CameraPipeLifetime.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.internal.CameraPipeLifetime$shutdownScope$1$2", f = "CameraPipeLifetime.kt", l = {119}, m = "invokeSuspend", v = 1)
public final class f extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CameraPipeLifetime f13207b;

    /* JADX INFO: compiled from: CameraPipeLifetime.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.internal.CameraPipeLifetime$shutdownScope$1$2$1", f = "CameraPipeLifetime.kt", l = {121}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f13208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ CameraPipeLifetime f13209b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(CameraPipeLifetime cameraPipeLifetime, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f13209b = cameraPipeLifetime;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(this.f13209b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13208a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                G.i.f2339a.getClass();
                if (G.i.f2340b) {
                    Log.d("CXCP", "Cancelling CameraPipe root Job...");
                }
                InterfaceC3301r0 interfaceC3301r0 = this.f13209b.f13163a;
                this.f13208a = 1;
                InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                interfaceC3301r0.b(null);
                Object objN = interfaceC3301r0.n(this);
                if (objN != coroutineSingletons) {
                    objN = Unit.f31176a;
                }
                if (objN == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(CameraPipeLifetime cameraPipeLifetime, p045cd.b<? super f> bVar) {
        super(2, bVar);
        this.f13207b = cameraPipeLifetime;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        return new f(this.f13207b, bVar);
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
        return ((f) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    @Override // p077ed.a
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = this.f13206a;
        if (i10 == 0) {
            kotlin.q.b(obj);
            a aVar = new a(this.f13207b, null);
            this.f13206a = 1;
            obj = V0.c(3000L, aVar, this);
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
