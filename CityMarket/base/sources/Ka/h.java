package Ka;

import Ha.j;
import android.content.Context;
import com.onesignal.common.threading.F;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.functions.Function2;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.G;

/* JADX INFO: compiled from: NotificationsManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B7\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"LKa/h;", "LHa/i;", "Lmb/a;", "Ln9/d;", "Ln9/e;", "_applicationService", "Lmb/b;", "_notificationPermissionController", "Ltb/b;", "_notificationRestoreWorkManager", "Lfb/b;", "_notificationLifecycleService", "LZa/b;", "_notificationDataController", "Lvb/a;", "_summaryManager", "<init>", "(Ln9/e;Lmb/b;Ltb/b;Lfb/b;LZa/b;Lvb/a;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class h implements Ha.i, p201mb.a, p215n9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f4334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p201mb.b f4335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p313tb.b f4336c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final p090fb.b f4337d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Za.b f4338e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final p345vb.a f4339f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4340g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    public final p104g9.b<j> f4341h;

    /* JADX INFO: compiled from: NotificationsManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.NotificationsManager$1", f = "NotificationsManager.kt", l = {57}, m = "invokeSuspend")
    public static final class a extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4342a;

        public a(p045cd.b<? super a> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return h.this.new a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f4342a;
            if (i10 == 0) {
                q.b(obj);
                Za.b bVar = h.this.f4338e;
                this.f4342a = 1;
                if (bVar.o(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: NotificationsManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.NotificationsManager$clearAllNotifications$1", f = "NotificationsManager.kt", l = {145}, m = "invokeSuspend")
    public static final class b extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4344a;

        public b(p045cd.b<? super b> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return h.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f4344a;
            if (i10 == 0) {
                q.b(obj);
                Za.b bVar = h.this.f4338e;
                this.f4344a = 1;
                if (bVar.i(this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: NotificationsManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            h hVar = h.this;
            p215n9.e eVar = hVar.f4334a;
            try {
                hVar.f4336c.a(eVar.f());
            } catch (Exception e10) {
                S9.a.c("Exception in notification restore enqueue", e10);
            } catch (LinkageError e11) {
                S9.a.c("LinkageError in notification restore enqueue", e11);
            }
            Ya.e eVar2 = Ya.e.f10116a;
            Context contextF = eVar.f();
            eVar2.getClass();
            boolean zA = Ya.e.a(contextF, null);
            boolean z10 = hVar.f4340g;
            hVar.f4340g = zA;
            if (z10 != zA) {
                hVar.f4341h.f(new i(zA));
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: NotificationsManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.NotificationsManager$removeGroupedNotifications$1", f = "NotificationsManager.kt", l = {137}, m = "invokeSuspend")
    public static final class d extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4347a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f4349c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, p045cd.b<? super d> bVar) {
            super(1, bVar);
            this.f4349c = str;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return h.this.new d(this.f4349c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((d) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f4347a;
            if (i10 == 0) {
                q.b(obj);
                Za.b bVar = h.this.f4338e;
                this.f4347a = 1;
                if (bVar.e(this.f4349c, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: NotificationsManager.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.NotificationsManager$removeNotification$1", f = "NotificationsManager.kt", l = {127, 128}, m = "invokeSuspend")
    public static final class e extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4350a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f4352c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10, p045cd.b<? super e> bVar) {
            super(1, bVar);
            this.f4352c = i10;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return h.this.new e(this.f4352c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((e) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f4350a;
            int i11 = this.f4352c;
            h hVar = h.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    q.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    q.b(obj);
                }
                return Unit.f31176a;
            }
            q.b(obj);
            Za.b bVar = hVar.f4338e;
            this.f4350a = 1;
            obj = bVar.g(i11, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            if (((Boolean) obj).booleanValue()) {
                p345vb.a aVar = hVar.f4339f;
                this.f4350a = 2;
                if (aVar.c(i11, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: NotificationsManager.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.NotificationsManager", f = "NotificationsManager.kt", l = {100}, m = "requestPermission")
    public static final class f extends p077ed.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f4353a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f4355c;

        public f(p045cd.b<? super f> bVar) {
            super(bVar);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f4353a = obj;
            this.f4355c |= Integer.MIN_VALUE;
            return h.this.k(false, this);
        }
    }

    /* JADX INFO: compiled from: NotificationsManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lte/G;", "", "<anonymous>", "(Lte/G;)Z"}, k = 3, mv = {1, 9, 0})
    @p077ed.e(c = "com.onesignal.notifications.internal.NotificationsManager$requestPermission$granted$1", f = "NotificationsManager.kt", l = {101}, m = "invokeSuspend")
    public static final class g extends p077ed.i implements Function2<G, p045cd.b<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f4356a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f4358c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z10, p045cd.b<? super g> bVar) {
            super(2, bVar);
            this.f4358c = z10;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@Nullable Object obj, @NotNull p045cd.b<?> bVar) {
            return h.this.new g(this.f4358c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function2
        public final Object invoke(G g10, p045cd.b<? super Boolean> bVar) {
            return ((g) create(g10, bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f4356a;
            if (i10 == 0) {
                q.b(obj);
                p201mb.b bVar = h.this.f4335b;
                this.f4356a = 1;
                obj = bVar.i(this.f4358c, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                q.b(obj);
            }
            return obj;
        }
    }

    public h(@NotNull p215n9.e _applicationService, @NotNull p201mb.b _notificationPermissionController, @NotNull p313tb.b _notificationRestoreWorkManager, @NotNull p090fb.b _notificationLifecycleService, @NotNull Za.b _notificationDataController, @NotNull p345vb.a _summaryManager) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_notificationPermissionController, "_notificationPermissionController");
        Intrinsics.checkNotNullParameter(_notificationRestoreWorkManager, "_notificationRestoreWorkManager");
        Intrinsics.checkNotNullParameter(_notificationLifecycleService, "_notificationLifecycleService");
        Intrinsics.checkNotNullParameter(_notificationDataController, "_notificationDataController");
        Intrinsics.checkNotNullParameter(_summaryManager, "_summaryManager");
        this.f4334a = _applicationService;
        this.f4335b = _notificationPermissionController;
        this.f4336c = _notificationRestoreWorkManager;
        this.f4337d = _notificationLifecycleService;
        this.f4338e = _notificationDataController;
        this.f4339f = _summaryManager;
        Ya.e eVar = Ya.e.f10116a;
        Context contextF = _applicationService.f();
        eVar.getClass();
        this.f4340g = Ya.e.a(contextF, null);
        this.f4341h = new p104g9.b<>();
        _applicationService.d(this);
        _notificationPermissionController.q(this);
        F.g(new a(null));
    }

    @Override // p215n9.d
    public final void L(boolean z10) {
        F.e(new c());
    }

    @Override // p201mb.a
    public final void a(boolean z10) {
        boolean z11 = this.f4340g;
        this.f4340g = z10;
        if (z11 != z10) {
            this.f4341h.f(new i(z10));
        }
    }

    @Override // Ha.i
    public final boolean c() {
        return this.f4335b.c();
    }

    @Override // Ha.i
    public final void d(@NotNull Ha.e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        S9.a.b("NotificationsManager.addForegroundLifecycleListener(listener: " + listener + ')');
        this.f4337d.j(listener);
    }

    @Override // Ha.i
    public final void e(@NotNull Ha.d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        S9.a.b("NotificationsManager.removeClickListener(listener: " + listener + ')');
        this.f4337d.c(listener);
    }

    @Override // Ha.i
    public final void f(@NotNull Ha.d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        S9.a.b("NotificationsManager.addClickListener(handler: " + listener + ')');
        this.f4337d.k(listener);
    }

    @Override // Ha.i
    public final void g(@NotNull Ha.e listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        S9.a.b("NotificationsManager.removeForegroundLifecycleListener(listener: " + listener + ')');
        this.f4337d.e(listener);
    }

    @Override // Ha.i
    public final void h() {
        S9.a.b("NotificationsManager.clearAllNotifications()");
        F.g(new b(null));
    }

    @Override // Ha.i
    public final void i(@NotNull j observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        S9.a.b("NotificationsManager.addPermissionObserver(observer: " + observer + ')');
        this.f4341h.q(observer);
    }

    @Override // Ha.i
    /* JADX INFO: renamed from: j, reason: from getter */
    public final boolean getF4340g() {
        return this.f4340g;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // Ha.i
    @Nullable
    public final Object k(boolean z10, @NotNull p045cd.b<? super Boolean> bVar) {
        f fVar;
        if (bVar instanceof f) {
            fVar = (f) bVar;
            int i10 = fVar.f4355c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f4355c = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(bVar);
            }
        } else {
            fVar = new f(bVar);
        }
        Object objI = fVar.f4353a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = fVar.f4355c;
        if (i11 == 0) {
            q.b(objI);
            S9.a.b("NotificationsManager.requestPermission()");
            g gVar = new g(z10, null);
            fVar.f4355c = 1;
            objI = F.i(gVar, fVar);
            if (objI == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            q.b(objI);
        }
        Boolean bool = (Boolean) objI;
        if (bool != null) {
            return bool;
        }
        S9.a.c("Could not prompt for notification permission, the main thread is unavailable", null);
        return Boolean.FALSE;
    }

    @Override // Ha.i
    public final void l(@NotNull String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        S9.a.b("NotificationsManager.removeGroupedNotifications(group: " + group + ')');
        F.g(new d(group, null));
    }

    @Override // Ha.i
    public final void m(int i10) {
        S9.a.b("NotificationsManager.removeNotification(id: " + i10 + ')');
        F.g(new e(i10, null));
    }

    @Override // Ha.i
    public final void n(@NotNull j observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        S9.a.b("NotificationsManager.removePermissionObserver(observer: " + observer + ')');
        this.f4341h.t(observer);
    }

    @Override // p215n9.d
    public final void u() {
    }
}
