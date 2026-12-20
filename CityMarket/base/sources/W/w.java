package W;

import androidx.camera.core.AbstractC1428o;
import androidx.camera.core.h0;
import androidx.camera.core.w0;
import androidx.camera.core.x0;
import androidx.camera.core.y0;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: SurfaceProcessorWithExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class w implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f8717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Executor f8718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final D0.a<Throwable> f8719c;

    public w(AbstractC1428o abstractC1428o) {
        x0 x0Var = abstractC1428o.f13896e;
        Objects.requireNonNull(x0Var);
        this.f8717a = x0Var;
        this.f8718b = abstractC1428o.f13895d;
        this.f8719c = abstractC1428o.f13898g;
    }

    @Override // androidx.camera.core.x0
    public final void a(y0 y0Var) {
        try {
            this.f8718b.execute(new A3.c(14, this, y0Var));
        } catch (RejectedExecutionException unused) {
            h0.b("SurfaceProcessor", "SurfaceProcessor failed due to executor shutdown");
        }
    }

    @Override // androidx.camera.core.x0
    public final void b(w0 w0Var) {
        try {
            this.f8718b.execute(new A3.d(16, this, w0Var));
        } catch (RejectedExecutionException unused) {
            h0.b("SurfaceProcessor", "SurfaceProcessor failed due to executor shutdown");
        }
    }

    @Override // W.u
    public final ListenableFuture<Void> c(int i10, int i11) {
        Exception exc = new Exception("Snapshot not supported by external SurfaceProcessor");
        R.g.a aVar = R.g.f6424a;
        return new R.j.a(exc);
    }

    @Override // W.u
    public final void release() {
    }

    public final String toString() {
        return "SurfaceProcessorWithExecutor(" + this.f8717a + ")";
    }
}
