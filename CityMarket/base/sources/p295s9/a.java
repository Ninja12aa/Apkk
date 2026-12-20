package p295s9;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import com.onesignal.common.threading.F;
import com.onesignal.core.services.SyncJobService;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.coroutines.intrinsics.CoroutineSingletons;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;
import p215n9.d;
import p215n9.e;
import p316te.H;
import p316te.L0;

/* JADX INFO: compiled from: BackgroundManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\rB%\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Ls9/a;", "Ln9/d;", "Lr9/a;", "LM9/b;", "Ln9/e;", "_applicationService", "LN9/a;", "_time", "", "Lr9/b;", "_backgroundServices", "<init>", "(Ln9/e;LN9/a;Ljava/util/List;)V", "a", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class a implements d, p279r9.a, M9.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final e f35833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final N9.a f35834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<p279r9.b> f35835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final Object f35837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f35838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public L0 f35839g;

    /* JADX INFO: renamed from: s9.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BackgroundManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Ls9/a$a;", "", "<init>", "()V", "", "SYNC_TASK_ID", "I", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0460a {
        private C0460a() {
        }

        public /* synthetic */ C0460a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: compiled from: BackgroundManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class b extends Lambda implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a aVar = a.this;
            synchronized (aVar.f35837e) {
                aVar.f35838f = 0L;
                aVar.e();
            }
            return Unit.f31176a;
        }
    }

    /* JADX INFO: compiled from: BackgroundManager.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class c extends Lambda implements Function0<Unit> {
        public c() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a.d(a.this);
            return Unit.f31176a;
        }
    }

    static {
        new C0460a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(@NotNull e _applicationService, @NotNull N9.a _time, @NotNull List<? extends p279r9.b> _backgroundServices) {
        Intrinsics.checkNotNullParameter(_applicationService, "_applicationService");
        Intrinsics.checkNotNullParameter(_time, "_time");
        Intrinsics.checkNotNullParameter(_backgroundServices, "_backgroundServices");
        this.f35833a = _applicationService;
        this.f35834b = _time;
        this.f35835c = _backgroundServices;
        this.f35837e = new Object();
    }

    public static final void d(a aVar) {
        Iterator<p279r9.b> it = aVar.f35835c.iterator();
        Long l9 = null;
        while (it.hasNext()) {
            Long lA = it.next().a();
            if (lA != null && (l9 == null || lA.longValue() < l9.longValue())) {
                l9 = lA;
            }
        }
        if (l9 != null) {
            long jLongValue = l9.longValue();
            synchronized (aVar.f35837e) {
                if (aVar.f35838f != 0 && aVar.f35834b.b() + jLongValue > aVar.f35838f) {
                    S9.a.b("OSSyncService scheduleSyncTask already update scheduled nextScheduledSyncTimeMs: " + aVar.f35838f);
                    return;
                }
                if (jLongValue < 5000) {
                    jLongValue = 5000;
                }
                synchronized (aVar.f35837e) {
                    aVar.f(jLongValue);
                    Unit unit = Unit.f31176a;
                }
                aVar.f35838f = aVar.f35834b.b() + jLongValue;
            }
        }
    }

    @Override // p215n9.d
    public final void L(boolean z10) {
        F.e(new b());
    }

    @Override // p279r9.a
    public final void a() {
        this.f35836d = false;
    }

    @Override // p279r9.a
    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getF35836d() {
        return this.f35836d;
    }

    @Override // p279r9.a
    @Nullable
    public final Object c(@NotNull com.onesignal.core.services.a aVar) throws Throwable {
        Object objC = H.c(new p295s9.b(this, null), aVar);
        return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : Unit.f31176a;
    }

    public final void e() {
        S9.a.b(a.class.getSimpleName().concat(" cancel background sync"));
        synchronized (this.f35837e) {
            Object systemService = this.f35833a.f().getSystemService("jobscheduler");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
            ((JobScheduler) systemService).cancel(2071862118);
            Unit unit = Unit.f31176a;
        }
    }

    public final void f(long j10) {
        L0 l9;
        S9.a.b("OSBackgroundSync scheduleSyncServiceAsJob:atTime: " + j10);
        e eVar = this.f35833a;
        Object systemService = eVar.f().getSystemService("jobscheduler");
        Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        Iterator<JobInfo> it = ((JobScheduler) systemService).getAllPendingJobs().iterator();
        while (it.hasNext()) {
            if (it.next().getId() == 2071862118 && (l9 = this.f35839g) != null && l9.a()) {
                S9.a.h("OSBackgroundSync scheduleSyncServiceAsJob Scheduler already running!");
                this.f35836d = true;
                return;
            }
        }
        JobInfo.Builder builder = new JobInfo.Builder(2071862118, new ComponentName(eVar.f(), (Class<?>) SyncJobService.class));
        builder.setMinimumLatency(j10).setRequiredNetworkType(1);
        if (p270r0.a.a(eVar.f(), "android.permission.RECEIVE_BOOT_COMPLETED") == 0) {
            builder.setPersisted(true);
        }
        Object systemService2 = eVar.f().getSystemService("jobscheduler");
        Intrinsics.d(systemService2, "null cannot be cast to non-null type android.app.job.JobScheduler");
        try {
            S9.a.d("OSBackgroundSync scheduleSyncServiceAsJob:result: " + ((JobScheduler) systemService2).schedule(builder.build()), null);
        } catch (NullPointerException e10) {
            S9.a.d("scheduleSyncServiceAsJob called JobScheduler.jobScheduler which triggered an internal null Android error. Skipping job.", e10);
        }
    }

    @Override // M9.b
    public final void start() {
        this.f35833a.d(this);
    }

    @Override // p215n9.d
    public final void u() {
        F.e(new c());
    }
}
