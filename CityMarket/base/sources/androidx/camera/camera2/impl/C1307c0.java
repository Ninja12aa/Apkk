package androidx.camera.camera2.impl;

import E.C0560a;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import androidx.camera.core.impl.Config;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3286j0;
import p316te.C3304t;

/* JADX INFO: renamed from: androidx.camera.camera2.impl.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/camera/camera2/impl/c0;", "Landroidx/camera/camera2/impl/UseCaseCameraRequestControl;", "LYc/a;", "Landroidx/camera/camera2/impl/W0;", "implProvider", "Landroidx/camera/camera2/impl/m1;", "threads", "<init>", "(LYc/a;Landroidx/camera/camera2/impl/m1;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1307c0 implements UseCaseCameraRequestControl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final Yc.a<W0> f12064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final m1 f12065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public volatile W0 f12066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f12067d;

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$a */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$cancelFocusAndMeteringAsync$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class a extends p077ed.i implements Function2<p316te.G, p045cd.b<? super E.O>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12068a;

        public a(p045cd.b bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super E.O> bVar) {
            return ((a) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12068a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.M<E.O> mK = C1307c0.n(C1307c0.this).k();
                this.f12068a = 1;
                obj = ((C3304t) mK).y(this);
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

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$b */
    /* JADX INFO: compiled from: UseCaseThreads.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$close$$inlined$confineLaunch$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C1307c0 f12070a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(p045cd.b bVar, C1307c0 c1307c0) {
            super(2, bVar);
            this.f12070a = c1307c0;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return new b(bVar, this.f12070a);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            W0 w10 = this.f12070a.f12066c;
            if (w10 != null) {
                w10.close();
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$c */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lte/G;", "", "Lte/M;", "<anonymous>", "(Lte/G;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$issueSingleCaptureAsync$$inlined$runOnSequentialList$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class c extends p077ed.i implements Function2<p316te.G, p045cd.b<? super List<? extends p316te.M<? extends Void>>>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List f12072b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f12073c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f12074d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f12075e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p045cd.b bVar, List list, int i10, int i11, int i12) {
            super(2, bVar);
            this.f12072b = list;
            this.f12073c = i10;
            this.f12074d = i11;
            this.f12075e = i12;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new c(bVar, this.f12072b, this.f12073c, this.f12074d, this.f12075e);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super List<? extends p316te.M<? extends Void>>> bVar) {
            return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            kotlin.q.b(obj);
            return C1307c0.n(C1307c0.this).h(this.f12072b, this.f12073c, this.f12074d, this.f12075e);
        }
    }

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$d */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$removeParametersAsync$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class d extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12076a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f12078c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ UseCaseCameraRequestControl.Type f12079d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(p045cd.b bVar, List list, UseCaseCameraRequestControl.Type type) {
            super(2, bVar);
            this.f12078c = list;
            this.f12079d = type;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new d(bVar, this.f12078c, this.f12079d);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((d) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12076a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.M<Unit> mE = C1307c0.n(C1307c0.this).e(this.f12078c, this.f12079d);
                this.f12076a = 1;
                obj = ((C3304t) mE).y(this);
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

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$e */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$setParametersAsync$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class e extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12080a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map f12082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ UseCaseCameraRequestControl.Type f12083d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Config.OptionPriority f12084e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p045cd.b bVar, Map map, UseCaseCameraRequestControl.Type type, Config.OptionPriority optionPriority) {
            super(2, bVar);
            this.f12082c = map;
            this.f12083d = type;
            this.f12084e = optionPriority;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new e(bVar, this.f12082c, this.f12083d, this.f12084e);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((e) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12080a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.M<Unit> mD = C1307c0.n(C1307c0.this).d(this.f12082c, this.f12083d, this.f12084e);
                this.f12080a = 1;
                obj = ((C3304t) mD).y(this);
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

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$f */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$setTorchOffAsync-MtizInI$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class f extends p077ed.i implements Function2<p316te.G, p045cd.b<? super E.O>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12085a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f12087c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p045cd.b bVar, int i10) {
            super(2, bVar);
            this.f12087c = i10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new f(bVar, this.f12087c);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super E.O> bVar) {
            return ((f) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12085a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.M<E.O> mF = C1307c0.n(C1307c0.this).f(this.f12087c);
                this.f12085a = 1;
                obj = ((C3304t) mF).y(this);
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

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$g */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$setTorchOnAsync$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class g extends p077ed.i implements Function2<p316te.G, p045cd.b<? super E.O>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12088a;

        public g(p045cd.b bVar) {
            super(2, bVar);
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new g(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super E.O> bVar) {
            return ((g) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12088a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.M<E.O> mA = C1307c0.n(C1307c0.this).a();
                this.f12088a = 1;
                obj = ((C3304t) mA).y(this);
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

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$h */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$startFocusAndMeteringAsync-NxRnBj4$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class h extends p077ed.i implements Function2<p316te.G, p045cd.b<? super E.O>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12090a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f12092c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ List f12093d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ List f12094e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ E.G f12095f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ E.G f12096g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ E.G f12097h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ C0560a f12098i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final /* synthetic */ long f12099j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(p045cd.b bVar, List list, List list2, List list3, E.G g10, E.G g11, E.G g12, C0560a c0560a, long j10) {
            super(2, bVar);
            this.f12092c = list;
            this.f12093d = list2;
            this.f12094e = list3;
            this.f12095f = g10;
            this.f12096g = g11;
            this.f12097h = g12;
            this.f12098i = c0560a;
            this.f12099j = j10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new h(bVar, this.f12092c, this.f12093d, this.f12094e, this.f12095f, this.f12096g, this.f12097h, this.f12098i, this.f12099j);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super E.O> bVar) {
            return ((h) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12090a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.M<E.O> mG = C1307c0.n(C1307c0.this).g(this.f12092c, this.f12093d, this.f12094e, this.f12095f, this.f12096g, this.f12097h, this.f12098i, this.f12099j);
                this.f12090a = 1;
                obj = ((C3304t) mG).y(this);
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

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$i */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$submitParameters$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class i extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12100a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Map f12102c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ UseCaseCameraRequestControl.Type f12103d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ Config.OptionPriority f12104e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(p045cd.b bVar, Map map, UseCaseCameraRequestControl.Type type, Config.OptionPriority optionPriority) {
            super(2, bVar);
            this.f12102c = map;
            this.f12103d = type;
            this.f12104e = optionPriority;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new i(bVar, this.f12102c, this.f12103d, this.f12104e);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((i) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12100a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.M<Unit> mJ = C1307c0.n(C1307c0.this).j(this.f12102c, this.f12103d, this.f12104e);
                this.f12100a = 1;
                obj = mJ.E(this);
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

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$j */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$update3aRegions$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class j extends p077ed.i implements Function2<p316te.G, p045cd.b<? super E.O>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12105a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ List f12107c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ List f12108d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ List f12109e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(p045cd.b bVar, List list, List list2, List list3) {
            super(2, bVar);
            this.f12107c = list;
            this.f12108d = list2;
            this.f12109e = list3;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new j(bVar, this.f12107c, this.f12108d, this.f12109e);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super E.O> bVar) {
            return ((j) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12105a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.M<E.O> mB = C1307c0.n(C1307c0.this).b(this.f12107c, this.f12108d, this.f12109e);
                this.f12105a = 1;
                obj = ((C3304t) mB).y(this);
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

    /* JADX INFO: renamed from: androidx.camera.camera2.impl.c0$k */
    /* JADX INFO: compiled from: DeferredUseCaseCameraRequestControl.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"T", "Lte/G;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.impl.DeferredUseCaseCameraRequestControl$updateCamera2ConfigAsync$$inlined$runOnSequential$1", f = "DeferredUseCaseCameraRequestControl.kt", l = {90}, m = "invokeSuspend", v = 1)
    public static final class k extends p077ed.i implements Function2<p316te.G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12110a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Config f12112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Map f12113d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(p045cd.b bVar, Config config, Map map) {
            super(2, bVar);
            this.f12112c = config;
            this.f12113d = map;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return C1307c0.this.new k(bVar, this.f12112c, this.f12113d);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(p316te.G g10, p045cd.b<? super Unit> bVar) {
            return ((k) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f12110a;
            if (i10 == 0) {
                kotlin.q.b(obj);
                p316te.M<Unit> mL = C1307c0.n(C1307c0.this).l(this.f12112c, this.f12113d);
                this.f12110a = 1;
                obj = ((C3304t) mL).y(this);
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

    public C1307c0(@NotNull Yc.a<W0> implProvider, @NotNull m1 threads) {
        Intrinsics.checkNotNullParameter(implProvider, "implProvider");
        Intrinsics.checkNotNullParameter(threads, "threads");
        this.f12064a = implProvider;
        this.f12065b = threads;
        this.f12067d = new AtomicBoolean(false);
    }

    public static final W0 n(C1307c0 c1307c0) {
        if (c1307c0.f12067d.get()) {
            throw new CancellationException("UseCaseCameraRequestControl is closed");
        }
        W0 w10 = c1307c0.f12066c;
        if (w10 == null) {
            w10 = c1307c0.f12064a.get();
            if (c1307c0.f12067d.get()) {
                w10.close();
                throw new CancellationException("UseCaseCameraRequestControl closed during initialization");
            }
            c1307c0.f12066c = w10;
            Intrinsics.c(w10);
        }
        return w10;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> a() {
        W0 w10 = this.f12066c;
        return w10 != null ? w10.a() : C3279g.d(this.f12065b.f12275f, null, null, new g(null), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> b(@Nullable List<MeteringRectangle> list, @Nullable List<MeteringRectangle> list2, @Nullable List<MeteringRectangle> list3) {
        W0 w10 = this.f12066c;
        return w10 != null ? w10.b(list, list2, list3) : C3279g.d(this.f12065b.f12275f, null, null, new j(null, list, list2, list3), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M c(@NotNull Collection runningUseCases, boolean z10) {
        Intrinsics.checkNotNullParameter(runningUseCases, "runningUseCases");
        W0 w10 = this.f12066c;
        return w10 != null ? w10.c(runningUseCases, z10) : C3279g.d(this.f12065b.f12275f, null, null, new C1311e0(this, null, z10, runningUseCases), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    public final void close() {
        if (this.f12067d.getAndSet(true)) {
            return;
        }
        C3279g.e(this.f12065b.f12275f, null, null, new b(null, this), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<Unit> d(@NotNull Map<CaptureRequest.Key<?>, ? extends Object> values, @NotNull UseCaseCameraRequestControl.Type type, @NotNull Config.OptionPriority optionPriority) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(optionPriority, "optionPriority");
        W0 w10 = this.f12066c;
        return w10 != null ? w10.d(values, type, optionPriority) : C3279g.d(this.f12065b.f12275f, null, null, new e(null, values, type, optionPriority), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<Unit> e(@NotNull List<? extends CaptureRequest.Key<?>> keys, @NotNull UseCaseCameraRequestControl.Type type) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(type, "type");
        W0 w10 = this.f12066c;
        return w10 != null ? w10.e(keys, type) : C3279g.d(this.f12065b.f12275f, null, null, new d(null, keys, type), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> f(int i10) {
        W0 w10 = this.f12066c;
        return w10 != null ? w10.f(i10) : C3279g.d(this.f12065b.f12275f, null, null, new f(null, i10), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> g(@Nullable List<MeteringRectangle> list, @Nullable List<MeteringRectangle> list2, @Nullable List<MeteringRectangle> list3, @Nullable E.G g10, @Nullable E.G g11, @Nullable E.G g12, @Nullable C0560a c0560a, long j10) {
        W0 w10 = this.f12066c;
        return w10 != null ? w10.g(list, list2, list3, g10, g11, g12, c0560a, j10) : C3279g.d(this.f12065b.f12275f, null, null, new h(null, list, list2, list3, g10, g11, g12, c0560a, j10), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final List<p316te.M<Void>> h(@NotNull List<androidx.camera.core.impl.i> captureSequence, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(captureSequence, "captureSequence");
        int size = captureSequence.size();
        W0 w10 = this.f12066c;
        if (w10 != null) {
            return w10.h(captureSequence, i10, i11, i12);
        }
        p316te.N nD = C3279g.d(this.f12065b.f12275f, null, null, new c(null, captureSequence, i10, i11, i12), 3);
        ArrayList arrayList = new ArrayList(size);
        for (int i13 = 0; i13 < size; i13++) {
            arrayList.add(C3279g.d(this.f12065b.f12275f, null, null, new C1309d0(nD, i13, null), 3));
        }
        return arrayList;
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<Unit> j(@NotNull Map<CaptureRequest.Key<?>, ? extends Object> values, @NotNull UseCaseCameraRequestControl.Type type, @NotNull Config.OptionPriority optionPriority) {
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(optionPriority, "optionPriority");
        W0 w10 = this.f12066c;
        return w10 != null ? w10.j(values, type, optionPriority) : C3279g.d(this.f12065b.f12275f, null, null, new i(null, values, type, optionPriority), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<E.O> k() {
        W0 w10 = this.f12066c;
        return w10 != null ? w10.k() : C3279g.d(this.f12065b.f12275f, null, null, new a(null), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @NotNull
    public final p316te.M<Unit> l(@NotNull Config config, @NotNull Map<String, ? extends Object> tags) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(tags, "tags");
        W0 w10 = this.f12066c;
        return w10 != null ? w10.l(config, tags) : C3279g.d(this.f12065b.f12275f, null, null, new k(null, config, tags), 3);
    }

    @Override // androidx.camera.camera2.impl.UseCaseCameraRequestControl
    @Nullable
    public final Object m(@NotNull p077ed.i iVar) {
        W0 w10 = this.f12066c;
        return w10 != null ? w10.m(iVar) : C3279g.h(C3286j0.a(this.f12065b.f12274e), new C1305b0(this, null), iVar);
    }
}
