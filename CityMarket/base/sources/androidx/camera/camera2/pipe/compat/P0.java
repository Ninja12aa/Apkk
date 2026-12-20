package androidx.camera.camera2.pipe.compat;

import E.C0573n;
import E.C0575p;
import android.util.Log;
import kotlin.NoWhenBranchMatchedException;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3304t;
import p316te.InterfaceC3301r0;
import p363we.C3327g;

/* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Landroidx/camera/camera2/pipe/compat/e1;", "<anonymous>", "(Lte/G;)Landroidx/camera/camera2/pipe/compat/e1;"}, k = 3, mv = {2, 1, 0})
@p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2", f = "RetryingCameraStateOpener.kt", l = {670}, m = "invokeSuspend", v = 1)
public final class P0 extends p077ed.i implements Function2<p316te.G, p045cd.b<? super C1367e1>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p174kotlin.jvm.internal.I f12643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p174kotlin.jvm.internal.I f12644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p174kotlin.jvm.internal.I f12645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p174kotlin.jvm.internal.I f12646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f12647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f12648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ N0 f12649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f12650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C1371g f12651i;

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2$cameraOpenCancelJob$1", f = "RetryingCameraStateOpener.kt", l = {317, 318}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12652a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N0 f12653b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(N0 n10, p045cd.b<? super a> bVar) {
            super(2, bVar);
            this.f12653b = n10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new a(this.f12653b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12652a;
            if (i10 != 0) {
                if (i10 == 1) {
                    kotlin.q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
                return Unit.f31176a;
            }
            kotlin.q.b(obj);
            C3304t c3304t = this.f12653b.f12628h;
            this.f12652a = 1;
            if (c3304t.y(this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            this.f12652a = 2;
            if (p316te.P.a(2000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Landroidx/camera/camera2/pipe/compat/e1;", "<anonymous>", "(Lte/G;)Landroidx/camera/camera2/pipe/compat/e1;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2$cameraOpenDeferred$1", f = "RetryingCameraStateOpener.kt", l = {280}, m = "invokeSuspend", v = 1)
    public static final class b extends p077ed.i implements Function2<p316te.G, p045cd.b<? super C1367e1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12654a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ N0 f12655b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f12656c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ C1371g f12657d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(N0 n10, String str, C1371g c1371g, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f12655b = n10;
            this.f12656c = str;
            this.f12657d = c1371g;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new b(this.f12655b, this.f12656c, this.f12657d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super C1367e1> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12654a;
            C1371g c1371g = this.f12657d;
            String str = this.f12656c;
            try {
                if (i10 == 0) {
                    kotlin.q.b(obj);
                    G0 g10 = this.f12655b.f12621a;
                    this.f12654a = 1;
                    if (((Y) g10).a(str, c1371g) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.q.b(obj);
                }
            } catch (Exception throwable) {
                G.i.f2339a.getClass();
                if (G.i.f2342d) {
                    Log.w("CXCP", "Failed to open " + ((Object) C0575p.c(str)), throwable);
                }
                c1371g.getClass();
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C0573n.f1426b.getClass();
                int iB = C0573n.a.b(throwable);
                if (!C0573n.b(iB, 0)) {
                    c1371g.b(null, new C1371g.a(ClosedReason.CAMERA2_EXCEPTION, 0L, C0573n.a(iB), throwable, 2, null));
                }
                new C1367e1(null, C0573n.a(C0573n.a.b(throwable)), 1, null);
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/camera/camera2/pipe/compat/e1;", "it", "<anonymous>", "(Landroidx/camera/camera2/pipe/compat/e1;)Landroidx/camera/camera2/pipe/compat/e1;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2$result$1$1", f = "RetryingCameraStateOpener.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class c extends p077ed.i implements Function2<C1367e1, p045cd.b<? super C1367e1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f12658a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.jvm.internal.I<p316te.M<C1367e1>> f12659b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f12660c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p174kotlin.jvm.internal.I<p316te.M<C1367e1>> i10, String str, p045cd.b<? super c> bVar) {
            super(2, bVar);
            this.f12659b = i10;
            this.f12660c = str;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            c cVar = new c(this.f12659b, this.f12660c, bVar);
            cVar.f12658a = obj;
            return cVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(C1367e1 c1367e1, p045cd.b<? super C1367e1> bVar) {
            return ((c) create(c1367e1, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            C1367e1 c1367e1 = (C1367e1) this.f12658a;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "tryOpenCamera: openCamera() for " + ((Object) C0575p.c(this.f12660c)) + " returned");
            }
            this.f12659b.f31220a = null;
            return c1367e1;
        }
    }

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/camera/camera2/pipe/compat/e1;", "it", "<anonymous>", "(Landroidx/camera/camera2/pipe/compat/e1;)Landroidx/camera/camera2/pipe/compat/e1;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2$result$1$2", f = "RetryingCameraStateOpener.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class d extends p077ed.i implements Function2<C1367e1, p045cd.b<? super C1367e1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f12661a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.jvm.internal.I<p316te.M<C1367e1>> f12662b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f12663c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p174kotlin.jvm.internal.I<p316te.M<C1367e1>> i10, String str, p045cd.b<? super d> bVar) {
            super(2, bVar);
            this.f12662b = i10;
            this.f12663c = str;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            d dVar = new d(this.f12662b, this.f12663c, bVar);
            dVar.f12661a = obj;
            return dVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(C1367e1 c1367e1, p045cd.b<? super C1367e1> bVar) {
            return ((d) create(c1367e1, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            C1367e1 c1367e1 = (C1367e1) this.f12661a;
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "tryOpenCamera: " + ((Object) C0575p.c(this.f12663c)) + " opened");
            }
            this.f12662b.f31220a = null;
            return c1367e1;
        }
    }

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/camera/camera2/pipe/compat/e1;", "<anonymous>", "()Landroidx/camera/camera2/pipe/compat/e1;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2$result$1$3", f = "RetryingCameraStateOpener.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class e extends p077ed.i implements Function1<p045cd.b<? super C1367e1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.jvm.internal.I<InterfaceC3301r0> f12664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.jvm.internal.I<p316te.M<C1367e1>> f12665b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ C1371g f12666c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p174kotlin.jvm.internal.I<InterfaceC3301r0> i10, p174kotlin.jvm.internal.I<p316te.M<C1367e1>> i11, C1371g c1371g, p045cd.b<? super e> bVar) {
            super(1, bVar);
            this.f12664a = i10;
            this.f12665b = i11;
            this.f12666c = c1371g;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return new e(this.f12664a, this.f12665b, this.f12666c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super C1367e1> bVar) {
            return ((e) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            G.i iVar = G.i.f2339a;
            iVar.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "tryOpenCamera: 3000ms elapsed");
            }
            this.f12664a.f31220a = null;
            if (this.f12665b.f31220a == null) {
                return null;
            }
            iVar.getClass();
            if (G.i.f2343e) {
                Log.e("CXCP", "tryOpenCamera: openCamera() timed out");
            }
            this.f12666c.a();
            C0573n.f1426b.getClass();
            return new C1367e1(null, C0573n.a(C0573n.f1439o), 1, null);
        }
    }

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/camera/camera2/pipe/compat/e1;", "<anonymous>", "()Landroidx/camera/camera2/pipe/compat/e1;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2$result$1$4", f = "RetryingCameraStateOpener.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class f extends p077ed.i implements Function1<p045cd.b<? super C1367e1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.jvm.internal.I<InterfaceC3301r0> f12667a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p174kotlin.jvm.internal.I<InterfaceC3301r0> i10, p045cd.b<? super f> bVar) {
            super(1, bVar);
            this.f12667a = i10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(p045cd.b<?> bVar) {
            return new f(this.f12667a, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super C1367e1> bVar) {
            return ((f) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            G.i.f2339a.getClass();
            if (G.i.f2340b) {
                Log.d("CXCP", "tryOpenCamera: Camera open cancelled");
            }
            this.f12667a.f31220a = null;
            C0573n.f1426b.getClass();
            return new C1367e1(null, C0573n.a(C0573n.f1439o), 1, null);
        }
    }

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "Landroidx/camera/camera2/pipe/compat/e1;", "<anonymous>", "(Lte/G;)Landroidx/camera/camera2/pipe/compat/e1;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2$resultDeferred$1", f = "RetryingCameraStateOpener.kt", l = {291}, m = "invokeSuspend", v = 1)
    public static final class g extends p077ed.i implements Function2<p316te.G, p045cd.b<? super C1367e1>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12668a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ C1371g f12669b;

        /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/camera/camera2/pipe/compat/J0;", "it", "", "<anonymous>", "(Landroidx/camera/camera2/pipe/compat/J0;)Z"}, k = 3, mv = {2, 1, 0})
        @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2$resultDeferred$1$result$1", f = "RetryingCameraStateOpener.kt", l = {}, m = "invokeSuspend", v = 1)
        public static final class a extends p077ed.i implements Function2<J0, p045cd.b<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ Object f12670a;

            public a(p045cd.b<? super a> bVar) {
                super(2, bVar);
            }

            @Override // p077ed.a
            public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
                a aVar = new a(bVar);
                aVar.f12670a = obj;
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
                return Boolean.valueOf(!(((J0) this.f12670a) instanceof Q0));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C1371g c1371g, p045cd.b<? super g> bVar) {
            super(2, bVar);
            this.f12669b = c1371g;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new g(this.f12669b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super C1367e1> bVar) {
            return ((g) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            C1367e1 c1367e1;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12668a;
            C1371g c1371g = this.f12669b;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p363we.V v10 = c1371g.f12895u;
                a aVar = new a(null);
                this.f12668a = 1;
                obj = C3327g.e(v10, aVar, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.q.b(obj);
            }
            J0 j10 = (J0) obj;
            if (j10 instanceof M0) {
                return new C1367e1(c1371g, null, 2, null);
            }
            if (j10 instanceof L0) {
                c1371g.a();
                c1367e1 = new C1367e1(null, ((L0) j10).f12603a, 1, null);
            } else {
                if (!(j10 instanceof K0)) {
                    if (!(j10 instanceof Q0)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    c1371g.a();
                    throw new IllegalStateException("Unexpected CameraState: " + j10);
                }
                c1371g.a();
                c1367e1 = new C1367e1(null, ((K0) j10).f12598i, 1, null);
            }
            return c1367e1;
        }
    }

    /* JADX INFO: compiled from: RetryingCameraStateOpener.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.pipe.compat.CameraStateOpener$tryOpenCamera$2$timeoutJob$1", f = "RetryingCameraStateOpener.kt", l = {312}, m = "invokeSuspend", v = 1)
    public static final class h extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12671a;

        public h(p045cd.b<? super h> bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new h(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return new h(bVar).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12671a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                this.f12671a = 1;
                if (p316te.P.a(3000L, this) == coroutineSingletons) {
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
    public P0(N0 n10, String str, C1371g c1371g, p045cd.b<? super P0> bVar) {
        super(2, bVar);
        this.f12649g = n10;
        this.f12650h = str;
        this.f12651i = c1371g;
    }

    @Override // p077ed.a
    public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
        P0 p10 = new P0(this.f12649g, this.f12650h, this.f12651i, bVar);
        p10.f12648f = obj;
        return p10;
    }

    @Override // p174kotlin.jvm.functions.Function2
    public final Object invoke(p316te.G g10, p045cd.b<? super C1367e1> bVar) {
        return ((P0) create(g10, bVar)).invokeSuspend(Unit.f31176a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0084 A[Catch: all -> 0x0025, TRY_ENTER, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0093 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00a5 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b8 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:24:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:27:0x00f2 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:30:0x013c A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0141 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0147 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x014c A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0155 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x016f A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:44:0x017b A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0187 A[Catch: all -> 0x0025, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0193 A[Catch: all -> 0x0025, TRY_LEAVE, TryCatch #0 {all -> 0x0025, blocks: (B:6:0x001e, B:34:0x0148, B:36:0x014c, B:38:0x0155, B:39:0x0169, B:41:0x016f, B:42:0x0175, B:44:0x017b, B:45:0x0181, B:47:0x0187, B:48:0x018d, B:50:0x0193, B:15:0x0084, B:17:0x0093, B:18:0x009f, B:20:0x00a5, B:21:0x00b1, B:23:0x00b8, B:25:0x00ec, B:27:0x00f2, B:28:0x0125, B:30:0x013c, B:31:0x0141), top: B:59:0x001e }] */
    /* JADX WARN: Code duplicated, block: B:52:0x019a  */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, te.L0] */
    /* JADX WARN: Type inference failed for: r12v1, types: [T, te.N] */
    /* JADX WARN: Type inference failed for: r13v1, types: [T, te.L0] */
    /* JADX WARN: Type inference failed for: r9v1, types: [T, te.N] */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p077ed.a
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.camera2.pipe.compat.P0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
