package androidx.camera.camera2.pipe.compat;

import E.C0575p;
import android.util.Log;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3304t;
import p316te.InterfaceC3302s;
import p363we.C3322b;
import p363we.InterfaceC3326f;
import p395ye.C3391d;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/camera/camera2/pipe/compat/N;", "Landroidx/camera/camera2/pipe/compat/B0$a;", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class N implements B0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C3391d f12613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList<InterfaceC3302s<Unit>> f12614b;

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.Camera2CameraAvailabilityMonitor$startMonitoring$2$1", f = "RetryingCameraStateOpener.kt", l = {170}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12615a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ M f12616b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f12617c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ N f12618d;

        /* JADX INFO: renamed from: androidx.camera.camera2.pipe.compat.N$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0166a<T> implements InterfaceC3326f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ String f12619a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ N f12620b;

            public C0166a(String str, N n10) {
                this.f12619a = str;
                this.f12620b = n10;
            }

            @Override // p363we.InterfaceC3326f
            public final Object emit(Object obj, p045cd.b bVar) {
                String str = ((C0575p) obj).f1442a;
                int i10 = C0575p.f1441b;
                if (Intrinsics.a(str, this.f12619a)) {
                    G.i.f2339a.getClass();
                    if (G.i.f2340b) {
                        Log.d("CXCP", ((Object) C0575p.c(str)) + " has become available! Notifying listeners...");
                    }
                    Iterator<InterfaceC3302s<Unit>> it = this.f12620b.f12614b.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().f0(Unit.f31176a);
                    }
                }
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(M m10, String str, N n10, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f12616b = m10;
            this.f12617c = str;
            this.f12618d = n10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(this.f12616b, this.f12617c, this.f12618d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12615a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                C3322b c3322b = this.f12616b.f12607d;
                C0166a c0166a = new C0166a(this.f12617c, this.f12618d);
                this.f12615a = 1;
                if (c3322b.collect(c0166a, this) == coroutineSingletons) {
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

    public N(M m10, String str) {
        p316te.C c10 = m10.f12605b.f2395f;
        p316te.N0 n10 = new p316te.N0(m10.f12606c);
        c10.getClass();
        C3391d c3391dA = p316te.H.a(CoroutineContext.Element.a.c(n10, c10));
        this.f12613a = c3391dA;
        this.f12614b = new CopyOnWriteArrayList<>();
        C3279g.e(c3391dA, null, null, new a(m10, str, this, null), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.camera.camera2.pipe.compat.B0.a
    public final Object b1(long j10, p077ed.c cVar) {
        O o10;
        C3304t c3304t;
        if (cVar instanceof O) {
            o10 = (O) cVar;
            int i10 = o10.f12632d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                o10.f12632d = i10 - Integer.MIN_VALUE;
            } else {
                o10 = new O(this, cVar);
            }
        } else {
            o10 = new O(this, cVar);
        }
        Object obj = o10.f12630b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = o10.f12632d;
        CopyOnWriteArrayList<InterfaceC3302s<Unit>> copyOnWriteArrayList = this.f12614b;
        if (i11 == 0) {
            kotlin.q.b(obj);
            C3304t c3304tB = C3279g.b();
            copyOnWriteArrayList.add(c3304tB);
            P p10 = new P(c3304tB, null);
            o10.f12629a = c3304tB;
            o10.f12632d = 1;
            Object objC = p316te.V0.c(j10, p10, o10);
            if (objC == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objC;
            c3304t = c3304tB;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c3304t = o10.f12629a;
            kotlin.q.b(obj);
        }
        boolean z10 = obj != null;
        copyOnWriteArrayList.remove(c3304t);
        return Boolean.valueOf(z10);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        p316te.H.b(this.f12613a);
    }
}
