package p154jb;

import Ce.d;
import Ha.i;
import Ha.j;
import com.google.mlkit.common.MlKitException;
import com.onesignal.common.threading.F;
import com.onesignal.user.internal.subscriptions.SubscriptionStatus;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p136i9.e;
import p136i9.g;
import p136i9.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DeviceRegistrationListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u0005B/\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Ljb/a;", "LM9/b;", "Li9/e;", "Lt9/a;", "LHa/j;", "LYb/a;", "Lt9/b;", "_configModelStore", "LWa/a;", "_channelManager", "Lob/a;", "_pushTokenManager", "LHa/i;", "_notificationsManager", "LYb/b;", "_subscriptionManager", "<init>", "(Lt9/b;LWa/a;Lob/a;LHa/i;LYb/b;)V", "com.onesignal.notifications"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements M9.b, e<p311t9.a>, j, Yb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p311t9.b f30641a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Wa.a f30642b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p233ob.a f30643c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final i f30644d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Yb.b f30645e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final d f30646f;

    /* JADX INFO: renamed from: jb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DeviceRegistrationListener.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.listeners.DeviceRegistrationListener$onSubscriptionChanged$1", f = "DeviceRegistrationListener.kt", l = {124}, m = "invokeSuspend")
    public static final class C0375a extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f30647a;

        public C0375a(p045cd.b<? super C0375a> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return a.this.new C0375a(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((C0375a) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f30647a;
            if (i10 == 0) {
                q.b(obj);
                i iVar = a.this.f30644d;
                this.f30647a = 1;
                if (iVar.k(true, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: DeviceRegistrationListener.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.notifications.internal.listeners.DeviceRegistrationListener$retrievePushTokenAndUpdateSubscription$1", f = "DeviceRegistrationListener.kt", l = {135, MlKitException.MODEL_HASH_MISMATCH}, m = "invokeSuspend")
    public static final class b extends p077ed.i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ce.a f30649a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f30650b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f30651c;

        public b(p045cd.b<? super b> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return a.this.new b(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x005c A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:7:0x0011, B:21:0x004e, B:23:0x005c, B:25:0x0061, B:24:0x005f, B:17:0x003d), top: B:30:0x0007 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x005f A[Catch: all -> 0x0015, TryCatch #0 {all -> 0x0015, blocks: (B:7:0x0011, B:21:0x004e, B:23:0x005c, B:25:0x0061, B:24:0x005f, B:17:0x003d), top: B:30:0x0007 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [Ce.a] */
        /* JADX WARN: Type inference failed for: r1v4, types: [Ce.a] */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            a aVar;
            d dVar;
            Ce.a aVar2;
            a aVar3;
            p233ob.d dVar2;
            boolean f4340g;
            SubscriptionStatus subscriptionStatus;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r10 = this.f30651c;
            try {
                if (r10 != 0) {
                    if (r10 == 1) {
                        a aVar4 = this.f30650b;
                        Ce.a aVar5 = this.f30649a;
                        q.b(obj);
                        aVar = aVar4;
                        aVar2 = aVar5;
                    } else {
                        if (r10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar3 = this.f30650b;
                        Ce.a aVar6 = this.f30649a;
                        q.b(obj);
                        r10 = aVar6;
                    }
                    dVar2 = (p233ob.d) obj;
                    f4340g = aVar3.f30644d.getF4340g();
                    Yb.b bVar = aVar3.f30645e;
                    String str = dVar2.f33998a;
                    if (f4340g) {
                        subscriptionStatus = dVar2.f33999b;
                    } else {
                        subscriptionStatus = SubscriptionStatus.NO_PERMISSION;
                    }
                    bVar.e(str, subscriptionStatus);
                    Unit unit = Unit.f31176a;
                    r10.b(null);
                    return Unit.f31176a;
                }
                q.b(obj);
                aVar = a.this;
                dVar = aVar.f30646f;
                this.f30649a = dVar;
                this.f30650b = aVar;
                this.f30651c = 1;
                if (dVar.a(this, null) == coroutineSingletons) {
                    aVar2 = dVar;
                    return coroutineSingletons;
                }
                aVar2 = dVar;
                p233ob.a aVar7 = aVar.f30643c;
                this.f30649a = aVar2;
                this.f30650b = aVar;
                this.f30651c = 2;
                Object objA = aVar7.a(this);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
                aVar3 = aVar;
                obj = objA;
                r10 = aVar2;
                dVar2 = (p233ob.d) obj;
                f4340g = aVar3.f30644d.getF4340g();
                Yb.b bVar2 = aVar3.f30645e;
                String str2 = dVar2.f33998a;
                if (f4340g) {
                    subscriptionStatus = dVar2.f33999b;
                } else {
                    subscriptionStatus = SubscriptionStatus.NO_PERMISSION;
                }
                bVar2.e(str2, subscriptionStatus);
                Unit unit2 = Unit.f31176a;
                r10.b(null);
                return Unit.f31176a;
            } catch (Throwable th) {
                r10.b(null);
                throw th;
            }
        }
    }

    public a(@NotNull p311t9.b _configModelStore, @NotNull Wa.a _channelManager, @NotNull p233ob.a _pushTokenManager, @NotNull i _notificationsManager, @NotNull Yb.b _subscriptionManager) {
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_channelManager, "_channelManager");
        Intrinsics.checkNotNullParameter(_pushTokenManager, "_pushTokenManager");
        Intrinsics.checkNotNullParameter(_notificationsManager, "_notificationsManager");
        Intrinsics.checkNotNullParameter(_subscriptionManager, "_subscriptionManager");
        this.f30641a = _configModelStore;
        this.f30642b = _channelManager;
        this.f30643c = _pushTokenManager;
        this.f30644d = _notificationsManager;
        this.f30645e = _subscriptionManager;
        this.f30646f = Ce.e.a();
    }

    @Override // Yb.a
    public final void A(@NotNull p028bc.e subscription) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
    }

    @Override // p136i9.e
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public final void b() {
        this.f30645e.E().a();
        F.g(new b(null));
    }

    @Override // Yb.a
    public final void f(@NotNull p028bc.e subscription, @NotNull h args) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
        Intrinsics.checkNotNullParameter(args, "args");
        if (Intrinsics.a(args.f28816b, "optedIn")) {
            if (!Intrinsics.a(args.f28819e, Boolean.TRUE) || this.f30644d.getF4340g()) {
                return;
            }
            F.g(new C0375a(null));
        }
    }

    @Override // Yb.a
    public final void h(@NotNull p028bc.e subscription) {
        Intrinsics.checkNotNullParameter(subscription, "subscription");
    }

    @Override // Ha.j
    public final void i(boolean z10) {
        b();
    }

    @Override // p136i9.e
    public final void j(g gVar, String tag) {
        p311t9.a model = (p311t9.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(tag, "HYDRATE")) {
            this.f30642b.b(model.getNotificationChannels());
            b();
        }
    }

    @Override // M9.b
    public final void start() {
        this.f30641a.q(this);
        i iVar = this.f30644d;
        iVar.i(this);
        Yb.b bVar = this.f30645e;
        bVar.q(this);
        if (iVar.getF4340g()) {
            Yb.d dVarP = bVar.p();
            if (dVarP.getId().length() != 0 && dVarP.getStatus() == SubscriptionStatus.SUBSCRIBED) {
                return;
            }
            b();
        }
    }
}
