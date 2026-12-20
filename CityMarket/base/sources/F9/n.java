package F9;

import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: OperationRetryTrigger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"LF9/n;", "LM9/b;", "Ln9/d;", "Ln9/e;", "applicationService", "Lx9/a;", "connectivityMonitor", "LE9/c;", "operationRepo", "<init>", "(Ln9/e;Lx9/a;LE9/c;)V", "com.onesignal.core"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class n implements M9.b, p215n9.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p215n9.e f2185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final p374x9.a f2186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final E9.c f2187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f2188d;

    /* JADX INFO: compiled from: OperationRetryTrigger.kt */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class a extends Lambda implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // p174kotlin.jvm.functions.Function0
        public final Unit invoke() {
            n nVar = n.this;
            if (nVar.f2185a.a()) {
                nVar.f2187c.c();
            }
            return Unit.f31176a;
        }
    }

    public n(@NotNull p215n9.e applicationService, @NotNull p374x9.a connectivityMonitor, @NotNull E9.c operationRepo) {
        Intrinsics.checkNotNullParameter(applicationService, "applicationService");
        Intrinsics.checkNotNullParameter(connectivityMonitor, "connectivityMonitor");
        Intrinsics.checkNotNullParameter(operationRepo, "operationRepo");
        this.f2185a = applicationService;
        this.f2186b = connectivityMonitor;
        this.f2187c = operationRepo;
        this.f2188d = new AtomicBoolean(false);
    }

    @Override // p215n9.d
    public final void L(boolean z10) {
        if (this.f2188d.compareAndSet(false, true)) {
            this.f2186b.a(new a());
        }
        if (z10) {
            return;
        }
        this.f2187c.c();
    }

    @Override // M9.b
    public final void start() {
        this.f2185a.d(this);
    }

    @Override // p215n9.d
    public final void u() {
    }
}
