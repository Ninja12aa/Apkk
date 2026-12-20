package androidx.camera.camera2.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.impl.utils.executor.SequentialExecutor;
import java.util.concurrent.Executor;
import org.jetbrains.annotations.NotNull;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C3279g;
import p316te.C3286j0;
import p395ye.C3391d;

/* JADX INFO: compiled from: UseCaseThreads.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/camera/camera2/impl/m1;", "", "Lte/G;", "scope", "Ljava/util/concurrent/Executor;", "backgroundExecutor", "Lte/C;", "backgroundDispatcher", "<init>", "(Lte/G;Ljava/util/concurrent/Executor;Lte/C;)V", "camera-camera2"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public final p316te.G f12270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    public final Executor f12271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public final SequentialExecutor f12272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public final ThreadLocal<Boolean> f12273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public final l1 f12274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    public final C3391d f12275f;

    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.camera.camera2.impl.l1, java.util.concurrent.Executor] */
    public m1(@NotNull p316te.G scope, @NotNull Executor backgroundExecutor, @NotNull p316te.C backgroundDispatcher) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(backgroundExecutor, "backgroundExecutor");
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f12270a = scope;
        this.f12271b = backgroundExecutor;
        new Handler(Looper.getMainLooper());
        SequentialExecutor sequentialExecutor = new SequentialExecutor(backgroundExecutor);
        Intrinsics.checkNotNullExpressionValue(sequentialExecutor, "newSequentialExecutor(...)");
        this.f12272c = sequentialExecutor;
        this.f12273d = new ThreadLocal<>();
        ?? r10 = new Executor() { // from class: androidx.camera.camera2.impl.l1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                m1 m1Var = this.f12252a;
                m1Var.f12272c.execute(new A3.c(19, m1Var, runnable));
            }
        };
        this.f12274e = r10;
        this.f12275f = p316te.H.a(scope.getF15310b().k(C3279g.c()).k(C3286j0.a(r10)));
    }
}
