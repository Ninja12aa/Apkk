package p296sa;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.onesignal.common.AndroidUtils;
import com.onesignal.debug.LogLevel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.p;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.F;
import p174kotlin.jvm.internal.Intrinsics;
import p215n9.e;
import p316te.G;

/* JADX INFO: compiled from: LocationManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B/\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lsa/a;", "Lra/a;", "LM9/b;", "Lza/a;", "Ln9/e;", "_applicationService", "Lua/a;", "_capturer", "Lxa/a;", "_locationController", "Lza/b;", "_locationPermissionController", "LJ9/a;", "_prefs", "<init>", "(Ln9/e;Lua/a;Lxa/a;Lza/b;LJ9/a;)V", "com.onesignal.location"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements p280ra.a, M9.b, p407za.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f35847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p328ua.a f35848b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p375xa.a f35849c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p407za.b f35850d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final J9.a f35851e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f35852f;

    /* JADX INFO: renamed from: sa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LocationManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.location.internal.LocationManager$onLocationPermissionChanged$1", f = "LocationManager.kt", l = {53}, m = "invokeSuspend")
    public static final class C0461a extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35853a;

        public C0461a(p045cd.b<? super C0461a> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return a.this.new C0461a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((C0461a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35853a;
            if (i10 == 0) {
                q.b(obj);
                this.f35853a = 1;
                if (a.e(a.this, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: LocationManager.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.location.internal.LocationManager", f = "LocationManager.kt", l = {84}, m = "requestPermission")
    public static final class b extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F f35855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f35856b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f35858d;

        public b(p045cd.b<? super b> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f35856b = obj;
            this.f35858d |= Integer.MIN_VALUE;
            return a.this.a(this);
        }
    }

    /* JADX INFO: compiled from: LocationManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)Ljava/lang/Object;"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.location.internal.LocationManager$requestPermission$2", f = "LocationManager.kt", l = {115, 156, 161, 164}, m = "invokeSuspend")
    public static final class c extends i implements Function2<G, p045cd.b<? super Object>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public F f35859a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f35860b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ F f35862d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(F f10, p045cd.b<? super c> bVar) {
            super(2, bVar);
            this.f35862d = f10;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return a.this.new c(this.f35862d, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Object> bVar) {
            return ((c) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            boolean zF;
            Object objA;
            Object objA2;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35860b;
            F f10 = this.f35862d;
            if (i10 == 0) {
                q.b(obj);
                a aVar = a.this;
                if (!aVar.f35852f) {
                    S9.a.i("Requesting location permission, but location sharing must also be enabled by setting isShared to true", null);
                }
                AndroidUtils.f25600a.getClass();
                String str = "android.permission.ACCESS_FINE_LOCATION";
                e applicationService = aVar.f35847a;
                boolean zF2 = AndroidUtils.f("android.permission.ACCESS_FINE_LOCATION", true, applicationService);
                if (zF2) {
                    zF = false;
                } else {
                    zF = AndroidUtils.f("android.permission.ACCESS_COARSE_LOCATION", true, applicationService);
                    aVar.f35848b.b();
                }
                int i11 = AndroidUtils.f25601b;
                boolean zF3 = i11 >= 29 ? AndroidUtils.f("android.permission.ACCESS_BACKGROUND_LOCATION", true, applicationService) : false;
                if (i11 >= 23) {
                    p407za.b bVar = aVar.f35850d;
                    if (!zF2) {
                        List permissions = p.g("android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_BACKGROUND_LOCATION");
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
                        PackageInfo packageInfo = applicationService.f().getPackageManager().getPackageInfo(applicationService.f().getPackageName(), 4096);
                        Intrinsics.checkNotNullExpressionValue(packageInfo, "getPackageInfo(...)");
                        String[] requestedPermissions = packageInfo.requestedPermissions;
                        Intrinsics.checkNotNullExpressionValue(requestedPermissions, "requestedPermissions");
                        List listG = p.g(Arrays.copyOf(requestedPermissions, requestedPermissions.length));
                        ArrayList arrayList = new ArrayList();
                        for (Object obj2 : permissions) {
                            if (listG.contains((String) obj2)) {
                                arrayList.add(obj2);
                            }
                        }
                        if (!arrayList.contains("android.permission.ACCESS_FINE_LOCATION")) {
                            if (!arrayList.contains("android.permission.ACCESS_COARSE_LOCATION")) {
                                S9.a.d("Location permissions not added on AndroidManifest file >= M", null);
                            } else if (!zF) {
                                str = "android.permission.ACCESS_COARSE_LOCATION";
                            } else if (i11 >= 29 && arrayList.contains("android.permission.ACCESS_BACKGROUND_LOCATION")) {
                                str = "android.permission.ACCESS_BACKGROUND_LOCATION";
                            }
                            str = null;
                        }
                        if (str != null) {
                            this.f35859a = f10;
                            this.f35860b = 2;
                            bVar.getClass();
                            objA2 = bVar.f38303d.a(Boolean.FALSE, new p407za.c(bVar, str, true, null), this);
                            if (objA2 == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                            zF = ((Boolean) objA2).booleanValue();
                        }
                        f10.f31217a = zF;
                    } else if (i11 < 29 || zF3) {
                        f10.f31217a = true;
                        this.f35860b = 4;
                        if (a.e(aVar, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        this.f35859a = f10;
                        this.f35860b = 3;
                        if (AndroidUtils.f("android.permission.ACCESS_BACKGROUND_LOCATION", false, applicationService)) {
                            bVar.getClass();
                            objA = bVar.f38303d.a(Boolean.FALSE, new p407za.c(bVar, "android.permission.ACCESS_BACKGROUND_LOCATION", true, null), this);
                        } else {
                            objA = Boolean.TRUE;
                        }
                        if (objA == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        f10.f31217a = ((Boolean) objA).booleanValue();
                    }
                } else {
                    if (!zF2 && !zF) {
                        S9.a.d("Location permissions not added on AndroidManifest file < M", null);
                        return Boolean.FALSE;
                    }
                    this.f35860b = 1;
                    if (a.e(aVar, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    f10.f31217a = true;
                }
            } else if (i10 == 1) {
                q.b(obj);
                f10.f31217a = true;
            } else if (i10 == 2) {
                f10 = this.f35859a;
                q.b(obj);
                objA2 = obj;
                zF = ((Boolean) objA2).booleanValue();
                f10.f31217a = zF;
            } else if (i10 == 3) {
                f10 = this.f35859a;
                q.b(obj);
                objA = obj;
                f10.f31217a = ((Boolean) objA).booleanValue();
            } else {
                if (i10 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: LocationManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.location.internal.LocationManager$start$1", f = "LocationManager.kt", l = {45}, m = "invokeSuspend")
    public static final class d extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f35863a;

        public d(p045cd.b<? super d> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return a.this.new d(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((d) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35863a;
            if (i10 == 0) {
                q.b(obj);
                this.f35863a = 1;
                if (a.e(a.this, this) == coroutineSingletons) {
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

    public a(@NotNull e _applicationService, @NotNull p328ua.a _capturer, @NotNull p375xa.a _locationController, @NotNull p407za.b _locationPermissionController, @NotNull J9.a _prefs) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_capturer, "_capturer");
        Intrinsics.checkNotNullParameter(_locationController, "_locationController");
        Intrinsics.checkNotNullParameter(_locationPermissionController, "_locationPermissionController");
        Intrinsics.checkNotNullParameter(_prefs, "_prefs");
        this.f35847a = _applicationService;
        this.f35848b = _capturer;
        this.f35849c = _locationController;
        this.f35850d = _locationPermissionController;
        this.f35851e = _prefs;
        Boolean boolA = _prefs.a("OneSignal", "OS_LOCATION_SHARED", Boolean.FALSE);
        Intrinsics.c(boolA);
        this.f35852f = boolA.booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object e(a aVar, p077ed.c cVar) {
        p296sa.b bVar;
        aVar.getClass();
        if (cVar instanceof p296sa.b) {
            bVar = (p296sa.b) cVar;
            int i10 = bVar.f35867c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f35867c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new p296sa.b(aVar, cVar);
            }
        } else {
            bVar = new p296sa.b(aVar, cVar);
        }
        Object objW = bVar.f35865a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f35867c;
        try {
            if (i11 == 0) {
                q.b(objW);
                if (!aVar.f35852f) {
                    return Unit.f31176a;
                }
                S9.a.b("LocationManager.startGetLocation()");
                p375xa.a aVar2 = aVar.f35849c;
                bVar.f35867c = 1;
                objW = aVar2.w(bVar);
                if (objW == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objW);
            }
            if (!((Boolean) objW).booleanValue()) {
                S9.a.i("LocationManager.startGetLocation: not possible, no location dependency found", null);
            }
        } catch (Throwable th) {
            S9.a.i("LocationManager.startGetLocation: Location permission exists but there was an error initializing: ", th);
        }
        return Unit.f31176a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p280ra.a
    @Nullable
    public final Object a(@NotNull p045cd.b<? super Boolean> bVar) {
        b bVar2;
        F f10;
        if (bVar instanceof b) {
            bVar2 = (b) bVar;
            int i10 = bVar2.f35858d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar2.f35858d = i10 - Integer.MIN_VALUE;
            } else {
                bVar2 = new b(bVar);
            }
        } else {
            bVar2 = new b(bVar);
        }
        Object obj = bVar2.f35856b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar2.f35858d;
        if (i11 == 0) {
            q.b(obj);
            S9.a.f(LogLevel.DEBUG, "LocationManager.requestPermission()");
            if (com.onesignal.common.threading.F.c() == null) {
                S9.a.c("Could not prompt for location permission, the main thread is unavailable", null);
                return Boolean.FALSE;
            }
            F f11 = new F();
            c cVar = new c(f11, null);
            bVar2.f35855a = f11;
            bVar2.f35858d = 1;
            if (com.onesignal.common.threading.F.i(cVar, bVar2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            f10 = f11;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = bVar2.f35855a;
            q.b(obj);
        }
        return Boolean.valueOf(f10.f31217a);
    }

    @Override // p280ra.a
    public final void b(boolean z10) {
        S9.a.b("LocationManager.setIsShared(value: " + z10 + ')');
        this.f35851e.h("OneSignal", "OS_LOCATION_SHARED", Boolean.valueOf(z10));
        this.f35852f = z10;
        c(z10);
    }

    @Override // p407za.a
    public final void c(boolean z10) {
        if (z10) {
            com.onesignal.common.threading.F.g(new C0461a(null));
        }
    }

    @Override // p280ra.a
    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getF35852f() {
        return this.f35852f;
    }

    @Override // M9.b
    public final void start() {
        p407za.b bVar = this.f35850d;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(this, "handler");
        bVar.f38304e.q(this);
        p360wa.b bVar2 = p360wa.b.f36885a;
        Context context = this.f35847a.f();
        bVar2.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        if (p270r0.a.a(context, "android.permission.ACCESS_FINE_LOCATION") == 0 || p270r0.a.a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            com.onesignal.common.threading.F.g(new d(null));
        }
    }
}
