package G;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AndroidThreads.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LG/d;", "", "<init>", "()V", "camera-camera2-pipe"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0626d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final C0626d f2330a = new C0626d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public static final int[] f2331b = {19, 16, 13, 10, 0, -2, -4, -5, -6, -8};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ThreadFactory f2332c;

    static {
        ThreadFactory threadFactoryDefaultThreadFactory = Executors.defaultThreadFactory();
        Intrinsics.checkNotNullExpressionValue(threadFactoryDefaultThreadFactory, "defaultThreadFactory(...)");
        f2332c = threadFactoryDefaultThreadFactory;
    }

    private C0626d() {
    }

    @NotNull
    public static ScheduledExecutorService a(@NotNull ThreadFactoryC0623a threadFactoryC0623a, int i10) {
        Intrinsics.checkNotNullParameter(threadFactoryC0623a, "<this>");
        if (i10 <= 0) {
            throw new IllegalArgumentException(p183l7.i.h("Threads (", i10, ") must be > 0").toString());
        }
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(i10, threadFactoryC0623a);
        Intrinsics.checkNotNullExpressionValue(scheduledExecutorServiceNewScheduledThreadPool, "newScheduledThreadPool(...)");
        return scheduledExecutorServiceNewScheduledThreadPool;
    }

    @NotNull
    public static ThreadFactoryC0624b b(@NotNull ThreadFactory threadFactory, @NotNull String namePrefix) {
        Intrinsics.checkNotNullParameter(threadFactory, "<this>");
        Intrinsics.checkNotNullParameter(namePrefix, "namePrefix");
        return new ThreadFactoryC0624b(threadFactory, namePrefix, p300se.b.b(0));
    }
}
