package p391ya;

import android.location.Location;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.mlkit.common.MlKitException;
import com.huawei.hms.location.FusedLocationProviderClient;
import com.huawei.hms.location.LocationCallback;
import com.huawei.hms.location.LocationRequest;
import com.huawei.hms.location.LocationServices;
import com.onesignal.common.threading.N;
import com.onesignal.common.threading.O;
import com.onesignal.debug.LogLevel;
import java.io.Closeable;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.C3279g;
import p316te.G;
import p316te.X;

/* JADX INFO: compiled from: HmsLocationController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lya/f;", "Lxa/a;", "Ln9/e;", "_applicationService", "<init>", "(Ln9/e;)V", "a", "b", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class f implements p375xa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f37960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final a f37961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final Ce.d f37962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p104g9.b<p375xa.b> f37963d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public FusedLocationProviderClient f37964e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public Location f37965f;

    /* JADX INFO: compiled from: HmsLocationController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lya/f$a;", "Landroid/os/HandlerThread;", "<init>", "()V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a extends HandlerThread {
        public a() {
            super("OSH_LocationHandlerThread");
            start();
            new Handler(getLooper());
        }
    }

    /* JADX INFO: compiled from: HmsLocationController.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lya/f$b;", "Lcom/huawei/hms/location/LocationCallback;", "Ln9/d;", "Ljava/io/Closeable;", "Lya/f;", "_parent", "Ln9/e;", "_applicationService", "Lcom/huawei/hms/location/FusedLocationProviderClient;", "huaweiFusedLocationProviderClient", "<init>", "(Lya/f;Ln9/e;Lcom/huawei/hms/location/FusedLocationProviderClient;)V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class b extends LocationCallback implements p215n9.d, Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final f f37966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final p215n9.e f37967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final FusedLocationProviderClient f37968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f37969d;

        public b(@NotNull f _parent, @NotNull p215n9.e _applicationService, @NotNull FusedLocationProviderClient huaweiFusedLocationProviderClient) {
            Intrinsics.checkNotNullParameter(_parent, "_parent");
            Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
            Intrinsics.checkNotNullParameter(huaweiFusedLocationProviderClient, "huaweiFusedLocationProviderClient");
            this.f37966a = _parent;
            this.f37967b = _applicationService;
            this.f37968c = huaweiFusedLocationProviderClient;
            _applicationService.d(this);
            a();
        }

        @Override // p215n9.d
        public final void L(boolean z10) {
            S9.a.f(LogLevel.DEBUG, "LocationUpdateListener.onFocus()");
            a();
        }

        public final void a() {
            if (this.f37969d) {
                this.f37968c.removeLocationUpdates(this);
            }
            long j10 = this.f37967b.a() ? 270000L : 570000L;
            LocationRequest priority = LocationRequest.create().setFastestInterval(j10).setInterval(j10).setMaxWaitTime((long) (j10 * 1.5d)).setPriority(MlKitException.MODEL_HASH_MISMATCH);
            S9.a.b("HMSLocationController Huawei LocationServices requestLocationUpdates!");
            this.f37968c.requestLocationUpdates(priority, this, this.f37966a.f37961b.getLooper());
            this.f37969d = true;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f37967b.h(this);
            if (this.f37969d) {
                this.f37968c.removeLocationUpdates(this);
            }
        }

        @Override // p215n9.d
        public final void u() {
            S9.a.f(LogLevel.DEBUG, "LocationUpdateListener.onUnfocused()");
            a();
        }
    }

    /* JADX INFO: compiled from: HmsLocationController.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.location.internal.controller.impl.HmsLocationController$getLastLocation$1", f = "HmsLocationController.kt", l = {139}, m = "invokeSuspend")
    public static final class c extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f37970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ FusedLocationProviderClient f37971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ I<Location> f37972c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FusedLocationProviderClient fusedLocationProviderClient, I<Location> i10, p045cd.b<? super c> bVar) {
            super(1, bVar);
            this.f37971b = fusedLocationProviderClient;
            this.f37972c = i10;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return new c(this.f37971b, this.f37972c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((c) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [T, com.onesignal.common.threading.N] */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletonsD = p061dd.d.d();
            int i10 = this.f37970a;
            if (i10 == 0) {
                q.b(obj);
                I i11 = new I();
                i11.f31220a = new N();
                this.f37971b.getLastLocation().a(new W7.e(10, i11, this.f37972c)).g(new I9.a(i11, 26));
                N n10 = (N) i11.f31220a;
                this.f37970a = 1;
                if (n10.a(this) == coroutineSingletonsD) {
                    return coroutineSingletonsD;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: HmsLocationController.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.location.internal.controller.impl.HmsLocationController", f = "HmsLocationController.kt", l = {46}, m = "start")
    public static final class d extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F f37973a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f37974b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37976d;

        public d(p045cd.b<? super d> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37974b = obj;
            this.f37976d |= Integer.MIN_VALUE;
            return f.this.w(this);
        }
    }

    /* JADX INFO: compiled from: HmsLocationController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.location.internal.controller.impl.HmsLocationController$start$2", f = "HmsLocationController.kt", l = {229, 81}, m = "invokeSuspend")
    public static final class e extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ce.a f37977a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public f f37978b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public F f37979c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public I f37980d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public F f37981e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f37982f;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ F f37984h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final /* synthetic */ I<f> f37985i;

        /* JADX INFO: compiled from: HmsLocationController.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lxa/b;", "it", "", "invoke", "(Lxa/b;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<p375xa.b, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ f f37986a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(f fVar) {
                super(1);
                this.f37986a = fVar;
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Unit invoke(p375xa.b bVar) {
                p375xa.b it = bVar;
                Intrinsics.checkNotNullParameter(it, "it");
                Location location = this.f37986a.f37965f;
                Intrinsics.c(location);
                it.onLocationChanged(location);
                return Unit.f31176a;
            }
        }

        /* JADX INFO: compiled from: HmsLocationController.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lxa/b;", "it", "", "invoke", "(Lxa/b;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<p375xa.b, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ f f37987a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(f fVar) {
                super(1);
                this.f37987a = fVar;
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Unit invoke(p375xa.b bVar) {
                p375xa.b it = bVar;
                Intrinsics.checkNotNullParameter(it, "it");
                Location location = this.f37987a.f37965f;
                Intrinsics.c(location);
                it.onLocationChanged(location);
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(F f10, I<f> i10, p045cd.b<? super e> bVar) {
            super(2, bVar);
            this.f37984h = f10;
            this.f37985i = i10;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return f.this.new e(this.f37984h, this.f37985i, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((e) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0090 A[Catch: all -> 0x0070, TryCatch #0 {all -> 0x0070, blocks: (B:18:0x005a, B:20:0x0060, B:27:0x008a, B:29:0x0090, B:30:0x009d, B:25:0x0075), top: B:43:0x005a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x009d A[Catch: all -> 0x0070, TRY_LEAVE, TryCatch #0 {all -> 0x0070, blocks: (B:18:0x005a, B:20:0x0060, B:27:0x008a, B:29:0x0090, B:30:0x009d, B:25:0x0075), top: B:43:0x005a, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00dd A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:33:0x00de  */
        /* JADX WARN: Code duplicated, block: B:36:0x00f0 A[Catch: all -> 0x0020, TryCatch #1 {all -> 0x0020, blocks: (B:7:0x001b, B:34:0x00e4, B:36:0x00f0, B:38:0x0113), top: B:44:0x001b }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v5, types: [T, com.onesignal.common.threading.O] */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            f fVar;
            F f10;
            Ce.a aVar;
            I<f> i10;
            Ce.a aVar2;
            Object objA;
            I<f> i11;
            F f11;
            f fVar2;
            F f12;
            CoroutineSingletons coroutineSingletonsD = p061dd.d.d();
            int i12 = this.f37982f;
            try {
                if (i12 == 0) {
                    q.b(obj);
                    fVar = f.this;
                    Ce.d dVar = fVar.f37962c;
                    this.f37977a = dVar;
                    this.f37978b = fVar;
                    F f13 = this.f37984h;
                    this.f37979c = f13;
                    I<f> i13 = this.f37985i;
                    this.f37980d = i13;
                    this.f37982f = 1;
                    if (dVar.a(this, null) == coroutineSingletonsD) {
                        return coroutineSingletonsD;
                    }
                    f10 = f13;
                    aVar = dVar;
                    i10 = i13;
                } else {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        f12 = this.f37981e;
                        i11 = this.f37980d;
                        f11 = this.f37979c;
                        fVar2 = this.f37978b;
                        aVar2 = this.f37977a;
                        try {
                            q.b(obj);
                            f12.f31217a = ((Boolean) obj).booleanValue();
                            if (f11.f31217a) {
                                fVar2.f37963d.a(new b(fVar2));
                                f fVar3 = i11.f31220a;
                                p215n9.e eVar = fVar2.f37960a;
                                FusedLocationProviderClient fusedLocationProviderClient = fVar2.f37964e;
                                Intrinsics.c(fusedLocationProviderClient);
                                new b(fVar3, eVar, fusedLocationProviderClient);
                            }
                            aVar = aVar2;
                            aVar2 = aVar;
                            Unit unit = Unit.f31176a;
                            aVar2.b(null);
                            return Unit.f31176a;
                        } catch (Throwable th) {
                            th = th;
                            aVar2.b(null);
                            throw th;
                        }
                    }
                    i10 = this.f37980d;
                    f10 = this.f37979c;
                    f fVar4 = this.f37978b;
                    aVar = this.f37977a;
                    q.b(obj);
                    fVar = fVar4;
                }
                if (fVar.f37964e == null) {
                    try {
                        fVar.f37964e = LocationServices.getFusedLocationProviderClient(fVar.f37960a.f());
                        if (fVar.f37965f != null) {
                            fVar.f37963d.a(new a(fVar));
                        } else {
                            I i14 = new I();
                            i14.f31220a = new O();
                            FusedLocationProviderClient fusedLocationProviderClient2 = fVar.f37964e;
                            Intrinsics.c(fusedLocationProviderClient2);
                            fusedLocationProviderClient2.getLastLocation().a(new D.e(16, i14, fVar)).g(new p277r7.a(i14));
                            O o10 = (O) i14.f31220a;
                            this.f37977a = aVar;
                            this.f37978b = fVar;
                            this.f37979c = f10;
                            this.f37980d = i10;
                            this.f37981e = f10;
                            this.f37982f = 2;
                            objA = o10.a(this);
                            if (objA == coroutineSingletonsD) {
                                return coroutineSingletonsD;
                            }
                            i11 = i10;
                            f11 = f10;
                            aVar2 = aVar;
                            fVar2 = fVar;
                            obj = objA;
                            f12 = f11;
                            f12.f31217a = ((Boolean) obj).booleanValue();
                            if (f11.f31217a) {
                                fVar2.f37963d.a(new b(fVar2));
                                f fVar5 = i11.f31220a;
                                p215n9.e eVar2 = fVar2.f37960a;
                                FusedLocationProviderClient fusedLocationProviderClient3 = fVar2.f37964e;
                                Intrinsics.c(fusedLocationProviderClient3);
                                new b(fVar5, eVar2, fusedLocationProviderClient3);
                            }
                            aVar = aVar2;
                        }
                    } catch (Exception e10) {
                        S9.a.i("Huawei LocationServices getFusedLocationProviderClient failed! " + e10, null);
                        f10.f31217a = false;
                    }
                } else if (fVar.f37965f != null) {
                    fVar.f37963d.a(new a(fVar));
                } else {
                    I i15 = new I();
                    i15.f31220a = new O();
                    FusedLocationProviderClient fusedLocationProviderClient4 = fVar.f37964e;
                    Intrinsics.c(fusedLocationProviderClient4);
                    fusedLocationProviderClient4.getLastLocation().a(new D.e(16, i15, fVar)).g(new p277r7.a(i15));
                    O o11 = (O) i15.f31220a;
                    this.f37977a = aVar;
                    this.f37978b = fVar;
                    this.f37979c = f10;
                    this.f37980d = i10;
                    this.f37981e = f10;
                    this.f37982f = 2;
                    objA = o11.a(this);
                    if (objA == coroutineSingletonsD) {
                        return coroutineSingletonsD;
                    }
                    i11 = i10;
                    f11 = f10;
                    aVar2 = aVar;
                    fVar2 = fVar;
                    obj = objA;
                    f12 = f11;
                    f12.f31217a = ((Boolean) obj).booleanValue();
                    if (f11.f31217a) {
                        fVar2.f37963d.a(new b(fVar2));
                        f fVar6 = i11.f31220a;
                        p215n9.e eVar3 = fVar2.f37960a;
                        FusedLocationProviderClient fusedLocationProviderClient5 = fVar2.f37964e;
                        Intrinsics.c(fusedLocationProviderClient5);
                        new b(fVar6, eVar3, fusedLocationProviderClient5);
                    }
                    aVar = aVar2;
                }
                aVar2 = aVar;
                Unit unit2 = Unit.f31176a;
                aVar2.b(null);
                return Unit.f31176a;
            } catch (Throwable th2) {
                th = th2;
                aVar2 = aVar;
                aVar2.b(null);
                throw th;
            }
        }
    }

    public f(@NotNull p215n9.e _applicationService) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        this.f37960a = _applicationService;
        this.f37961b = new a();
        this.f37962c = Ce.e.a();
        this.f37963d = new p104g9.b<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p375xa.a
    @Nullable
    public final Location b() {
        FusedLocationProviderClient fusedLocationProviderClient = this.f37964e;
        if (fusedLocationProviderClient == null) {
            return null;
        }
        I i10 = new I();
        com.onesignal.common.threading.F.g(new c(fusedLocationProviderClient, i10, null));
        return (Location) i10.f31220a;
    }

    @Override // p104g9.d
    public final void q(p375xa.b bVar) {
        p375xa.b handler = bVar;
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f37963d.q(handler);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p375xa.a
    @Nullable
    public final Object w(@NotNull p045cd.b<? super Boolean> bVar) {
        d dVar;
        F f10;
        if (bVar instanceof d) {
            dVar = (d) bVar;
            int i10 = dVar.f37976d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f37976d = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(bVar);
            }
        } else {
            dVar = new d(bVar);
        }
        Object obj = dVar.f37974b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f37976d;
        if (i11 == 0) {
            q.b(obj);
            I i12 = new I();
            i12.f31220a = this;
            F f11 = new F();
            Ae.b bVar2 = X.f36277a;
            Ae.a aVar = Ae.a.f186c;
            e eVar = new e(f11, i12, null);
            dVar.f37973a = f11;
            dVar.f37976d = 1;
            if (C3279g.h(aVar, eVar, dVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            f10 = f11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = dVar.f37973a;
            q.b(obj);
        }
        return Boolean.valueOf(f10.f31217a);
    }
}
