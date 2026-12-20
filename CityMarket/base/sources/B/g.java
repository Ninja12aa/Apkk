package B;

import O.E;
import androidx.camera.camera2.impl.m1;
import java.util.concurrent.Executor;
import p174kotlin.coroutines.CoroutineContext;
import p174kotlin.jvm.internal.Intrinsics;
import p316te.C;
import p316te.C3279g;
import p316te.C3286j0;
import p316te.F;
import p316te.H;

/* JADX INFO: compiled from: CameraModule_Companion_ProvideUseCaseThreadsFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.internal.d<d> f218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final dagger.internal.d<E> f219b;

    private g(dagger.internal.d<d> dVar, dagger.internal.d<E> dVar2) {
        this.f218a = dVar;
        this.f219b = dVar2;
    }

    public static m1 a(d cameraConfig, E cameraThreadConfig) {
        e.f214a.getClass();
        Intrinsics.checkNotNullParameter(cameraConfig, "cameraConfig");
        Intrinsics.checkNotNullParameter(cameraThreadConfig, "cameraThreadConfig");
        Executor executorA = cameraThreadConfig.a();
        Intrinsics.checkNotNullExpressionValue(executorA, "getCameraExecutor(...)");
        Executor executorA2 = cameraThreadConfig.a();
        Intrinsics.checkNotNullExpressionValue(executorA2, "getCameraExecutor(...)");
        C cA = C3286j0.a(executorA2);
        return new m1(H.a(CoroutineContext.Element.a.c(cA, C3279g.c()).k(new F("CXCP-UseCase-" + cameraConfig.f213a))), executorA, cA);
    }

    @Override // Yc.a
    public final Object get() {
        return a(this.f218a.get(), this.f219b.get());
    }
}
