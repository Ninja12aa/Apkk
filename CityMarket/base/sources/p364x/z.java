package p364x;

import E.C0575p;
import O.AbstractC0951b;
import android.content.Context;
import android.hardware.camera2.CameraManager;
import android.util.Log;
import androidx.camera.core.C1432t;
import com.appsflyer.attribution.RequestError;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.Intrinsics;
import p203md.n;
import p316te.C3279g;
import p316te.G;
import p316te.InterfaceC3301r0;
import p316te.L0;
import p363we.C3330j;
import p363we.C3334n;
import p363we.D;
import p363we.InterfaceC3325e;
import p363we.InterfaceC3326f;

/* JADX INFO: compiled from: PipeCameraPresenceSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000eB9\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lx/z;", "LO/b;", "Lwe/e;", "", "LE/p;", "idFlow", "Lte/G;", "coroutineScope", "", "initialCameraIds", "Landroid/content/Context;", "context", "<init>", "(Lwe/e;Lte/G;Ljava/util/List;Landroid/content/Context;)V", "a", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class z extends AbstractC0951b {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f37296k = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final InterfaceC3325e<List<C0575p>> f37297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final G f37298g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f37299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public L0 f37300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final CameraManager f37301j;

    /* JADX INFO: compiled from: PipeCameraPresenceSource.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lx/z$a;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: PipeCameraPresenceSource.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.adapter.PipeCameraPresenceSource$fetchData$1$1", f = "PipeCameraPresenceSource.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h0.b.a<List<C1432t>> f37303b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(h0.b.a<List<C1432t>> aVar, p045cd.b<? super b> bVar) {
            super(2, bVar);
            this.f37303b = aVar;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            return z.this.new b(this.f37303b, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            C1432t c1432tA;
            h0.b.a<List<C1432t>> aVar = this.f37303b;
            z zVar = z.this;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            try {
                String[] cameraIdList = zVar.f37301j.getCameraIdList();
                Intrinsics.checkNotNullExpressionValue(cameraIdList, "getCameraIdList(...)");
                ArrayList arrayList = new ArrayList();
                for (String str : cameraIdList) {
                    try {
                        Intrinsics.c(str);
                        c1432tA = C1432t.a.a(str, null, null);
                    } catch (IllegalArgumentException e10) {
                        Log.w("PipePresenceSrc", "Could not create CameraIdentifier for system ID: " + str, e10);
                        c1432tA = null;
                    }
                    if (c1432tA != null) {
                        arrayList.add(c1432tA);
                    }
                }
                Log.d("PipePresenceSrc", "[FetchData] Refreshed camera list from hardware: " + arrayList);
                zVar.f(arrayList, null);
                aVar.a(arrayList);
            } catch (Exception e11) {
                Log.e("PipePresenceSrc", "[FetchData] Failed to refresh camera list from hardware.", e11);
                int i10 = z.f37296k;
                zVar.f(null, e11);
                aVar.c(e11);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lwe/e;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c implements InterfaceC3325e<List<? extends C1432t>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ InterfaceC3325e f37304a;

        /* JADX INFO: compiled from: Emitters.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a<T> implements InterfaceC3326f {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC3326f f37305a;

            /* JADX INFO: renamed from: x.z$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @p077ed.e(c = "androidx.camera.camera2.adapter.PipeCameraPresenceSource$startMonitoring$$inlined$map$1$2", f = "PipeCameraPresenceSource.kt", l = {RequestError.RESPONSE_CODE_FAILURE}, m = "emit", v = 1)
            public static final class C0490a extends p077ed.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f37306a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f37307b;

                public C0490a(p045cd.b bVar) {
                    super(bVar);
                }

                @Override // p077ed.a
                public final Object invokeSuspend(Object obj) {
                    this.f37306a = obj;
                    this.f37307b |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC3326f interfaceC3326f) {
                this.f37305a = interfaceC3326f;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p363we.InterfaceC3326f
            public final Object emit(Object obj, p045cd.b bVar) {
                C0490a c0490a;
                if (bVar instanceof C0490a) {
                    c0490a = (C0490a) bVar;
                    int i10 = c0490a.f37307b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0490a.f37307b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0490a = new C0490a(bVar);
                    }
                } else {
                    c0490a = new C0490a(bVar);
                }
                Object obj2 = c0490a.f37306a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0490a.f37307b;
                if (i11 == 0) {
                    q.b(obj2);
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = ((List) obj).iterator();
                    while (it.hasNext()) {
                        String str = ((C0575p) it.next()).f1442a;
                        C1432t c1432tA = null;
                        try {
                            c1432tA = C1432t.a.a(str, null, null);
                        } catch (Exception e10) {
                            Log.w("PipePresenceSrc", "Failed to create CameraIdentifier for pipeId: " + str, e10);
                        }
                        if (c1432tA != null) {
                            arrayList.add(c1432tA);
                        }
                    }
                    c0490a.f37307b = 1;
                    if (this.f37305a.emit(arrayList, c0490a) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj2);
                }
                return Unit.f31176a;
            }
        }

        public c(InterfaceC3325e interfaceC3325e) {
            this.f37304a = interfaceC3325e;
        }

        @Override // p363we.InterfaceC3325e
        public final Object collect(InterfaceC3326f<? super List<? extends C1432t>> interfaceC3326f, p045cd.b bVar) {
            Object objCollect = this.f37304a.collect(new a(interfaceC3326f), bVar);
            return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: PipeCameraPresenceSource.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "Landroidx/camera/core/t;", "identifiers", "", "<anonymous>", "(Ljava/util/List;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.adapter.PipeCameraPresenceSource$startMonitoring$2", f = "PipeCameraPresenceSource.kt", l = {84}, m = "invokeSuspend", v = 1)
    public static final class d extends i implements Function2<List<? extends C1432t>, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f37310b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F f37312d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(F f10, p045cd.b<? super d> bVar) {
            super(2, bVar);
            this.f37312d = f10;
        }

        @Override // p077ed.a
        public final p045cd.b<Unit> create(Object obj, p045cd.b<?> bVar) {
            d dVar = z.this.new d(this.f37312d, bVar);
            dVar.f37310b = obj;
            return dVar;
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(List<? extends C1432t> list, p045cd.b<? super Unit> bVar) {
            return ((d) create(list, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f37309a;
            F f10 = this.f37312d;
            if (i10 == 0) {
                q.b(obj);
                List<C1432t> list = (List) this.f37310b;
                p246p8.a.l(CollectionsKt.N(list, null, null, null, 0, null, 63), "PipePresenceSrc", new StringBuilder("Flow emitted new camera set: "));
                z zVar = z.this;
                if (!zVar.f37299h.get()) {
                    new Integer(Log.d("PipePresenceSrc", "Ignoring camera update because monitoring is stopped."));
                } else if (f10.f31217a) {
                    Log.i("PipePresenceSrc", "Handling first camera set, triggering fresh query.");
                    ListenableFuture<List<C1432t>> listenableFutureB = zVar.b();
                    this.f37309a = 1;
                    if (p111h0.d.a(listenableFutureB, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    zVar.f(list, null);
                }
                return Unit.f31176a;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(obj);
            f10.f31217a = false;
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: PipeCameraPresenceSource.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lwe/f;", "", "Landroidx/camera/core/t;", "", "e", "", "<anonymous>", "(Lwe/f;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 1, 0})
    @p077ed.e(c = "androidx.camera.camera2.adapter.PipeCameraPresenceSource$startMonitoring$3", f = "PipeCameraPresenceSource.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class e extends i implements n<InterfaceC3326f<? super List<? extends C1432t>>, Throwable, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Throwable f37313a;

        public e(p045cd.b<? super e> bVar) {
            super(3, bVar);
        }

        @Override // p203md.n
        public final Object a(InterfaceC3326f<? super List<? extends C1432t>> interfaceC3326f, Throwable th, p045cd.b<? super Unit> bVar) {
            e eVar = z.this.new e(bVar);
            eVar.f37313a = th;
            return eVar.invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            q.b(obj);
            Throwable th = this.f37313a;
            Log.e("PipePresenceSrc", "Error in camera ID flow collection.", th);
            z zVar = z.this;
            if (zVar.f37299h.get()) {
                zVar.f(null, th);
            } else {
                new Integer(Log.d("PipePresenceSrc", "Ignoring error because monitoring is stopped."));
            }
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z(@NotNull InterfaceC3325e<? extends List<C0575p>> idFlow, @NotNull G coroutineScope, @NotNull List<String> initialCameraIds, @NotNull Context context) {
        super(initialCameraIds);
        Intrinsics.checkNotNullParameter(idFlow, "idFlow");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(initialCameraIds, "initialCameraIds");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f37297f = idFlow;
        this.f37298g = coroutineScope;
        this.f37299h = new AtomicBoolean(false);
        Object systemService = context.getSystemService("camera");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.hardware.camera2.CameraManager");
        this.f37301j = (CameraManager) systemService;
    }

    @Override // O.c0
    @NotNull
    public final ListenableFuture<List<C1432t>> b() {
        h0.b.d dVarA = p111h0.b.a(new I9.a(this, 24));
        Intrinsics.checkNotNullExpressionValue(dVarA, "getFuture(...)");
        return dVarA;
    }

    @Override // O.AbstractC0951b
    public final void d() {
        if (!this.f37299h.compareAndSet(false, true)) {
            Log.i("PipePresenceSrc", "Monitoring is already active. Ignoring redundant start call.");
            return;
        }
        Log.i("PipePresenceSrc", "Starting to collect camera ID flow.");
        L0 l9 = this.f37300i;
        if (l9 != null) {
            InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
            l9.b(null);
        }
        F f10 = new F();
        f10.f31217a = true;
        this.f37300i = C3279g.e(this.f37298g, null, null, new C3330j(new C3334n(new D(new c(this.f37297f), new d(f10, null)), new e(null)), null), 3);
    }

    @Override // O.AbstractC0951b
    public final void e() {
        Log.i("PipePresenceSrc", "Stopping camera ID flow collection.");
        if (this.f37299h.compareAndSet(true, false)) {
            L0 l9 = this.f37300i;
            if (l9 != null) {
                l9.b(null);
            }
            this.f37300i = null;
        }
    }
}
