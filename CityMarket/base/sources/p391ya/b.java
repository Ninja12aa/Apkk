package p391ya;

import K6.C;
import android.location.Location;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.google.android.gms.location.LocationRequest;
import com.google.mlkit.common.MlKitException;
import com.onesignal.common.threading.F;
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
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.I;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p227o5.C3125b;
import p243p5.h;
import p259q5.T;
import p275r5.C3247p;
import p316te.C3279g;
import p316te.G;
import p316te.S0;
import p316te.V0;
import p316te.X;

/* JADX INFO: compiled from: GmsLocationController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0004\b\t\n\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lya/b;", "Lxa/a;", "Ln9/e;", "_applicationService", "Lya/g;", "_fusedLocationApiWrapper", "<init>", "(Ln9/e;Lya/g;)V", "a", "b", "c", "d", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements p375xa.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    public static final a f37916i = new a(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f37917j = 30000;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f37918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final g f37919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final c f37920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Ce.d f37921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p104g9.b<p375xa.b> f37922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public p391ya.e f37923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public d f37924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public Location f37925h;

    /* JADX INFO: compiled from: GmsLocationController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lya/b$a;", "", "<init>", "()V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: ya.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GmsLocationController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lya/b$b;", "Lp5/h$b;", "Lp5/h$c;", "Lya/b;", "_parent", "<init>", "(Lya/b;)V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0506b implements h.b, h.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final b f37926e;

        /* JADX INFO: renamed from: ya.b$b$a */
        /* JADX INFO: compiled from: GmsLocationController.kt */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @p077ed.e(c = "com.onesignal.location.internal.controller.impl.GmsLocationController$GoogleApiClientListener$onConnectionFailed$1", f = "GmsLocationController.kt", l = {158}, m = "invokeSuspend")
        public static final class a extends i implements Function1<p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f37927a;

            public a(p045cd.b<? super a> bVar) {
                super(1, bVar);
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
                return C0506b.this.new a(bVar);
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Object invoke(p045cd.b<? super Unit> bVar) {
                return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f37927a;
                if (i10 == 0) {
                    q.b(obj);
                    b bVar = C0506b.this.f37926e;
                    this.f37927a = 1;
                    if (bVar.f(this) == coroutineSingletons) {
                        return coroutineSingletons;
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

        public C0506b(@NotNull b _parent) {
            Intrinsics.checkNotNullParameter(_parent, "_parent");
            this.f37926e = _parent;
        }

        @Override // p259q5.InterfaceC3189e
        public final void M3(@Nullable Bundle bundle) {
            S9.a.b("GMSLocationController GoogleApiClientListener onConnected");
        }

        @Override // p259q5.InterfaceC3207n
        public final void l(@NotNull C3125b connectionResult) {
            Intrinsics.checkNotNullParameter(connectionResult, "connectionResult");
            S9.a.b("GMSLocationController GoogleApiClientListener onConnectionSuspended connectionResult: " + connectionResult);
            F.g(new a(null));
        }

        @Override // p259q5.InterfaceC3189e
        public final void onConnectionSuspended(int i10) {
            S9.a.b("GMSLocationController GoogleApiClientListener onConnectionSuspended i: " + i10);
        }
    }

    /* JADX INFO: compiled from: GmsLocationController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lya/b$c;", "Landroid/os/HandlerThread;", "<init>", "()V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class c extends HandlerThread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final Handler f37929a;

        public c() {
            super("OSH_LocationHandlerThread");
            start();
            this.f37929a = new Handler(getLooper());
        }
    }

    /* JADX INFO: compiled from: GmsLocationController.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B'\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lya/b$d;", "LN5/h;", "Ln9/d;", "Ljava/io/Closeable;", "Ln9/e;", "_applicationService", "Lya/b;", "_parent", "Lp5/h;", "googleApiClient", "Lya/g;", "_fusedLocationApiWrapper", "<init>", "(Ln9/e;Lya/b;Lp5/h;Lya/g;)V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class d implements N5.h, p215n9.d, Closeable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        public final p215n9.e f37930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        public final b f37931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        public final h f37932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        public final g f37933d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @NotNull
        public final Object f37934e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f37935f;

        public d(@NotNull p215n9.e _applicationService, @NotNull b _parent, @NotNull h googleApiClient, @NotNull g _fusedLocationApiWrapper) throws Exception {
            Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
            Intrinsics.checkNotNullParameter(_parent, "_parent");
            Intrinsics.checkNotNullParameter(googleApiClient, "googleApiClient");
            Intrinsics.checkNotNullParameter(_fusedLocationApiWrapper, "_fusedLocationApiWrapper");
            this.f37930a = _applicationService;
            this.f37931b = _parent;
            this.f37932c = googleApiClient;
            this.f37933d = _fusedLocationApiWrapper;
            this.f37934e = new Object();
            if (!googleApiClient.g()) {
                throw new Exception("googleApiClient not connected, cannot listen!");
            }
            _applicationService.d(this);
            a(false);
        }

        @Override // p215n9.d
        public final void L(boolean z10) {
            S9.a.f(LogLevel.DEBUG, "LocationUpdateListener.onFocus()");
            a(false);
        }

        public final void a(boolean z10) {
            if (!this.f37932c.g()) {
                S9.a.i("Attempt to refresh location request but not currently connected!", null);
                return;
            }
            long j10 = this.f37930a.a() ? 270000L : 570000L;
            LocationRequest locationRequestT = LocationRequest.t();
            locationRequestT.x(j10);
            locationRequestT.y(j10);
            long j11 = (long) (j10 * 1.5d);
            C3247p.c(j11 >= 0, "illegal max wait time: %d", Long.valueOf(j11));
            locationRequestT.f19390d = j11;
            C.f(MlKitException.MODEL_HASH_MISMATCH);
            locationRequestT.f19387a = MlKitException.MODEL_HASH_MISMATCH;
            synchronized (this.f37934e) {
                try {
                    if (!this.f37935f) {
                        S9.a.b("GMSLocationController GoogleApiClient requestLocationUpdates!");
                        this.f37935f = this.f37933d.b(this.f37932c, locationRequestT, this);
                    } else if (!z10) {
                        this.f37933d.c(this.f37932c, this);
                        S9.a.b("GMSLocationController GoogleApiClient requestLocationUpdates!");
                        this.f37935f = this.f37933d.b(this.f37932c, locationRequestT, this);
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            this.f37930a.h(this);
            synchronized (this.f37934e) {
                try {
                    if (this.f37935f) {
                        this.f37933d.c(this.f37932c, this);
                        this.f37935f = false;
                    }
                    Unit unit = Unit.f31176a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // N5.h
        public final void onLocationChanged(@NotNull Location location) {
            Intrinsics.checkNotNullParameter(location, "location");
            S9.a.b("GMSLocationController onLocationChanged: " + location);
            b.a(this.f37931b, location);
        }

        @Override // p215n9.d
        public final void u() {
            S9.a.f(LogLevel.DEBUG, "LocationUpdateListener.onUnfocused()");
            a(false);
        }
    }

    /* JADX INFO: compiled from: GmsLocationController.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.location.internal.controller.impl.GmsLocationController", f = "GmsLocationController.kt", l = {48}, m = "start")
    public static final class e extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public p174kotlin.jvm.internal.F f37936a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f37937b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f37939d;

        public e(p045cd.b<? super e> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f37937b = obj;
            this.f37939d |= Integer.MIN_VALUE;
            return b.this.w(this);
        }
    }

    /* JADX INFO: compiled from: GmsLocationController.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.location.internal.controller.impl.GmsLocationController$start$2", f = "GmsLocationController.kt", l = {261, 64}, m = "invokeSuspend")
    public static final class f extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ce.a f37940a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f37941b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public p174kotlin.jvm.internal.F f37942c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public I f37943d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f37944e;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ p174kotlin.jvm.internal.F f37946g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final /* synthetic */ I<b> f37947h;

        /* JADX INFO: compiled from: GmsLocationController.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lxa/b;", "it", "", "invoke", "(Lxa/b;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<p375xa.b, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f37948a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(b bVar) {
                super(1);
                this.f37948a = bVar;
            }

            @Override // p174kotlin.jvm.functions.Function1
            public final Unit invoke(p375xa.b bVar) {
                p375xa.b it = bVar;
                Intrinsics.checkNotNullParameter(it, "it");
                Location location = this.f37948a.f37925h;
                Intrinsics.c(location);
                it.onLocationChanged(location);
                return Unit.f31176a;
            }
        }

        /* JADX INFO: renamed from: ya.b$f$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: GmsLocationController.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)V"}, k = 3, mv = {1, 9, 0})
        @p077ed.e(c = "com.onesignal.location.internal.controller.impl.GmsLocationController$start$2$1$2", f = "GmsLocationController.kt", l = {}, m = "invokeSuspend")
        public static final class C0507b extends i implements Function2<G, p045cd.b<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ I<b> f37949a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ b f37950b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ p174kotlin.jvm.internal.F f37951c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0507b(I<b> i10, b bVar, p174kotlin.jvm.internal.F f10, p045cd.b<? super C0507b> bVar2) {
                super(2, bVar2);
                this.f37949a = i10;
                this.f37950b = bVar;
                this.f37951c = f10;
            }

            @Override // p077ed.a
            @NotNull
            public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
                return new C0507b(this.f37949a, this.f37950b, this.f37951c, bVar);
            }

            @Override // p174kotlin.jvm.functions.Function2
            public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
                return ((C0507b) create(g10, bVar)).invokeSuspend(Unit.f31176a);
            }

            @Override // p077ed.a
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                C3125b c3125b;
                Location locationA;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                q.b(obj);
                I<b> i10 = this.f37949a;
                C0506b c0506b = new C0506b(i10.f31220a);
                b bVar = this.f37950b;
                h.a aVar = new h.a(bVar.f37918a.f());
                aVar.a(N5.i.f5034a);
                aVar.f34448l.add(c0506b);
                aVar.f34449m.add(c0506b);
                Handler handler = bVar.f37920c.f37929a;
                C3247p.i(handler, "Handler must not be null");
                aVar.f34445i = handler.getLooper();
                T tB = aVar.b();
                p391ya.e eVar = new p391ya.e(tB);
                h hVar = eVar.f37958a;
                try {
                    Object objInvoke = eVar.f37959b.getMethod("blockingConnect", null).invoke(hVar, null);
                    Intrinsics.d(objInvoke, "null cannot be cast to non-null type com.google.android.gms.common.ConnectionResult");
                    c3125b = (C3125b) objInvoke;
                } catch (Throwable th) {
                    th.printStackTrace();
                    c3125b = null;
                }
                if (c3125b == null || !c3125b.v()) {
                    StringBuilder sb2 = new StringBuilder("GMSLocationController connection to GoogleApiService failed: (");
                    sb2.append(c3125b != null ? new Integer(c3125b.f33888b) : null);
                    sb2.append(") ");
                    sb2.append(c3125b != null ? c3125b.f33890d : null);
                    S9.a.b(sb2.toString());
                } else {
                    Location location = bVar.f37925h;
                    g gVar = bVar.f37919b;
                    if (location == null && (locationA = gVar.a(tB)) != null) {
                        b.a(bVar, locationA);
                    }
                    b bVar2 = i10.f31220a;
                    bVar2.f37924g = new d(bVar.f37918a, bVar2, hVar, gVar);
                    i10.f31220a.f37923f = eVar;
                    this.f37951c.f31217a = true;
                }
                return Unit.f31176a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p174kotlin.jvm.internal.F f10, I<b> i10, p045cd.b<? super f> bVar) {
            super(2, bVar);
            this.f37946g = f10;
            this.f37947h = i10;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return b.this.new f(this.f37946g, this.f37947h, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Unit> bVar) {
            return ((f) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.coroutines.intrinsics.CoroutineSingletons] */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v12, types: [Ce.a] */
        /* JADX WARN: Type inference failed for: r0v15 */
        /* JADX WARN: Type inference failed for: r0v16 */
        /* JADX WARN: Type inference failed for: r0v2, types: [Ce.a] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v6 */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            b bVar;
            Ce.a aVar;
            p174kotlin.jvm.internal.F f10;
            I<b> i10;
            Ce.a aVar2;
            ?? r10 = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i11 = this.f37944e;
            try {
                try {
                    if (i11 != 0) {
                        if (i11 == 1) {
                            i10 = this.f37943d;
                            f10 = this.f37942c;
                            bVar = this.f37941b;
                            Ce.a aVar3 = this.f37940a;
                            q.b(obj);
                            aVar = aVar3;
                        } else {
                            if (i11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            aVar2 = this.f37940a;
                            try {
                                q.b(obj);
                                r10 = aVar2;
                            } catch (S0 unused) {
                                S9.a.i("Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions.", null);
                                r10 = aVar2;
                            }
                        }
                        Unit unit = Unit.f31176a;
                        r10.b(null);
                        return Unit.f31176a;
                    }
                    q.b(obj);
                    bVar = b.this;
                    aVar = bVar.f37921d;
                    this.f37940a = aVar;
                    this.f37941b = bVar;
                    f10 = this.f37946g;
                    this.f37942c = f10;
                    i10 = this.f37947h;
                    this.f37943d = i10;
                    this.f37944e = 1;
                    if (aVar.a(this, null) == r10) {
                        return r10;
                    }
                    if (bVar.f37923f != null) {
                        if (bVar.f37925h != null) {
                            bVar.f37922e.a(new a(bVar));
                        } else {
                            Location locationB = bVar.b();
                            if (locationB != null) {
                                b.a(bVar, locationB);
                            }
                        }
                        d dVar = bVar.f37924g;
                        if (dVar != null) {
                            dVar.a(true);
                        }
                        f10.f31217a = true;
                    } else {
                        try {
                            b.f37916i.getClass();
                            long j10 = b.f37917j;
                            C0507b c0507b = new C0507b(i10, bVar, f10, null);
                            this.f37940a = aVar;
                            this.f37941b = null;
                            this.f37942c = null;
                            this.f37943d = null;
                            this.f37944e = 2;
                            if (V0.b(j10, c0507b, this) == r10) {
                                return r10;
                            }
                        } catch (S0 unused2) {
                            aVar2 = aVar;
                            S9.a.i("Location permission exists but GoogleApiClient timed out. Maybe related to mismatch google-play aar versions.", null);
                            r10 = aVar2;
                        }
                    }
                    r10 = aVar;
                    Unit unit2 = Unit.f31176a;
                    r10.b(null);
                    return Unit.f31176a;
                } catch (Throwable th) {
                    r10 = aVar;
                    th = th;
                    r10.b(null);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    public b(@NotNull p215n9.e _applicationService, @NotNull g _fusedLocationApiWrapper) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_fusedLocationApiWrapper, "_fusedLocationApiWrapper");
        this.f37918a = _applicationService;
        this.f37919b = _fusedLocationApiWrapper;
        this.f37920c = new c();
        this.f37921d = Ce.e.a();
        this.f37922e = new p104g9.b<>();
    }

    public static final void a(b bVar, Location location) {
        S9.a.b("GMSLocationController lastLocation: " + bVar.f37925h);
        bVar.f37925h = location;
        bVar.f37922e.a(new p391ya.c(location));
    }

    @Override // p375xa.a
    @Nullable
    public final Location b() {
        h hVar;
        p391ya.e eVar = this.f37923f;
        if (eVar == null || (hVar = eVar.f37958a) == null) {
            return null;
        }
        return this.f37919b.a(hVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object f(@NotNull p077ed.c cVar) {
        p391ya.d dVar;
        b bVar;
        Ce.d dVar2;
        if (cVar instanceof p391ya.d) {
            dVar = (p391ya.d) cVar;
            int i10 = dVar.f37957e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f37957e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new p391ya.d(this, cVar);
            }
        } else {
            dVar = new p391ya.d(this, cVar);
        }
        Object obj = dVar.f37955c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f37957e;
        if (i11 == 0) {
            q.b(obj);
            Ce.d dVar3 = this.f37921d;
            dVar.f37953a = this;
            dVar.f37954b = dVar3;
            dVar.f37957e = 1;
            if (dVar3.a(dVar, null) == coroutineSingletons) {
                return coroutineSingletons;
            }
            bVar = this;
            dVar2 = dVar3;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dVar2 = dVar.f37954b;
            bVar = dVar.f37953a;
            q.b(obj);
        }
        try {
            d dVar4 = bVar.f37924g;
            if (dVar4 != null) {
                dVar4.close();
                bVar.f37924g = null;
            }
            p391ya.e eVar = bVar.f37923f;
            if (eVar != null) {
                try {
                    eVar.f37959b.getMethod("disconnect", null).invoke(eVar.f37958a, null);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                bVar.f37923f = null;
            }
            bVar.f37925h = null;
            Unit unit = Unit.f31176a;
            dVar2.b(null);
            return Unit.f31176a;
        } catch (Throwable th2) {
            dVar2.b(null);
            throw th2;
        }
    }

    @Override // p104g9.d
    public final void q(p375xa.b bVar) {
        p375xa.b handler = bVar;
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f37922e.q(handler);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p375xa.a
    @Nullable
    public final Object w(@NotNull p045cd.b<? super Boolean> bVar) {
        e eVar;
        p174kotlin.jvm.internal.F f10;
        if (bVar instanceof e) {
            eVar = (e) bVar;
            int i10 = eVar.f37939d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f37939d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(bVar);
            }
        } else {
            eVar = new e(bVar);
        }
        Object obj = eVar.f37937b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f37939d;
        if (i11 == 0) {
            q.b(obj);
            I i12 = new I();
            i12.f31220a = this;
            p174kotlin.jvm.internal.F f11 = new p174kotlin.jvm.internal.F();
            Ae.b bVar2 = X.f36277a;
            Ae.a aVar = Ae.a.f186c;
            f fVar = new f(f11, i12, null);
            eVar.f37936a = f11;
            eVar.f37939d = 1;
            if (C3279g.h(aVar, fVar, eVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
            f10 = f11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = eVar.f37936a;
            q.b(obj);
        }
        return Boolean.valueOf(f10.f31217a);
    }
}
