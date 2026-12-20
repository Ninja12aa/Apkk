package p327u9;

import U9.p;
import com.onesignal.common.threading.F;
import com.onesignal.common.threading.z;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.q;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p077ed.i;
import p136i9.e;
import p136i9.g;
import p136i9.h;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p316te.InterfaceC3301r0;
import p316te.L0;
import p316te.P;

/* JADX INFO: compiled from: FeatureFlagsRefreshService.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001\rB\u001f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lu9/b;", "LM9/b;", "Ln9/d;", "Li9/e;", "Lt9/a;", "Ln9/e;", "applicationService", "Lt9/b;", "configModelStore", "Lp9/b;", "featureFlagsBackend", "<init>", "(Ln9/e;Lt9/b;Lp9/b;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class b implements M9.b, p215n9.d, e<p311t9.a> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f36541f = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f36542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p311t9.b f36543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final p247p9.b f36544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public L0 f36545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    public String f36546e;

    /* JADX INFO: compiled from: FeatureFlagsRefreshService.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lu9/b$a;", "", "<init>", "()V", "", "DEFAULT_REFRESH_INTERVAL_MS", "J", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: u9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FeatureFlagsRefreshService.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class C0474b extends Lambda implements Function0<Unit> {
        public C0474b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            int i10 = b.f36541f;
            b.this.c();
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: FeatureFlagsRefreshService.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            b bVar = b.this;
            synchronized (bVar) {
                try {
                    L0 l9 = bVar.f36545d;
                    if (l9 != null) {
                        InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                        l9.b(null);
                    }
                    bVar.f36545d = null;
                    bVar.f36546e = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: FeatureFlagsRefreshService.kt */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, d2 = {"<anonymous>", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
    @p077ed.e(c = "com.onesignal.core.internal.config.impl.FeatureFlagsRefreshService$restartForegroundPolling$1$1", f = "FeatureFlagsRefreshService.kt", l = {138, 145}, m = "invokeSuspend")
    public static final class d extends i implements Function1<p045cd.b<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f36549a;

        public d(p045cd.b<? super d> bVar) {
            super(1, bVar);
        }

        @Override // p077ed.a
        @NotNull
        public final p045cd.b<Unit> create(@NotNull p045cd.b<?> bVar) {
            return b.this.new d(bVar);
        }

        @Override // p174kotlin.jvm.functions.Function1
        public final Object invoke(p045cd.b<? super Unit> bVar) {
            return ((d) create(bVar)).invokeSuspend(Unit.f31176a);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0030  */
        /* JADX WARN: Code duplicated, block: B:19:0x0035  */
        /* JADX WARN: Code duplicated, block: B:21:0x0038  */
        /* JADX WARN: Code duplicated, block: B:36:0x0076 A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0074 -> B:16:0x0022). Please report as a decompilation issue!!! */
        @Override // p077ed.a
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            InterfaceC3301r0 interfaceC3301r0;
            boolean zA;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f36549a;
            b bVar = b.this;
            if (i10 != 0) {
                if (i10 == 1) {
                    try {
                        q.b(obj);
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Exception e11) {
                        S9.a.i("FeatureFlagsRefreshService: fetch failed", e11);
                    }
                    bVar.getClass();
                    this.f36549a = 2;
                    if (P.a(480000L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    interfaceC3301r0 = (InterfaceC3301r0) getF36282c().j(InterfaceC3301r0.f36340i3);
                    if (interfaceC3301r0 != null) {
                        zA = interfaceC3301r0.a();
                    } else {
                        zA = true;
                    }
                    if (zA || !bVar.f36542a.a()) {
                        return Unit.f31176a;
                    }
                    String appId = bVar.f36543b.f().getAppId();
                    if (appId.length() > 0) {
                        this.f36549a = 1;
                        if (b.b(bVar, appId, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                    bVar.getClass();
                    this.f36549a = 2;
                    if (P.a(480000L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    interfaceC3301r0 = (InterfaceC3301r0) getF36282c().j(InterfaceC3301r0.f36340i3);
                    if (interfaceC3301r0 != null) {
                        zA = interfaceC3301r0.a();
                    } else {
                        zA = true;
                    }
                    if (zA) {
                    }
                    return Unit.f31176a;
                }
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            q.b(obj);
            interfaceC3301r0 = (InterfaceC3301r0) getF36282c().j(InterfaceC3301r0.f36340i3);
            if (interfaceC3301r0 != null) {
                zA = interfaceC3301r0.a();
            } else {
                zA = true;
            }
            if (zA) {
            }
            return Unit.f31176a;
        }
    }

    static {
        new a(null);
    }

    public b(@NotNull p215n9.e applicationService, @NotNull p311t9.b configModelStore, @NotNull p247p9.b featureFlagsBackend) {
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        Intrinsics.checkNotNullParameter(configModelStore, "configModelStore");
        Intrinsics.checkNotNullParameter(featureFlagsBackend, "featureFlagsBackend");
        this.f36542a = applicationService;
        this.f36543b = configModelStore;
        this.f36544c = featureFlagsBackend;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object b(b bVar, String str, p077ed.c cVar) {
        p327u9.c cVar2;
        U9.q qVar;
        bVar.getClass();
        if (cVar instanceof p327u9.c) {
            cVar2 = (p327u9.c) cVar;
            int i10 = cVar2.f36554d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar2.f36554d = i10 - Integer.MIN_VALUE;
            } else {
                cVar2 = new p327u9.c(bVar, cVar);
            }
        } else {
            cVar2 = new p327u9.c(bVar, cVar);
        }
        Object objA = cVar2.f36552b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar2.f36554d;
        if (i11 == 0) {
            q.b(objA);
            cVar2.f36551a = bVar;
            cVar2.f36554d = 1;
            objA = bVar.f36544c.a(str, cVar2);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = cVar2.f36551a;
            q.b(objA);
        }
        p pVar = (p) objA;
        if (pVar.f8373a && (qVar = pVar.f8374b) != null) {
            p311t9.a aVarF = bVar.f36543b.f();
            Set setL0 = CollectionsKt.l0(aVarF.getSdkRemoteFeatureFlags());
            List<String> list = qVar.f8378a;
            boolean zA = Intrinsics.a(CollectionsKt.l0(list), setL0);
            String str2 = qVar.f8379b;
            if (zA && Intrinsics.a(str2, aVarF.getSdkRemoteFeatureFlagMetadata())) {
                return Unit.f31176a;
            }
            g.Y(aVarF, "sdkRemoteFeatureFlags", list, "REMOTE_FEATURE_FLAGS", 8);
            g.e0(aVarF, "sdkRemoteFeatureFlagMetadata", str2, "REMOTE_FEATURE_FLAGS", 8);
            return Unit.f31176a;
        }
        return Unit.f31176a;
    }

    @Override // p215n9.d
    public final void L(boolean z10) {
        F.e(new C0474b());
    }

    @Override // p136i9.e
    public final void a(@NotNull h args, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.a(args.f28817c, "appId") && this.f36542a.a()) {
            c();
        }
    }

    public final void c() {
        synchronized (this) {
            String appId = this.f36543b.f().getAppId();
            if (appId.length() == 0) {
                L0 l9 = this.f36545d;
                if (l9 != null) {
                    InterfaceC3301r0.a aVar = InterfaceC3301r0.f36340i3;
                    l9.b(null);
                }
                this.f36545d = null;
                this.f36546e = null;
                return;
            }
            if (Intrinsics.a(this.f36546e, appId)) {
                return;
            }
            L0 l10 = this.f36545d;
            if (l10 != null) {
                InterfaceC3301r0.a aVar2 = InterfaceC3301r0.f36340i3;
                l10.b(null);
            }
            this.f36546e = appId;
            z zVar = z.f25743a;
            d dVar = new d(null);
            zVar.getClass();
            this.f36545d = z.c(dVar);
            Unit unit = Unit.f31176a;
        }
    }

    @Override // p136i9.e
    public final void j(g gVar, String tag) {
        p311t9.a model = (p311t9.a) gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if ((Intrinsics.a(tag, "HYDRATE") || Intrinsics.a(tag, "NORMAL")) && model.getAppId().length() > 0 && this.f36542a.a()) {
            c();
        }
    }

    @Override // M9.b
    public final void start() {
        this.f36542a.d(this);
        this.f36543b.q(this);
    }

    @Override // p215n9.d
    public final void u() {
        F.e(new c());
    }
}
