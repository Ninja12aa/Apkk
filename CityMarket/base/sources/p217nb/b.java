package p217nb;

import H9.f;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.citymarket.nuevaapp.R;
import com.onesignal.common.AndroidUtils;
import com.onesignal.common.threading.C2653o;
import com.onesignal.common.threading.F;
import com.onesignal.common.threading.N;
import com.onesignal.common.threading.O;
import com.onesignal.core.activities.PermissionsActivity;
import kotlin.Result;
import kotlin.SynchronizedLazyImpl;
import kotlin.m;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.i;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.ArrayDeque;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.AbstractC3274d0;
import p316te.J;
import p316te.P0;
import p316te.U;
import p316te.V0;
import p316te.a1;
import p395ye.C3395h;
import p395ye.C3396i;

/* JADX INFO: compiled from: NotificationPermissionController.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u000eB/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lnb/b;", "LH9/f$a;", "Lmb/b;", "Ln9/e;", "_application", "LH9/f;", "_requestPermission", "_applicationService", "LJ9/a;", "_preferenceService", "Lt9/b;", "_configModelStore", "<init>", "(Ln9/e;LH9/f;Ln9/e;LJ9/a;Lt9/b;)V", "b", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements f.a, p201mb.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f33682o = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f33683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final f f33684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p215n9.e f33685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final J9.a f33686d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final p311t9.b f33687e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final O<Boolean> f33688f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    public final C2653o<Boolean> f33689g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final N f33690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f33691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    public final p104g9.b<p201mb.a> f33692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f33693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f33694l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    public final SynchronizedLazyImpl f33695m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f33696n;

    /* JADX INFO: compiled from: NotificationPermissionController.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.permissions.impl.NotificationPermissionController$1", f = "NotificationPermissionController.kt", l = {117}, m = "invokeSuspend")
    public static final class a extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33697a;

        public a(p045cd.b<? super a> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return b.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f33697a;
            if (i10 == 0) {
                q.b(obj);
                this.f33697a = 1;
                if (b.l(b.this, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: nb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NotificationPermissionController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lnb/b$b;", "", "<init>", "()V", "", "ANDROID_PERMISSION_STRING", "Ljava/lang/String;", "PERMISSION_TYPE", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0427b {
        private C0427b() {
        }

        public /* synthetic */ C0427b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: NotificationPermissionController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Boolean> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object objA;
            b bVar = b.this;
            Boolean boolA = bVar.f33686d.a("OneSignal", "NOTIFICATION_SETTINGS_FALLBACK_ALLOWED", Boolean.FALSE);
            Boolean bool = Boolean.TRUE;
            boolean zA = Intrinsics.a(boolA, bool);
            if (!zA) {
                bVar.f33686d.h("OneSignal", "NOTIFICATION_SETTINGS_FALLBACK_ALLOWED", bool);
            }
            Context contextF = bVar.f33683a.f();
            try {
                Result.a aVar = Result.f10350b;
                PackageInfo packageInfo = contextF.getPackageManager().getPackageInfo(contextF.getPackageName(), 0);
                objA = Boolean.valueOf(packageInfo.firstInstallTime == packageInfo.lastUpdateTime);
            } catch (Throwable th) {
                Result.a aVar2 = Result.f10350b;
                objA = q.a(th);
            }
            Object obj = Boolean.TRUE;
            if (objA instanceof Result.b) {
                objA = obj;
            }
            return Boolean.valueOf(!zA && ((Boolean) objA).booleanValue());
        }
    }

    /* JADX INFO: compiled from: NotificationPermissionController.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lmb/a;", "it", "", "invoke", "(Lmb/a;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<p201mb.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ boolean f33700a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z10) {
            super(1);
            this.f33700a = z10;
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Unit invoke(p201mb.a aVar) {
            p201mb.a it = aVar;
            Intrinsics.checkNotNullParameter(it, "it");
            it.a(this.f33700a);
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: NotificationPermissionController.kt */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"nb/b$e", "LH9/e$a;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class e implements H9.e.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Activity f33702b;

        /* JADX INFO: compiled from: NotificationPermissionController.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"nb/b$e$a", "Ln9/b;", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class a extends p215n9.b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f33703a;

            public a(b bVar) {
                this.f33703a = bVar;
            }

            @Override // p215n9.b, p215n9.d
            public final void L(boolean z10) {
                if (z10) {
                    return;
                }
                b bVar = this.f33703a;
                bVar.f33685c.h(this);
                AndroidUtils.f25600a.getClass();
                bVar.n(AndroidUtils.f("android.permission.POST_NOTIFICATIONS", true, bVar.f33685c));
            }
        }

        public e(Activity activity) {
            this.f33702b = activity;
        }

        @Override // H9.e.a
        public final void a() {
            b bVar = b.this;
            bVar.f33685c.d(new a(bVar));
            p217nb.a.f33681a.getClass();
            Activity context = this.f33702b;
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.addFlags(268435456);
            intent.putExtra("app_package", context.getPackageName());
            intent.putExtra("app_uid", context.getApplicationInfo().uid);
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            context.startActivity(intent);
        }

        @Override // H9.e.a
        public final void b() {
            int i10 = b.f33682o;
            b.this.n(false);
        }
    }

    static {
        new C0427b(null);
    }

    public b(@NotNull p215n9.e _application, @NotNull f _requestPermission, @NotNull p215n9.e _applicationService, @NotNull J9.a _preferenceService, @NotNull p311t9.b _configModelStore) {
        int i10;
        Intrinsics.checkNotNullParameter(_application, "_application");
        Intrinsics.checkNotNullParameter(_requestPermission, "_requestPermission");
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_preferenceService, "_preferenceService");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        this.f33683a = _application;
        this.f33684b = _requestPermission;
        this.f33685c = _applicationService;
        this.f33686d = _preferenceService;
        this.f33687e = _configModelStore;
        this.f33688f = new O<>();
        this.f33689g = new C2653o<>();
        this.f33690h = new N();
        this.f33692j = new p104g9.b<>();
        this.f33695m = m.b(new c());
        Ya.e eVar = Ya.e.f10116a;
        Context contextF = _application.f();
        eVar.getClass();
        boolean zA = Ya.e.a(contextF, null);
        this.f33693k = zA;
        this.f33694l = zA;
        _requestPermission.a("NOTIFICATION", this);
        this.f33691i = _configModelStore.f().getBackgroundFetchNotificationPermissionInterval();
        _applicationService.d(new h(this));
        F.b(new a(null));
        boolean z10 = false;
        if (Build.VERSION.SDK_INT > 32) {
            AndroidUtils androidUtils = AndroidUtils.f25600a;
            Context context = _application.f();
            androidUtils.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
                Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
                i10 = applicationInfo.targetSdkVersion;
            } catch (PackageManager.NameNotFoundException e10) {
                e10.printStackTrace();
                i10 = 21;
            }
            if (i10 > 32) {
                z10 = true;
            }
        }
        this.f33696n = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final CoroutineSingletons l(b bVar, p077ed.c cVar) {
        p217nb.c cVar2;
        long j10;
        p217nb.e eVar;
        bVar.getClass();
        if (cVar instanceof p217nb.c) {
            cVar2 = (p217nb.c) cVar;
            int i10 = cVar2.f33707d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f33707d = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new p217nb.c(bVar, cVar);
            }
        } else {
            cVar2 = new p217nb.c(bVar, cVar);
        }
        Object obj = cVar2.f33705b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f33707d;
        if (i11 == 0) {
            q.b(obj);
            if (((Boolean) bVar.f33695m.getValue()).booleanValue()) {
                S9.a.b("NotificationPermissionController: first session, settings fallback may be deferred if notifications stay disabled");
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = cVar2.f33704a;
            q.b(obj);
        }
        do {
            bVar.getClass();
            Ya.e eVar2 = Ya.e.f10116a;
            Context contextF = bVar.f33683a.f();
            eVar2.getClass();
            boolean zA = Ya.e.a(contextF, null);
            if (zA) {
                bVar.f33694l = true;
            }
            if (bVar.f33693k != zA) {
                bVar.f33693k = zA;
                bVar.f33692j.a(new p217nb.d(zA));
            }
            j10 = bVar.f33691i;
            eVar = new p217nb.e(bVar, null);
            cVar2.f33704a = bVar;
            cVar2.f33707d = 1;
        } while (V0.c(j10, eVar, cVar2) != coroutineSingletons);
        return coroutineSingletons;
    }

    public static final void u(b bVar, Activity activity) {
        H9.e eVar = H9.e.f2844a;
        String string = activity.getString(R.string.notification_permission_name_for_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = activity.getString(R.string.notification_permission_settings_message);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        e eVar2 = bVar.new e(activity);
        eVar.getClass();
        H9.e.a(activity, string, string2, eVar2);
    }

    @Override // H9.f.a
    public final void a() {
        n(true);
    }

    @Override // p201mb.b
    public final boolean c() {
        Boolean boolA = this.f33686d.a("OneSignal", "USER_RESOLVED_PERMISSION_android.permission.POST_NOTIFICATIONS", Boolean.FALSE);
        Intrinsics.c(boolA);
        return !boolA.booleanValue();
    }

    @Override // H9.f.a
    public final void f(boolean z10) {
        if (!z10) {
            n(false);
            return;
        }
        p215n9.e eVar = this.f33683a;
        Activity f25776f = eVar.getF25776f();
        if (f25776f == null || (f25776f instanceof PermissionsActivity)) {
            eVar.j(new i(this));
        } else {
            u(this, f25776f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p201mb.b
    @Nullable
    public final Object i(boolean z10, @NotNull p077ed.c cVar) throws Throwable {
        f frame;
        Object obj;
        b bVar;
        if (cVar instanceof f) {
            frame = (f) cVar;
            int i10 = frame.f33715e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                frame.f33715e = i10 - Integer.MIN_VALUE;
            } else {
                frame = new f(this, cVar);
            }
        } else {
            frame = new f(this, cVar);
        }
        Object objA = frame.f33713c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = frame.f33715e;
        if (i11 != 0) {
            if (i11 == 1) {
                z10 = frame.f33712b;
                bVar = frame.f33711a;
                q.b(objA);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(objA);
            }
        }
        q.b(objA);
        frame.f33711a = this;
        frame.f33712b = z10;
        frame.f33715e = 1;
        CoroutineContext f37585b = frame.getF37585b();
        J.c(f37585b);
        p045cd.b bVarB = p061dd.a.b(frame);
        C3395h c3395h = bVarB instanceof C3395h ? (C3395h) bVarB : null;
        if (c3395h == null) {
            obj = Unit.f31176a;
        } else {
            if (C3396i.c(c3395h.f38089d, f37585b)) {
                c3395h.f38091f = Unit.f31176a;
                c3395h.f36270c = 1;
                c3395h.f38089d.V0(f37585b, c3395h);
            } else {
                a1 a1Var = new a1();
                CoroutineContext coroutineContextK = f37585b.k(a1Var);
                Unit unit = Unit.f31176a;
                c3395h.f38091f = unit;
                c3395h.f36270c = 1;
                c3395h.f38089d.V0(coroutineContextK, c3395h);
                if (a1Var.f36285b) {
                    P0.f36260a.getClass();
                    AbstractC3274d0 abstractC3274d0A = P0.a();
                    ArrayDeque<U<?>> arrayDeque = abstractC3274d0A.f36303e;
                    if (!(arrayDeque != null ? arrayDeque.isEmpty() : true)) {
                        if (abstractC3274d0A.g1()) {
                            c3395h.f38091f = unit;
                            c3395h.f36270c = 1;
                            abstractC3274d0A.e1(c3395h);
                        } else {
                            abstractC3274d0A.f1(true);
                            try {
                                c3395h.run();
                                do {
                                } while (abstractC3274d0A.i1());
                            } catch (Throwable th) {
                                try {
                                    c3395h.g(th);
                                } catch (Throwable th2) {
                                    abstractC3274d0A.d1(true);
                                    throw th2;
                                }
                            }
                            abstractC3274d0A.d1(true);
                        }
                    }
                    obj = Unit.f31176a;
                }
            }
            obj = coroutineSingletons;
        }
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (obj == coroutineSingletons2) {
            Intrinsics.checkNotNullParameter(frame, "frame");
        }
        if (obj != coroutineSingletons2) {
            obj = Unit.f31176a;
        }
        if (obj == coroutineSingletons) {
            return coroutineSingletons;
        }
        bVar = this;
        bVar.getClass();
        Ya.e eVar = Ya.e.f10116a;
        Context contextF = bVar.f33683a.f();
        eVar.getClass();
        if (Ya.e.a(contextF, null)) {
            bVar.f33694l = true;
            return Boolean.TRUE;
        }
        boolean z11 = bVar.f33696n;
        if (!z11 && !z10) {
            return Boolean.FALSE;
        }
        if (!z11 && ((Boolean) bVar.f33695m.getValue()).booleanValue() && !bVar.f33694l) {
            S9.a.d("NotificationPermissionController: notifications never seen enabled this session, settings fallback deferred", null);
            return Boolean.FALSE;
        }
        C2653o<Boolean> c2653o = bVar.f33689g;
        Boolean bool = Boolean.FALSE;
        g gVar = new g(bVar, z10, null);
        frame.f33711a = null;
        frame.f33715e = 2;
        objA = c2653o.a(bool, gVar, frame);
        return objA == coroutineSingletons ? coroutineSingletons : objA;
    }

    public final void n(boolean z10) {
        this.f33693k = z10;
        this.f33688f.b(Boolean.valueOf(z10));
        this.f33692j.a(new d(z10));
    }

    @Override // p104g9.d
    public final void q(p201mb.a aVar) {
        p201mb.a handler = aVar;
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f33692j.q(handler);
    }
}
