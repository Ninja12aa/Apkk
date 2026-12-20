package Gb;

import Sb.p;
import com.onesignal.common.threading.F;
import java.time.ZoneId;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p041c9.o;
import p077ed.e;
import p077ed.i;
import p136i9.g;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SessionListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0011B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LGb/a;", "LM9/b;", "LFb/a;", "LE9/c;", "_operationRepo", "LFb/b;", "_sessionService", "Lt9/b;", "_configModelStore", "LPb/b;", "_identityModelStore", "LWb/b;", "_propertiesModelStore", "LCb/a;", "_outcomeEventsController", "<init>", "(LE9/c;LFb/b;Lt9/b;LPb/b;LWb/b;LCb/a;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements M9.b, Fb.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final E9.c f2438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Fb.b f2439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p311t9.b f2440c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final Pb.b f2441d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Wb.b f2442e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final Cb.a f2443f;

    /* JADX INFO: renamed from: Gb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SessionListener.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"LGb/a$a;", "", "<init>", "()V", "", "SECONDS_IN_A_DAY", "J", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0033a {
        private C0033a() {
        }

        public /* synthetic */ C0033a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: SessionListener.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @e(c = "com.onesignal.session.internal.session.impl.SessionListener$onSessionEnded$1", f = "SessionListener.kt", l = {79}, m = "invokeSuspend")
    public static final class b extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f2444a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f2446c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j10, p045cd.b<? super b> bVar) {
            super(1, bVar);
            this.f2446c = j10;
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return a.this.new b(this.f2446c, bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((b) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f2444a;
            if (i10 == 0) {
                q.b(obj);
                Cb.a aVar = a.this.f2443f;
                this.f2444a = 1;
                if (aVar.a(this.f2446c, this) == coroutineSingletons) {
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

    static {
        new C0033a(null);
    }

    public a(@NotNull E9.c _operationRepo, @NotNull Fb.b _sessionService, @NotNull p311t9.b _configModelStore, @NotNull Pb.b _identityModelStore, @NotNull Wb.b _propertiesModelStore, @NotNull Cb.a _outcomeEventsController) {
        Intrinsics.checkNotNullParameter(_operationRepo, "_operationRepo");
        Intrinsics.checkNotNullParameter(_sessionService, "_sessionService");
        Intrinsics.checkNotNullParameter(_configModelStore, "_configModelStore");
        Intrinsics.checkNotNullParameter(_identityModelStore, "_identityModelStore");
        Intrinsics.checkNotNullParameter(_propertiesModelStore, "_propertiesModelStore");
        Intrinsics.checkNotNullParameter(_outcomeEventsController, "_outcomeEventsController");
        this.f2438a = _operationRepo;
        this.f2439b = _sessionService;
        this.f2440c = _configModelStore;
        this.f2441d = _identityModelStore;
        this.f2442e = _propertiesModelStore;
        this.f2443f = _outcomeEventsController;
    }

    @Override // Fb.a
    public final void l() {
        Wb.a aVarF = this.f2442e.f();
        o.f16555a.getClass();
        String id2 = ZoneId.systemDefault().getId();
        Intrinsics.c(id2);
        g.e0(aVarF, "timezone", id2, null, 12);
        String appId = this.f2440c.f().getAppId();
        Pb.b bVar = this.f2441d;
        this.f2438a.b(new p(appId, bVar.f().getOnesignalId(), bVar.f().getExternalId()), true);
    }

    @Override // Fb.a
    public final void n(long j10) {
        long j11 = j10 / ((long) 1000);
        if (j11 < 1 || j11 > 86400) {
            S9.a.d("SessionListener.onSessionEnded sending duration of " + j11 + " seconds", null);
        }
        String appId = this.f2440c.f().getAppId();
        Pb.b bVar = this.f2441d;
        this.f2438a.b(new Sb.o(appId, bVar.f().getOnesignalId(), bVar.f().getExternalId(), j11), false);
        F.g(new b(j11, null));
    }

    @Override // M9.b
    public final void start() {
        this.f2439b.q(this);
    }

    @Override // Fb.a
    public final void v() {
        Wb.a aVarF = this.f2442e.f();
        o.f16555a.getClass();
        String id2 = ZoneId.systemDefault().getId();
        Intrinsics.c(id2);
        g.e0(aVarF, "timezone", id2, null, 12);
    }
}
