package p341v7;

import java.util.concurrent.ExecutorService;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CrashlyticsWorkers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0007B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lv7/f;", "", "Ljava/util/concurrent/ExecutorService;", "backgroundExecutorService", "blockingExecutorService", "<init>", "(Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ExecutorService;)V", "a", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f36689d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f36690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final b f36691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final b f36692c;

    /* JADX INFO: compiled from: CrashlyticsWorkers.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lv7/f$a;", "", "<init>", "()V", "com.google.firebase-firebase-crashlytics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static String a() {
            return Thread.currentThread().getName();
        }
    }

    public f(@NotNull ExecutorService backgroundExecutorService, @NotNull ExecutorService blockingExecutorService) {
        Intrinsics.checkNotNullParameter(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.checkNotNullParameter(blockingExecutorService, "blockingExecutorService");
        this.f36690a = new b(backgroundExecutorService);
        this.f36691b = new b(backgroundExecutorService);
        new b(backgroundExecutorService);
        this.f36692c = new b(blockingExecutorService);
    }

    public static final void a() {
        a aVar = f36689d;
        aVar.getClass();
        if (((Boolean) new c(aVar).invoke()).booleanValue()) {
            return;
        }
        p293s7.f.f35828b.b("Must be called on a background thread, was called on " + a.a() + '.', null);
    }

    public static final void b() {
        a aVar = f36689d;
        aVar.getClass();
        if (((Boolean) new d(aVar).invoke()).booleanValue()) {
            return;
        }
        p293s7.f.f35828b.b("Must be called on a blocking thread, was called on " + a.a() + '.', null);
    }
}
