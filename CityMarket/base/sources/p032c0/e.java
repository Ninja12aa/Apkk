package p032c0;

import A3.d;
import D0.f;
import D7.b;
import F.E;
import O.A;
import Q.j;
import Q.q;
import R.c;
import R.g;
import android.os.Handler;
import android.os.Looper;
import androidx.camera.core.CameraX;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import p174kotlin.Metadata;
import p174kotlin.Unit;
import p174kotlin.collections.u;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LifecycleCameraProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Lc0/e;", "LR/c;", "Ljava/lang/Void;", "camera-lifecycle"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class e implements c<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f16435a;

    public e(d dVar) {
        this.f16435a = dVar;
    }

    @Override // R.c
    public final void onFailure(Throwable t10) throws InterruptedException, IOException {
        ListenableFuture<Void> listenableFutureB;
        Intrinsics.checkNotNullParameter(t10, "t");
        d listener = this.f16435a;
        listener.getClass();
        E e10 = new E(listener, 16);
        if (q.b()) {
            e10.run();
        } else {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            f.g("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(new d(14, e10, countDownLatch)));
            try {
                if (!countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
                    throw new IllegalStateException("Timeout to wait main thread execution");
                }
            } catch (InterruptedException e11) {
                throw new j(e11);
            }
        }
        CameraX cameraX = listener.f16429e;
        if (cameraX != null) {
            Intrinsics.c(cameraX);
            A a10 = cameraX.f13450n;
            a10.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            u.u(a10.f5261n, new b(listener, 5));
            CameraX cameraX2 = listener.f16429e;
            Intrinsics.c(cameraX2);
            listenableFutureB = cameraX2.b();
        } else {
            g.a aVar = g.f6424a;
            listenableFutureB = R.j.c.f6431b;
        }
        Intrinsics.c(listenableFutureB);
        synchronized (listener.f16425a) {
            listener.f16427c = null;
            listener.f16428d = listenableFutureB;
            listener.f16432h.clear();
            listener.f16433i.clear();
            Unit unit = Unit.f31176a;
        }
        listener.g(null, null);
    }

    @Override // R.c
    public final /* bridge */ /* synthetic */ void onSuccess(Void r10) {
    }
}
